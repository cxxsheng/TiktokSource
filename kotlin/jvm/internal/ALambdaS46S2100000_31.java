package kotlin.jvm.internal;

import X.C028L;
import X.C1528630ply;
import X.C1529640pnb;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public class ALambdaS46S2100000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S2100000_31 aLambdaS46S2100000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1528630ply<String, RequestOperation> c1528630ply = ForestLoader.LIZ;
        String str = aLambdaS46S2100000_31.s0;
        String str2 = aLambdaS46S2100000_31.s1;
        Map mapLIZIZ = C1528630ply.LIZIZ(str, c1528630ply.LIZ, false);
        if (mapLIZIZ != null) {
            mapLIZIZ.remove(str2);
        }
        ((Function1) aLambdaS46S2100000_31.l2).invoke(response);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S2100000_31 aLambdaS46S2100000_31, Object obj) {
        C1529640pnb response = (C1529640pnb) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1528630ply<String, RequestOperation> c1528630ply = ForestLoader.LIZ;
        String str = aLambdaS46S2100000_31.s0;
        String str2 = aLambdaS46S2100000_31.s1;
        Map mapLIZIZ = C1528630ply.LIZIZ(str, c1528630ply.LIZ, false);
        if (mapLIZIZ != null) {
            mapLIZIZ.remove(str2);
        }
        ((Function1) aLambdaS46S2100000_31.l2).invoke(response);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S2100000_31 aLambdaS46S2100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiBundle poiBundle = (PoiBundle) ((Ref.ObjectRef) aLambdaS46S2100000_31.l2).element;
        List<String> list = C028L.LIZ;
        poiBundle.modalViewUrl = C028L.LIZ(aLambdaS46S2100000_31.s0, MapsKt__MapsKt.mapOf(TuplesKt.to("prefetch_request_data_key", it), TuplesKt.to("project_enter_id", aLambdaS46S2100000_31.s1)), null, 12);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S2100000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<PoiBundle> objectRef2, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = objectRef;
        this.s0 = objectRef2;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S2100000_31(String str, String str2, String str3, Function1<? super Response, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }
}
