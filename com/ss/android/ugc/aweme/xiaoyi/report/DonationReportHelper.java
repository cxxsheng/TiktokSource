package com.ss.android.ugc.aweme.xiaoyi.report;

import O.O;
import X.InterfaceC463880I0x;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hms.kit.awareness.donate.message.Content;
import com.huawei.hms.kit.awareness.donate.message.ContentData;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DonationReportHelper {
    public static String LIZ = "";

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static String LIZ(ContentData contentData) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        Object obj = contentData.getPayload().get("faFormInfo");
        if (!(obj instanceof JSONObject) || (jSONObject = (JSONObject) obj) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("formParams")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("donation_timing");
    }

    public static String LIZIZ(ContentData contentData) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String strOptString = null;
        try {
            Object obj = contentData.getPayload().get("faFormInfo");
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("formParams");
            } else {
                jSONObjectOptJSONObject = null;
            }
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            strOptString = jSONObjectOptJSONObject.optString("contributionId");
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.rep1.don3", "parseDonationID", "java/lang/Exception", ProfileManager.VERSION);
            LJFF(O.C("parseDonationID error:", e.getMessage()));
            return strOptString;
        }
    }

    public static void LIZJ(String eventName, Map map) throws JSONException {
        String jSONString;
        JSONObject jSONObject;
        String jSONString2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String str = "null";
        if (ToolUtils.LJJIIZ(applicationContext)) {
            if (map != null) {
                jSONObject = new JSONObject(map);
            } else {
                jSONObject = null;
            }
            PushLog.onEventV3(applicationContext, eventName, jSONObject);
            if (map != null && (jSONString2 = FormatExtensionKtKt.toJSONString(map)) != null) {
                str = jSONString2;
            }
            LJFF(O.C("RealReportEventUsing PushLog.onEventV3: eventName = ", eventName, ", data = ", str));
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) map, "com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper", "com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper", "realReportEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        if (map != null && (jSONString = FormatExtensionKtKt.toJSONString(map)) != null) {
            str = jSONString;
        }
        LJFF(O.C("RealReportEventUsing MobClickHelper.onEventV3: eventName = ", eventName, ", data = ", str));
    }

    public static void LIZLLL(Content content, List list, InterfaceC463880I0x interfaceC463880I0x) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            Intrinsics.checkNotNullExpressionValue(content.getContentData(), "getContentData(...)");
            if (!r1.isEmpty()) {
                ContentData contentData = content.getContentData().get(0);
                Intrinsics.checkNotNullExpressionValue(contentData, "get(...)");
                strLIZIZ = LIZIZ(contentData);
            } else {
                strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            LJ(content, list, strLIZIZ);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DonationReportHelper$reportDonation$1(content, interfaceC463880I0x, strLIZIZ, null), 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.rep1.don3", "rdon", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report donation error:");
            sb.append(e.getMessage());
            LJFF(StringBuilderCache.release(sb));
        }
    }

    public static void LJ(Content content, List list, String str) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("result", "success");
        if (str == null) {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap.put("contribution_id", str);
        ContentData contentData = content.getContentData().get(0);
        Intrinsics.checkNotNullExpressionValue(contentData, "get(...)");
        String strLIZ = LIZ(contentData);
        LIZ = strLIZ;
        if (strLIZ == null) {
            strLIZ = "";
        }
        linkedHashMap.put("donation_timing", strLIZ);
        linkedHashMap.put("user_touch", "user_touch");
        if (list == null) {
            linkedHashMap.put("content_type", GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            linkedHashMap.put("content_type", GsonUtil.toJson(list));
        }
        LIZJ("huawei_xiaoyi_suggestion_donation", linkedHashMap);
    }
}
