package com.ss.android.ugc.luckybird.pendant.core.view.material.element;

import X.C0XNL;
import X.C1126860fJx;
import X.C1133090fU0;
import X.C1134380fW5;
import X.C1137170faa;
import X.C1137200fad;
import X.C1137210fae;
import X.InterfaceC1136370fZI;
import Y.AConsumerS112S0100000_25;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FormatTextView extends LinearLayout {
    public boolean a;
    public boolean b;
    public long c;
    public long d;
    public long e;
    public Disposable f;
    public final UgRemoteImageView g;
    public final UgRemoteImageView h;
    public final DuxTextView i;
    public Function0<Unit> j;
    public C1134380fW5 k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function2<LuckyVideoPlayState, LuckyVideoPlayState, Unit> f14051m;

    public final Function0<Unit> getCountDownCallback() {
        return this.j;
    }

    public final long getCountDownDuration() {
        return this.e;
    }

    public final long getCurrentCount() {
        return this.c;
    }

    public final long getUpdatePeriod() {
        return this.d;
    }

    public final int getCurrentCountDownViewRemainTime() {
        return (int) ((this.e - this.c) / 1000);
    }

    public final FlipNumberView getFlipView() {
        return (FlipNumberView) this.l.getValue();
    }

    public final void LIZLLL() {
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.f = null;
        }
    }

    public final void LIZJ() {
        InterfaceC1136370fZI interfaceC1136370fZILIZJ;
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad != null && (interfaceC1136370fZILIZJ = c1137200fad.LIZJ()) != null) {
            interfaceC1136370fZILIZJ.LIZIZ(this.f14051m);
        }
        C1137170faa.LIZ(4, "FormatTextView", "1start count down");
        Observable<Long> observableInterval = Observable.interval(this.d, TimeUnit.MILLISECONDS);
        final FormatTextView$startTimer$1 formatTextView$startTimer$1 = (FormatTextView$startTimer$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView$startTimer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
            }
        };
        this.f = observableInterval.filter(new Predicate(formatTextView$startTimer$1) { // from class: X.0fYw
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(formatTextView$startTimer$1, "function");
                this.a = formatTextView$startTimer$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 276), 146), new AConsumerS112S0100000_25((Function1) FormatTextView$startTimer$3.INSTANCE, 146));
    }

    public final void LIZIZ() {
        int iIntValue;
        float f;
        int iIntValue2;
        float f2;
        Integer numLIZJ;
        Integer numLIZ;
        Integer numLJ;
        int iIntValue3;
        int i;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        Integer numLIZ2;
        Integer numLIZJ2;
        Integer numLIZ3;
        Integer numLJ2;
        AnimatorSet animatorSet = new AnimatorSet();
        int i2 = 2;
        int i3 = 0;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.g, "scaleX", 1.0f, 0.8f, 1.0f), ObjectAnimator.ofFloat(this.g, "scaleY", 1.0f, 0.8f, 1.0f));
        animatorSet.setDuration(170L);
        animatorSet.start();
        C1134380fW5 c1134380fW5 = this.k;
        if (c1134380fW5 != null) {
            C1133090fU0 c1133090fU0LJII = c1134380fW5.LJII();
            if (c1133090fU0LJII != null && (numLJ = c1133090fU0LJII.LJ()) != null && numLJ.intValue() != 0) {
                C1133090fU0 c1133090fU0LJII2 = c1134380fW5.LJII();
                if (c1133090fU0LJII2 != null && (numLJ2 = c1133090fU0LJII2.LJ()) != null) {
                    iIntValue3 = numLJ2.intValue();
                } else {
                    iIntValue3 = 0;
                }
                if (iIntValue3 == 2) {
                    i = 1000;
                } else {
                    i = 100;
                }
                C1133090fU0 c1133090fU0LJII3 = c1134380fW5.LJII();
                if (c1133090fU0LJII3 != null && (numLIZ3 = c1133090fU0LJII3.LIZ()) != null) {
                    iIntValue4 = numLIZ3.intValue();
                } else {
                    iIntValue4 = 0;
                }
                float f3 = i;
                f = iIntValue4 / f3;
                C1133090fU0 c1133090fU0LJII4 = c1134380fW5.LJII();
                if (c1133090fU0LJII4 != null && (numLIZJ2 = c1133090fU0LJII4.LIZJ()) != null) {
                    iIntValue5 = numLIZJ2.intValue();
                } else {
                    iIntValue5 = 0;
                }
                f2 = iIntValue5 / f3;
                C1133090fU0 c1133090fU0LJII5 = c1134380fW5.LJII();
                if (c1133090fU0LJII5 != null && (numLIZ2 = c1133090fU0LJII5.LIZ()) != null) {
                    iIntValue6 = numLIZ2.intValue();
                } else {
                    iIntValue6 = 0;
                }
                if (iIntValue6 % i != 0) {
                    if (i != 100) {
                        i2 = 3;
                    }
                    getFlipView().setMaxNumberDuration(1500L);
                    i3 = i2;
                }
            } else {
                C1133090fU0 c1133090fU0LJII6 = c1134380fW5.LJII();
                if (c1133090fU0LJII6 != null && (numLIZ = c1133090fU0LJII6.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                f = iIntValue;
                C1133090fU0 c1133090fU0LJII7 = c1134380fW5.LJII();
                if (c1133090fU0LJII7 != null && (numLIZJ = c1133090fU0LJII7.LIZJ()) != null) {
                    iIntValue2 = numLIZJ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                f2 = iIntValue2;
            }
            getFlipView().setNumberDuration(1167L);
            getFlipView().LJ(f2, f, i3);
        }
    }

    public final void setCountDownCallback(Function0<Unit> function0) {
        this.j = function0;
    }

    public final void setCountDownDuration(long j) {
        this.e = j;
    }

    public final void setCurrentCount(long j) {
        this.c = j;
    }

    public final void setUpdatePeriod(long j) {
        this.d = j;
    }

    public final void LJ(boolean z) {
        C1126860fJx c1126860fJxLJI;
        C1134380fW5 c1134380fW5 = this.k;
        if (c1134380fW5 != null && (c1126860fJxLJI = c1134380fW5.LJI()) != null && c1126860fJxLJI.LJI()) {
            if (z) {
                this.h.setVisibility(0);
                this.g.setVisibility(8);
            } else {
                this.g.setVisibility(0);
                this.h.setVisibility(8);
            }
        }
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.mat.el.FormatTextView", "com_ss_android_ugc_luckybird_pendant_core_view_material_element_FormatTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static String LIZ(long j) {
        long j2 = j / 60000;
        long j3 = (j / 1000) - (60 * j2);
        int length = String.valueOf(j2).length();
        if (length <= 2) {
            length = 2;
        }
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("%0");
        sb2.append(length);
        sb2.append('d');
        String str = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final void setIcon(C1126860fJx c1126860fJx) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (c1126860fJx != null && c1126860fJx.LJI()) {
            ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.setMarginStart(c1126860fJx.LIZLLL());
                marginLayoutParams2.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, marginLayoutParams2);
            }
            ViewGroup.LayoutParams layoutParams2 = this.h.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(c1126860fJx.LIZLLL());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams);
            }
            this.g.setRotation(180.0f);
            this.g.setIcon(c1126860fJx);
            this.h.setIcon(c1126860fJx);
            LJ(this.a);
            return;
        }
        this.g.setVisibility(8);
        this.h.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.d = 250L;
        this.g = new UgRemoteImageView(context);
        this.h = new UgRemoteImageView(context);
        this.i = new DuxTextView(context, null, 0);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(context, 443));
        this.f14051m = new ALambdaS962S0100000_25(this, 24);
    }
}
