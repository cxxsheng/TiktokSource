package com.bytedance.android.livesdk.livecommerce.room.smallwindow.view.carouseview;

import X.C0XNL;
import X.InterfaceC1902440zUt;
import X.InterfaceC1902450zUu;
import X.RunnableC1902460zUv;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.view.carouseview.CarouselView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CarouselView extends FrameLayout {
    public final Lazy a;
    public boolean b;
    public final RunnableC1902460zUv c;
    public final long d;
    public final long e;
    public InterfaceC1902440zUt f;
    public float g;
    public int h;
    public boolean i;
    public InterfaceC1902450zUu j;
    public InterfaceC1902450zUu k;
    public InterfaceC1902450zUu l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1902450zUu f6867m;
    public boolean n;
    public final Lazy o;

    private final Handler getCountDownHandler() {
        return (Handler) this.a.getValue();
    }

    private final ValueAnimator getValueAnimator() {
        return (ValueAnimator) this.o.getValue();
    }

    public final void LIZ() {
        if (this.i) {
            return;
        }
        getValueAnimator().start();
    }

    public final void LJ() {
        if (!this.b) {
            return;
        }
        this.b = false;
        QmiHandler.removeCallbacks2(getCountDownHandler(), this.c);
    }

    public final void LIZIZ() {
        long jLongValue;
        Long rollingInterval;
        InterfaceC1902450zUu interfaceC1902450zUu = this.l;
        if (interfaceC1902450zUu != null && (rollingInterval = interfaceC1902450zUu.getRollingInterval()) != null) {
            jLongValue = rollingInterval.longValue();
        } else {
            jLongValue = this.d;
        }
        if (jLongValue >= 0) {
            getCountDownHandler().postDelayed(this.c, jLongValue);
        } else {
            LJ();
        }
    }

    public final void LIZLLL() {
        if (this.b) {
            return;
        }
        this.b = true;
        if (this.n) {
            this.n = false;
            InterfaceC1902450zUu interfaceC1902450zUu = this.j;
            this.l = interfaceC1902450zUu;
            this.f6867m = this.k;
            InterfaceC1902440zUt interfaceC1902440zUt = this.f;
            if (interfaceC1902440zUt != null) {
                interfaceC1902440zUt.LIZJ(interfaceC1902450zUu);
            }
            InterfaceC1902440zUt interfaceC1902440zUt2 = this.f;
            if (interfaceC1902440zUt2 != null) {
                interfaceC1902440zUt2.LIZIZ(this.f6867m);
            }
            InterfaceC1902450zUu interfaceC1902450zUu2 = this.l;
            if (interfaceC1902450zUu2 != null) {
                interfaceC1902450zUu2.LIZ();
            }
        }
        LIZIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            getValueAnimator().cancel();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.sma16.v.car51.car52", "odet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJ();
    }

    public void setViewHeight(float f) {
        this.g = f;
    }

    public void setCarouseViewListener(InterfaceC1902440zUt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.sma16.v.car51.car52", "com_bytedance_android_livesdk_livecommerce_room_smallwindow_view_carouseview_CarouselView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0zUv] */
    public CarouselView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy((CarouselView$countDownHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.livecommerce.room.smallwindow.view.carouseview.CarouselView$countDownHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CarouselView$countDownHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.c = new Runnable() { // from class: X.0zUv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CarouselView carouselView = this.a;
                if (carouselView.b) {
                    carouselView.LIZ();
                }
            }
        };
        this.d = 1L;
        this.e = 200L;
        this.g = UtilityKotlinExtentionsKt.LIZIZ(12);
        this.n = true;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 38));
    }

    public final void LIZJ(View view, View view2, float f) {
        float f2 = f / this.g;
        view.setTranslationZ(0.0f);
        view.setTranslationY(-f);
        view.setAlpha(1 - f2);
        view2.setTranslationZ(1.0f);
        view2.setTranslationY(this.g - f);
        view2.setAlpha(f2);
    }
}
