package com.ss.android.ugc.aweme.shortvideo.payment.view;

import X.C09CR;
import X.C0K31;
import X.C0XNL;
import X.C1400000mQV;
import X.C1400010mQW;
import X.C1400020mQX;
import X.C1400030mQY;
import X.C840980Ws9;
import X.RunnableC1400040mQZ;
import X.RunnableC1400050mQa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class SliderDragSeekBar extends FrameLayout implements View.OnTouchListener {
    public C1400000mQV a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public View h;
    public float i;
    public int j;
    public float k;
    public ClosedFloatingPointRange<Float> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12493m;
    public final Lazy n;
    public final Lazy o;

    private final C1400020mQX getCacheProgressInfo() {
        return (C1400020mQX) this.f12493m.getValue();
    }

    private final C1400030mQY getCacheTrackEventInfo() {
        return (C1400030mQY) this.n.getValue();
    }

    private final C840980Ws9 getImageOutLineProvider() {
        return (C840980Ws9) this.o.getValue();
    }

    private final int getSlideAcrossDp() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final int getSlideOutPositionDp() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final SlideProgressView getProgressView() {
        return (SlideProgressView) this.e.getValue();
    }

    public final View getSlideLeftView() {
        return (View) this.f.getValue();
    }

    public final View getSlideRightView() {
        return (View) this.g.getValue();
    }

    public final int getSlideSizeDp() {
        return ((Number) this.b.getValue()).intValue();
    }

    public final C1400000mQV LIZIZ(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        C1400000mQV c1400000mQV = (C1400000mQV) C09CR.LIZ(qContext.getUiManager(), C1400000mQV.class);
        this.a = c1400000mQV;
        if (c1400000mQV != null) {
            c1400000mQV.c.observe(qContext.lifecycleOwner(), new C0K31(new ALambdaS913S0100000_29(this, 529)));
        }
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.v.SliderDragSeekBar", "com_ss_android_ugc_aweme_shortvideo_payment_view_SliderDragSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1400010mQW slideSeekBarConfig) {
        Intrinsics.checkNotNullParameter(slideSeekBarConfig, "slideSeekBarConfig");
        SlideProgressView progressView = getProgressView();
        if (progressView != null) {
            progressView.e = slideSeekBarConfig.LIZ;
            progressView.b = slideSeekBarConfig.LIZIZ;
            progressView.c = slideSeekBarConfig.LIZJ;
            progressView.setProgressBackgroundColor(219551779);
            progressView.setSLideInnerColor(slideSeekBarConfig.LIZLLL);
            progressView.setMainProgressColor(slideSeekBarConfig.LJ);
        }
        int i = slideSeekBarConfig.LIZIZ;
        int i2 = slideSeekBarConfig.LIZ;
        SlideProgressView progressView2 = getProgressView();
        if (progressView2 != null) {
            TimonTransmit.android_view_View_post(progressView2, new RunnableC1400040mQZ(i, i2, progressView2, this));
        }
        int i3 = slideSeekBarConfig.LIZJ;
        int i4 = slideSeekBarConfig.LIZ;
        SlideProgressView progressView3 = getProgressView();
        if (progressView3 != null) {
            TimonTransmit.android_view_View_post(progressView3, new RunnableC1400050mQa(i3, i4, progressView3, this));
        }
        View slideLeftView = getSlideLeftView();
        if (slideLeftView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(slideLeftView, this);
        }
        View slideRightView = getSlideRightView();
        if (slideRightView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(slideRightView, this);
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderDragSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(860));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(858));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(859));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 704));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 705));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 706));
        this.l = RangesKt__RangesKt.rangeTo(0.0f, getWidth() * 1.0f);
        this.f12493m = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(530));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(531));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(578));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2089, this);
        LIZ(new C1400010mQW());
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0031, code lost:
    
        if (r1 != 3) goto L23;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.payment.view.SliderDragSeekBar.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
