package com.ss.android.ugc.aweme.feed.widget;

import X.AnonymousClass0475;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.LinkedList;
import java.util.Random;

/* loaded from: classes12.dex */
public class PeriscopeLayout extends FrameLayout implements AnonymousClass0475 {
    public Drawable[] a;
    public int b;
    public int c;
    public final TransmitHandler d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    public final void LIZ() throws Resources.NotFoundException {
        new LinkedList();
        this.a = new Drawable[2];
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f08421a);
        Drawable drawable2 = getResources().getDrawable(R.drawable.__res_0x7f08421b);
        Drawable[] drawableArr = this.a;
        drawableArr[0] = drawable;
        drawableArr[1] = drawable2;
        this.b = drawable.getIntrinsicHeight();
        this.c = drawable.getIntrinsicWidth();
        new FrameLayout.LayoutParams(this.c, this.b);
    }

    public PeriscopeLayout(Context context) throws Resources.NotFoundException {
        super(context);
        new Random();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PeriscopeLayout_<init>_mHandler");
        this.d = transmitHandler;
        LIZ();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.PeriscopeLayout", "com_ss_android_ugc_aweme_feed_widget_PeriscopeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        getMeasuredWidth();
        getMeasuredHeight();
        ViewCompat.getLayoutDirection(this);
    }

    public PeriscopeLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        new Random();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PeriscopeLayout_<init>_mHandler");
        this.d = transmitHandler;
        LIZ();
    }
}
