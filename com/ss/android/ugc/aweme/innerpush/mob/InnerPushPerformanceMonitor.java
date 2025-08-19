package com.ss.android.ugc.aweme.innerpush.mob;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushPerformanceSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.tools.BannerViewVisibleDetector;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class InnerPushPerformanceMonitor {
    public static long currentPushShowTime;
    public static WeakReference<InnerPushRequest> currentShowRequest;
    public static boolean hasReportAction;
    public static long lastPushShowTime;
    public static long requestStartTime;
    public static int showCount;
    public static final InnerPushPerformanceMonitor INSTANCE = new InnerPushPerformanceMonitor();
    public static final Map<String, Long> arriveTimeMap = new ConcurrentHashMap();
    public static final Map<String, Long> triggerTimeMap = new ConcurrentHashMap();
    public static int currentIsCovered = BannerViewVisibleDetector.CoverResult.INITIAL.getValue();
    public static final Map<String, Map<String, String>> mobMap = new ConcurrentHashMap();

    public final void reportPushRequestBegin() {
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        requestStartTime = System.currentTimeMillis();
    }

    private final String currentPageName() {
        Activity topActivity = ActivityStack.getTopActivity();
        Activity mainActivity = ActivityStack.getMainActivity();
        String strCurrentShowTab = null;
        if (mainActivity != null && Intrinsics.areEqual(topActivity, mainActivity) && (mainActivity instanceof FragmentActivity)) {
            String strSc = TabChangeServiceImpl.LIZJ().LIZ((FragmentActivity) mainActivity).sc();
            if (Intrinsics.areEqual(strSc, "HOME")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HOME:");
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab();
                }
                sb.append(strCurrentShowTab);
                return StringBuilderCache.release(sb);
            }
            return strSc;
        }
        if (topActivity == null) {
            return "null_top_activity";
        }
        String localClassName = topActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) ".", false, 2, (Object) null)) {
            return StringsKt__StringsKt.substringAfterLast$default(localClassName, ".", (String) null, 2, (Object) null);
        }
        return localClassName;
    }

    private final Map<String, String> getCurrentParamMap(String str) {
        Map<String, Map<String, String>> map = mobMap;
        if (!map.containsKey(str)) {
            map.put(str, new HashMap());
        }
        Map<String, String> map2 = map.get(str);
        Intrinsics.checkNotNull(map2);
        return map2;
    }

    private final String obtainIdFromRequest(InnerPushRequest innerPushRequest) {
        Long lValueOf;
        if (innerPushRequest.getInnerPushMessage() != null) {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage != null) {
                lValueOf = Long.valueOf(innerPushMessage.getId());
            } else {
                lValueOf = null;
            }
            return String.valueOf(lValueOf);
        }
        return innerPushRequest.getId();
    }

    public final void reportPushAnimEnd(BannerViewVisibleDetector.CoverResult coverResult) {
        Intrinsics.checkNotNullParameter(coverResult, "coverResult");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        currentIsCovered = coverResult.getValue();
    }

    public final void reportPushShowBegin(InnerPushRequest innerPushRequest) {
        if (!InnerPushPerformanceSettings.isEnabled() || innerPushRequest == null) {
            return;
        }
        innerPushRequest.getMobMap().put("stage_show_push", Long.valueOf(System.currentTimeMillis()));
    }

    public final void reportPushShowStep1(InnerPushRequest innerPushRequest) {
        if (!InnerPushPerformanceSettings.isEnabled() || innerPushRequest == null) {
            return;
        }
        innerPushRequest.getMobMap().put("parent_config_duration", Long.valueOf(System.currentTimeMillis()));
    }

    public final void reportPushUserActionStart(InnerPushRequest innerPushRequest) {
        if (!InnerPushPerformanceSettings.isEnabled() || innerPushRequest == null) {
            return;
        }
        currentPushShowTime = System.currentTimeMillis();
        currentShowRequest = new WeakReference<>(innerPushRequest);
        currentIsCovered = BannerViewVisibleDetector.CoverResult.INITIAL.getValue();
    }

    private final long checkModifyArriveTime(String str) {
        Map<String, Long> map = arriveTimeMap;
        if (map.get(str) == null) {
            map.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        Long l = map.get(str);
        if (l != null) {
            return l.longValue();
        }
        return System.currentTimeMillis();
    }

    public final void reportPushArrive(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String strValueOf = String.valueOf(message.getId());
        arriveTimeMap.put(strValueOf, Long.valueOf(System.currentTimeMillis()));
        getCurrentParamMap(strValueOf).put("arrive_page", currentPageName());
    }

    public final void reportPushRequestEnd(InnerPushRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        Map<String, String> currentParamMap = getCurrentParamMap(obtainIdFromRequest(request));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (requestStartTime == 0) {
            requestStartTime = jCurrentTimeMillis;
        }
        currentParamMap.put("stage_build_request", String.valueOf(jCurrentTimeMillis - requestStartTime));
    }

    public final void reportTriggerRequestBegin(InnerPushRequest innerPushRequest) {
        if (!InnerPushPerformanceSettings.isEnabled() || innerPushRequest == null) {
            return;
        }
        String strObtainIdFromRequest = obtainIdFromRequest(innerPushRequest);
        Map<String, Long> map = triggerTimeMap;
        if (map.containsKey(strObtainIdFromRequest)) {
            return;
        }
        map.put(strObtainIdFromRequest, Long.valueOf(System.currentTimeMillis()));
    }

    public final void reportPushArrive(InnerPushRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String id = request.getId();
        arriveTimeMap.put(id, Long.valueOf(System.currentTimeMillis()));
        getCurrentParamMap(id).put("arrive_page", currentPageName());
    }

    public final void reportPushShowEnd(InnerPushRequest innerPushRequest) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        String str;
        if (!InnerPushPerformanceSettings.isEnabled() || innerPushRequest == null) {
            return;
        }
        String strObtainIdFromRequest = obtainIdFromRequest(innerPushRequest);
        Map<String, String> currentParamMap = getCurrentParamMap(strObtainIdFromRequest);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = innerPushRequest.getMobMap().get("stage_show_push");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        Long l2 = innerPushRequest.getMobMap().get("parent_config_duration");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = jLongValue;
        }
        Long l3 = innerPushRequest.getMobMap().get("child_config_duration");
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = jLongValue2;
        }
        long j = jLongValue2 - jLongValue;
        long j2 = jLongValue3 - jLongValue2;
        long j3 = jCurrentTimeMillis - jLongValue3;
        currentParamMap.put("stage_show_push", String.valueOf(jCurrentTimeMillis - jLongValue));
        if (!innerPushRequest.getMobMap().containsKey("parent_config_duration")) {
            str = "replace";
        } else {
            str = "new";
        }
        currentParamMap.put("show_type", str);
        if (lastPushShowTime == 0) {
            lastPushShowTime = jCurrentTimeMillis;
        }
        long j4 = jCurrentTimeMillis - lastPushShowTime;
        currentParamMap.put("retry_count", String.valueOf(innerPushRequest.getTryDisplayCount()));
        currentParamMap.put("parent_config_duration", String.valueOf(j));
        currentParamMap.put("child_config_duration", String.valueOf(j2));
        currentParamMap.put("banner_config_duration", String.valueOf(j3));
        currentParamMap.put("last_show_gap", String.valueOf(j4));
        int i = showCount + 1;
        showCount = i;
        currentParamMap.put("show_count", String.valueOf(i));
        lastPushShowTime = jCurrentTimeMillis;
        triggerTimeMap.remove(strObtainIdFromRequest);
        hasReportAction = false;
    }

    public final void reportPushShowStep2(InnerPushRequest innerPushRequest, boolean z) {
        if (!InnerPushPerformanceSettings.isEnabled() || innerPushRequest == null) {
            return;
        }
        innerPushRequest.getMobMap().put("child_config_duration", Long.valueOf(System.currentTimeMillis()));
        getCurrentParamMap(obtainIdFromRequest(innerPushRequest)).put("view_from_nita", String.valueOf(z));
    }

    private final void appendGeneralMob(Map<String, String> map, InnerPushRequest innerPushRequest) {
        String sourceType;
        map.put("id", obtainIdFromRequest(innerPushRequest));
        map.put("business_type", innerPushRequest.getBannerType());
        if (innerPushRequest.getInnerPushMessage() == null) {
            sourceType = "client";
        } else {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage == null || (sourceType = innerPushMessage.getSourceType()) == null) {
                sourceType = "push";
            }
        }
        map.put("source", sourceType);
        map.put("group_tag", innerPushRequest.getImcGroup());
        map.put("type_tag", innerPushRequest.getImcType());
        map.put("template_id", String.valueOf(innerPushRequest.getImcTemplateID()));
        map.put("deal_page", currentPageName());
    }

    private final void appendGeneralMob(Map<String, String> map, InnerPushMessage innerPushMessage) {
        String groupTag;
        String typeTag;
        map.put("id", String.valueOf(innerPushMessage.getId()));
        String businessType = innerPushMessage.getBusinessType();
        String str = "";
        if (businessType == null) {
            businessType = "";
        }
        map.put("business_type", businessType);
        String sourceType = innerPushMessage.getSourceType();
        if (sourceType == null) {
            sourceType = "";
        }
        map.put("source", sourceType);
        InnerPushTemplateInfo templateInfo = innerPushMessage.getTemplateInfo();
        if (templateInfo == null || (groupTag = templateInfo.getGroupTag()) == null) {
            groupTag = "";
        }
        map.put("group_tag", groupTag);
        InnerPushTemplateInfo templateInfo2 = innerPushMessage.getTemplateInfo();
        if (templateInfo2 != null && (typeTag = templateInfo2.getTypeTag()) != null) {
            str = typeTag;
        }
        map.put("type_tag", str);
        map.put("template_id", String.valueOf(innerPushMessage.getTemplateId()));
        map.put("deal_page", currentPageName());
    }

    public final void reportPushUserAction(String actionType, String str) {
        WeakReference<InnerPushRequest> weakReference;
        InnerPushRequest innerPushRequest;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (InnerPushPerformanceSettings.isEnabled() && !TextUtils.equals(actionType, "show") && !hasReportAction && (weakReference = currentShowRequest) != null && (innerPushRequest = weakReference.get()) != null) {
            InnerPushPerformanceMonitor innerPushPerformanceMonitor = INSTANCE;
            String strObtainIdFromRequest = innerPushPerformanceMonitor.obtainIdFromRequest(innerPushRequest);
            Map<String, String> currentParamMap = innerPushPerformanceMonitor.getCurrentParamMap(strObtainIdFromRequest);
            innerPushPerformanceMonitor.appendGeneralMob(currentParamMap, innerPushRequest);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - currentPushShowTime;
            currentParamMap.put("stage_user_action", String.valueOf(j));
            currentParamMap.put("until_duration", String.valueOf((jCurrentTimeMillis - innerPushPerformanceMonitor.checkModifyArriveTime(strObtainIdFromRequest)) - j));
            currentParamMap.put("retry_count", String.valueOf(innerPushRequest.getTryDisplayCount()));
            currentParamMap.put("action_type", actionType);
            currentParamMap.put("end_stage", "stage_user_action");
            currentParamMap.put("is_covered", String.valueOf(currentIsCovered));
            if (str != null) {
                currentParamMap.put(MiPushCommandMessage.KEY_REASON, str);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_performance", currentParamMap, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "reportPushUserAction", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            mobMap.remove(strObtainIdFromRequest);
            triggerTimeMap.remove(strObtainIdFromRequest);
            arriveTimeMap.remove(strObtainIdFromRequest);
            hasReportAction = true;
        }
    }

    public final void reportPushPostRequest(InnerPushRequest request, long j, CheckResult checkResult) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String strObtainIdFromRequest = obtainIdFromRequest(request);
        Map<String, String> currentParamMap = getCurrentParamMap(strObtainIdFromRequest);
        long jCurrentTimeMillis = System.currentTimeMillis();
        currentParamMap.put("stage_enqueue_request", String.valueOf(jCurrentTimeMillis - j));
        if (!checkResult.getPass()) {
            appendGeneralMob(currentParamMap, request);
            currentParamMap.put("until_duration", String.valueOf(jCurrentTimeMillis - checkModifyArriveTime(strObtainIdFromRequest)));
            currentParamMap.put("should_discard", ProfileManager.VERSION);
            currentParamMap.put(MiPushCommandMessage.KEY_REASON, checkResult.getReason());
            currentParamMap.put("end_stage", "stage_enqueue_request");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_performance", currentParamMap, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "reportPushPostRequest", "(Lcom/ss/android/ugc/aweme/innerpush/api/request/InnerPushRequest;JLcom/ss/android/ugc/aweme/innerpush/api/model/CheckResult;)V", "0");
            mobMap.remove(strObtainIdFromRequest);
            arriveTimeMap.remove(strObtainIdFromRequest);
        }
    }

    public final void reportPushPreRequest(InnerPushMessage message, long j, CheckResult checkResult) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String strValueOf = String.valueOf(message.getId());
        Map<String, String> currentParamMap = getCurrentParamMap(strValueOf);
        long jCurrentTimeMillis = System.currentTimeMillis();
        currentParamMap.put("stage_pre_request", String.valueOf(jCurrentTimeMillis - j));
        if (!checkResult.getPass()) {
            appendGeneralMob(currentParamMap, message);
            currentParamMap.put("until_duration", String.valueOf(jCurrentTimeMillis - checkModifyArriveTime(strValueOf)));
            currentParamMap.put("should_discard", ProfileManager.VERSION);
            currentParamMap.put(MiPushCommandMessage.KEY_REASON, checkResult.getReason());
            currentParamMap.put("end_stage", "stage_pre_request");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_performance", currentParamMap, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "reportPushPreRequest", "(Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;JLcom/ss/android/ugc/aweme/innerpush/api/model/CheckResult;)V", "0");
            mobMap.remove(strValueOf);
            arriveTimeMap.remove(strValueOf);
        }
    }

    public final void reportTriggerRequestYes(InnerPushRequest request, int i, String reason) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String strObtainIdFromRequest = obtainIdFromRequest(request);
        Map<String, String> currentParamMap = getCurrentParamMap(strObtainIdFromRequest);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = triggerTimeMap;
        Long l = map.get(strObtainIdFromRequest);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        currentParamMap.put("stage_trigger_request", String.valueOf(jCurrentTimeMillis - jLongValue));
        currentParamMap.put("trigger_result", "query_yes");
        currentParamMap.put("queue_pending_size", String.valueOf(i));
        currentParamMap.put("retry_count", String.valueOf(request.getTryDisplayCount()));
        currentParamMap.put(MiPushCommandMessage.KEY_REASON, reason);
        map.remove(strObtainIdFromRequest);
    }

    public final void reportTriggerRequestAbandon(InnerPushRequest request, int i, String reason) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String strObtainIdFromRequest = obtainIdFromRequest(request);
        Map<String, String> currentParamMap = getCurrentParamMap(strObtainIdFromRequest);
        appendGeneralMob(currentParamMap, request);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = triggerTimeMap;
        Long l = map.get(strObtainIdFromRequest);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        long j = jCurrentTimeMillis - jLongValue;
        long jCheckModifyArriveTime = jCurrentTimeMillis - checkModifyArriveTime(strObtainIdFromRequest);
        currentParamMap.put("stage_trigger_request", String.valueOf(j));
        currentParamMap.put("trigger_result", "query_abandon");
        currentParamMap.put("until_duration", String.valueOf(jCheckModifyArriveTime));
        currentParamMap.put("queue_pending_size", String.valueOf(i));
        currentParamMap.put("retry_count", String.valueOf(request.getTryDisplayCount()));
        currentParamMap.put(MiPushCommandMessage.KEY_REASON, reason);
        currentParamMap.put("end_stage", "stage_trigger_request");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_performance", currentParamMap, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "reportTriggerRequestAbandon", "(Lcom/ss/android/ugc/aweme/innerpush/api/request/InnerPushRequest;ILjava/lang/String;)V", "0");
        mobMap.remove(strObtainIdFromRequest);
        map.remove(strObtainIdFromRequest);
        arriveTimeMap.remove(strObtainIdFromRequest);
    }

    public final void reportImChatPushPerformance(Message message, String stage, long j, CheckResult checkResult, InnerPushMessage innerPushMessage) {
        String groupTag;
        String typeTag;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (!InnerPushPerformanceSettings.isEnabled()) {
            return;
        }
        String strValueOf = String.valueOf(message.getMsgId());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(stage, "arrive")) {
            arriveTimeMap.put(strValueOf, Long.valueOf(jCurrentTimeMillis));
            getCurrentParamMap(strValueOf).put("arrive_page", currentPageName());
            return;
        }
        Map<String, String> currentParamMap = getCurrentParamMap(strValueOf);
        currentParamMap.put(stage, String.valueOf(j));
        if (checkResult == null || checkResult.getPass()) {
            return;
        }
        currentParamMap.put("business_type", "im_banner_id");
        currentParamMap.put("source", "client");
        currentParamMap.put("deal_page", currentPageName());
        if (innerPushMessage != null) {
            InnerPushTemplateInfo templateInfo = innerPushMessage.getTemplateInfo();
            String str = "";
            if (templateInfo == null || (groupTag = templateInfo.getGroupTag()) == null) {
                groupTag = "";
            }
            currentParamMap.put("group_tag", groupTag);
            InnerPushTemplateInfo templateInfo2 = innerPushMessage.getTemplateInfo();
            if (templateInfo2 != null && (typeTag = templateInfo2.getTypeTag()) != null) {
                str = typeTag;
            }
            currentParamMap.put("type_tag", str);
            currentParamMap.put("template_id", String.valueOf(innerPushMessage.getTemplateId()));
        }
        currentParamMap.put("should_discard", ProfileManager.VERSION);
        currentParamMap.put("until_duration", String.valueOf(jCurrentTimeMillis - checkModifyArriveTime(strValueOf)));
        currentParamMap.put(MiPushCommandMessage.KEY_REASON, checkResult.getReason());
        currentParamMap.put("end_stage", stage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_performance", currentParamMap, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor", "reportImChatPushPerformance", "(Lcom/bytedance/im/core/model/Message;Ljava/lang/String;JLcom/ss/android/ugc/aweme/innerpush/api/model/CheckResult;Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)V", "0");
        mobMap.remove(strValueOf);
        arriveTimeMap.remove(strValueOf);
    }
}
