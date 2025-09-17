package com.example.cis183_areaperimcalc;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity
{
    //rectangle and square
    //area = length and width
    //perimeter = length and width

    //circle
    //area = radius
    //circumference = radius

    //triangle
    //area = base * one-half height
    //perimeter = side a, side b, and side c


    //For Square and Rectangle container
    EditText et_j_length;
    EditText et_j_width;
    ConstraintLayout cons_j_squareRectangle;
    Spinner sp_j_shapes;
    TextView tv_j_areaPerimeter;
    ArrayAdapter<String> spinnerAdapter;


    //For Circle Container
    EditText et_j_radius;
    TextView tv_j_circleAreaPerim;
    ConstraintLayout cons_j_Circle;

    //For Square Container
    ConstraintLayout cons_j_triangle;
    EditText et_j_base;
    EditText et_j_height;
    EditText et_j_sideA;
    EditText et_j_sideB;
    EditText et_j_sideC;
    TextView tv_j_AreaPerimTriangle;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);






        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        //Square and rectangle
        et_j_length = findViewById(R.id.et_v_length);
        et_j_width = findViewById(R.id.et_v_width);
        cons_j_squareRectangle = findViewById(R.id.cont_v_squareRectangle);
        sp_j_shapes = findViewById(R.id.sp_v_shapes);
        tv_j_areaPerimeter = findViewById(R.id.tv_v_areaPerimeter);


        //Circle
        et_j_radius = findViewById(R.id.et_v_radius);
        tv_j_circleAreaPerim = findViewById(R.id.tv_v_circleAreaPerim);
        cons_j_Circle = findViewById(R.id.cont_v_circle);

        //Triangle
        cons_j_triangle = findViewById(R.id.cont_v_triangle);
        et_j_base = findViewById(R.id.et_v_triangleBase);
        et_j_height = findViewById(R.id.et_v_triangleHeight);
        et_j_sideA = findViewById(R.id.et_v_sideA);
        et_j_sideB = findViewById(R.id.et_v_sideB);
        et_j_sideC = findViewById(R.id.et_v_sideC);
        tv_j_AreaPerimTriangle = findViewById(R.id.tv_v_AreaPerimTriangle);



        //because we are making a simple drop down menu (spinner) that will only contain
        //strings as options. we can use a string array with the built-in array adapter
        //to populate the spinner

        //we will use this to populate our spinner
        String[] shapes = new String[]{"Square","Rectangle","Circle","Triangle"};
        //adapter is what links the java code with the xml for the spinner
        spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,shapes);

        sp_j_shapes.setAdapter(spinnerAdapter);

        setupSpinnerChangeListener();
        textChangeListenerSquareRect();
        textChangeListenerRadius();
        textChangeListenerPyramid();
    }

    public void setupSpinnerChangeListener()
    {
        sp_j_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                //0-3 indexes
                if(position == 0)
                {
                    //square

                    //no showing for circle and triangle
                    hideConstraintView(cons_j_Circle);
                    hideConstraintView(cons_j_triangle);
                    cons_j_squareRectangle.setVisibility(View.VISIBLE);

                }
                else if(position == 1)
                {
                    //rectangle

                    //no showing for circle and triangle
                    hideConstraintView(cons_j_Circle);
                    hideConstraintView(cons_j_triangle);
                    cons_j_squareRectangle.setVisibility(View.VISIBLE);
                }
                else if(position ==2)
                {
                    //circle
                    cons_j_Circle.setVisibility(view.VISIBLE);
                    //no showing for square or triangle

                    hideConstraintView(cons_j_squareRectangle);
                    hideConstraintView(cons_j_triangle);
                }
                else if(position == 3)
                {
                    //triangle
                    cons_j_triangle.setVisibility(view.VISIBLE);
                    hideConstraintView(cons_j_squareRectangle);
                    hideConstraintView(cons_j_Circle);

                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });





    }

    public void hideConstraintView(ConstraintLayout cl)
    {

        cl.setVisibility(View.INVISIBLE);

    }

    public void textChangeListenerSquareRect()
    {
        et_j_width.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s)
            {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after)
            {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaAndPerimeterSquareRect(et_j_length.getText().toString(), et_j_width.getText().toString());
            }
        });

        et_j_length.addTextChangedListener(new TextWatcher()
        {
            @Override
            public void afterTextChanged(Editable s)
            {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after)
            {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaAndPerimeterSquareRect(et_j_length.getText().toString(), et_j_width.getText().toString());
            }
        });
    }


    public void textChangeListenerRadius()
    {
        et_j_radius.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaPerimeterCircle(et_j_radius.getText().toString());
            }
        });
    }
    public void textChangeListenerPyramid()
    {
        et_j_base.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaPerimeterTriangle(et_j_base.getText().toString(), et_j_height.getText().toString(), et_j_sideA.getText().toString(), et_j_sideB.getText().toString(),et_j_sideC.getText().toString());
            }

        });
        et_j_height.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaPerimeterTriangle(et_j_base.getText().toString(), et_j_height.getText().toString(), et_j_sideA.getText().toString(), et_j_sideB.getText().toString(),et_j_sideC.getText().toString());
            }
        });
        et_j_sideA.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaPerimeterTriangle(et_j_base.getText().toString(), et_j_height.getText().toString(), et_j_sideA.getText().toString(), et_j_sideB.getText().toString(),et_j_sideC.getText().toString());
            }
        });
        et_j_sideB.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaPerimeterTriangle(et_j_base.getText().toString(), et_j_height.getText().toString(), et_j_sideA.getText().toString(), et_j_sideB.getText().toString(),et_j_sideC.getText().toString());
            }
        });
        et_j_sideC.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setAreaPerimeterTriangle(et_j_base.getText().toString(), et_j_height.getText().toString(), et_j_sideA.getText().toString(), et_j_sideB.getText().toString(),et_j_sideC.getText().toString());
            }
        });

    }
    public void setAreaAndPerimeterSquareRect(String lengthS, String widthS)
    {
        if(lengthS.isEmpty() || widthS.isEmpty())
        {
            return;
        }
        //convert the string to an integer so we can do math
        double length = Double.parseDouble(lengthS);
        double width = Double.parseDouble(widthS);

        double area = length * width;

        double perimeter = length + length + width + width;

        tv_j_areaPerimeter.setText("Area = " + area + " Perimeter = " + perimeter);

    }
    public void setAreaPerimeterCircle(String radiusS)
    {
        if(radiusS.isEmpty())
        {
            return;
        }

        double radius = Double.parseDouble(radiusS);
        double pi = Math.PI;

        double area = pi * Math.pow(radius, 2);
        double perimeter = 2 * pi * radius;

        tv_j_circleAreaPerim.setText("Area = " + area + "\n Perimeter = " + perimeter);

    }
    public void setAreaPerimeterTriangle(String baseS, String heightS, String sideAS, String sideBS, String sideCS)
    {
        if(baseS.isEmpty() || heightS.isEmpty() || sideAS.isEmpty() || sideBS.isEmpty() || sideCS.isEmpty())
        {
            return;
        }

        double base = Double.parseDouble(baseS);
        double height = Double.parseDouble(heightS);
        double sideA = Double.parseDouble(sideAS);
        double sideB = Double.parseDouble(sideBS);
        double sideC = Double.parseDouble(sideCS);

        double area = base * (height/2);
        double perimeter = sideA+sideB+sideC;

        tv_j_AreaPerimTriangle.setText("Area = " + area + "\n Perimeter = " + perimeter);

    }
}