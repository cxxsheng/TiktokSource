package com.bytedance.bdp.appbase.network.client;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BdpOkClient {
    public static final Lazy DEFAULT_INNER_DOMAINS$delegate;
    public static final BdpOkClient INSTANCE;
    public static volatile JSONObject lazyConfig;
    public static volatile Function0<? extends JSONObject> lazyConfigBlock;
    public static final Lazy sDefaultClient$delegate;
    public static volatile OkHttpClient sExternalClient;
    public static volatile OkHttpClient sInternalClient;
    public static volatile List<String> sInternalDomainList;
    public static final Lazy webViewCacheConfig$delegate;

    private final List<String> getDEFAULT_INNER_DOMAINS() {
        return (List) DEFAULT_INNER_DOMAINS$delegate.getValue();
    }

    private final OkHttpClient getSDefaultClient() {
        return (OkHttpClient) sDefaultClient$delegate.getValue();
    }

    public final Cache getWebViewCacheConfig() {
        return (Cache) webViewCacheConfig$delegate.getValue();
    }

    @JvmStatic
    public static final JSONObject getLazyConfig() {
        JSONObject jSONObject = lazyConfig;
        if (jSONObject != null) {
            return jSONObject;
        }
        Function0<? extends JSONObject> function0 = lazyConfigBlock;
        if (function0 != null) {
            lazyConfig = function0.invoke();
            lazyConfigBlock = null;
        }
        return lazyConfig;
    }

    static {
        BdpOkClient bdpOkClient = new BdpOkClient();
        INSTANCE = bdpOkClient;
        DEFAULT_INNER_DOMAINS$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(201));
        sDefaultClient$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(12));
        webViewCacheConfig$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS345S0000000_47.get$arr$(32));
        sInternalDomainList = bdpOkClient.getDEFAULT_INNER_DOMAINS();
    }

    @JvmStatic
    public static final OkHttpClient getExternalClient() {
        JSONObject jSONObjectOptJSONObject;
        if (sExternalClient == null) {
            BdpOkClient bdpOkClient = INSTANCE;
            JSONObject lazyConfig2 = getLazyConfig();
            if (lazyConfig2 != null) {
                jSONObjectOptJSONObject = lazyConfig2.optJSONObject("external");
            } else {
                jSONObjectOptJSONObject = null;
            }
            bdpOkClient.configExternalClient(jSONObjectOptJSONObject);
        }
        OkHttpClient okHttpClient = sExternalClient;
        if (okHttpClient == null) {
            OkHttpClient sDefaultClient = INSTANCE.getSDefaultClient();
            Intrinsics.checkNotNullExpressionValue(sDefaultClient, "sDefaultClient");
            return sDefaultClient;
        }
        return okHttpClient;
    }

    @JvmStatic
    public static final OkHttpClient getInternalClient() {
        JSONObject jSONObjectOptJSONObject;
        if (sInternalClient == null) {
            BdpOkClient bdpOkClient = INSTANCE;
            JSONObject lazyConfig2 = getLazyConfig();
            if (lazyConfig2 != null) {
                jSONObjectOptJSONObject = lazyConfig2.optJSONObject("internal");
            } else {
                jSONObjectOptJSONObject = null;
            }
            bdpOkClient.configInternalClient(jSONObjectOptJSONObject);
        }
        OkHttpClient okHttpClient = sInternalClient;
        if (okHttpClient == null) {
            OkHttpClient sDefaultClient = INSTANCE.getSDefaultClient();
            Intrinsics.checkNotNullExpressionValue(sDefaultClient, "sDefaultClient");
            return sDefaultClient;
        }
        return okHttpClient;
    }

    @JvmStatic
    public static final void lazyConfig(Function0<? extends JSONObject> configBlock) {
        Intrinsics.checkNotNullParameter(configBlock, "configBlock");
        lazyConfigBlock = configBlock;
    }

    @JvmStatic
    public static final void config(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        BdpOkClient bdpOkClient = INSTANCE;
        JSONObject jSONObjectOptJSONObject2 = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("internal");
        } else {
            jSONObjectOptJSONObject = null;
        }
        bdpOkClient.configInternalClient(jSONObjectOptJSONObject);
        if (jSONObject != null) {
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("external");
        }
        bdpOkClient.configExternalClient(jSONObjectOptJSONObject2);
    }

    @JvmStatic
    public static final OkHttpClient getClient(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (CollectionsKt___CollectionsKt.contains(sInternalDomainList, Uri.parse(url).getHost())) {
            return getInternalClient();
        }
        return getExternalClient();
    }

    private final void configExternalClient(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("connection");
        } else {
            jSONObjectOptJSONObject = null;
        }
        long jOptLong = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("keep_alive", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        int iOptInt = 5;
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("idle_count", 5);
        }
        ConnectionPool connectionPool = new ConnectionPool(iOptInt, jOptLong, TimeUnit.MILLISECONDS);
        OkHttpClient.Builder builderNewBuilder = getSDefaultClient().newBuilder();
        builderNewBuilder.connectionPool(connectionPool);
        sExternalClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        BdpLogger.i("BdpOkClient", "config external", Long.valueOf(jOptLong), Integer.valueOf(iOptInt));
    }

    private final void configInternalClient(JSONObject jSONObject) {
        List<String> listOptListString;
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject != null) {
            listOptListString = BdpRequestHelper.optListString(jSONObject, "domains");
        } else {
            listOptListString = null;
        }
        if (listOptListString != null && (!listOptListString.isEmpty())) {
            sInternalDomainList = listOptListString;
        }
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("connection");
        }
        long jOptLong = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("keep_alive", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        int iOptInt = 10;
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("idle_count", 10);
        }
        ConnectionPool connectionPool = new ConnectionPool(iOptInt, jOptLong, TimeUnit.MILLISECONDS);
        OkHttpClient.Builder builderNewBuilder = getSDefaultClient().newBuilder();
        builderNewBuilder.connectionPool(connectionPool);
        sInternalClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        BdpLogger.i("BdpOkClient", "config internal", Long.valueOf(jOptLong), Integer.valueOf(iOptInt), listOptListString);
    }
}
