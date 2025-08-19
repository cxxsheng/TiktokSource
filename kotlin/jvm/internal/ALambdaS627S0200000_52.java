package kotlin.jvm.internal;

import X.AbstractC1441070nUk;
import X.AbstractC19860612gT;
import X.AbstractC2383831IDi;
import X.C1440990nUc;
import X.C1441010nUe;
import X.C1441020nUf;
import X.C1479180oUD;
import X.C1IDX;
import X.C1IDZ;
import X.C2383751IDa;
import X.C2383781IDd;
import X.C2383801IDf;
import X.C2383811IDg;
import X.C2383841IDj;
import X.C2383851IDk;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask;
import kotlin.jvm.functions.Function2;

/* loaded from: classes49.dex */
public class ALambdaS627S0200000_52 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS627S0200000_52(C1479180oUD c1479180oUD, C1479180oUD c1479180oUD2, StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383811IDg> stateDefinitionBuilder) {
        super(2);
        this.$t = stateDefinitionBuilder;
        this.l1 = c1479180oUD;
        this.l0 = c1479180oUD2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS627S0200000_52(AbstractC19860612gT abstractC19860612gT, SpecialPermissionRequestTask specialPermissionRequestTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC19860612gT;
        this.l1 = specialPermissionRequestTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS627S0200000_52 aLambdaS627S0200000_52, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Boolean.valueOf(((AbstractC19860612gT) aLambdaS627S0200000_52.l0).LIZLLL(((SpecialPermissionRequestTask) aLambdaS627S0200000_52.l1).LIZ.getContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS627S0200000_52 aLambdaS627S0200000_52, Object obj, Object obj2) {
        C2383811IDg on = (C2383811IDg) obj;
        C1440990nUc it = (C1440990nUc) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1479180oUD) aLambdaS627S0200000_52.l1).LIZ.getGroupCount() == 1) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
            C2383841IDj c2383841IDj = C2383841IDj.LIZIZ;
            C1IDZ c1idz = C1IDZ.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383841IDj, c1idz);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
        C1IDZ c1idz2 = C1IDZ.LIZIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c1idz2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS627S0200000_52 aLambdaS627S0200000_52, Object obj, Object obj2) {
        C2383851IDk on = (C2383851IDk) obj;
        C1441020nUf it = (C1441020nUf) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1479180oUD) aLambdaS627S0200000_52.l1).LIZ.LJ(it.LIZIZ)) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
            C2383781IDd c2383781IDd = C2383781IDd.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383781IDd);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS627S0200000_52 aLambdaS627S0200000_52, Object obj, Object obj2) {
        C2383851IDk on = (C2383851IDk) obj;
        C1441010nUe it = (C1441010nUe) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1479180oUD) aLambdaS627S0200000_52.l1).LIZ.getUserCount() == 1) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
            C2383841IDj c2383841IDj = C2383841IDj.LIZIZ;
            C2383801IDf c2383801IDf = C2383801IDf.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383841IDj, c2383801IDf);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
        C2383801IDf c2383801IDf2 = C2383801IDf.LIZIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383801IDf2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS627S0200000_52 aLambdaS627S0200000_52, Object obj, Object obj2) {
        C2383841IDj on = (C2383841IDj) obj;
        C1441020nUf it = (C1441020nUf) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1479180oUD) aLambdaS627S0200000_52.l1).LIZ.LJ(it.LIZIZ)) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
            C2383851IDk c2383851IDk = C2383851IDk.LIZIZ;
            C2383781IDd c2383781IDd = C2383781IDd.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383851IDk, c2383781IDd);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS627S0200000_52.l0;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383751IDa);
    }
}
