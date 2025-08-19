package com.bytedance.ies.ui_for_d.view.customView;

import X.C08TG;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes45.dex */
public class NaviColorSeekBar extends View {
    public final GradientDrawable a;
    public final Drawable b;
    public float c;
    public String d;
    public final int e;
    public final int f;
    public final int g;
    public int[] h;
    public C08TG i;

    public void setListener(C08TG c08tg) {
        this.i = c08tg;
    }

    public static String LIZIZ(String str) {
        if (str.length() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public void setProgress(int i) {
        float f = i;
        if (f <= 100.0f && f >= 0.0f) {
            this.c = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = (getHeight() - this.e) / 2;
        this.a.setColors(this.h);
        this.a.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
        this.a.setBounds(this.g, height, getWidth() - this.g, this.e + height);
        this.a.setCornerRadius(this.e / 2.0f);
        this.a.draw(canvas);
        float f = this.c / 100.0f;
        int measuredWidth = getMeasuredWidth();
        int i = (int) (f * (measuredWidth - (r1 * 2)));
        this.b.setBounds(i, 0, (this.f * 2) + i, getMeasuredHeight());
        this.b.draw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String strLIZ;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 2) {
            performClick();
            getParent().requestDisallowInterceptTouchEvent(true);
            float x = motionEvent.getX();
            float measuredWidth = 0.0f;
            if (x >= 0.0f) {
                if (x > getMeasuredWidth()) {
                    measuredWidth = 100.0f;
                } else {
                    measuredWidth = (x / getMeasuredWidth()) * 100.0f;
                }
            }
            if (this.i != null && measuredWidth != this.c) {
                this.c = measuredWidth;
                int[] iArr = this.h;
                if (iArr != null && iArr.length > 0) {
                    if (measuredWidth <= 50.0f) {
                        strLIZ = LIZ(1.0f - (measuredWidth / 50.0f), iArr[1], iArr[2]);
                    } else {
                        strLIZ = LIZ(1.0f - ((measuredWidth - 50.0f) / 50.0f), iArr[0], iArr[1]);
                    }
                    if (!this.d.equals(strLIZ)) {
                        this.d = strLIZ;
                        this.i.LIZ((int) this.c, strLIZ);
                    }
                }
            }
        }
        invalidate();
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.NaviColorSeekBar", "com_bytedance_ies_ui_for_d_view_customView_NaviColorSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, this.f * 2);
    }

    public NaviColorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new GradientDrawable();
        this.b = getContext().getResources().getDrawable(R.drawable.__res_0x7f085114);
        this.c = 50.0f;
        this.d = "";
        float f = 24;
        this.e = (int) TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.f = (int) TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.g = (int) TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public final void LIZJ(String str, String str2, String str3) {
        this.h = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)};
        invalidate();
    }

    public static String LIZ(float f, int i, int i2) {
        int iRed = Color.red(i);
        int iBlue = Color.blue(i);
        int iGreen = Color.green(i);
        int iRed2 = Color.red(i2);
        int iBlue2 = Color.blue(i2);
        String strLIZIZ = LIZIZ(Integer.toHexString((int) (iRed + ((iRed2 - iRed) * f) + 0.5d)));
        String strLIZIZ2 = LIZIZ(Integer.toHexString((int) (iGreen + ((Color.green(i2) - iGreen) * f) + 0.5d)));
        String strLIZIZ3 = LIZIZ(Integer.toHexString((int) (iBlue + ((iBlue2 - iBlue) * f) + 0.5d)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(strLIZIZ);
        sb.append(strLIZIZ2);
        sb.append(strLIZIZ3);
        return StringBuilderCache.release(sb);
    }
}
