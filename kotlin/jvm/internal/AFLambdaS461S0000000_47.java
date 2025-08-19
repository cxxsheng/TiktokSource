package kotlin.jvm.internal;

import X.C1808910x42;
import X.C1808980x49;
import X.C1809010x4C;
import X.C1809020x4D;
import X.C2229351C7e;
import X.C2229361C7f;
import X.C2229371C7g;
import X.C2229381C7h;
import X.C2229391C7i;
import X.C2229401C7j;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AFLambdaS461S0000000_47 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS461S0000000_47 get$arr$(int i) {
        AFLambdaS461S0000000_47 aFLambdaS461S0000000_47 = (AFLambdaS461S0000000_47) arr$.get(i);
        if (aFLambdaS461S0000000_47 != null) {
            return aFLambdaS461S0000000_47;
        }
        arr$.compareAndSet(i, null, new AFLambdaS461S0000000_47(i));
        return (AFLambdaS461S0000000_47) arr$.get(i);
    }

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS461S0000000_47(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS461S0000000_47 aFLambdaS461S0000000_47, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS461S0000000_47 aFLambdaS461S0000000_47, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS461S0000000_47 aFLambdaS461S0000000_47, Object obj, Object obj2) {
        BaseResponse resp1 = (BaseResponse) obj;
        BaseResponse resp2 = (BaseResponse) obj2;
        Intrinsics.checkNotNullParameter(resp1, "resp1");
        Intrinsics.checkNotNullParameter(resp2, "resp2");
        if (resp1.status_code == 0 && resp2.status_code == 0) {
            return new BaseResponse();
        }
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.status_code = -1;
        return baseResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS461S0000000_47 aFLambdaS461S0000000_47, Object obj, Object obj2) throws NumberFormatException {
        String strOptString;
        C2229351C7e c2229351C7e;
        C1809020x4D c1809020x4D;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        C2229401C7j c2229401C7j = (C2229401C7j) result.data;
        if (c2229401C7j != null && (c2229351C7e = c2229401C7j.LIZ) != null) {
            List<C2229361C7f> list = c2229351C7e.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C2229361C7f c2229361C7f : list) {
                arrayList.add(new C1808910x42(Integer.parseInt(c2229361C7f.LIZ), c2229361C7f.LIZIZ, c2229361C7f.LJII, c2229361C7f.LJIIIIZZ, c2229361C7f.LIZJ, c2229361C7f.LIZLLL, c2229361C7f.LJ, c2229361C7f.LJFF, c2229361C7f.LJI));
            }
            C2229391C7i c2229391C7i = c2229351C7e.LJ;
            if (c2229391C7i != null) {
                int i = Integer.parseInt(c2229391C7i.LIZJ.LIZ);
                C2229371C7g c2229371C7g = c2229391C7i.LIZJ;
                c1809020x4D = new C1809020x4D(new C1808910x42(i, c2229371C7g.LIZIZ, c2229371C7g.LJII, c2229371C7g.LJIIIIZZ, c2229371C7g.LIZJ, c2229371C7g.LIZLLL, c2229371C7g.LJ, c2229371C7g.LJFF, c2229371C7g.LJI), c2229391C7i.LIZ, c2229391C7i.LIZIZ);
            } else {
                c1809020x4D = null;
            }
            C2229381C7h c2229381C7h = c2229351C7e.LIZLLL;
            return new NetResult(new C1809010x4C(arrayList, c1809020x4D, c2229351C7e.LIZIZ, c2229351C7e.LIZJ, new C1808980x49(c2229381C7h.LIZ, c2229381C7h.LIZIZ, c2229381C7h.LIZJ, c2229381C7h.LIZLLL)), result.headers, result.errInfo);
        }
        JSONObject jSONObject = result.origin;
        if (jSONObject == null || (strOptString = jSONObject.optString("err_msg")) == null) {
            strOptString = "";
        }
        return new NetResult(null, result.headers, new ErrorInfo(result.errInfo.errCode, strOptString));
    }
}
