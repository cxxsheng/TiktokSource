package kotlin.jvm.internal;

import X.C02MG;
import X.C1FZO;
import X.C2321321Fmx;
import X.C2321491FnE;
import X.C2321541FnJ;
import X.C513001sT;
import Y.AUListenerS0S0201002_31;
import android.animation.Animator;
import android.animation.ValueAnimator;
import com.bytedance.locallife.live.lynx.syncjsb.StartAnimationMethod;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class ALambdaS0S0301101_31 extends Lambda implements Function0 {
    public final int $t;
    public float f5;
    public int i3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0301101_31 aLambdaS0S0301101_31) {
        int height;
        float fLIZIZ;
        Float fLIZ = C02MG.LIZ("start_value", (HashMap) aLambdaS0S0301101_31.l0);
        if (fLIZ != null) {
            fLIZIZ = C2321321Fmx.LIZIZ(fLIZ.floatValue());
        } else {
            if (aLambdaS0S0301101_31.i3 == 1) {
                height = ((C2321541FnJ) aLambdaS0S0301101_31.l1).getWidth();
            } else {
                height = ((C2321541FnJ) aLambdaS0S0301101_31.l1).getHeight();
            }
            fLIZIZ = height;
        }
        float fLIZIZ2 = C2321321Fmx.LIZIZ(aLambdaS0S0301101_31.f5);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(aLambdaS0S0301101_31.j4);
        duration.addUpdateListener(new AUListenerS0S0201002_31(fLIZIZ, fLIZIZ2, (StartAnimationMethod) aLambdaS0S0301101_31.l2, aLambdaS0S0301101_31.i3, (C2321541FnJ) aLambdaS0S0301101_31.l1, 0));
        final StartAnimationMethod startAnimationMethod = (StartAnimationMethod) aLambdaS0S0301101_31.l2;
        final C2321541FnJ c2321541FnJ = (C2321541FnJ) aLambdaS0S0301101_31.l1;
        final int i = aLambdaS0S0301101_31.i3;
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0qAO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final StartAnimationMethod startAnimationMethod2 = startAnimationMethod;
                final C2321541FnJ c2321541FnJ2 = c2321541FnJ;
                final int i2 = i;
                C952350amU.LIZJ(new Runnable() { // from class: X.0qAN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StartAnimationMethod startAnimationMethod3 = startAnimationMethod2;
                        C2321541FnJ c2321541FnJ3 = c2321541FnJ2;
                        startAnimationMethod3.getClass();
                        StartAnimationMethod.LJI(c2321541FnJ3, 4);
                        StartAnimationMethod startAnimationMethod4 = startAnimationMethod2;
                        int i3 = i2;
                        C2321541FnJ c2321541FnJ4 = c2321541FnJ2;
                        startAnimationMethod4.getClass();
                        if (i3 == 1) {
                            c2321541FnJ4.setTrueWidth(-2);
                        } else {
                            c2321541FnJ4.setTrueHeight(-2);
                        }
                    }
                }, 50L);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final StartAnimationMethod startAnimationMethod2 = startAnimationMethod;
                final C2321541FnJ c2321541FnJ2 = c2321541FnJ;
                final int i2 = i;
                C952350amU.LIZJ(new Runnable() { // from class: X.0qAP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StartAnimationMethod startAnimationMethod3 = startAnimationMethod2;
                        C2321541FnJ c2321541FnJ3 = c2321541FnJ2;
                        startAnimationMethod3.getClass();
                        StartAnimationMethod.LJI(c2321541FnJ3, 3);
                        StartAnimationMethod startAnimationMethod4 = startAnimationMethod2;
                        int i3 = i2;
                        C2321541FnJ c2321541FnJ4 = c2321541FnJ2;
                        startAnimationMethod4.getClass();
                        if (i3 == 1) {
                            c2321541FnJ4.setTrueWidth(-2);
                        } else {
                            c2321541FnJ4.setTrueHeight(-2);
                        }
                    }
                }, 50L);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                StartAnimationMethod startAnimationMethod2 = startAnimationMethod;
                C2321541FnJ c2321541FnJ2 = c2321541FnJ;
                startAnimationMethod2.getClass();
                StartAnimationMethod.LJI(c2321541FnJ2, 1);
            }
        });
        duration.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0301101_31 aLambdaS0S0301101_31) {
        int height;
        float fLIZIZ;
        Float fLIZ = C513001sT.LIZ("start_value", (HashMap) aLambdaS0S0301101_31.l0);
        if (fLIZ != null) {
            fLIZIZ = C1FZO.LIZIZ(fLIZ.floatValue());
        } else {
            if (aLambdaS0S0301101_31.i3 == 1) {
                height = ((C2321491FnE) aLambdaS0S0301101_31.l1).getWidth();
            } else {
                height = ((C2321491FnE) aLambdaS0S0301101_31.l1).getHeight();
            }
            fLIZIZ = height;
        }
        float fLIZIZ2 = C1FZO.LIZIZ(aLambdaS0S0301101_31.f5);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(aLambdaS0S0301101_31.j4);
        duration.addUpdateListener(new AUListenerS0S0201002_31(fLIZIZ, fLIZIZ2, (com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod) aLambdaS0S0301101_31.l2, aLambdaS0S0301101_31.i3, (C2321491FnE) aLambdaS0S0301101_31.l1, 1));
        final com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod = (com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod) aLambdaS0S0301101_31.l2;
        final C2321491FnE c2321491FnE = (C2321491FnE) aLambdaS0S0301101_31.l1;
        final int i = aLambdaS0S0301101_31.i3;
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0qAR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod2 = startAnimationMethod;
                final C2321491FnE c2321491FnE2 = c2321491FnE;
                final int i2 = i;
                ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0qAQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod3 = startAnimationMethod2;
                        C2321491FnE c2321491FnE3 = c2321491FnE2;
                        startAnimationMethod3.getClass();
                        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod.LJI(c2321491FnE3, 4);
                        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod4 = startAnimationMethod2;
                        int i3 = i2;
                        C2321491FnE c2321491FnE4 = c2321491FnE2;
                        startAnimationMethod4.getClass();
                        if (i3 == 1) {
                            c2321491FnE4.setTrueWidth(-2);
                        } else {
                            c2321491FnE4.setTrueHeight(-2);
                        }
                    }
                });
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod2 = startAnimationMethod;
                final C2321491FnE c2321491FnE2 = c2321491FnE;
                final int i2 = i;
                ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0qAS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod3 = startAnimationMethod2;
                        C2321491FnE c2321491FnE3 = c2321491FnE2;
                        startAnimationMethod3.getClass();
                        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod.LJI(c2321491FnE3, 3);
                        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod4 = startAnimationMethod2;
                        int i3 = i2;
                        C2321491FnE c2321491FnE4 = c2321491FnE2;
                        startAnimationMethod4.getClass();
                        if (i3 == 1) {
                            c2321491FnE4.setTrueWidth(-2);
                        } else {
                            c2321491FnE4.setTrueHeight(-2);
                        }
                    }
                });
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod2 = startAnimationMethod;
                C2321491FnE c2321491FnE2 = c2321491FnE;
                startAnimationMethod2.getClass();
                com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod.LJI(c2321491FnE2, 1);
            }
        });
        duration.start();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000d: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0301101_31) (LINE:117637133) kotlin.jvm.internal.ALambdaS0S0301101_31.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0301101_31(HashMap map, HashMap<String, Object> map2, int i, C2321491FnE c2321491FnE, float f, long j, com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod) {
        Object obj;
        super(0);
        this.$t = startAnimationMethod;
        this.l0 = map;
        this.i3 = map2;
        this.l1 = i;
        this.f5 = c2321491FnE;
        this.j4 = f;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000d: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0301101_31) (LINE:117702669) kotlin.jvm.internal.ALambdaS0S0301101_31.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0301101_31(HashMap map, HashMap<String, Object> map2, int i, C2321541FnJ c2321541FnJ, float f, long j, StartAnimationMethod startAnimationMethod) {
        Object obj;
        super(0);
        this.$t = startAnimationMethod;
        this.l0 = map;
        this.i3 = map2;
        this.l1 = i;
        this.f5 = c2321541FnJ;
        this.j4 = f;
        this.l2 = obj;
    }
}
