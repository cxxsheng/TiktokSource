package kotlin.jvm.internal;

import X.AbstractC308940Bx3;
import X.AbstractC308950Bx4;
import X.AbstractC309220BxV;
import X.AbstractC315820CJl;
import X.AbstractC315830CJm;
import X.AbstractC658900Pm9;
import X.C0CK3;
import X.C0CK5;
import X.C0CK8;
import X.C0CKB;
import X.C0CKD;
import X.C2399201IpH;
import X.C308990Bx8;
import X.C309010BxA;
import X.C309030BxC;
import X.C309040BxD;
import X.C309060BxF;
import X.C309070BxG;
import X.C309090BxI;
import X.C309190BxS;
import X.C309240BxX;
import X.C309250BxY;
import X.C309380Bxl;
import X.C309390Bxm;
import X.C309400Bxn;
import X.C658920PmB;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleStateMachine;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoStateMachine;
import kotlin.jvm.functions.Function2;

/* loaded from: classes50.dex */
public class ALambdaS628S0200000_53 extends Lambda implements Function2 {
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
    public ALambdaS628S0200000_53(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC308950Bx4, AbstractC309220BxV, AbstractC308940Bx3>.StateDefinitionBuilder<C309390Bxm> stateDefinitionBuilder2, GuestBattleStateMachine guestBattleStateMachine) {
        super(2);
        this.$t = guestBattleStateMachine;
        this.l0 = stateDefinitionBuilder;
        this.l1 = stateDefinitionBuilder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS628S0200000_53(KtvVideoStateMachine ktvVideoStateMachine, KtvVideoStateMachine ktvVideoStateMachine2, StateMachine.GraphBuilder<AbstractC658900Pm9, AbstractC315830CJm, C0CKB>.StateDefinitionBuilder<C658920PmB> stateDefinitionBuilder) {
        super(2);
        this.$t = stateDefinitionBuilder;
        this.l1 = ktvVideoStateMachine;
        this.l0 = ktvVideoStateMachine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS628S0200000_53(GuestBattleStateMachine guestBattleStateMachine, GuestBattleStateMachine guestBattleStateMachine2, StateMachine.GraphBuilder<AbstractC308950Bx4, AbstractC309220BxV, AbstractC308940Bx3>.StateDefinitionBuilder<C309380Bxl> stateDefinitionBuilder) {
        super(2);
        this.$t = stateDefinitionBuilder;
        this.l1 = guestBattleStateMachine;
        this.l0 = guestBattleStateMachine2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS628S0200000_53 aLambdaS628S0200000_53, Object obj, Object obj2) {
        C309070BxG on = (C309070BxG) obj;
        C309250BxY it = (C309250BxY) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
        C309380Bxl c309380Bxl = new C309380Bxl(((GuestBattleStateMachine) aLambdaS628S0200000_53.l1).LIZ().LIZ);
        C309090BxI c309090BxI = C309090BxI.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309380Bxl, c309090BxI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS628S0200000_53 aLambdaS628S0200000_53, Object obj, Object obj2) {
        AbstractC315820CJl abstractC315820CJl;
        C658920PmB on = (C658920PmB) obj;
        C0CK8 it = (C0CK8) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((KtvVideoStateMachine) aLambdaS628S0200000_53.l1).LIZ) {
            abstractC315820CJl = C0CK3.LJ;
        } else {
            abstractC315820CJl = C0CK5.LJ;
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
        C2399201IpH c2399201IpH = C2399201IpH.LIZLLL;
        C0CKD c0ckd = new C0CKD(abstractC315820CJl);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2399201IpH, c0ckd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS628S0200000_53 aLambdaS628S0200000_53, Object obj, Object obj2) {
        C309380Bxl on = (C309380Bxl) obj;
        C309240BxX it = (C309240BxX) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ.getBattleId() != ((GuestBattleStateMachine) aLambdaS628S0200000_53.l1).LIZ().LIZ.getBattleId()) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
            C309390Bxm c309390Bxm = new C309390Bxm(it.LIZIZ);
            C309040BxD c309040BxD = C309040BxD.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309390Bxm, c309040BxD);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
        C309380Bxl c309380Bxl = new C309380Bxl(it.LIZIZ);
        C308990Bx8 c308990Bx8 = C308990Bx8.LIZIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309380Bxl, c308990Bx8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS628S0200000_53 aLambdaS628S0200000_53, Object obj, Object obj2) {
        C309400Bxn on = (C309400Bxn) obj;
        C309190BxS it = (C309190BxS) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int battleStatus = it.LIZIZ.getBattleStatus();
        if (battleStatus != 1) {
            if (battleStatus != 2) {
                if (battleStatus != 3) {
                    StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
                    AbstractC308950Bx4 abstractC308950Bx4LIZ = ((GuestBattleStateMachine) aLambdaS628S0200000_53.l1).LIZ();
                    C308990Bx8 c308990Bx8 = C308990Bx8.LIZIZ;
                    stateDefinitionBuilder.getClass();
                    return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, abstractC308950Bx4LIZ, c308990Bx8);
                }
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
                C309380Bxl c309380Bxl = new C309380Bxl(it.LIZIZ);
                C309090BxI c309090BxI = C309090BxI.LIZIZ;
                stateDefinitionBuilder2.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309380Bxl, c309090BxI);
            }
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder3 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
            C309070BxG c309070BxG = new C309070BxG(it.LIZIZ);
            C309060BxF c309060BxF = C309060BxF.LIZIZ;
            stateDefinitionBuilder3.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309070BxG, c309060BxF);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder4 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
        C309390Bxm c309390Bxm = new C309390Bxm(it.LIZIZ);
        C309030BxC c309030BxC = new C309030BxC(false);
        stateDefinitionBuilder4.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309390Bxm, c309030BxC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS628S0200000_53 aLambdaS628S0200000_53, Object obj, Object obj2) {
        C309390Bxm on = (C309390Bxm) obj;
        C309190BxS it = (C309190BxS) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int battleStatus = it.LIZIZ.getBattleStatus();
        if (battleStatus != 1) {
            if (battleStatus != 2) {
                if (battleStatus != 3) {
                    if (battleStatus != 4) {
                        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
                        AbstractC308950Bx4 abstractC308950Bx4LIZ = ((GuestBattleStateMachine) aLambdaS628S0200000_53.l1).LIZ();
                        C308990Bx8 c308990Bx8 = C308990Bx8.LIZIZ;
                        stateDefinitionBuilder.getClass();
                        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, abstractC308950Bx4LIZ, c308990Bx8);
                    }
                    StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
                    C309400Bxn c309400Bxn = new C309400Bxn(it.LIZIZ);
                    C309010BxA c309010BxA = new C309010BxA(false);
                    stateDefinitionBuilder2.getClass();
                    return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309400Bxn, c309010BxA);
                }
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder3 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
                C309380Bxl c309380Bxl = new C309380Bxl(it.LIZIZ);
                C309090BxI c309090BxI = C309090BxI.LIZIZ;
                stateDefinitionBuilder3.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309380Bxl, c309090BxI);
            }
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder4 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
            C309070BxG c309070BxG = new C309070BxG(it.LIZIZ);
            C309060BxF c309060BxF = C309060BxF.LIZIZ;
            stateDefinitionBuilder4.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309070BxG, c309060BxF);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder5 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS628S0200000_53.l0;
        C309390Bxm c309390Bxm = new C309390Bxm(it.LIZIZ);
        C308990Bx8 c308990Bx82 = C308990Bx8.LIZIZ;
        stateDefinitionBuilder5.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c309390Bxm, c308990Bx82);
    }
}
