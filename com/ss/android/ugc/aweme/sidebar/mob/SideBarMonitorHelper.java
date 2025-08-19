package com.ss.android.ugc.aweme.sidebar.mob;

import X.C1BQX;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class SideBarMonitorHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String event) throws JSONException {
        String strCurrentShowTab;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", event);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        jSONObject.put("show_page", strCurrentShowTab);
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_pad", str);
        ApmAgent.monitorStatusAndEvent("close_sidebar", 0, jSONObject, null, null);
    }

    public static void LJFF(int i, long j, String extraInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("load_duration", j);
        jSONObject.put("extra_info", extraInfo);
        ApmAgent.monitorStatusAndEvent("sidebar_load_lynx", i, jSONObject, null, null);
    }

    public static void LIZLLL(int i, String event, String extraInfo) throws JSONException {
        String strCurrentShowTab;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", event);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        jSONObject.put("show_page", strCurrentShowTab);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, i);
        jSONObject.put("extra_info", extraInfo);
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_pad", str);
        ApmAgent.monitorStatusAndEvent("enter_sidebar", 0, jSONObject, null, null);
    }

    public static void LJ(int i, String bizId, String routeType, String extraInfo) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("business_id", bizId);
        jSONObject.put("extra_info", extraInfo);
        jSONObject.put("type", routeType);
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_pad", str);
        ApmAgent.monitorStatusAndEvent("schema_router", i, jSONObject, null, null);
    }

    public static void LIZJ(int i, int i2, String businessId, String str, String message) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("business_id", businessId);
        if (str == null) {
            str = "";
        }
        jSONObject.put("item_id", str);
        jSONObject.put("code", i2);
        jSONObject.put("message", message);
        ApmAgent.monitorStatusAndEvent("sidebar_entry_anim_show", i, jSONObject, null, null);
    }

    public static void LJI(int i, int i2, String fromBizId, String cause, String causeBizId) throws JSONException {
        Intrinsics.checkNotNullParameter(fromBizId, "fromBizId");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(causeBizId, "causeBizId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i2);
        jSONObject.put("from_biz", fromBizId);
        jSONObject.put("cause", cause);
        jSONObject.put("cause_biz", causeBizId);
        ApmAgent.monitorStatusAndEvent("sidebar_entry_dot_tips_show", i, jSONObject, null, null);
    }

    public static void LIZ(int i, int i2, String businessId, String componentId, String message) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(message, "message");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status: ");
        sb.append(i);
        sb.append(", businessId: ");
        sb.append(businessId);
        sb.append(", componentId: ");
        sb.append(componentId);
        sb.append(", code: ");
        sb.append(i2);
        sb.append(", message: ");
        sb.append(message);
        c1bqx.LIZLLL("SideBarCaptionShow", StringBuilderCache.release(sb));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("business_id", businessId);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        eventMapBuilderNewBuilder.appendParam("message", message);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_caption_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobCaptionShowStatus", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
