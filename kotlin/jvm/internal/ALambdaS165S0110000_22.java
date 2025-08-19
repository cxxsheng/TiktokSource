package kotlin.jvm.internal;

import X.C949280ahX;
import X.C950340ajF;
import X.C950390ajK;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public class ALambdaS165S0110000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S0110000_22(C949280ahX c949280ahX, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = c949280ahX;
        this.z1 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS165S0110000_22 aLambdaS165S0110000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", ((C949280ahX) aLambdaS165S0110000_22.l0).LIZ.getAnchorId()), TuplesKt.to("refresh", Boolean.valueOf(aLambdaS165S0110000_22.z1)));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/anchor/fans_opr/get_selected_challenge_list", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS906S0100000_22(resolve, (Function1<? super String, Unit>) 30));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS165S0110000_22 aLambdaS165S0110000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", ((C949280ahX) aLambdaS165S0110000_22.l0).LIZ.getAnchorId()), TuplesKt.to("page", 1), TuplesKt.to("size", 10), TuplesKt.to("refresh", Boolean.valueOf(aLambdaS165S0110000_22.z1)));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/anchor/fans_opr/get_selected_video_list", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS906S0100000_22(resolve, (Function1<? super String, Unit>) 31));
        return Unit.INSTANCE;
    }
}
