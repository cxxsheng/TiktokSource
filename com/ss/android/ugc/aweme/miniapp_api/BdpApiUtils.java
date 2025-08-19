package com.ss.android.ugc.aweme.miniapp_api;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BdpApiUtils {
    public static /* synthetic */ String LIZIZ(String str) {
        lambda$replaceHotSoonScene$1(str);
        return str;
    }

    public static boolean hasFollowedAweme(int i) {
        return i == 1 || i == 2;
    }

    public static boolean isBdpOpenType(int i) {
        return i == 11;
    }

    public static boolean isBdpPreloadType(int i) {
        return i == 11;
    }

    public static /* synthetic */ String lambda$replaceHotSoonScene$1(String str) {
        return str;
    }

    public static String buildSchema(MicroAppInfo microAppInfo) {
        if (microAppInfo == null) {
            return "";
        }
        return microAppInfo.getSchema();
    }

    public static boolean canLynxContainerSlideIntoMicroAppPage(AwemeRawAd awemeRawAd) {
        if (useLynxContainer(awemeRawAd) && !disableSlideGestureOpenMicroApp(awemeRawAd)) {
            return true;
        }
        return false;
    }

    public static boolean disableSlideGestureOpenMicroApp(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || awemeRawAd.getAppletOpenType() != 1) {
            return true;
        }
        return false;
    }

    public static boolean isValidSchema(String str) {
        if (str != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ String lambda$replaceHotSoonScene$0(String str) {
        if (str.startsWith("02")) {
            return str.replaceFirst("02", "23");
        }
        return str;
    }

    public static String replaceHotSoonScene(final String str) {
        return (String) AwemePaasTargetUtilsKt.call(new Function1() { // from class: com.ss.android.ugc.aweme.miniapp_api.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BdpApiUtils.lambda$replaceHotSoonScene$2(str, (CallScope) obj);
            }
        });
    }

    public static boolean useLynxContainer(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || awemeRawAd.getAppletType() != 1) {
            return false;
        }
        return true;
    }

    public static String getAdChannel(Aweme aweme) {
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                return "natural";
            }
            return "effective_ad";
        }
        return "dou_plus";
    }

    public static String getAppId(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Uri.parse(str).getQueryParameter(Constants.APP_ID);
    }

    public static int getBdpAppType(String str) {
        SchemaInfo schemaInfo;
        if (TextUtils.isEmpty(str) || (schemaInfo = SchemaInfo.parse(str)) == null) {
            return 1;
        }
        return schemaInfo.getTechType();
    }

    public static boolean isJSONArray(String str) {
        try {
            new JSONArray(str);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.bdp2", "isjsonar", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isJSONObject(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.bdp2", "isjsonob", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isMicroAppSchema(String str) {
        if (!isValidSchema(str)) {
            return false;
        }
        return TextUtils.equals(Uri.parse(str).getHost(), "microapp");
    }

    public static boolean isMicroGameSchema(String str) {
        if (!isValidSchema(str)) {
            return false;
        }
        return TextUtils.equals(Uri.parse(str).getHost(), "microgame");
    }

    public static boolean isNormalUri(String str) {
        try {
            Uri.parse(str).getQueryParameterNames();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.bdp2", "isnoruri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static List<Object> getArrayFromJsonArray(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object mapFromJson = jSONArray.get(i);
            if (mapFromJson instanceof JSONArray) {
                mapFromJson = getArrayFromJsonArray((JSONArray) mapFromJson);
            } else if (mapFromJson instanceof JSONObject) {
                mapFromJson = getMapFromJson((JSONObject) mapFromJson);
            }
            arrayList.add(mapFromJson);
        }
        return arrayList;
    }

    public static HashMap<String, Object> getMapFromJson(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object mapFromJson = jSONObject.get(next);
            if (mapFromJson instanceof JSONArray) {
                mapFromJson = getArrayFromJsonArray((JSONArray) mapFromJson);
            } else if (mapFromJson instanceof JSONObject) {
                mapFromJson = getMapFromJson((JSONObject) mapFromJson);
            }
            map.put(next, mapFromJson);
        }
        return map;
    }

    public static boolean isAppBrandSchema(String str) {
        if (!isValidSchema(str)) {
            return false;
        }
        String host = Uri.parse(str).getHost();
        if (!TextUtils.equals(host, "microapp") && !TextUtils.equals(host, "microgame")) {
            return false;
        }
        return true;
    }

    public static String splitWorldForHighValueAppName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appName: ");
        sb.append(str);
        BdpLogger.d("splitWorldForHighValueAppName ", StringBuilderCache.release(sb));
        if (!str.isEmpty() && str.contains(" | ")) {
            return str.substring(0, str.indexOf(" | "));
        }
        return str;
    }

    public static void tryHandleMiniappNetworkCrash(Context context) {
        String curProcessName = ToolUtils.getCurProcessName(context);
        if (curProcessName != null) {
            if ((curProcessName.contains("miniapp") || curProcessName.contains("minigame")) && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            }
        }
    }

    public static /* synthetic */ CallResult lambda$replaceHotSoonScene$2(final String str, CallScope callScope) {
        callScope.on(3, new Function0() { // from class: com.ss.android.ugc.aweme.miniapp_api.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BdpApiUtils.lambda$replaceHotSoonScene$0(str);
            }
        });
        return callScope.onDefault(new Function0() { // from class: com.ss.android.ugc.aweme.miniapp_api.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str2 = str;
                BdpApiUtils.LIZIZ(str2);
                return str2;
            }
        });
    }

    public static String schemaAppendEntranceParams(String str, JSONObject jSONObject) {
        if (isMicroGameSchema(str)) {
            return MiniGameUtils.schemaAppendMiniGameEntranceParams(str, jSONObject);
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builder.bdpLogField(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.bdp2", "scapentp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild.toSchema();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String appendToAdParams(java.lang.String r25, com.ss.android.ugc.aweme.feed.model.Aweme r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils.appendToAdParams(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }

    public static String buildSchema(String str, String str2, boolean z, String str3) throws JSONException {
        SchemaInfo.Host host;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        if (z) {
            host = SchemaInfo.Host.MICROGAME;
        } else {
            host = SchemaInfo.Host.MICROAPP;
        }
        builder.host(host);
        builder.appId(str2);
        if (!TextUtils.isEmpty(str3)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("web_url", str3);
                builder.customField("other_open", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.bdp2", "busc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (str == null) {
            str = "";
        }
        String strDecode = Uri.decode(str);
        if (z) {
            try {
                builder.query(new JSONObject(strDecode));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min2.bdp2", "busc", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else {
            builder.startPage(strDecode);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return null;
        }
        return schemaInfoBuild.toSchema();
    }

    public static String getSearchBrandAdSchema(AwemeRawAd awemeRawAd, String str, String str2, SchemaInfo schemaInfo, Aweme aweme, Map<String, String> map) {
        if (awemeRawAd.getRit() == 40016 && awemeRawAd.getMicroAppUrl() != null && awemeRawAd.getMicroAppUrl().startsWith("sslocal://microapp") && awemeRawAd.pricingType == 2) {
            if (str.equals("result_ad") && schemaInfo.getEnterFromMerge() != null && !schemaInfo.getEnterFromMerge().isEmpty() && !schemaInfo.getEnterFromMerge().equals("UNINITIALIZED_STRING")) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeRawAd.getAdId());
                sb.append("");
                builder.bdpLogField("ad_id", StringBuilderCache.release(sb));
                builder.bdpLogField("cid", awemeRawAd.getCreativeIdStr());
                builder.bdpLogField("is_ad_channel", getAdChannel(aweme));
                builder.bdpLogField("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(awemeRawAd.getLogExtra());
                sb2.append("");
                builder.bdpLogField("log_extra", StringBuilderCache.release(sb2));
                builder.startPageAndQuery(schemaInfo.getStartPagePath(), map);
                return builder.build().toSchema();
            }
            if (str.equals("draw_ad")) {
                SchemaInfo.Builder builder2 = new SchemaInfo.Builder(str2);
                builder2.bdpLogField("entrance_form", "search_card");
                builder2.bdpLogField("enter_from_merge", "general_search");
                builder2.bdpLogField("enter_position", "search_inner_brand_ad");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(awemeRawAd.getAdId());
                sb3.append("");
                builder2.bdpLogField("ad_id", StringBuilderCache.release(sb3));
                builder2.bdpLogField("cid", awemeRawAd.getCreativeIdStr());
                builder2.bdpLogField("is_ad_channel", getAdChannel(aweme));
                builder2.bdpLogField("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(awemeRawAd.getLogExtra());
                sb4.append("");
                builder2.bdpLogField("log_extra", StringBuilderCache.release(sb4));
                builder2.startPageAndQuery(schemaInfo.getStartPagePath(), map);
                return builder2.build().toSchema();
            }
            return null;
        }
        return null;
    }
}
