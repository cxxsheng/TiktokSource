package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection;

import X.C0XNL;
import X.InterfaceC1652750t0A;
import X.InterfaceC1667240tNX;
import X.InterfaceC1667250tNY;
import Y.ATListenerS639S0100000_33;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MonitorScrollFrameLayout extends FrameLayout implements InterfaceC1652750t0A {
    public float a;
    public float b;
    public InterfaceC1667250tNY c;
    public boolean d;
    public boolean e;
    public View.OnTouchListener f;
    public View.OnTouchListener g;
    public boolean h;
    public boolean i;
    public boolean j;
    public InterfaceC1667240tNX k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9956m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MonitorScrollFrameLayout(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MonitorScrollFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getDisablePinch() {
        return this.j;
    }

    public final float getDownX() {
        return this.a;
    }

    public final float getDownY() {
        return this.b;
    }

    public final InterfaceC1667250tNY getMCallback() {
        return this.c;
    }

    public final boolean getMEnableScrollLeft() {
        return this.e;
    }

    public final boolean getMEnableScrollUp() {
        return this.d;
    }

    public final InterfaceC1667240tNX getMonitor() {
        return this.k;
    }

    public final View.OnTouchListener getPinchListener() {
        return this.f;
    }

    public final View.OnTouchListener getSlidesGalleryListener() {
        return this.g;
    }

    @Override // X.InterfaceC1652750t0A
    public final void LIZJ() {
        this.l = false;
        this.f9956m = true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        if (this.f9956m) {
            return this.l;
        }
        return super.hasOverlappingRendering();
    }

    public final void setDisablePinch(boolean z) {
        this.j = z;
    }

    public final void setDownX(float f) {
        this.a = f;
    }

    public final void setDownY(float f) {
        this.b = f;
    }

    public final void setEnableScrollLeft(boolean z) {
        this.e = z;
    }

    public final void setEnableScrollUp(boolean z) {
        this.d = z;
    }

    public final void setMCallback(InterfaceC1667250tNY interfaceC1667250tNY) {
        this.c = interfaceC1667250tNY;
    }

    public final void setMEnableScrollLeft(boolean z) {
        this.e = z;
    }

    public final void setMEnableScrollUp(boolean z) {
        this.d = z;
    }

    public final void setMonitor(InterfaceC1667240tNX interfaceC1667240tNX) {
        this.k = interfaceC1667240tNX;
    }

    public final void setPinchListener(View.OnTouchListener onTouchListener) {
        this.f = onTouchListener;
    }

    public final void setPinching(boolean z) {
        this.h = z;
    }

    public final void setSlidesGalleryListener(View.OnTouchListener onTouchListener) {
        this.g = onTouchListener;
    }

    public final void setStableView(boolean z) {
        this.i = z;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1667240tNX interfaceC1667240tNX = this.k;
        boolean zOnTouchEvent = true;
        if (interfaceC1667240tNX == null || !interfaceC1667240tNX.LIZIZ(motionEvent, this)) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.interestselection.MonitorScrollFrameLayout", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_interestselection_MonitorScrollFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MonitorScrollFrameLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS639S0100000_33(this, 6));
    }
}
