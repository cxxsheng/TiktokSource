package kotlin.jvm.internal;

import X.C1021060cZJ;
import X.C1021970cam;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes17.dex */
public class ALambdaS177S0400000_23 extends Lambda implements Function2 {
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
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS177S0400000_23 aLambdaS177S0400000_23, Object obj, Object obj2) {
        DismissReason reason = (DismissReason) obj2;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS177S0400000_23.l3;
        C1021060cZJ c1021060cZJLIZ = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZ();
        if (c1021060cZJLIZ == null) {
            c1021060cZJLIZ = (C1021060cZJ) aLambdaS177S0400000_23.l0;
        }
        msgReachHandler.LJIIJJI(c1021060cZJLIZ, reason);
        ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZJ;
        MsgReachHandler.MsgReachNextSignal msgReachNextSignal = MsgReachHandler.MsgReachNextSignal.BubbleDismiss;
        conflatedEventBus.LIZ(msgReachNextSignal);
        if (((MsgReachHandler) aLambdaS177S0400000_23.l3).LJ == ((C1021970cam) aLambdaS177S0400000_23.l1) && reason != DismissReason.UserClicked) {
            ((ConflatedEventBus) aLambdaS177S0400000_23.l2).LIZ(msgReachNextSignal);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS177S0400000_23 aLambdaS177S0400000_23, Object obj, Object obj2) {
        DismissReason reason = (DismissReason) obj2;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS177S0400000_23.l3;
        C1021060cZJ c1021060cZJLIZ = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZ();
        if (c1021060cZJLIZ == null) {
            c1021060cZJLIZ = (C1021060cZJ) aLambdaS177S0400000_23.l0;
        }
        msgReachHandler.LJIIJJI(c1021060cZJLIZ, reason);
        ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZJ;
        MsgReachHandler.MsgReachNextSignal msgReachNextSignal = MsgReachHandler.MsgReachNextSignal.BubbleDismiss;
        conflatedEventBus.LIZ(msgReachNextSignal);
        if (((MsgReachHandler) aLambdaS177S0400000_23.l3).LJ == ((C1021970cam) aLambdaS177S0400000_23.l1) && reason != DismissReason.UserClicked) {
            ((ConflatedEventBus) aLambdaS177S0400000_23.l2).LIZ(msgReachNextSignal);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS177S0400000_23 aLambdaS177S0400000_23, Object obj, Object obj2) {
        DismissReason reason = (DismissReason) obj2;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS177S0400000_23.l3;
        C1021060cZJ c1021060cZJLIZ = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZ();
        if (c1021060cZJLIZ == null) {
            c1021060cZJLIZ = (C1021060cZJ) aLambdaS177S0400000_23.l0;
        }
        msgReachHandler.LJIIJJI(c1021060cZJLIZ, reason);
        ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZJ;
        MsgReachHandler.MsgReachNextSignal msgReachNextSignal = MsgReachHandler.MsgReachNextSignal.BadgeDismiss;
        conflatedEventBus.LIZ(msgReachNextSignal);
        if (((C1021970cam) aLambdaS177S0400000_23.l1) == ((MsgReachHandler) aLambdaS177S0400000_23.l3).LJ) {
            ((ConflatedEventBus) aLambdaS177S0400000_23.l2).LIZ(msgReachNextSignal);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS177S0400000_23 aLambdaS177S0400000_23, Object obj, Object obj2) {
        DismissReason reason = (DismissReason) obj2;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS177S0400000_23.l3;
        C1021060cZJ c1021060cZJLIZ = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZ();
        if (c1021060cZJLIZ == null) {
            c1021060cZJLIZ = (C1021060cZJ) aLambdaS177S0400000_23.l0;
        }
        msgReachHandler.LJIIJJI(c1021060cZJLIZ, reason);
        ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus = ((C1021970cam) aLambdaS177S0400000_23.l1).LIZJ;
        MsgReachHandler.MsgReachNextSignal msgReachNextSignal = MsgReachHandler.MsgReachNextSignal.BadgeDismiss;
        conflatedEventBus.LIZ(msgReachNextSignal);
        if (((MsgReachHandler) aLambdaS177S0400000_23.l3).LJ == ((C1021970cam) aLambdaS177S0400000_23.l1)) {
            ((ConflatedEventBus) aLambdaS177S0400000_23.l2).LIZ(msgReachNextSignal);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS177S0400000_23(MsgReachHandler msgReachHandler, MsgReachHandler msgReachHandler2, C1021970cam c1021970cam, C1021060cZJ c1021060cZJ, ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus) {
        super(2);
        this.$t = conflatedEventBus;
        this.l3 = msgReachHandler;
        this.l1 = msgReachHandler2;
        this.l0 = c1021970cam;
        this.l2 = c1021060cZJ;
    }
}
