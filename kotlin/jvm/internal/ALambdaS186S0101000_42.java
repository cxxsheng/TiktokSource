package kotlin.jvm.internal;

import X.C20642015jD;
import android.animation.ValueAnimator;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ALambdaS186S0101000_42 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS186S0101000_42 aLambdaS186S0101000_42) {
        Keva keva = C20642015jD.LIZ;
        int i = aLambdaS186S0101000_42.i1;
        C20642015jD.LIZJ = i;
        C20642015jD.LIZ.storeInt("csr_color_correction_mode", i);
        ((Function0) aLambdaS186S0101000_42.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS186S0101000_42 aLambdaS186S0101000_42) {
        Keva keva = C20642015jD.LIZ;
        int i = aLambdaS186S0101000_42.i1;
        C20642015jD.LIZIZ = i;
        C20642015jD.LIZ.storeInt("csr_eye_protection_mode", i);
        ((Function0) aLambdaS186S0101000_42.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS186S0101000_42 aLambdaS186S0101000_42) {
        Keva keva = C20642015jD.LIZ;
        int i = aLambdaS186S0101000_42.i1;
        C20642015jD.LIZJ = i;
        C20642015jD.LIZ.storeInt("csr_color_correction_mode", i);
        ((Function0) aLambdaS186S0101000_42.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS186S0101000_42 aLambdaS186S0101000_42) {
        Keva keva = C20642015jD.LIZ;
        int i = aLambdaS186S0101000_42.i1;
        C20642015jD.LIZJ = i;
        C20642015jD.LIZ.storeInt("csr_color_correction_mode", i);
        ((Function0) aLambdaS186S0101000_42.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS186S0101000_42 aLambdaS186S0101000_42) {
        final float progress;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProgress, progress = ");
        sb.append(aLambdaS186S0101000_42.i1);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        DuxTextView duxTextView = ((IMGuessFacialFragment) aLambdaS186S0101000_42.l0).C1;
        if (duxTextView != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aLambdaS186S0101000_42.i1);
            sb2.append('%');
            duxTextView.setText(StringBuilderCache.release(sb2));
        }
        ValueAnimator valueAnimator = ((IMGuessFacialFragment) aLambdaS186S0101000_42.l0).L1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        LottieAnimationView lottieAnimationView = ((IMGuessFacialFragment) aLambdaS186S0101000_42.l0).H1;
        if (lottieAnimationView != null) {
            progress = lottieAnimationView.getProgress();
        } else {
            progress = 0.0f;
        }
        float f = 100;
        final float f2 = aLambdaS186S0101000_42.i1 / f;
        ((IMGuessFacialFragment) aLambdaS186S0101000_42.l0).L1 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(100L);
        final IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS186S0101000_42.l0;
        ValueAnimator valueAnimator2 = iMGuessFacialFragment.L1;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.15O2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    float f3 = f2;
                    float f4 = progress;
                    float f5 = (fFloatValue * (f3 - f4)) + f4;
                    LottieAnimationView lottieAnimationView2 = iMGuessFacialFragment.H1;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setProgress(f5);
                    }
                }
            });
        }
        ValueAnimator valueAnimator3 = ((IMGuessFacialFragment) aLambdaS186S0101000_42.l0).L1;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateProgress, progress = ");
        sb3.append(aLambdaS186S0101000_42.i1 / f);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb3), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS186S0101000_42(int i, IMGuessFacialFragment iMGuessFacialFragment, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS186S0101000_42(int i, int i2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.i1 = i;
        this.l0 = i2;
    }
}
