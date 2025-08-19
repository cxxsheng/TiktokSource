package com.ss.android.ugc.aweme.innerpush.mob;

import O.O;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class InnerPushBizMobUtils {
    public static final InnerPushBizMobUtils INSTANCE = new InnerPushBizMobUtils();
    public static String lastMobKey = "";

    private final String getLandscapeMode() {
        Resources resources;
        Configuration configuration;
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (resources = currentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    private final String getInnerPushEnterFrom() {
        String innerPushEnterFrom;
        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
        if (imMainProxy == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null) {
            innerPushEnterFrom = "others";
        }
        if (Intrinsics.areEqual(innerPushEnterFrom, "others") && PageUtil.INSTANCE.isInLivePlay()) {
            return "live";
        }
        return innerPushEnterFrom;
    }

    public final Map<String, String> getGeneralPushExtraParams(InnerPushContent innerPushContent) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (innerPushContent != null) {
            if (innerPushContent.getExtraStr() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(innerPushContent.getExtraStr());
                    HashMap map = new HashMap();
                    map.put("push_type", jSONObject.optString("push_type"));
                    map.put("chat_type", jSONObject.optString("chat_type"));
                    linkedHashMap.putAll(map);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.mob.inn10", "ggenpusexp", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (Intrinsics.areEqual(innerPushContent.getBusinessType(), "fans_groups")) {
                str = "enter_fans_group";
            } else {
                str = "";
            }
            linkedHashMap.put("im_push_type", str);
            String pushType = innerPushContent.getPushType();
            if (pushType != null) {
                linkedHashMap.put("push_type", pushType);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectExtraType(String str, Map<String, String> map) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                map.put("push_type", jSONObject.optString("push_type"));
                map.put("chat_type", jSONObject.optString("chat_type"));
                map.put("activity_name", jSONObject.optString("activity_name"));
                String strOptString = jSONObject.optString("inner_push_mob");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        HashMap map2 = (HashMap) GsonUtil.fromJson(strOptString, (Class) new HashMap().getClass());
                        Intrinsics.checkNotNull(map2);
                        for (Map.Entry entry : map2.entrySet()) {
                            new StringBuilder();
                            map.put(O.C("inner_push_mob_", (String) entry.getKey()), entry.getValue());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.mob.inn10", "injexty", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.inn.mob.inn10", "injexty", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void logGeneralInnerPush(InnerPushContent innerPushContent, String actionType, String str) {
        InnerPushMessage message;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
        if (innerPushContent != null) {
            innerPushMobParams.setActionType(actionType);
            innerPushMobParams.setExtra(INSTANCE.getGeneralPushExtraParams(innerPushContent));
            innerPushMobParams.setBannerRequestId(str);
            message = innerPushContent.getMessage();
        } else {
            message = null;
        }
        logInnerPush("inner_push", innerPushMobParams, message);
    }

    public final void logInnerPush(String event, InnerPushMobParams innerPushParams, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(innerPushParams, "innerPushParams");
        HashMap map = new HashMap();
        if (innerPushMessage != null) {
            map.put("pitaya_trace_id", innerPushMessage.getPitayaTraceId());
            map.put("group_id", String.valueOf(innerPushMessage.getGroupId()));
            map.put("rule_id", String.valueOf(innerPushMessage.getId()));
            String sourceType = innerPushMessage.getSourceType();
            if (sourceType == null) {
                sourceType = "";
            }
            map.put("message_fetch_type", sourceType);
            INSTANCE.injectExtraType(innerPushMessage.getExtraStr(), map);
        }
        String actionType = innerPushParams.getActionType();
        map.put("action_type", actionType);
        map.put("enter_from", getInnerPushEnterFrom());
        map.put("is_landscape_status", getLandscapeMode());
        map.putAll(innerPushParams.getExtra());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, map, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils", "logInnerPush", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMobParams;Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)V", "0");
        InnerPushLog2.i(InnerPushModuleTag.MOB, O.C("mob: eventName=", event, ",actionType=", actionType), null);
        monitorInnerPushMob(event, innerPushParams, innerPushMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void monitorInnerPushMob(java.lang.String r20, com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams r21, com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r22) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils.monitorInnerPushMob(java.lang.String, com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams, com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage):void");
    }

    public final void reportPushActionText(String text, String actionType, String str, String str2, Long l, String str3) {
        String string;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map = new HashMap();
        map.put("action_text", text);
        map.put("action_type", actionType);
        if (str == null) {
            str = "";
        }
        map.put("group_tag", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("type_tag", str2);
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        map.put("template_id", string);
        if (str3 == null) {
            str3 = "";
        }
        map.put("business_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_action_text", map, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils", "reportPushActionText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "0");
    }
}
