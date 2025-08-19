package com.bytedance.ies.bullet.prefetchv2;

import X.C1530300pof;
import X.C1563970qgy;
import android.app.Application;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PrefetchRequest {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final JSONObject LJ;
    public final boolean LJFF;
    public final Map<String, String> LJI;
    public final Map<String, String> LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final List<String> LJIIJ;
    public final String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;

    public static final class Companion {
        public static String LIZIZ(String str) {
            if (str.equals("AID")) {
                return BulletEnv.Companion.getInstance().LIZLLL;
            }
            if (str.equals("OS")) {
                return "Android";
            }
            if (str.equals("APP_VERSION")) {
                return BulletEnv.Companion.getInstance().LJFF;
            }
            if (str.equals("DID")) {
                return BulletEnv.Companion.getInstance().LJI;
            }
            return null;
        }

        public static JSONObject LIZ(Map map, SchemaModel schemaModel) {
            String strLIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                Object key = entry.getKey();
                C1563970qgy c1563970qgy = (C1563970qgy) entry.getValue();
                if (Intrinsics.areEqual(c1563970qgy.LIZ, "static")) {
                    linkedHashMap.put(key, c1563970qgy.LIZIZ);
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "query")) {
                    String strLIZ = schemaModel.LIZ(c1563970qgy.LIZIZ.toString());
                    if (strLIZ != null) {
                        linkedHashMap.put(key, strLIZ);
                    }
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "queryObject")) {
                    String strLIZIZ2 = schemaModel.LIZIZ(c1563970qgy.LIZIZ.toString());
                    if (strLIZIZ2 != null) {
                        linkedHashMap.put(key, strLIZIZ2);
                    }
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "userDomainStorage")) {
                    Object objLIZLLL = LIZLLL(c1563970qgy, schemaModel);
                    if (objLIZLLL != null) {
                        linkedHashMap.put(key, objLIZLLL);
                    }
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "env") && (strLIZIZ = LIZIZ(c1563970qgy.LIZIZ.toString())) != null) {
                    linkedHashMap.put(key, strLIZIZ);
                }
            }
            Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any?, kotlin.Any?>");
            return new JSONObject(linkedHashMap);
        }

        public static Map LIZJ(Map map, SchemaModel schemaModel) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                Object key = entry.getKey();
                C1563970qgy c1563970qgy = (C1563970qgy) entry.getValue();
                if (Intrinsics.areEqual(c1563970qgy.LIZ, "static")) {
                    linkedHashMap.put(key, c1563970qgy.LIZIZ.toString());
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "query")) {
                    String strLIZ = schemaModel.LIZ(c1563970qgy.LIZIZ.toString());
                    if (strLIZ != null) {
                        linkedHashMap.put(key, strLIZ);
                    }
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "queryObject")) {
                    String strLIZIZ = schemaModel.LIZIZ(c1563970qgy.LIZIZ.toString());
                    if (strLIZIZ != null) {
                        linkedHashMap.put(key, strLIZIZ);
                    }
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "userDomainStorage")) {
                    Object objLIZLLL = LIZLLL(c1563970qgy, schemaModel);
                    if (objLIZLLL != null) {
                        linkedHashMap.put(key, objLIZLLL.toString());
                    }
                } else if (Intrinsics.areEqual(c1563970qgy.LIZ, "env")) {
                    String strLIZIZ2 = LIZIZ(c1563970qgy.LIZIZ.toString());
                    if (strLIZIZ2 != null) {
                        linkedHashMap.put(key, strLIZIZ2);
                    }
                } else if (c1563970qgy.LJ) {
                    linkedHashMap.put(key, c1563970qgy.LIZLLL);
                }
            }
            return linkedHashMap;
        }

        public static Object LIZLLL(C1563970qgy c1563970qgy, SchemaModel schemaModel) {
            Boolean boolValueOf;
            String userId;
            XBaseRuntime.INSTANCE.getClass();
            IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
            if (iHostUserDepend != null && (userId = iHostUserDepend.getUserId()) != null && userId.length() != 0) {
                if (c1563970qgy.LIZJ) {
                    String strLIZ = schemaModel.LIZ(Constants.APP_ID);
                    if (strLIZ != null && strLIZ.length() != 0) {
                        Application application = BulletEnv.Companion.getInstance().getApplication();
                        Intrinsics.checkNotNull(application);
                        IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(application);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(userId);
                        sb.append("appId_");
                        sb.append(strLIZ);
                        Triple<Boolean, Boolean, Object> userDomainStorageItem = iUserDomainNativeStorageProviderUserDomainNativeStorage.getUserDomainStorageItem(StringBuilderCache.release(sb), c1563970qgy.LIZIZ.toString(), "prefetch", "prefetch_session_id");
                        boolean zBooleanValue = userDomainStorageItem.getFirst().booleanValue();
                        boolean zBooleanValue2 = userDomainStorageItem.getSecond().booleanValue();
                        Object third = userDomainStorageItem.getThird();
                        if (!zBooleanValue || zBooleanValue2) {
                            return null;
                        }
                        return third;
                    }
                    C1530300pof.LIZIZ("appId为空");
                    return null;
                }
                Application application2 = BulletEnv.Companion.getInstance().getApplication();
                Intrinsics.checkNotNull(application2);
                Triple<Boolean, Boolean, Object> userDomainStorageItem2 = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(application2).getUserDomainStorageItem(userId, c1563970qgy.LIZIZ.toString(), "prefetch", "prefetch_session_id");
                boolean zBooleanValue3 = userDomainStorageItem2.getFirst().booleanValue();
                boolean zBooleanValue4 = userDomainStorageItem2.getSecond().booleanValue();
                Object third2 = userDomainStorageItem2.getThird();
                if (!zBooleanValue3 || zBooleanValue4) {
                    return null;
                }
                return third2;
            }
            IHostUserDepend iHostUserDepend2 = XBaseRuntime.LJIIIIZZ;
            if (iHostUserDepend2 != null) {
                boolValueOf = Boolean.valueOf(iHostUserDepend2.hasLogin());
            } else {
                boolValueOf = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UID 为空，当前登录状态: ");
            sb2.append(boolValueOf);
            C1530300pof.LIZIZ(StringBuilderCache.release(sb2));
            return null;
        }

        public final PrefetchRequest from(PrefetchRequestConfig apiConfig, SchemaModel schemaModel, PrefetchConfig prefetchConfig) {
            boolean z;
            Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
            Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
            Intrinsics.checkNotNullParameter(prefetchConfig, "prefetchConfig");
            String url = apiConfig.getUrl();
            if (url != null && url.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            String str = apiConfig.LIZIZ;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!PrefetchConfigKt.LIZ(lowerCase)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("不支持的请求类型: ");
                sb.append(lowerCase);
                C1530300pof.LIZIZ(StringBuilderCache.release(sb));
                return null;
            }
            try {
                if (!apiConfig.LIZ(schemaModel)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("不满足配置的条件，不发起prefetch请求，请检查condition配置：");
                    sb2.append(apiConfig.getUrl());
                    C1530300pof.LIZJ(StringBuilderCache.release(sb2));
                    return null;
                }
                PrefetchRequest prefetchRequest = new PrefetchRequest(url, lowerCase, LIZJ(apiConfig.LIZJ, schemaModel), LIZJ(apiConfig.LIZLLL, schemaModel), LIZ(apiConfig.LJ, schemaModel), apiConfig.LJFF, LIZJ(apiConfig.LJIIL, schemaModel), LIZJ(apiConfig.LJIILIIL, schemaModel), apiConfig.LJIILJJIL, apiConfig.LJIILL, apiConfig.LJIILLIIL);
                String str2 = prefetchConfig.LIZIZ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                prefetchRequest.LJIIL = str2;
                String str3 = prefetchConfig.LIZLLL;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                prefetchRequest.LJIILIIL = str3;
                return prefetchRequest;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre19.pre179", "f", "java/lang/Exception", ProfileManager.VERSION);
                C1530300pof.LIZIZ(e.getMessage());
                return null;
            }
        }
    }

    public static String LIZ(String baseUrl, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public static String LIZIZ(String baseUrl, Map map, Map map2, Map map3) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        builderBuildUpon.appendQueryParameter("appended_global_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map3))).build();
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrefetchRequest(String url, String method, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        boolean z2 = false;
        this(url, method, map, map2, jSONObject, z, z2, z2, 1536);
    }

    public /* synthetic */ PrefetchRequest(String str, String str2, Map map, Map map2, JSONObject jSONObject, boolean z, boolean z2, boolean z3, int i) {
        this(str, str2, map, map2, jSONObject, (i & 32) != 0 ? true : z, null, null, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3, null);
    }

    public PrefetchRequest(String url, String method, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, boolean z, Map<String, String> map3, Map<String, String> map4, boolean z2, boolean z3, List<String> list) {
        String sortedMap;
        String sortedMap2;
        Map<String, String> stringMap;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = url;
        this.LIZIZ = method;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = jSONObject;
        this.LJFF = z;
        this.LJI = map3;
        this.LJII = map4;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = list;
        this.LJIIL = "unknown";
        this.LJIILIIL = "default_bid";
        String sortedMap3 = null;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String lowerCase = entry.getKey().toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                linkedHashMap.put(lowerCase, entry.getValue());
            }
            sortedMap = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap);
        } else {
            sortedMap = null;
        }
        Map<String, String> map5 = this.LIZLLL;
        if (map5 != null) {
            sortedMap2 = MapsKt__MapsJVMKt.toSortedMap(map5);
        } else {
            sortedMap2 = null;
        }
        JSONObject jSONObject2 = this.LJ;
        if (jSONObject2 != null && (stringMap = PrefetchConfigKt.toStringMap(jSONObject2)) != null) {
            sortedMap3 = MapsKt__MapsJVMKt.toSortedMap(stringMap);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(',');
        String str = this.LIZIZ;
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase2 = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        sb.append(lowerCase2);
        sb.append(',');
        sb.append(sortedMap == null ? "{}" : sortedMap);
        sb.append(',');
        sb.append(sortedMap2 == null ? "{}" : sortedMap2);
        sb.append(',');
        sb.append(sortedMap3 == null ? "{}" : sortedMap3);
        sb.append(',');
        sb.append(this.LJFF);
        sb.append(", ");
        sb.append(this.LJIIIIZZ);
        sb.append(", ");
        sb.append(this.LJIIIZ);
        this.LJIIJJI = StringBuilderCache.release(sb);
    }
}
