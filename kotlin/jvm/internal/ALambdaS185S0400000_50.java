package kotlin.jvm.internal;

import X.AbstractC1022410cbU;
import X.C112J;
import X.C1791600wc7;
import X.C2210231BVq;
import X.C948920agx;
import X.C972920bJf;
import X.InterfaceC1790950wb4;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.Promise;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.bubble.ability.HomeTabTabBubbleAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes47.dex */
public class ALambdaS185S0400000_50 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS185S0400000_50 aLambdaS185S0400000_50, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        C948920agx.LJIIJ(new ALambdaS79S0500000_50(resolve, (Function1) aLambdaS185S0400000_50.l1, (Function1) aLambdaS185S0400000_50.l2, reject, (Function1<Object, Unit>) aLambdaS185S0400000_50.l0, 0), ((Promise) aLambdaS185S0400000_50.l3).LIZLLL);
        ((Promise) aLambdaS185S0400000_50.l3).runThenCallbacks();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS185S0400000_50 aLambdaS185S0400000_50, Object obj, Object obj2) {
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) obj2;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        if (verifyResult.LJ()) {
            ALog.i("HomeTabBubble", "verifyPopViewTaskV2, pizza verify success");
            ((HomeTabTabBubbleAbility) aLambdaS185S0400000_50.l3).LJIIIIZZ((C112J) aLambdaS185S0400000_50.l2, (AbstractC1022410cbU) aLambdaS185S0400000_50.l0, (Function1) aLambdaS185S0400000_50.l1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyPopViewTaskV2, pizza verify fail, result: ");
            sb.append(verifyResult);
            ALog.i("HomeTabBubble", StringBuilderCache.release(sb));
            C2210231BVq.LIZ((Function1) aLambdaS185S0400000_50.l1, C2210231BVq.LIZJ(verifyResult, interfaceC1790950wb4), interfaceC1790950wb4, verifyResult, null, null, 24);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS185S0400000_50(Promise promise, Promise<? extends T> promise2, Function1<Object, ? extends T> function1, Function1<Object, ? extends Promise<? extends T>> function12, Promise<? extends T> promise3) {
        super(2);
        this.$t = promise3;
        this.l3 = promise;
        this.l1 = promise2;
        this.l2 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS185S0400000_50(HomeTabTabBubbleAbility homeTabTabBubbleAbility, HomeTabTabBubbleAbility homeTabTabBubbleAbility2, C112J c112j, AbstractC1022410cbU abstractC1022410cbU, Function1<? super C972920bJf, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l3 = homeTabTabBubbleAbility;
        this.l2 = homeTabTabBubbleAbility2;
        this.l0 = c112j;
        this.l1 = abstractC1022410cbU;
    }
}
