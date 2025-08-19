package com.bytedance.timonbase.network;

import X.C1243200iLb;
import X.C1243440iLz;
import android.os.Build;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.timonbase.TMEnv;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.text.Regex;

/* loaded from: classes21.dex */
public final class TMNetworkService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(358));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(357));

    public interface RequestService {
        @GET("/api/timon_config_proxy/config/get")
        Call<C1243200iLb<C1243440iLz>> getSettings(@QueryMap Map<String, String> map);
    }

    public static C1243200iLb LIZ() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Constants.APP_ID, String.valueOf(TMEnv.LJFF)), TuplesKt.to("channel", TMEnv.LJI), TuplesKt.to("client_version", String.valueOf(TMEnv.LJIIIZ)), TuplesKt.to("platform", "android"), TuplesKt.to("device_type", Build.MODEL), TuplesKt.to("device_brand", Build.BRAND), TuplesKt.to("os_version", Build.VERSION.RELEASE));
        String strInvoke = TMEnv.LJIIJ.invoke();
        if (strInvoke.length() > 0 && new Regex("\\d+").matches(strInvoke)) {
            mapMutableMapOf.put("did", strInvoke);
        }
        String str = TMEnv.LJIIJJI;
        if (str.length() > 0) {
            mapMutableMapOf.put("uid", str);
        }
        return ((RequestService) LIZIZ.getValue()).getSettings(mapMutableMapOf).execute().body();
    }
}
