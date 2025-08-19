package com.ss.android.ugc.aweme.innerpush.mob;

import O.O;
import X.C12ZC;
import X.C447300HZd;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.pull.model.PsortPushMessage;
import com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class InnerPushTechMobUtils {
    public static final InnerPushTechMobUtils INSTANCE = new InnerPushTechMobUtils();

    private final void reportPushClickWithPB(InnerPushMessage innerPushMessage) {
        PushBody pushBody = innerPushMessage.getPushBody();
        if (pushBody != null) {
            JSONObject jSONObjectLJFF = C12ZC.LJFF(pushBody.f8107t);
            if (jSONObjectLJFF == null) {
                jSONObjectLJFF = new JSONObject();
            }
            C447300HZd.LIZ.LJIIL(AppContextManager.INSTANCE.getApplicationContext(), pushBody, false, jSONObjectLJFF);
        }
    }

    public final String getInnerPushType(String str) {
        if (str != null) {
            try {
                return new JSONObject(str).optString("push_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.mob.inn11", "ginnpusty", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    private final void reportPushClear(InnerPushMessage innerPushMessage) throws JSONException {
        JSONObject jSONObject;
        if (StringUtilsKt.isNonNullOrEmpty(innerPushMessage.getExtraStr())) {
            jSONObject = new JSONObject(innerPushMessage.getExtraStr()).optJSONObject("ttpush_event_extra");
        } else {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ttpush_event_extra", jSONObject);
        C447300HZd.LIZ.LJI(innerPushMessage.getId(), jSONObject2);
    }

    public final void reportInAppPushArrive(InnerPushMessage innerPushMessage) {
        String strRelease;
        if (innerPushMessage == null || innerPushMessage.getSourceType() == null) {
            return;
        }
        if (StringUtilsKt.isNonNullOrEmpty(innerPushMessage.getBusinessType())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inapp_push/");
            sb.append(innerPushMessage.getBusinessType());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "inapp_push";
        }
        String sourceType = innerPushMessage.getSourceType();
        if (sourceType != null) {
            INSTANCE.reportInAppPushArrive(strRelease, sourceType, innerPushMessage.getBusinessType());
        }
    }

    private final void reportPushClickWithoutPB(InnerPushMessage innerPushMessage) throws JSONException {
        JSONObject jSONObject;
        if (StringUtilsKt.isNonNullOrEmpty(innerPushMessage.getExtraStr())) {
            jSONObject = new JSONObject(innerPushMessage.getExtraStr()).optJSONObject("ttpush_event_extra");
        } else {
            jSONObject = new JSONObject();
        }
        String pitayaTraceId = innerPushMessage.getPitayaTraceId();
        if (pitayaTraceId != null) {
            jSONObject.put("pitaya_trace_id", pitayaTraceId);
        }
        long id = innerPushMessage.getId();
        long groupId = innerPushMessage.getGroupId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(innerPushMessage.getSourceType());
        sb.append('_');
        sb.append(innerPushMessage.getBusinessType());
        reportPushClickWithoutPB(id, groupId, StringBuilderCache.release(sb), jSONObject);
    }

    public final void reportInAppPushArrive(String inAppPushType, String sourceType, String str) {
        Intrinsics.checkNotNullParameter(inAppPushType, "inAppPushType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        reportInAppPush(inAppPushType, sourceType, "arrive", str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006d -> B:39:0x009f). Please report as a decompilation issue!!! */
    public final void reportInAppPushAction(InnerPushMessage innerPushMessage, String actionType, Map<String, String> map) {
        String sourceType;
        String strC;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (innerPushMessage != null && (sourceType = innerPushMessage.getSourceType()) != null) {
            String str = "rinapppusact";
            String businessType = "c.s.a.u.aw.inn.mob.inn11";
            if (!TextUtils.equals(actionType, "click") && !TextUtils.equals(actionType, "click_detail") && !TextUtils.equals(actionType, "click_others")) {
                if (TextUtils.equals(actionType, "slide_up")) {
                    try {
                        if (Intrinsics.areEqual(sourceType, "pull") || Intrinsics.areEqual(sourceType, "push")) {
                            INSTANCE.reportPushClear(innerPushMessage);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.mob.inn11", "rinapppusact", "java/lang/Throwable", ProfileManager.VERSION);
                        InnerPushLog2.e(InnerPushModuleTag.ERROR, "reportInAppPushAction slideUp error", null, th);
                        ExceptionMonitor.INSTANCE.report("onReportPushClick", innerPushMessage.getBusinessType(), th, innerPushMessage.toString());
                    }
                }
            } else {
                try {
                    if (Intrinsics.areEqual(sourceType, "pull")) {
                        INSTANCE.reportPushClickWithoutPB(innerPushMessage);
                        str = str;
                    } else {
                        str = str;
                        if (Intrinsics.areEqual(sourceType, "push")) {
                            INSTANCE.reportPushClickWithPB(innerPushMessage);
                            str = str;
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, businessType, str, "java/lang/Throwable", ProfileManager.VERSION);
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "reportInAppPushAction click error", null, th2);
                    ExceptionMonitor exceptionMonitor = ExceptionMonitor.INSTANCE;
                    businessType = innerPushMessage.getBusinessType();
                    exceptionMonitor.report("onReportPushClick", businessType, th2, innerPushMessage.toString());
                    str = exceptionMonitor;
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(innerPushMessage.getBusinessType())) {
                strC = O.C("inapp_push/", innerPushMessage.getBusinessType());
            } else {
                strC = "inapp_push";
            }
            INSTANCE.reportInAppPush(strC, sourceType, actionType, innerPushMessage.getBusinessType(), map);
        }
    }

    public final void reportInAppPush(final String bannerType, final String actionType, final JSONObject jSONObject, final float f) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils.reportInAppPush.2
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws JSONException {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() throws JSONException {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                String str = bannerType;
                String str2 = actionType;
                jSONObject2.put("banner_type", str);
                jSONObject2.put("action_type", str2);
                if (f == 1.0f || Math.random() < f) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("inapp_push", jSONObject2, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils$reportInAppPush$2", "call", "()V", "0");
                }
            }
        });
    }

    private final void reportPushClickWithoutPB(long j, long j2, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("push_show_type", 1);
        jSONObject2.put("id", j);
        jSONObject2.put("rid64", j);
        jSONObject2.put("group_id_str", String.valueOf(j2));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("sender", 2);
        jSONObject3.put("ttpush_event_extra", jSONObject);
        jSONObject3.put("biz_type", str);
        C447300HZd.LIZ.LJIIL(AppContextManager.INSTANCE.getApplicationContext(), new PushBody(jSONObject2), false, jSONObject3);
    }

    public final void reportInAppPush(String inAppPushType, String sourceType, String actionType, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(inAppPushType, "inAppPushType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map2 = new HashMap();
        map2.put("inapp_push_type", inAppPushType);
        map2.put("source_type", sourceType);
        map2.put("action_type", actionType);
        if (str != null) {
            map2.put("business_type", str);
        }
        if (map != null) {
            map2.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inapp_push", map2, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils", "reportInAppPush", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public final void reportPitayaPull(PsortPushMessage psortPushMessage, String str, String str2, int i, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pitaya_trace_id", str);
        jSONObject.put("pull_success", String.valueOf(i));
        jSONObject.put("client_time", System.currentTimeMillis());
        jSONObject.put("pull_type", "universal_pull");
        jSONObject.put("ext_str", str2);
        jSONObject.put("pull_from", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pitaya_pull", jSONObject, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils", "reportPitayaPull", "(Lcom/ss/android/ugc/aweme/innerpush/pull/model/PsortPushMessage;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
