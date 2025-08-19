package kotlin.jvm.internal;

import X.C812830Vnq;
import X.C813570Vp2;
import X.InterfaceC812750Vni;
import com.bytedance.android.sdk.bdticketguard.SubTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes13.dex */
public class ALambdaS111S1300000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S1300000_19 aLambdaS111S1300000_19, Object obj, Object obj2) {
        InitTask initTask = (InitTask) obj;
        InterfaceC812750Vni interfaceC812750Vni = (InterfaceC812750Vni) obj2;
        ((C813570Vp2) aLambdaS111S1300000_19.l2).LIZ = C812830Vnq.LIZ(interfaceC812750Vni);
        Function2 function2 = (Function2) aLambdaS111S1300000_19.l1;
        if (function2 != null) {
            function2.invoke(initTask, interfaceC812750Vni);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S1300000_19 aLambdaS111S1300000_19, Object obj, Object obj2) {
        InitTask initTask = (InitTask) obj;
        InterfaceC812750Vni interfaceC812750Vni = (InterfaceC812750Vni) obj2;
        ((C813570Vp2) aLambdaS111S1300000_19.l2).LIZ = C812830Vnq.LIZ(interfaceC812750Vni);
        Function2 function2 = (Function2) aLambdaS111S1300000_19.l1;
        if (function2 != null) {
            function2.invoke(initTask, interfaceC812750Vni);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S1300000_19 aLambdaS111S1300000_19, Object obj, Object obj2) {
        InitTask initTask = (InitTask) obj;
        InterfaceC812750Vni interfaceC812750Vni = (InterfaceC812750Vni) obj2;
        ((C813570Vp2) aLambdaS111S1300000_19.l2).LIZ = C812830Vnq.LIZ(interfaceC812750Vni);
        Function2 function2 = (Function2) aLambdaS111S1300000_19.l1;
        if (function2 != null) {
            function2.invoke(initTask, interfaceC812750Vni);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1300000_19(C813570Vp2 c813570Vp2, SubTicketGuardManager subTicketGuardManager, Function2 function2, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = c813570Vp2;
        this.l3 = subTicketGuardManager;
        this.l1 = function2;
        this.s0 = str;
    }
}
