package com.bytedance.android.shopping.mall.preload;

import android.net.Uri;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.tabkit.drainageprefetch.ECMallDrainagePreloadHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallSubsidyBootHelper {
    public static final ECMallSubsidyBootHelper LIZ = new ECMallSubsidyBootHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(364));

    public static String LJFF() {
        String string;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService == null || (string = Long.valueOf(iEShoppingHostService.getLaunchTime()).toString()) == null) {
            return "0";
        }
        return string;
    }

    public static String LIZJ() {
        Integer numValueOf;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null && (numValueOf = Integer.valueOf(iEShoppingHostService.getBootType())) != null) {
            if (numValueOf.intValue() == 1 || numValueOf.intValue() == 5) {
                return ProfileManager.VERSION;
            }
            return "2";
        }
        return "2";
    }

    public static boolean LIZIZ(String originUrl) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        if ((LJII(originUrl) & 2) > 0) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter == null) {
                return uri.getQueryParameter("anchor_url");
            }
            return queryParameter;
        }
        return null;
    }

    public static String LJ(String str) {
        Object objCreateFailure;
        boolean z;
        Object obj = null;
        try {
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getHost(), "mall") && Intrinsics.areEqual(uri.getPath(), "/xtab")) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                uri = null;
            }
            if (uri == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = uri.getQueryParameter("delivery_channel_tag");
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "gdel6cha2tag", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static int LJI(String str) {
        Object value;
        Object value2;
        int asInt = 0;
        try {
            LIZ.getClass();
            String strLJ = LJ(str);
            if (strLJ == null) {
                return 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_tabkit_deeplink_strategy_");
            sb.append(strLJ);
            String strRelease = StringBuilderCache.release(sb);
            Object jsonObject = new JsonObject();
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue(strRelease, jsonObject, true)) == null) {
                    value2 = jsonObject;
                }
                jsonObject = OptSettingManager.getHostSettings(strRelease, value2, jsonObject);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue(strRelease, jsonObject, true)) != null) {
                    jsonObject = value;
                }
            }
            JsonElement jsonElement = ((JsonObject) jsonObject).get("ec_na_redirect_support");
            if (jsonElement == null) {
                return 0;
            }
            asInt = jsonElement.getAsInt();
            return asInt;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "getRedirectSupportValueByOriginUrl", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Object obj = (Void) objCreateFailure;
            if (obj != null) {
                return ((Number) obj).intValue();
            }
            return asInt;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJII(java.lang.String r8) {
        /*
            r5 = 0
            r7 = 0
            com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootHelper r0 = com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootHelper.LIZ     // Catch: java.lang.Throwable -> La4
            r0.getClass()     // Catch: java.lang.Throwable -> La4
            java.lang.String r3 = LJ(r8)     // Catch: java.lang.Throwable -> La4
            if (r3 != 0) goto Le
            return r7
        Le:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "ec_tabkit_deeplink_strategy_"
            r1.append(r0)     // Catch: java.lang.Throwable -> La4
            r1.append(r3)     // Catch: java.lang.Throwable -> La4
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La4
            com.google.gson.JsonObject r4 = new com.google.gson.JsonObject     // Catch: java.lang.Throwable -> La4
            r4.<init>()     // Catch: java.lang.Throwable -> La4
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La4
            r2 = 1
            if (r0 == 0) goto L3e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE     // Catch: java.lang.Throwable -> La4
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)     // Catch: java.lang.Throwable -> La4
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.getValue(r6, r4, r2)     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L52
        L3c:
            r0 = r4
            goto L52
        L3e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE     // Catch: java.lang.Throwable -> La4
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)     // Catch: java.lang.Throwable -> La4
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L56
            java.lang.Object r0 = r0.getValue(r6, r4, r2)     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L56
            r4 = r0
            goto L56
        L52:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r6, r0, r4)     // Catch: java.lang.Throwable -> La4
        L56:
            com.google.gson.JsonObject r4 = (com.google.gson.JsonObject) r4     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "strategy"
            com.google.gson.JsonElement r0 = r4.get(r0)     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L6e
            int r0 = r0.getAsInt()     // Catch: java.lang.Throwable -> La4
            if (r0 <= 0) goto L6e
        L66:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> La4
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La4
            goto Lb7
        L6e:
            kotlin.Lazy r0 = com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootHelper.LIZIZ     // Catch: java.lang.Throwable -> La4
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> La4
            com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig r0 = (com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig) r0     // Catch: java.lang.Throwable -> La4
            java.util.List r0 = r0.getRules()     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto La2
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> La4
        L80:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto La0
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> La4
            r0 = r1
            com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule r0 = (com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule) r0     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = r0.getPrefetchChannelTag()     // Catch: java.lang.Throwable -> La4
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L80
        L97:
            com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule r1 = (com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule) r1     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto La2
            int r0 = r1.getStrategy()     // Catch: java.lang.Throwable -> La4
            goto L66
        La0:
            r1 = r5
            goto L97
        La2:
            r0 = 0
            goto L66
        La4:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.ma.pre1.ecm1"
            java.lang.String r2 = "gstr3vaboriur"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lb7:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lbe
            r5 = r1
        Lbe:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto Lc6
            int r7 = r5.intValue()
        Lc6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootHelper.LJII(java.lang.String):int");
    }

    public static Uri LJIIL(Uri uri, String str) {
        Object objCreateFailure;
        if (str == null) {
            return uri;
        }
        try {
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str2 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str2, "delivery_value")) {
                    Iterator<String> it = uri.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, it.next());
                    }
                } else {
                    builderClearQuery.appendQueryParameter(str2, str);
                }
            }
            objCreateFailure = builderClearQuery.build();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "repqpar1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri2 = (Uri) objCreateFailure;
        if (uri2 != null) {
            return uri2;
        }
        return uri;
    }

    public static Uri LIZ(String str, Map map) {
        Object objCreateFailure;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("delivery_value");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String element = Uri.decode(queryParameter);
            for (Map.Entry entry : map.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (!StringsKt__StringsKt.isBlank(element)) {
                    element = element + '&';
                }
                element = element + ((String) entry.getKey()) + '=' + Uri.encode((String) entry.getValue());
            }
            Intrinsics.checkNotNull(uri);
            objCreateFailure = LJIIL(uri, Uri.encode(element));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "apecmaldel6va", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Uri) objCreateFailure;
    }

    public static void LJIIIIZZ(String str, String str2, boolean z) {
        Object obj;
        String str3;
        ECEventService eCEventService = ECEventService.INSTANCE;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("boot_type", LIZJ());
            if (str == null) {
                str = "";
            }
            jSONObject.put("short_link_url", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("url", str2);
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject.put("hit", str3);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "mhpagfin5", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        eCEventService.logV3("ec_tabkit_deeplink_handle_page_finder", jSONObject2);
    }

    public static void LJIIJJI(long j, String str, String str2) {
        Object obj;
        ECEventService eCEventService = ECEventService.INSTANCE;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("boot_type", LIZJ());
            String str3 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("short_link_url", str);
            if (str2 != null) {
                str3 = str2;
            }
            jSONObject.put("url", str3);
            int i = 0;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                i = 1;
            }
            jSONObject.put("success", i);
            jSONObject.put("request_duration", j);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "mhsho2lin", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        eCEventService.logV3("ec_tabkit_deeplink_handle_short_link", jSONObject2);
    }

    public static void LJIIIZ(String str, String str2, String str3, String linkType) {
        Object obj;
        String str4;
        String str5;
        boolean z;
        String queryParameter;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        ECEventService eCEventService = ECEventService.INSTANCE;
        Object obj2 = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ec_mall_cf_short_link", linkType);
            jSONObject.put("boot_type", LIZJ());
            String str6 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("short_link_url", str);
            if (str2 == null) {
                str4 = "";
            } else {
                str4 = str2;
            }
            jSONObject.put("mall_url", str4);
            String strLJ = LJ(str2);
            if (strLJ == null) {
                strLJ = "";
            }
            jSONObject.put("delivery_channel_tag", strLJ);
            jSONObject.put("strategy", LJII(str2));
            if (str3 == null) {
                str5 = "";
            } else {
                str5 = str3;
            }
            jSONObject.put("tabkit_url", str5);
            String strLIZLLL = LIZLLL(str3);
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            jSONObject.put("anchor_url", strLIZLLL);
            if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (queryParameter = Uri.parse(str3).getQueryParameter("biz_tag")) != null) {
                str6 = queryParameter;
            }
            jSONObject.put("biz_tag", str6);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "mhpre3lin", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        JSONObject jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        eCEventService.logV3("ec_tabkit_deeplink_handle_prefetch_url", jSONObject2);
    }

    public static void LJIIJ(String str, String str2, String str3, String linkType) {
        Object obj;
        String str4;
        String str5;
        String str6;
        String queryParameter;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        ECEventService eCEventService = ECEventService.INSTANCE;
        Object obj2 = null;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = false;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            jSONObject.put("ec_mall_cf_short_link", str4);
            jSONObject.put("boot_type", LIZJ());
            String str7 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("short_link_url", str);
            if (str2 == null) {
                str5 = "";
            } else {
                str5 = str2;
            }
            jSONObject.put("mall_url", str5);
            String strLJ = LJ(str2);
            if (strLJ == null) {
                strLJ = "";
            }
            jSONObject.put("delivery_channel_tag", strLJ);
            jSONObject.put("strategy", LJII(str2));
            jSONObject.put("enable_ec_redirect", LJI(str2));
            if (str3 == null) {
                str6 = "";
            } else {
                str6 = str3;
            }
            jSONObject.put("tabkit_url", str6);
            String strLIZLLL = LIZLLL(str3);
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            jSONObject.put("anchor_url", strLIZLLL);
            if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
                z = true;
            }
            if (z || (queryParameter = Uri.parse(str3).getQueryParameter("biz_tag")) == null) {
                queryParameter = "";
            }
            jSONObject.put("biz_tag", queryParameter);
            jSONObject.put("link_type", linkType);
            String strLIZJ = ECMallDrainagePreloadHelper.LIZJ(str2);
            if (strLIZJ != null) {
                str7 = strLIZJ;
            }
            jSONObject.put("delivery_prefetch_tag", str7);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "mobHandlePrefetchLinkV2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        JSONObject jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        eCEventService.logV3("ec_tabkit_deeplink_handle_prefetch_url", jSONObject2);
    }
}
