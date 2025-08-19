package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C1169910gRO;
import X.C210300kk;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.flowfeed.utils.r;
import com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LinearLayoutForSlidesPhotos extends DrawChildOptLinearLayout {
    public volatile boolean a;
    public Handler b;
    public int c;
    public MotionEvent d;
    public MotionEvent e;
    public boolean f;
    public boolean g;

    public final void setMsgTap(int i) {
        this.c = i;
    }

    public final void setHandler(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.b = handler;
    }

    @Override // com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.LinearLayoutForSlidesPhotos", "com_ss_android_ugc_aweme_discover_widget_LinearLayoutForSlidesPhotos_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Integer numValueOf;
        Handler handler;
        long eventTime;
        Handler handler2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (zDispatchTouchEvent && (numValueOf = Integer.valueOf(ev.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                Handler handler3 = this.b;
                if (handler3 != null && QmiHandler.hasMessages2(handler3, this.c) && (handler2 = this.b) != null) {
                    QmiHandler.removeMessages2(handler2, this.c);
                }
                this.f = r.LIZ(this.d, this.e, ev, getContext());
                MotionEvent motionEvent = this.d;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.d = MotionEvent.obtain(ev);
                this.g = false;
            } else if (numValueOf.intValue() == 2) {
                MotionEvent motionEvent2 = this.d;
                if (motionEvent2 != null) {
                    float x = ev.getX() - motionEvent2.getX();
                    float y = ev.getY() - motionEvent2.getY();
                    float fAbs = Math.abs(x);
                    float fAbs2 = Math.abs(y);
                    if (fAbs > ViewConfiguration.get(getContext()).getScaledTouchSlop() && fAbs * 0.5d > fAbs2) {
                        Handler handler4 = this.b;
                        if (handler4 != null) {
                            QmiHandler.removeMessages2(handler4, this.c);
                        }
                        this.g = true;
                        return zDispatchTouchEvent;
                    }
                }
            } else {
                if (numValueOf.intValue() == 1) {
                    if (!this.f && this.d != null && !this.g && (handler = this.b) != null && !QmiHandler.hasMessages2(handler, this.c)) {
                        Message messageObtainMessage = handler.obtainMessage(this.c);
                        long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - ev.getEventTime();
                        MotionEvent motionEvent3 = this.d;
                        if (motionEvent3 != null) {
                            eventTime = motionEvent3.getEventTime();
                        } else {
                            eventTime = 0;
                        }
                        handler.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
                    }
                    this.g = false;
                    MotionEvent motionEvent4 = this.e;
                    if (motionEvent4 != null) {
                        motionEvent4.recycle();
                    }
                    this.e = MotionEvent.obtain(ev);
                    return zDispatchTouchEvent;
                }
                if (numValueOf.intValue() == 3) {
                    this.g = false;
                    Handler handler5 = this.b;
                    if (handler5 != null) {
                        QmiHandler.removeMessages2(handler5, this.c);
                        return zDispatchTouchEvent;
                    }
                }
            }
        }
        return zDispatchTouchEvent;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = false;
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearLayoutForSlidesPhotos(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 8);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        if (C210300kk.LIZ) {
            Lazy lazy = SearchPerformanceHelper.LIZ;
            final int[] iArr = {PhotosService.LIZIZ.getHorizonImageHolderLayoutId()};
            final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 758);
            C1169910gRO.LIZIZ(new Runnable() { // from class: X.0cWq
                public CallbackRunnable _d_p;
                public final /* synthetic */ int b = 4;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj = context;
                    if (obj instanceof C0QLV) {
                        InterfaceC1017790cU2 inflater = ((C0QLV) obj).getInflater();
                        if (inflater instanceof AbstractC673860QOn) {
                            C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                            int i = this.b;
                            int[] iArr2 = iArr;
                            for (int i2 = 0; i2 < i; i2++) {
                                for (int i3 : iArr2) {
                                    c673850QOmLJ.LIZ(i3, 1);
                                }
                            }
                            if (inflater instanceof InterfaceC1168900gPl) {
                                ((InterfaceC1168900gPl) inflater).LIZJ(c673850QOmLJ, aLambdaS852S0100000_21);
                            }
                        }
                    }
                }
            });
        }
    }
}
