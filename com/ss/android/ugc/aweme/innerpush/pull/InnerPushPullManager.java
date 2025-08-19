package com.ss.android.ugc.aweme.innerpush.pull;

import X.C1137100faT;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushNativePullSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushPullSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSmartClientInitSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSmartClientSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils;
import com.ss.android.ugc.aweme.innerpush.pull.model.PsortPushMessage;
import com.ss.android.ugc.aweme.innerpush.pull.model.PsortPushResponse;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class InnerPushPullManager {
    public static final InnerPushPullManager INSTANCE = new InnerPushPullManager();
    public static boolean hasPulledWhenColdStart;

    public final boolean hasPulledWhenColdStart() {
        return hasPulledWhenColdStart;
    }

    public final void delayPullRequest() {
        try {
            JsonElement jsonElement = C1137100faT.LIZ().LIZ().get("innerpush_universal_trigger");
            Intrinsics.checkNotNull(jsonElement);
            long jOptLong = FormatExtensionKtKt.toJSONObject(jsonElement).optLong("enable_native_pull", -1L);
            if (jOptLong > 0) {
                Task.delay(jOptLong * 1000).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: com.ss.android.ugc.aweme.innerpush.pull.InnerPushPullManager.delayPullRequest.1
                    @Override // bolts.Continuation
                    public /* bridge */ /* synthetic */ Object then(Task task) {
                        m929then((Task<Void>) task);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: then, reason: collision with other method in class */
                    public final void m929then(Task<Void> task) {
                        InnerPushPullManager.INSTANCE.triggerPullByNative();
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.pul.inn8", "del1pulre", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void triggerPullByNative() {
        if (InnerPushPullSettings.isEnabled() && InnerPushNativePullSettings.isEnabled()) {
            if (hasPulledWhenColdStart) {
                InnerPushLog2.i(InnerPushModuleTag.PULL, "pill: triggerPullByNative failed: has pulled !", null);
                return;
            }
            try {
                String did = AppLog.getDid();
                if (did == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('0');
                    sb.append(System.currentTimeMillis());
                    did = StringBuilderCache.release(sb);
                }
                String strValueOf = String.valueOf(did.hashCode() & UserPublishActiveness.INVALID_VALUE);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trigger_source", "cold_launch");
                jSONObject.put("event_type", "cold_launch");
                jSONObject.put("trace_id", strValueOf);
                hasPulledWhenColdStart = true;
                pullInnerPushMessage(strValueOf, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "native");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.pul.inn8", "tripulbnat", "java/lang/Throwable", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "triggerPullByNative error", null, th);
            }
        }
    }

    public final void initInnerPushPitaya(boolean z) {
        if (z && !InnerPushSmartClientInitSettings.isEnabled()) {
            InnerPushLog2.i(InnerPushModuleTag.PULL, "cannot init pitaya on cold launch stage", null);
            return;
        }
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.PULL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init pitaya cold start = ");
        sb.append(z);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        if (InnerPushSmartClientSettings.isEnabled()) {
            SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
            smartClientManager.registerAttributeProvider("innerpush_universal_trigger", AFLambdaS407S0000000_48.get$arr$(83));
            smartClientManager.registerAttributeProvider("innerpush_universal_trigger_cold_launch", AFLambdaS407S0000000_48.get$arr$(84));
        }
    }

    public final void triggerPull(String str) {
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.PULL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pull: trigger pull pitayaResponse: ");
        sb.append(str);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("action");
            String strOptString2 = jSONObject.optString("pitaya_trace_id");
            String strOptString3 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            boolean zOptBoolean = jSONObject.optBoolean("fake_request", false);
            if (Intrinsics.areEqual("pull", strOptString) && InnerPushPullSettings.isEnabled()) {
                if (Intrinsics.areEqual(jSONObjectOptJSONObject.optString("event_type", ""), "cold_launch")) {
                    hasPulledWhenColdStart = true;
                }
                if (zOptBoolean) {
                    InnerPushLog2.i(innerPushModuleTag, "pull: this is a fake trigger", null);
                } else {
                    pullInnerPushMessage(strOptString2, strOptString3, "pitaya");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.pul.inn8", "tripul", "java/lang/Throwable", ProfileManager.VERSION);
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "triggerPull error", null, th);
        }
    }

    private final InnerPushMessage convert(PsortPushMessage psortPushMessage, String str) {
        InnerPushMessage innerPushMessage = new InnerPushMessage();
        innerPushMessage.setBusinessType(psortPushMessage.getBusinessType());
        innerPushMessage.setPushShowType(psortPushMessage.getPushShowType());
        innerPushMessage.setId(psortPushMessage.getId());
        innerPushMessage.setTitle(psortPushMessage.getTitle());
        innerPushMessage.setText(psortPushMessage.getText());
        innerPushMessage.setOpenUrl(psortPushMessage.getOpenUrl());
        innerPushMessage.setImageUrl(psortPushMessage.getImageUrl());
        innerPushMessage.setGroupId(psortPushMessage.getGroupId());
        innerPushMessage.setExtraStr(psortPushMessage.getExtraStr());
        innerPushMessage.setPitayaTraceId(str);
        if (!TextUtils.isEmpty(innerPushMessage.getExtraStr())) {
            try {
                String extraStr = innerPushMessage.getExtraStr();
                Intrinsics.checkNotNull(extraStr);
                JSONObject jSONObject = new JSONObject(extraStr);
                innerPushMessage.setTemplateTag(jSONObject.optString("template_tag"));
                innerPushMessage.setTemplateId(Long.valueOf(jSONObject.optLong("template_id")));
                innerPushMessage.setTemplateInfo((InnerPushTemplateInfo) GsonUtil.fromJson(jSONObject.optString("inner_push"), InnerPushTemplateInfo.class));
                return innerPushMessage;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.pul.inn8", "con1", "java/lang/Exception", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "parse pitaya pull template info failed", null, null);
            }
        }
        return innerPushMessage;
    }

    public final void pullInnerPushMessage(final String str, final String str2, final String str3) {
        Task<PsortPushResponse> taskPullMessage;
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.PULL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pull: pitayaTraceId: ");
        sb.append(str);
        sb.append(" pitayaExtra: ");
        sb.append(str2);
        sb.append(" pullFrom: ");
        sb.append(str3);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        if (AccountProxyService.userService().isLogin() && (taskPullMessage = PsortPushApiHelper.INSTANCE.pullMessage("pull", str2)) != null) {
            taskPullMessage.continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.innerpush.pull.InnerPushPullManager.pullInnerPushMessage.1
                @Override // bolts.Continuation
                public /* bridge */ /* synthetic */ Object then(Task task) throws JSONException {
                    m930then((Task<PsortPushResponse>) task);
                    return Unit.INSTANCE;
                }

                /* renamed from: then, reason: collision with other method in class */
                public final void m930then(Task<PsortPushResponse> task) throws JSONException {
                    InnerPushPullManager innerPushPullManager = InnerPushPullManager.INSTANCE;
                    Intrinsics.checkNotNull(task);
                    innerPushPullManager.onPullMessage(task, str, str2, str3);
                }
            });
        }
    }

    public final void onPullMessage(Task<PsortPushResponse> task, String str, String str2, String str3) throws JSONException {
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPull] onPullMessage task: ");
        sb.append(task);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        int i = 3;
        PsortPushMessage psortPushMessage = null;
        if (!task.isCompleted()) {
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "pull: onPullMessage task meet error!", null, null);
            InnerPushTechMobUtils.INSTANCE.reportPitayaPull(null, str, str2, 3, str3);
            return;
        }
        Exception error = task.getError();
        if (error != null) {
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "onPullMessage error", null, error);
            if (task.getResult() == null) {
                i = 1;
            }
        }
        PsortPushResponse result = task.getResult();
        if (result != null) {
            InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.PULL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pull: onPullMessage response: ");
            sb2.append(result);
            InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb2), null);
            PsortPushMessage data = result.getData();
            if (data != null) {
                final InnerPushMessage innerPushMessageConvert = INSTANCE.convert(data, str);
                innerPushMessageConvert.setSourceType("pull");
                Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.pull.InnerPushPullManager$onPullMessage$2$1$1
                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        call();
                        return Unit.INSTANCE;
                    }

                    @Override // java.util.concurrent.Callable
                    public final void call() {
                        InnerPushManager.INSTANCE.onGetInnerPushMessage(innerPushMessageConvert);
                    }
                }, Task.UI_THREAD_EXECUTOR);
                i = 0;
                psortPushMessage = data;
            }
        }
        InnerPushTechMobUtils.INSTANCE.reportPitayaPull(psortPushMessage, str, str2, i, str3);
    }
}
