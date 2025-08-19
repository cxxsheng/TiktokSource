package com.ss.android.ugc.aweme.search.voice.view;

import X.C0XNL;
import X.C1170050gRc;
import X.C1173150gWc;
import X.C1173630gXO;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VosStateLottieView extends QueueLottieView {
    public final Pair<String, Integer> f;
    public final Pair<String, Integer> g;
    public final Pair<String, Integer> h;
    public final Pair<String, Integer> i;
    public final Pair<String, Integer> j;
    public final Lazy k;
    public final Lazy l;

    public final Pair<String, Integer> getFailLottie() {
        return this.i;
    }

    public final Pair<String, Integer> getPauseLottie() {
        return this.g;
    }

    public final Pair<String, Integer> getResumeLottie() {
        return this.h;
    }

    public final Pair<String, Integer> getRetrySuccessLottie() {
        return this.j;
    }

    public final Pair<String, Integer> getWorkLottie() {
        return this.f;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final ObjectAnimator getRetryAnimation() {
        return (ObjectAnimator) this.k.getValue();
    }

    public final C1173630gXO getRetryAnimationListener() {
        return (C1173630gXO) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.voice.view.QueueLottieView, com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.v.VosStateLottieView", "com_ss_android_ugc_aweme_search_voice_view_VosStateLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(VosSignalEnum signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        switch (C1173150gWc.LIZ[signal.ordinal()]) {
            case 1:
            case 2:
                getRetryAnimationListener().a = false;
                if (getRetryAnimation().isStarted()) {
                    getRetryAnimation().end();
                }
                LJIIIIZZ(this.f);
                setVisibility(0);
                break;
            case 3:
                LJIIIIZZ(this.h);
                LJIIIIZZ(this.f);
                break;
            case 4:
                getRetryAnimation().setRepeatCount(-1);
                getRetryAnimation().start();
                break;
            case 5:
                getRetryAnimationListener().a = true;
                getRetryAnimation().end();
                break;
            case 6:
            case 7:
            case 8:
                LJIIIIZZ(this.g);
                break;
            case 9:
            case 10:
                if (getRetryAnimation().isStarted()) {
                    getRetryAnimation().setRepeatCount(0);
                    getRetryAnimationListener().a = false;
                    break;
                } else if (!Intrinsics.areEqual(this.i.getFirst(), getCurrentAsset()) || !getAssetQueue().isEmpty()) {
                    LJIIIIZZ(this.i);
                    break;
                }
                break;
        }
    }

    public final void LJIIIIZZ(Pair<String, Integer> pair) {
        String asset = pair.getFirst();
        int iIntValue = pair.getSecond().intValue();
        Intrinsics.checkNotNullParameter(asset, "asset");
        if (this.b != null && !this.c) {
            if (getRepeatCount() == -1) {
                if (!this.a.isEmpty()) {
                    Pair<String, Integer> pairPop = this.a.pop();
                    LIZJ(pairPop.getSecond().intValue(), pairPop.getFirst());
                    this.a.add(new Pair<>(asset, Integer.valueOf(iIntValue)));
                } else {
                    LIZJ(iIntValue, asset);
                }
            } else {
                this.a.add(new Pair<>(asset, Integer.valueOf(iIntValue)));
            }
        } else if (!this.a.isEmpty()) {
            Pair<String, Integer> pairPop2 = this.a.pop();
            LIZJ(pairPop2.getSecond().intValue(), pairPop2.getFirst());
            this.a.add(new Pair<>(asset, Integer.valueOf(iIntValue)));
        } else {
            LIZJ(iIntValue, asset);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update state area: ");
        sb.append(pair.getFirst());
        C1170050gRc.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VosStateLottieView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VosStateLottieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new Pair<>("voice/speaking.json", -1);
        this.g = new Pair<>("voice/not_speak_complete.json", 0);
        this.h = new Pair<>("voice/not_speak_prepare.json", 0);
        this.i = new Pair<>("voice/network_error.json", 0);
        this.j = new Pair<>("voice/network_refresh.json", 0);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1109));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1110));
    }
}
