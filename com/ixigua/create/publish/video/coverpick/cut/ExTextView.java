package com.ixigua.create.publish.video.coverpick.cut;

import O.O;
import X.C0XNL;
import X.C1909470zgE;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.reflect.Field;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes32.dex */
public class ExTextView extends AppCompatTextView {
    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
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

    public ExTextView(Context context, AttributeSet attributeSet) {
        int[] iArr;
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040215, R.attr.__res_0x7f040218, R.attr.__res_0x7f04021a, R.attr.__res_0x7f04021b, R.attr.__res_0x7f04021c, R.attr.__res_0x7f04021d, R.attr.__res_0x7f04021e, R.attr.__res_0x7f040220, R.attr.__res_0x7f040225, R.attr.__res_0x7f040227, R.attr.__res_0x7f040228, R.attr.__res_0x7f040229, R.attr.__res_0x7f04022a, R.attr.__res_0x7f04022b, R.attr.__res_0x7f04022c, R.attr.__res_0x7f04022d, R.attr.__res_0x7f04022e, R.attr.__res_0x7f04022f, R.attr.__res_0x7f040230, R.attr.__res_0x7f040231, R.attr.__res_0x7f040232, R.attr.__res_0x7f040233, R.attr.__res_0x7f040236, R.attr.__res_0x7f040238, R.attr.__res_0x7f040239, R.attr.__res_0x7f04023b, R.attr.__res_0x7f04023d, R.attr.__res_0x7f04023e, R.attr.__res_0x7f040241, R.attr.__res_0x7f04025c, R.attr.__res_0x7f04025d, R.attr.__res_0x7f04025e, R.attr.__res_0x7f040261, R.attr.__res_0x7f040262, R.attr.__res_0x7f040263, R.attr.__res_0x7f040267, R.attr.__res_0x7f04026c, R.attr.__res_0x7f040275, R.attr.__res_0x7f04028e, R.attr.__res_0x7f040293, R.attr.__res_0x7f04029b});
        try {
            try {
                C1909470zgE c1909470zgE = new C1909470zgE(typedArrayObtainStyledAttributes);
                GradientDrawable gradientDrawable = new GradientDrawable();
                float[] fArr = new float[8];
                Rect rect = new Rect();
                int i = 0;
                int i2 = 0;
                int color = 0;
                int color2 = 0;
                int color3 = 0;
                int color4 = 0;
                int i3 = 0;
                int integer = 0;
                float dimension = 0.0f;
                float dimension2 = 0.0f;
                float dimension3 = 0.0f;
                float dimension4 = 0.0f;
                float f = 0.0f;
                float f2 = 0.0f;
                float dimension5 = -1.0f;
                while (i2 < c1909470zgE.LIZ.getIndexCount()) {
                    int index = c1909470zgE.LIZ.getIndex(i2);
                    if (index == 27) {
                        gradientDrawable.setShape(c1909470zgE.LIZ.getInt(index, i));
                    } else if (index == 30) {
                        gradientDrawable.setColor(c1909470zgE.LIZ.getColor(index, i));
                    } else if (index == 4) {
                        gradientDrawable.setCornerRadius(c1909470zgE.LIZ.getDimension(index, 0.0f));
                    } else if (index == 2) {
                        fArr[6] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                        fArr[7] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 3) {
                        fArr[4] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                        fArr[5] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 5) {
                        fArr[0] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                        fArr[1] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 6) {
                        fArr[2] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                        fArr[3] = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 9) {
                        integer = c1909470zgE.LIZ.getInteger(index, 0);
                    } else if (index == 11) {
                        f = c1909470zgE.LIZ.getFloat(index, -1.0f);
                    } else if (index == 12) {
                        f2 = c1909470zgE.LIZ.getFloat(index, -1.0f);
                    } else if (index == 10) {
                        color4 = c1909470zgE.LIZ.getColor(index, 0);
                    } else if (index == 13) {
                        color3 = c1909470zgE.LIZ.getColor(index, 0);
                    } else if (index == 15) {
                        color2 = c1909470zgE.LIZ.getColor(index, 0);
                    } else if (index == 14) {
                        gradientDrawable.setGradientRadius(c1909470zgE.LIZ.getDimension(index, 0.0f));
                    } else if (index == 16) {
                        i3 = c1909470zgE.LIZ.getInt(index, 0);
                        gradientDrawable.setGradientType(i3);
                    } else if (index == 17) {
                        gradientDrawable.setUseLevel(c1909470zgE.LIZ.getBoolean(index, false));
                    } else if (index == 19) {
                        rect.left = (int) c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 21) {
                        rect.top = (int) c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 20) {
                        rect.right = (int) c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 18) {
                        rect.bottom = (int) c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 29) {
                        dimension = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 28) {
                        dimension2 = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 34) {
                        dimension5 = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 31) {
                        color = c1909470zgE.LIZ.getColor(index, 0);
                    } else if (index == 33) {
                        dimension3 = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    } else if (index == 32) {
                        dimension4 = c1909470zgE.LIZ.getDimension(index, 0.0f);
                    }
                    i2++;
                    i = 0;
                }
                int i4 = 0;
                while (true) {
                    if (fArr[i4] != 0.0f) {
                        gradientDrawable.setCornerRadii(fArr);
                        break;
                    } else {
                        i4++;
                        if (i4 >= 8) {
                            break;
                        }
                    }
                }
                if (c1909470zgE.LIZ.hasValue(29) && c1909470zgE.LIZ.hasValue(28)) {
                    gradientDrawable.setSize((int) dimension, (int) dimension2);
                }
                if (c1909470zgE.LIZ.hasValue(34) && c1909470zgE.LIZ.hasValue(31)) {
                    gradientDrawable.setStroke((int) dimension5, color, dimension3, dimension4);
                }
                if (c1909470zgE.LIZ.hasValue(11) && c1909470zgE.LIZ.hasValue(12)) {
                    gradientDrawable.setGradientCenter(f, f2);
                }
                if (c1909470zgE.LIZ.hasValue(15) && c1909470zgE.LIZ.hasValue(13)) {
                    if (c1909470zgE.LIZ.hasValue(10)) {
                        iArr = new int[]{color2, color4, color3};
                    } else {
                        iArr = new int[]{color2, color3};
                    }
                    gradientDrawable.setColors(iArr);
                }
                if (i3 == 0 && c1909470zgE.LIZ.hasValue(9)) {
                    int i5 = integer % 360;
                    if (i5 % 45 == 0) {
                        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                        if (i5 != 0) {
                            if (i5 != 45) {
                                if (i5 != 90) {
                                    if (i5 != 135) {
                                        if (i5 != 180) {
                                            if (i5 != 225) {
                                                if (i5 != 270) {
                                                    if (i5 == 315) {
                                                        orientation = GradientDrawable.Orientation.TL_BR;
                                                    }
                                                } else {
                                                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                                }
                                            } else {
                                                orientation = GradientDrawable.Orientation.TR_BL;
                                            }
                                        } else {
                                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                                        }
                                    } else {
                                        orientation = GradientDrawable.Orientation.BR_TL;
                                    }
                                } else {
                                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                                }
                            } else {
                                orientation = GradientDrawable.Orientation.BL_TR;
                            }
                        }
                        gradientDrawable.setOrientation(orientation);
                    } else {
                        new StringBuilder();
                        throw new XmlPullParserException(O.C(c1909470zgE.LIZ.getPositionDescription(), "<gradient> tag requires 'angle' attribute to be a multiple of 45"));
                    }
                }
                if (c1909470zgE.LIZ.hasValue(19) && c1909470zgE.LIZ.hasValue(21) && c1909470zgE.LIZ.hasValue(20) && c1909470zgE.LIZ.hasValue(18)) {
                    try {
                        Field field = gradientDrawable.getClass().getField("mPadding");
                        field.setAccessible(true);
                        field.set(gradientDrawable, rect);
                    } catch (IllegalAccessException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (NoSuchFieldException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                setBackground(gradientDrawable);
                if (typedArrayObtainStyledAttributes.getBoolean(24, false) && typedArrayObtainStyledAttributes.hasValue(23)) {
                    Drawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(23, 0)), gradientDrawable, gradientDrawable);
                    setClickable(true);
                    setBackground(rippleDrawable);
                }
            } catch (Exception e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
