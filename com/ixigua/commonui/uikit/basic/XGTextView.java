package com.ixigua.commonui.uikit.basic;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes32.dex */
public class XGTextView extends AppCompatTextView {
    public int a;

    public final int getFontType() {
        return this.a;
    }

    public final void setFontType(int i) {
        if (this.a == i) {
            return;
        }
        setActualFontType(i);
    }

    public XGTextView(Context context) {
        super(context);
        this.a = 4;
        UtilityKotlinExtentionsKt.getSpInt(21);
        LJIJJ(null);
    }

    public final void setLineHeightCompat(int i) {
        int fontMetricsInt;
        if (i > 0 && i != (fontMetricsInt = getPaint().getFontMetricsInt(null))) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public final void LJIJJ(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405f0, R.attr.__res_0x7f040862});
            this.a = typedArrayObtainStyledAttributes.getInt(0, this.a);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            if (dimensionPixelSize != 0) {
                setLineHeightCompat(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setActualFontType(this.a);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setActualFontType(int i) {
        this.a = i;
        switch (i) {
            case 1:
                setTextSize(21.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(30));
                setTypeface(Typeface.defaultFromStyle(1));
                break;
            case 2:
                setTextSize(19.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(26));
                setTypeface(Typeface.defaultFromStyle(1));
                break;
            case 3:
                setTextSize(17.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(24));
                break;
            case 4:
                setTextSize(15.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(21));
                break;
            case 5:
                setTextSize(12.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(16));
                break;
            case 6:
                setTextSize(10.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(14));
                break;
            case 7:
                setTextSize(15.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(24));
                break;
            case 8:
                setTextSize(15.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(27));
                break;
            case 9:
                setTextSize(12.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(20));
                break;
            case 10:
                setTextSize(13.0f);
                setLineHeightCompat(UtilityKotlinExtentionsKt.getSpInt(18));
                break;
        }
    }

    public XGTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 4;
        UtilityKotlinExtentionsKt.getSpInt(21);
        LJIJJ(attributeSet);
    }
}
