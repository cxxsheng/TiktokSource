package com.ss.android.ugc.aweme.minigame_api.merge;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class MiniGameUtils {
    public static boolean hasFollowedAweme(int i) {
        return i == 1 || i == 2;
    }

    public static boolean isBdpOpenType(int i) {
        return i == 9 || i == 10 || i == 11;
    }

    public static boolean isBdpPreloadType(int i) {
        return i == 9 || i == 10 || i == 11;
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

    public static boolean useLynxContainer(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || awemeRawAd.getAppletType() != 1) {
            return false;
        }
        return true;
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

    public static boolean isAppBrandSchema(String str) {
        if (!isValidSchema(str)) {
            return false;
        }
        return TextUtils.equals(Uri.parse(str).getHost(), "microgame");
    }

    public static boolean isJSONArray(String str) {
        try {
            new JSONArray(str);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.MiniGameUtils", "isjsonar", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isJSONObject(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.MiniGameUtils", "isjsonob", "org/json/JSONException", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.MiniGameUtils", "isnoruri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void tryHandleMiniappNetworkCrash(Context context) {
        String curProcessName = ToolUtils.getCurProcessName(context);
        if (curProcessName != null && curProcessName.contains("minigame") && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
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

    public static String schemaAppendMiniGameEntranceParams(String str, JSONObject jSONObject) {
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builder.bdpLogField(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.MiniGameUtils", "schemaAppendMiniGameEntranceParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild.toSchema();
        }
        return str;
    }

    public static String appendToAdParams(String str, Aweme aweme) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        SchemaInfo schemaInfo;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (schemaInfo = SchemaInfo.parse(str)) == null) {
            return str;
        }
        if (schemaInfo.isGame()) {
            JSONObject query = schemaInfo.getQuery();
            if (query == null) {
                return str;
            }
            JSONObject jSONObjectOptJSONObject = query.optJSONObject("ad_params");
            if (jSONObjectOptJSONObject != null) {
                try {
                    String strOptString = jSONObjectOptJSONObject.optString("appData");
                    String appData = awemeRawAdLIZIZ.getAppData();
                    if (strOptString == null && !TextUtils.isEmpty(appData)) {
                        jSONObjectOptJSONObject.put("appData", appData);
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("pageData");
                    String nativeSiteAdInfo = awemeRawAdLIZIZ.getNativeSiteAdInfo();
                    if (strOptString2 == null && !TextUtils.isEmpty(nativeSiteAdInfo)) {
                        jSONObjectOptJSONObject.put("pageData", nativeSiteAdInfo);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.MiniGameUtils", "aptadp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            builder.query(query);
            return builder.build().toSchema();
        }
        Map<String, String> startPageQuery = schemaInfo.getStartPageQuery();
        if (startPageQuery == null) {
            return str;
        }
        String str2 = startPageQuery.get("ad_params");
        if (isJSONObject(str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString3 = jSONObject.optString("appData");
                String appData2 = awemeRawAdLIZIZ.getAppData();
                if (strOptString3 == null && !TextUtils.isEmpty(appData2)) {
                    jSONObject.put("appData", appData2);
                }
                String strOptString4 = jSONObject.optString("pageData");
                String nativeSiteAdInfo2 = awemeRawAdLIZIZ.getNativeSiteAdInfo();
                if (strOptString4 == null && !TextUtils.isEmpty(nativeSiteAdInfo2)) {
                    jSONObject.put("pageData", nativeSiteAdInfo2);
                }
                startPageQuery.put("ad_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min14.me.MiniGameUtils", "aptadp", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e2);
            }
        }
        SchemaInfo.Builder builder2 = new SchemaInfo.Builder(str);
        builder2.startPageAndQuery(schemaInfo.getStartPagePath(), startPageQuery);
        return builder2.build().toSchema();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.MiniGameUtils", "busc", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min14.me.MiniGameUtils", "busc", "org/json/JSONException", ProfileManager.VERSION);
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
}
