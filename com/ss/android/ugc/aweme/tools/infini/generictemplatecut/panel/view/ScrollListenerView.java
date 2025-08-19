package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view;

import X.C0XNL;
import X.InterfaceC1761100vov;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.ScrollListenerView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ScrollListenerView extends HorizontalScrollView {
    public InterfaceC1761100vov a;
    public boolean b;
    public int c;
    public final TransmitHandler d;

    public final InterfaceC1761100vov getOnScrollListener() {
        return this.a;
    }

    public final void setOnScrollListener(InterfaceC1761100vov interfaceC1761100vov) {
        this.a = interfaceC1761100vov;
    }

    public final void setScrollState(int i) {
        if (this.c != i) {
            this.c = i;
            InterfaceC1761100vov interfaceC1761100vov = this.a;
            if (interfaceC1761100vov != null) {
                interfaceC1761100vov.LIZLLL(this, i);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.b = true;
            InterfaceC1761100vov interfaceC1761100vov = this.a;
            if (interfaceC1761100vov != null) {
                interfaceC1761100vov.LIZIZ(true);
            }
        }
        int action = ev.getAction();
        if (action == 1 || action == 3) {
            this.b = false;
            QmiHandler.removeMessages2(this.d, 1);
            this.d.sendEmptyMessageDelayed(1, 80L);
            InterfaceC1761100vov interfaceC1761100vov2 = this.a;
            if (interfaceC1761100vov2 != null) {
                interfaceC1761100vov2.LIZIZ(this.b);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.generictemplatecut.pa.v.ScrollListenerView", "com_ss_android_ugc_aweme_tools_infini_generictemplatecut_panel_view_ScrollListenerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 1 || action == 3) {
            this.b = false;
            QmiHandler.removeMessages2(this.d, 1);
            this.d.sendEmptyMessageDelayed(1, 80L);
            InterfaceC1761100vov interfaceC1761100vov = this.a;
            if (interfaceC1761100vov != null) {
                interfaceC1761100vov.LIZIZ(this.b);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.generictemplatecut.pa.v.ScrollListenerView", "com_ss_android_ugc_aweme_tools_infini_generictemplatecut_panel_view_ScrollListenerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ScrollListenerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0vjT
            public int a = Integer.MIN_VALUE;

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    boolean z = true;
                    if (msg.what == 1) {
                        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.b);
                        ScrollListenerView scrollListenerView = this.b;
                        if (!scrollListenerView.b && this.a == iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                            this.a = Integer.MIN_VALUE;
                            scrollListenerView.setScrollState(0);
                        } else {
                            this.a = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                            QmiHandler.removeMessages2(scrollListenerView.d, 1);
                            scrollListenerView.d.sendEmptyMessageDelayed(1, 80L);
                        }
                    } else {
                        z = false;
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "ScrollListenerView_<init>_mHandler");
        this.d = transmitHandler;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.b) {
            setScrollState(1);
        } else {
            setScrollState(2);
            QmiHandler.removeMessages2(this.d, 1);
            this.d.sendEmptyMessageDelayed(1, 80L);
        }
        InterfaceC1761100vov interfaceC1761100vov = this.a;
        if (interfaceC1761100vov != null) {
            interfaceC1761100vov.LIZJ(this, this.b, i);
        }
    }
}
