package com.example.talkthattalk.UI;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.example.talkthattalk.R;

public class CustomButton extends androidx.appcompat.widget.AppCompatImageButton {

    public CustomButton(@NonNull Context context) {
        super(context);
        init(context, null, 0);
    }

    public CustomButton(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs, 0);
    }

    public CustomButton(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs, defStyleAttr);
    }

    private void init(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr){

        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.CustomButton, defStyleAttr, 0);
        try {
            int defaultDrawableResId = typedArray.getResourceId(R.styleable.CustomButton_drawable_default, -1);
            int pressedDrawableResId = typedArray.getResourceId(R.styleable.CustomButton_drawable_pressed, -1);

            StateListDrawable stateListDrawable = new StateListDrawable();
            if(pressedDrawableResId!=-1) {
                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, ContextCompat.getDrawable(context, pressedDrawableResId));
            }
            if(defaultDrawableResId!=-1) {
                stateListDrawable.addState(new int[]{}, ContextCompat.getDrawable(context, defaultDrawableResId));
            }
            setBackground(stateListDrawable);
        }
        catch (Exception e){
            Log.e("CustomButton", e.getMessage());
        }
        finally {
            typedArray.recycle();
        }
    }
}