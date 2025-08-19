package com.bytedance.live.vs;

import X.C049B;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.io.File;

/* loaded from: classes12.dex */
public class LiveGradientTextView extends AppCompatTextView {
    public int[] a;
    public boolean b;

    public void setColorList(int[] iArr) {
        this.a = iArr;
    }

    public void setGradient(boolean z) {
        this.b = z;
    }

    public void setGradientText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.vs.LiveGradientTextView", "com_bytedance_live_vs_LiveGradientTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveGradientTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LiveGradientTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.b = true;
        String strLIZ = C049B.LIZ();
        if (strLIZ.length() > 0 && new File(strLIZ).exists()) {
            try {
                if (C049B.LIZ == null) {
                    C049B.LIZ = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(C049B.LIZ());
                }
                Typeface typeface = C049B.LIZ;
                if (typeface != null) {
                    setTypeface(typeface);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.vs.vsf1", "setevsur", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("vs_font", e.toString());
            }
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04087a, R.attr.__res_0x7f04087e});
        this.a = new int[]{typedArrayObtainStyledAttributes.getColor(1, -1), typedArrayObtainStyledAttributes.getColor(0, -1)};
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.b) {
            TextPaint paint = getPaint();
            float lineHeight = getLineHeight();
            int[] iArr = this.a;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, lineHeight, iArr[0], iArr[1], Shader.TileMode.REPEAT));
        }
    }
}
