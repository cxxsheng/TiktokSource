package kotlin.jvm.internal;

import android.os.Handler;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceAnimatorHandler;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownAnimationHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS1S0311000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0311000_1 aLambdaS1S0311000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            int i = aLambdaS1S0311000_1.i4 * 1000;
            final FirstCycleVideoExperienceAnimatorHandler firstCycleVideoExperienceAnimatorHandler = (FirstCycleVideoExperienceAnimatorHandler) aLambdaS1S0311000_1.l2;
            Function1 function1 = (Function1) aLambdaS1S0311000_1.l1;
            final ALambdaS37S0310000_1 aLambdaS37S0310000_1 = new ALambdaS37S0310000_1((View) aLambdaS1S0311000_1.l0, (View) aLambdaS1S0311000_1.z3, (boolean) firstCycleVideoExperienceAnimatorHandler, (FirstCycleVideoExperienceAnimatorHandler) function1, (Function1<? super Boolean, Unit>) 1);
            firstCycleVideoExperienceAnimatorHandler.getClass();
            firstCycleVideoExperienceAnimatorHandler.LJIIIIZZ = new WeakReference<>(function1);
            ((Handler) firstCycleVideoExperienceAnimatorHandler.LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.03p9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    firstCycleVideoExperienceAnimatorHandler.LJIIIIZZ = null;
                    aLambdaS37S0310000_1.invoke();
                }
            }, i);
        } else {
            ((Function1) aLambdaS1S0311000_1.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0311000_1 aLambdaS1S0311000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            int i = aLambdaS1S0311000_1.i4 * 1000;
            final UnLoginCountDownAnimationHandler unLoginCountDownAnimationHandler = (UnLoginCountDownAnimationHandler) aLambdaS1S0311000_1.l2;
            Function1 function1 = (Function1) aLambdaS1S0311000_1.l1;
            final ALambdaS37S0310000_1 aLambdaS37S0310000_1 = new ALambdaS37S0310000_1((View) aLambdaS1S0311000_1.l0, (View) aLambdaS1S0311000_1.z3, (boolean) unLoginCountDownAnimationHandler, (UnLoginCountDownAnimationHandler) function1, (Function1<? super Boolean, Unit>) 2);
            unLoginCountDownAnimationHandler.getClass();
            unLoginCountDownAnimationHandler.LJIIIIZZ = new WeakReference<>(function1);
            ((Handler) unLoginCountDownAnimationHandler.LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.03pA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    unLoginCountDownAnimationHandler.LJIIIIZZ = null;
                    aLambdaS37S0310000_1.invoke();
                }
            }, i);
        } else {
            ((Function1) aLambdaS1S0311000_1.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0311000_1 aLambdaS1S0311000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            int i = aLambdaS1S0311000_1.i4 * 1000;
            final WatchExperienceAnimationHandler watchExperienceAnimationHandler = (WatchExperienceAnimationHandler) aLambdaS1S0311000_1.l2;
            Function1 function1 = (Function1) aLambdaS1S0311000_1.l1;
            final ALambdaS37S0310000_1 aLambdaS37S0310000_1 = new ALambdaS37S0310000_1((View) aLambdaS1S0311000_1.l0, (View) aLambdaS1S0311000_1.z3, (boolean) watchExperienceAnimationHandler, (WatchExperienceAnimationHandler) function1, (Function1<? super Boolean, Unit>) 3);
            watchExperienceAnimationHandler.getClass();
            watchExperienceAnimationHandler.LJIIIIZZ = new WeakReference<>(function1);
            ((Handler) watchExperienceAnimationHandler.LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.03pB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    watchExperienceAnimationHandler.LJIIIIZZ = null;
                    aLambdaS37S0310000_1.invoke();
                }
            }, i);
        } else {
            ((Function1) aLambdaS1S0311000_1.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0311000_1(int i, int i2, UnLoginCountDownAnimationHandler unLoginCountDownAnimationHandler, Function1<? super Boolean, Unit> function1, View view, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.i4 = i;
        this.l2 = i2;
        this.l1 = unLoginCountDownAnimationHandler;
        this.l0 = function1;
        this.z3 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0311000_1(int i, int i2, WatchExperienceAnimationHandler watchExperienceAnimationHandler, Function1<? super Boolean, Unit> function1, View view, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.i4 = i;
        this.l2 = i2;
        this.l1 = watchExperienceAnimationHandler;
        this.l0 = function1;
        this.z3 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0311000_1(int i, int i2, FirstCycleVideoExperienceAnimatorHandler firstCycleVideoExperienceAnimatorHandler, Function1<? super Boolean, Unit> function1, View view, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.i4 = i;
        this.l2 = i2;
        this.l1 = firstCycleVideoExperienceAnimatorHandler;
        this.l0 = function1;
        this.z3 = view;
    }
}
