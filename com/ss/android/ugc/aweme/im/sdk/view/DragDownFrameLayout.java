package com.ss.android.ugc.aweme.im.sdk.view;

import X.C0XNL;
import X.InterfaceC10946049t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DragDownFrameLayout extends FrameLayout {
    public float a;
    public float b;
    public final Scroller c;
    public InterfaceC10946049t d;
    public boolean e;

    public final InterfaceC10946049t getCloseListener() {
        return this.d;
    }

    public final boolean getEnableDrag() {
        return this.e;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.c.computeScrollOffset()) {
            scrollTo(this.c.getCurrX(), this.c.getCurrY());
            postInvalidate();
        }
    }

    public final void LIZ() {
        if (Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) > getHeight() * 0.4d) {
            this.c.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (-getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 300);
            invalidate();
            InterfaceC10946049t interfaceC10946049t = this.d;
            if (interfaceC10946049t != null) {
                interfaceC10946049t.LIZ();
                return;
            }
            return;
        }
        this.c.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 300);
        invalidate();
    }

    public final void setCloseListener(InterfaceC10946049t interfaceC10946049t) {
        this.d = interfaceC10946049t;
    }

    public final void setEnableDrag(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.e) {
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            LIZ();
                        }
                    } else {
                        this.b = event.getRawY() - this.a;
                        this.a = event.getRawY();
                        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                        float f = this.b;
                        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - f <= 0.0f) {
                            scrollBy(0, -((int) f));
                        } else {
                            scrollTo(0, 0);
                        }
                    }
                } else {
                    LIZ();
                }
            } else {
                this.a = event.getRawY();
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.DragDownFrameLayout", "com_ss_android_ugc_aweme_im_sdk_view_DragDownFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragDownFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.c = new Scroller(getContext());
    }
}
