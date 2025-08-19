package kotlin.jvm.internal;

import X.C10W0;
import X.C194760111n;
import X.C1DCZ;
import X.C2396831IlS;
import X.InterfaceC19327110cc;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS10S1010000_38 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1010000_38 aLambdaS10S1010000_38, Object obj) {
        C194760111n setPayloadState = (C194760111n) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return C194760111n.LJIIIIZZ(setPayloadState, aLambdaS10S1010000_38.z1, 0, aLambdaS10S1010000_38.s0, false, 0, 0L, 0L, false, 0, 0, null, null, 0, null, false, false, 0, 0, 0, 4194294);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1010000_38 aLambdaS10S1010000_38, Object obj) {
        Integer numLIZ = ((C10W0) obj).LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            InterfaceC19327110cc interfaceC19327110ccLJFF = C2396831IlS.LIZIZ.LJFF();
            final String str = aLambdaS10S1010000_38.s0;
            final boolean z = aLambdaS10S1010000_38.z1;
            interfaceC19327110ccLJFF.LIZ(str, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.friends.remove.FamiliarMarkFriendApi$markFriend$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1DCZ.LIZIZ.LIZIZ().LIZJ(str, z);
                    return Unit.INSTANCE;
                }
            }, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1010000_38(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1010000_38(String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
