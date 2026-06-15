package com.example.myapplication;

import android.content.Context;
import android.util.AttributeSet;
import android.os.Handler;

public class Typewriter extends androidx.appcompat.widget.AppCompatTextView{

    private CharSequence myText;
    private int myIndex;
    private long myDelay = -600;

    public Typewriter(Context context) {
        super(context);
    }

    public Typewriter(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    private Handler myHandler = new Handler();

    private Runnable characterAdder = new Runnable(){
        @Override
        public void run() {
            setText(myText.subSequence(0, myIndex++));
            if(myIndex<=myText.length()) {
                myHandler.postDelayed(characterAdder, myDelay);
            }
        }
    };

    public void animateText(CharSequence myTxt){
        myText = myTxt;
        myIndex = 0;
        setText("");
        myHandler.removeCallbacks(characterAdder);

        myHandler.postDelayed(characterAdder,myDelay);
    }

    public void setCharacterDelay(long m){
        myDelay = m;
    }
}
