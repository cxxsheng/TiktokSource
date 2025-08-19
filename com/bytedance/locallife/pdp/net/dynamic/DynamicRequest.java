package com.bytedance.locallife.pdp.net.dynamic;

import X.C1281420jLF;
import X.C16PI;
import X.C16PK;
import X.C1908310zeM;
import X.C907903Zy;
import com.GlobalProxyLancet;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DynamicRequest {
    public static final Lazy<MediaType> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS340S0000000_42.get$arr$(52));
    public final boolean LIZ;

    public DynamicRequest(boolean z) {
        this.LIZ = z;
    }

    public final Single<Object> LIZ(String url, Map<String, String> params) {
        Boolean boolLJJJJJ;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null) {
            boolLJJJJJ = c16pi.LJJJJJ();
        } else {
            boolLJJJJJ = null;
        }
        if (Intrinsics.areEqual(boolLJJJJJ, Boolean.TRUE)) {
            C1908310zeM c1908310zeM = DynamicRequestApi.LIZ;
            boolean z = this.LIZ;
            c1908310zeM.getClass();
            Single<Object> singleObserveOn = C1908310zeM.LIZ(z).postDynamicApiData(url, new C907903Zy(params)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "DynamicRequestApi\n      …dSchedulers.mainThread())");
            return singleObserveOn;
        }
        JSONObject jSONObject = new JSONObject(params);
        C1908310zeM c1908310zeM2 = DynamicRequestApi.LIZ;
        boolean z2 = this.LIZ;
        c1908310zeM2.getClass();
        DynamicRequestApi dynamicRequestApiLIZ = C1908310zeM.LIZ(z2);
        MediaType mediaType = MediaType.parse("Content-Type, application/json");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        Single<Object> singleObserveOn2 = dynamicRequestApiLIZ.postDynamicApiData(url, new C1281420jLF(params, mediaType, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn2, "DynamicRequestApi\n      …dSchedulers.mainThread())");
        return singleObserveOn2;
    }
}
