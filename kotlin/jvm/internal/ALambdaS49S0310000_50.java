package kotlin.jvm.internal;

import X.C2301781EwX;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class ALambdaS49S0310000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0310000_50 aLambdaS49S0310000_50) {
        if (((Ref.ObjectRef) aLambdaS49S0310000_50.l1).element != 0 && !((BehaviorAIDelegate) aLambdaS49S0310000_50.l2).LJIIIIZZ().isWorking() && !aLambdaS49S0310000_50.z3) {
            final BehaviorAIDelegate behaviorAIDelegate = (BehaviorAIDelegate) aLambdaS49S0310000_50.l2;
            TransmitHandler transmitHandler = behaviorAIDelegate.LJJIIZI;
            final Function0 function0 = (Function0) aLambdaS49S0310000_50.l0;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS49S0310000_50.l1;
            transmitHandler.postDelayed(new Runnable() { // from class: X.1Ft8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                    behaviorAIDelegate.LIZIZ(objectRef.element);
                }
            }, 500L);
        }
        ((BehaviorAIDelegate) aLambdaS49S0310000_50.l2).LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0310000_50 aLambdaS49S0310000_50) {
        if (((Ref.ObjectRef) aLambdaS49S0310000_50.l1).element != 0 && !((BehaviorAIDelegate) aLambdaS49S0310000_50.l2).LJIIIIZZ().isWorking() && !aLambdaS49S0310000_50.z3) {
            final BehaviorAIDelegate behaviorAIDelegate = (BehaviorAIDelegate) aLambdaS49S0310000_50.l2;
            TransmitHandler transmitHandler = behaviorAIDelegate.LJJIIZI;
            final Function0 function0 = (Function0) aLambdaS49S0310000_50.l0;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS49S0310000_50.l1;
            transmitHandler.postDelayed(new Runnable() { // from class: X.1Ft9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                    behaviorAIDelegate.LIZIZ(objectRef.element);
                }
            }, 500L);
        }
        ((BehaviorAIDelegate) aLambdaS49S0310000_50.l2).LJIIJJI();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S0310000_50(Ref.ObjectRef objectRef, Ref.ObjectRef<C2301781EwX> objectRef2, BehaviorAIDelegate behaviorAIDelegate, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.z3 = behaviorAIDelegate;
        this.l0 = z;
    }
}
