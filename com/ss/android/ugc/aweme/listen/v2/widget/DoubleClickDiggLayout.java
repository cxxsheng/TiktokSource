package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import X.InterfaceC1328550kZG;
import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DoubleClickDiggLayout extends DiggLayout implements WeakHandler.IHandler {
    public float j;
    public float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10997m;
    public final int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public MotionEvent r;
    public MotionEvent s;

    /* renamed from: t, reason: collision with root package name */
    public final WeakHandler f10998t;
    public InterfaceC1328550kZG u;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    public final void setDoubleClickDiggListener(InterfaceC1328550kZG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.u = listener;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 0) {
                InterfaceC1328550kZG interfaceC1328550kZG = this.u;
                if (interfaceC1328550kZG != null) {
                    interfaceC1328550kZG.onClick();
                }
                QmiHandler.removeMessages2(this.f10998t, 1);
                return;
            }
            if (numValueOf.intValue() != 1) {
                return;
            }
            QmiHandler.removeMessages2(this.f10998t, 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.widget.DiggLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        long eventTime;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 5) {
                            this.p = false;
                            QmiHandler.removeMessages2(this.f10998t, 0);
                            this.o = false;
                            MotionEvent motionEvent2 = this.s;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                            }
                            this.s = null;
                        }
                    } else {
                        int x = (int) (motionEvent.getX() - this.j);
                        int y = (int) (motionEvent.getY() - this.k);
                        int i = (x * x) + (y * y);
                        if (i > this.f10997m || Math.abs(x) >= this.l) {
                            this.p = false;
                            QmiHandler.removeMessages2(this.f10998t, 0);
                        }
                        if (i > this.n) {
                            this.o = false;
                        }
                    }
                } else if (this.p && !this.q && this.r != null) {
                    WeakHandler weakHandler = this.f10998t;
                    Message messageObtainMessage = weakHandler.obtainMessage(0, new Pair(Float.valueOf(this.j), Float.valueOf(this.k)));
                    long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime();
                    MotionEvent motionEvent3 = this.r;
                    if (motionEvent3 != null) {
                        eventTime = motionEvent3.getEventTime();
                    } else {
                        eventTime = 0;
                    }
                    weakHandler.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
                }
                zOnTouchEvent = false;
            } else {
                if (QmiHandler.hasMessages2(this.f10998t, 0)) {
                    QmiHandler.removeMessages2(this.f10998t, 0);
                }
                if (QmiHandler.hasMessages2(this.f10998t, 1)) {
                    QmiHandler.removeMessages2(this.f10998t, 1);
                }
                MotionEvent motionEvent4 = this.r;
                if (motionEvent4 != null) {
                    motionEvent4.recycle();
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                this.r = motionEventObtain;
                this.q = false;
                MotionEvent motionEvent5 = this.s;
                if (motionEventObtain != null && motionEvent5 != null && this.o) {
                    InterfaceC1328550kZG interfaceC1328550kZG = this.u;
                    if (interfaceC1328550kZG != null) {
                        interfaceC1328550kZG.LIZIZ();
                    }
                    long eventTime2 = motionEvent.getEventTime() - motionEvent5.getEventTime();
                    if (eventTime2 <= ViewConfiguration.getDoubleTapTimeout() && eventTime2 >= 40) {
                        int x2 = ((int) motionEventObtain.getX()) - ((int) motionEvent.getX());
                        int y2 = ((int) motionEventObtain.getY()) - ((int) motionEvent.getY());
                        if ((x2 * x2) + (y2 * y2) < this.n) {
                            this.q = true;
                            MotionEvent motionEvent6 = this.r;
                            if (motionEvent6 != null) {
                                InterfaceC1328550kZG interfaceC1328550kZG2 = this.u;
                                if (interfaceC1328550kZG2 != null) {
                                    interfaceC1328550kZG2.LIZ();
                                } else {
                                    LIZIZ(motionEvent6.getX(), motionEvent6.getY());
                                }
                                InterfaceC1328550kZG interfaceC1328550kZG3 = this.u;
                                if (interfaceC1328550kZG3 != null) {
                                    interfaceC1328550kZG3.onDoubleClick(motionEvent6);
                                }
                            }
                        }
                    }
                }
                MotionEvent motionEvent7 = this.s;
                if (motionEvent7 != null) {
                    motionEvent7.recycle();
                }
                this.s = MotionEvent.obtain(motionEvent);
                this.p = true;
                this.o = true;
                this.j = motionEvent.getX();
                this.k = motionEvent.getY();
                zOnTouchEvent = this.q;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.DoubleClickDiggLayout", "com_ss_android_ugc_aweme_listen_v2_widget_DoubleClickDiggLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleClickDiggLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
        this.l = scaledTouchSlop;
        this.f10997m = scaledTouchSlop * scaledTouchSlop;
        this.n = scaledDoubleTapSlop * scaledDoubleTapSlop;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "DoubleClickDiggLayout_<init>_mHandler");
        this.f10998t = weakHandler;
    }
}
