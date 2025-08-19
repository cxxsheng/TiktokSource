package com.ss.android.ugc.aweme.trade.goods.net.dynamic;

import X.C1281420jLF;
import X.C16PI;
import X.C16PJ;
import X.C1908590zeo;
import X.C907903Zy;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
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
    public static final Lazy<MediaType> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS340S0000000_42.get$arr$(335));
    public final boolean LIZ;

    public DynamicRequest(boolean z) {
        this.LIZ = z;
    }

    public final Single<Object> LIZ(String url, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        String[] strArr = C16PJ.LIZ;
        Boolean boolLJJJJJ = null;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null) {
            boolLJJJJJ = c16pi.LJJJJJ();
        }
        if (Intrinsics.areEqual(boolLJJJJJ, Boolean.TRUE)) {
            C1908590zeo c1908590zeo = DynamicRequestApi.LIZ;
            boolean z = this.LIZ;
            c1908590zeo.getClass();
            Single<Object> singleObserveOn = C1908590zeo.LIZ(z).postDynamicApiData(url, new C907903Zy(params)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
            return singleObserveOn;
        }
        JSONObject jSONObject = new JSONObject(params);
        C1908590zeo c1908590zeo2 = DynamicRequestApi.LIZ;
        boolean z2 = this.LIZ;
        c1908590zeo2.getClass();
        DynamicRequestApi dynamicRequestApiLIZ = C1908590zeo.LIZ(z2);
        MediaType mediaType = MediaType.parse("Content-Type, application/json");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Single<Object> singleObserveOn2 = dynamicRequestApiLIZ.postDynamicApiData(url, new C1281420jLF(params, mediaType, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn2, "observeOn(...)");
        return singleObserveOn2;
    }
}
