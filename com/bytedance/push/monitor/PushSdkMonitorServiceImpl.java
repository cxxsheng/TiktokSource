package com.bytedance.push.monitor;

import O.O;
import X.C0HAY;
import X.C0HBG;
import X.C0HCM;
import X.C0HTK;
import X.C0HZ3;
import X.C0HZA;
import X.C440770HAa;
import X.C443770HLo;
import X.C446250HVc;
import X.C446300HVh;
import X.C446320HVj;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.proxy.ActivityThreadHooker;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.push.settings.PushOnlineSettings$$SettingImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushSdkMonitorServiceImpl extends BaseJson implements IPushSdkMonitorService, Observer {
    public Context mContext;
    public volatile C446300HVh mPushMonitorSettingsModel;
    public final String TAG = "PushSdkMonitorServiceImpl";
    public final Object mSettingsModelLock = "settings_model_lock";
    public final AtomicBoolean mHasReportDauEvent = new AtomicBoolean(false);
    public Boolean mCurIsDau = null;
    public Boolean mCurIsTransmit = null;

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public boolean curIsDau() {
        Boolean bool = this.mCurIsDau;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public boolean curIsTransmit() {
        Boolean bool = this.mCurIsTransmit;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    private void onDauEvent() {
        if (this.mHasReportDauEvent.getAndSet(true)) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "has reported dau,do nothing");
        } else {
            this.mCurIsDau = Boolean.TRUE;
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HVi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.initPushMonitorSettingsModel();
                    if (!this.a.mPushMonitorSettingsModel.e) {
                        C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableDauMonitor is false,not monitor dau");
                    } else {
                        this.a.monitorEvent("push_monitor_dau", null, null, null);
                    }
                }
            });
        }
    }

    public void initPushMonitorSettingsModel() {
        if (this.mPushMonitorSettingsModel == null) {
            synchronized (this.mSettingsModelLock) {
                if (this.mPushMonitorSettingsModel == null) {
                    Application application = C0HAY.LIZ;
                    this.mContext = application;
                    if (ToolUtils.LJJIIZ(application)) {
                        this.mPushMonitorSettingsModel = new PushOnlineSettings$$SettingImpl(new C0HCM(this.mContext, "push_multi_process_config")).LJJLJLI();
                    } else {
                        this.mPushMonitorSettingsModel = ((PushOnlineSettings) C0HTK.LIZ(this.mContext, PushOnlineSettings.class)).LJJLJLI();
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onTransmitStrategyRequest() throws JSONException {
        String strValueOf;
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.f) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableNetworkRequestMonitor is false,not monitor network request result");
            return;
        }
        if (!curIsDau()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("dau");
            this.mCurIsDau = Boolean.valueOf(Boolean.parseBoolean(CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "active_source_method", arrayList)));
        }
        if (!curIsTransmit()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("transmit");
            this.mCurIsTransmit = Boolean.valueOf(Boolean.parseBoolean(CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "active_source_method", arrayList2)));
        }
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        Boolean bool = this.mCurIsDau;
        String strValueOf2 = "unknown";
        if (bool == null) {
            strValueOf = "unknown";
        } else {
            strValueOf = String.valueOf(bool);
        }
        add(jSONObject, "cur_is_dau", strValueOf);
        Boolean bool2 = this.mCurIsTransmit;
        if (bool2 != null) {
            strValueOf2 = String.valueOf(bool2);
        }
        add(jSONObject, "cur_is_transmit", strValueOf2);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        monitorEvent("push_monitor_transmit_strategy_request", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void initOnApplication(Context context) {
        startSdkMonitor(context);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onActivityDepthsDeviceStatus(JSONObject jSONObject) throws JSONException {
        monitorEvent("push_monitor_activity_depths_device_status", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onMessageArrive(long j) throws JSONException {
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.b) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableMessageShowMonitor is false,not monitor message [arrive] and message show");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "msg_id", j);
        add(jSONObject, "process", ToolUtils.LJIIJ(C0HAY.LIZ));
        monitorEvent("push_monitor_message_arrive", jSONObject, null, null);
    }

    private void startSdkMonitor(Context context) {
        if (C446250HVc.h == null) {
            synchronized (C446250HVc.class) {
                if (C446250HVc.h == null) {
                    C446250HVc.h = new C446250HVc();
                }
            }
        }
        C446250HVc c446250HVc = C446250HVc.h;
        c446250HVc.getClass();
        C0HZA.LIZIZ("ProcessStartMonitor", "[startMonitor]");
        if (c446250HVc.c == 0) {
            c446250HVc.c = System.currentTimeMillis();
        }
        c446250HVc.b.sendEmptyMessageDelayed(4141031, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        C0HBG.LIZ().addObserver(c446250HVc);
        ActivityThreadHooker.getInstance().addMethodInvokeProxy(c446250HVc);
        if (ToolUtils.LJJIFFI(context)) {
            if (!C0HBG.LIZLLL()) {
                onDauEvent();
            } else {
                C0HBG.LIZ().addObserver(this);
            }
        }
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onBadgeOperateSuccess(int i, Integer num) throws JSONException {
        onBadgeShowResult(i, num, true, "success");
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            onDauEvent();
            C0HBG.LIZ().deleteObserver(this);
        }
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onInvalidMrDepths(Context context, List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "preferred_features", String.valueOf(list));
        add(jSONObject, "process", ToolUtils.LJIIJ(context));
        monitorEvent("push_monitor_invalid_mr_depths", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onMessageShow(long j, long j2) throws JSONException {
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.b) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableMessageShowMonitor is false,not monitor message arrive and message [show]");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "msg_id", j);
        add(jSONObject, "process", ToolUtils.LJIIJ(C0HAY.LIZ));
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "show_time_cost", System.currentTimeMillis() - j2);
        monitorEvent("push_monitor_message_show", jSONObject, jSONObject2, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onTokenRetry(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "push_type", i);
        add(jSONObject, "retry_reason", str);
        add(jSONObject, "is_new_user", C0HZ3.LJIJJLI.LIZJ().LJJIIJZLJL);
        monitorEvent("bdpush_retry_token_register", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onBadgeOperateFailed(int i, Integer num, String str) throws JSONException {
        onBadgeShowResult(i, num, false, str);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onActivityStartReturnValue(String str, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "target_pkg", str);
        add(jSONObject2, "target_activity", jSONObject);
        add(jSONObject2, "return_value", i);
        monitorEvent("push_monitor_activity_start_return_value", jSONObject2, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onKeepAliveFrom(String str, String str2, int i) throws JSONException {
        this.mCurIsTransmit = Boolean.TRUE;
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.i) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableKeepAliveFromMonitor is false,not monitor keep_alive result");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        add(jSONObject, "partner", str);
        add(jSONObject, "method", str2);
        add(jSONObject, "api_strategy", i);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        monitorEvent("push_monitor_transmit_keep_alive_from", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onContentRequest(String str, int i, int i2) throws JSONException {
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.h) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableContentRequestMonitor is false,not monitor content request result");
            return;
        }
        str.getClass();
        if (!str.equals("post_compose")) {
            if (str.equals("get_compose")) {
                if ((i & 256) != 256) {
                    onContentRequestInternal(str, "badge", i, i2);
                }
                if ((i & 4096) != 4096) {
                    onContentRequestInternal(str, "local_push", i, i2);
                    return;
                }
                return;
            }
            return;
        }
        if ((i & 256) == 256 || (i & 1) == 1) {
            onContentRequestInternal(str, "badge", i, i2);
        }
        if ((i & 4096) != 4096 && (i & 16) != 16) {
            return;
        }
        onContentRequestInternal(str, "local_push", i, i2);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onContentShow(String str, String str2, int i) throws JSONException {
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.g) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableContentShowMonitor is false,not monitor network request result");
            return;
        }
        int iLLIIII = ((PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class)).LLIIII();
        str.getClass();
        if (!str.equals("post_compose")) {
            if (str.equals("get_compose")) {
                if (TextUtils.equals(str2, "badge")) {
                    if ((iLLIIII & 256) != 256) {
                        onContentShowInternal(str, "badge", iLLIIII, i);
                        return;
                    }
                    return;
                } else {
                    if (!TextUtils.equals(str2, "local_push") || (iLLIIII & 4096) == 4096) {
                        return;
                    }
                    onContentShowInternal(str, "local_push", iLLIIII, i);
                    return;
                }
            }
            return;
        }
        if (TextUtils.equals(str2, "badge")) {
            if ((iLLIIII & 256) != 256) {
                return;
            }
            onContentShowInternal(str, "badge", iLLIIII, i);
        } else {
            if (!TextUtils.equals(str2, "local_push") || (iLLIIII & 4096) != 4096) {
                return;
            }
            onContentShowInternal(str, "local_push", iLLIIII, i);
        }
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onTokenRetryResult(int i, boolean z, String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onTokenRetryResult]pushType:");
        sb.append(i);
        sb.append(" result:");
        sb.append(z);
        sb.append(" retryReason:");
        sb.append(str);
        C0HZA.LIZIZ("PushSdkMonitorServiceImpl", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "push_type", i);
        add(jSONObject, "result", z);
        add(jSONObject, "retry_reason", str);
        add(jSONObject, "is_new_user", C0HZ3.LJIJJLI.LIZJ().LJJIIJZLJL);
        monitorEvent("bdpush_retry_token_register_result", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService, X.C0HN3
    public void onRequestSuccess(String str, String str2, String str3, long j) throws JSONException {
        onRequestResult(str, str2, true, "success", str3, j, null);
    }

    public void onContentShowInternal(String str, String str2, int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        add(jSONObject, "req_path", str);
        add(jSONObject, "content_type", str2);
        add(jSONObject, "api_strategy", i);
        add(jSONObject, "scene_id", i2);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        monitorEvent("push_monitor_content_show", jSONObject, null, null);
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Object obj;
        Object obj2;
        if (C0HZA.LIZ) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("service_name", str);
                Object obj3 = "null";
                if (jSONObject == null) {
                    obj = "null";
                } else {
                    obj = jSONObject;
                }
                jSONObject4.put("category", obj);
                if (jSONObject2 == null) {
                    obj2 = "null";
                } else {
                    obj2 = jSONObject2;
                }
                jSONObject4.put("metric", obj2);
                if (jSONObject3 != null) {
                    obj3 = jSONObject3;
                }
                jSONObject4.put(MiPushMessage.KEY_EXTRA, obj3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.mon.PushSdkMonitorServiceImpl", "moe", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", String.format("[reportEvent]%s", jSONObject4));
        } else {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", String.format("[reportEvent] eventName:%s,category:%s,metric:%s,extra:%s", str, jSONObject, jSONObject2, jSONObject3));
        }
        C443770HLo.LIZ().getClass();
        C443770HLo.LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
    }

    private void onBadgeShowResult(int i, Integer num, boolean z, String str) throws JSONException {
        int curRedBadgeNumber;
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.c) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableBadgeApplyMonitor is false,not monitor badge show result");
            return;
        }
        boolean z2 = false;
        C0HZA.LIZIZ("PushSdkMonitorServiceImpl", String.format("on badge show result,badgeNumber is %s,result is %s, msg is %s", num, Boolean.valueOf(z), str));
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "operateType", i);
        add(jSONObject, "result", z);
        if (i == 1 && this.mPushMonitorSettingsModel.d) {
            try {
                curRedBadgeNumber = PushServiceManager.get().getIRedBadgeExternalService().getCurRedBadgeNumber(this.mContext);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.mon.PushSdkMonitorServiceImpl", "onBadgeShowResult", "java/lang/RuntimeException", ProfileManager.VERSION);
                C0HZA.LJFF("PushSdkMonitorServiceImpl", "error when  getCurRedBadgeNumber", e);
            }
            if (curRedBadgeNumber == -1 || num.intValue() == curRedBadgeNumber) {
                z2 = true;
            }
            add(jSONObject, "real_result", z2);
        }
        if (num != null) {
            add(jSONObject, "badge_number", num.intValue());
        }
        add(jSONObject, "msg", str);
        add(jSONObject, "process", ToolUtils.LJIIJ(this.mContext));
        add(jSONObject, "in_foreground", !C0HBG.LIZLLL());
        monitorEvent("push_monitor_red_badge_operate_result", jSONObject, null, null);
    }

    public void onContentRequestInternal(String str, String str2, int i, int i2) throws JSONException {
        String strValueOf;
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        add(jSONObject, "req_path", str);
        add(jSONObject, "content_type", str2);
        add(jSONObject, "api_strategy", i);
        add(jSONObject, "scene_id", i2);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        if (TextUtils.equals("post_compose", str)) {
            if (!curIsDau()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("dau");
                this.mCurIsDau = Boolean.valueOf(Boolean.parseBoolean(CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "active_source_method", arrayList)));
            }
            if (!curIsTransmit()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("transmit");
                this.mCurIsTransmit = Boolean.valueOf(Boolean.parseBoolean(CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "active_source_method", arrayList2)));
            }
            Boolean bool = this.mCurIsDau;
            String strValueOf2 = "unknown";
            if (bool == null) {
                strValueOf = "unknown";
            } else {
                strValueOf = String.valueOf(bool);
            }
            add(jSONObject, "cur_is_dau", strValueOf);
            Boolean bool2 = this.mCurIsTransmit;
            if (bool2 != null) {
                strValueOf2 = String.valueOf(bool2);
            }
            add(jSONObject, "cur_is_transmit", strValueOf2);
        }
        monitorEvent("push_monitor_content_request", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService, X.C0HN3
    public void onRequestSuccess(String str, String str2, String str3, long j, JSONObject jSONObject) throws JSONException {
        onRequestResult(str, str2, true, "success", str3, j, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService, X.C0HN3
    public void onRequestFailed(String str, String str2, String str3, String str4, long j) throws JSONException {
        onRequestResult(str, str2, false, str3, str4, j, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onProfileIdOperateResult(int i, int i2, int i3, long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "operate_type", i);
        add(jSONObject, "push_type", i2);
        add(jSONObject, "result_code", i3);
        add(jSONObject, "extra_str", str);
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "time_cost", j);
        monitorEvent("push_monitor_profile_id_operate_result", jSONObject, jSONObject2, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService, X.C0HN3
    public void onRequestFailed(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) throws JSONException {
        onRequestResult(str, str2, false, str3, str4, j, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onActivityStartResult(boolean z, int i, String str, String str2, String str3, long j, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "event_type", "all_activity_start_event");
        add(jSONObject, "result", z);
        add(jSONObject, "result_code", i);
        add(jSONObject, "target_pkg", str);
        add(jSONObject, "result_msg", str2);
        add(jSONObject, "target_activity", str3);
        if (TextUtils.isEmpty(str4)) {
            str4 = "null";
        }
        add(jSONObject, "cur_top_app", str4);
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "life_cycle_time_cost", j);
        monitorEvent("push_monitor_activity_start_result", jSONObject, jSONObject2, null);
    }

    private void onRequestResult(String str, String str2, boolean z, String str3, String str4, long j, JSONObject jSONObject) throws JSONException {
        initPushMonitorSettingsModel();
        if (!this.mPushMonitorSettingsModel.f) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", "enableNetworkRequestMonitor is false,not monitor network request result");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        } else {
            int iIndexOf = str.indexOf(63);
            if (iIndexOf != -1) {
                str = str.substring(0, iIndexOf);
            }
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("https?://([^/]+)/(.*)").matcher(str);
                if (matcher.find()) {
                    str = matcher.group(2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.ut.net4", "parsePathFromUrl", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LIZLLL(O.C("error when parsePathFromUrl:", th.getLocalizedMessage()));
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        add(jSONObject2, "method", str2);
        add(jSONObject2, "result", z);
        add(jSONObject2, "msg", str3);
        add(jSONObject2, "network_client_class_name", str4);
        add(jSONObject2, "process", ToolUtils.LJIIJ(this.mContext));
        add(jSONObject2, "in_foreground", !C0HBG.LIZLLL());
        if (jSONObject != null) {
            add(jSONObject2, jSONObject);
        }
        JSONObject jSONObject3 = new JSONObject();
        add(jSONObject3, "time_cost", jCurrentTimeMillis);
        monitorEvent("push_monitor_network_request_result", jSONObject2, jSONObject3, null);
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onLaunchEvent(boolean z, boolean z2, long j, long j2, int i, int i2, String str) {
        PushCommonConfiguration pushCommonConfiguration;
        IPushCommonConfiguration iPushCommonConfiguration;
        if (!ToolUtils.LJJIFFI(C0HAY.LIZ)) {
            C0HZA.LJIIIZ("PushSdkMonitorServiceImpl", "[onLaunchEvent]do nothing because cur is not main process");
            return;
        }
        IPushConfigurationService pushConfigurationService = PushCommonSupport.getInstance().getPushConfigurationService();
        boolean zEnableMonitorNotificationClick = false;
        if (pushConfigurationService != null && (pushCommonConfiguration = pushConfigurationService.getPushCommonConfiguration()) != null && (iPushCommonConfiguration = pushCommonConfiguration.mIPushCommonConfiguration) != null) {
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", String.format("onLaunchEvent,enableMonitorNotificationClick from host is %s", Boolean.valueOf(iPushCommonConfiguration.enableMonitorNotificationClick())));
            zEnableMonitorNotificationClick = iPushCommonConfiguration.enableMonitorNotificationClick();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onLaunchEvent]enableMonitorNotificationClick from host:");
        sb.append(zEnableMonitorNotificationClick);
        C0HZA.LIZIZ("PushSdkMonitorServiceImpl", StringBuilderCache.release(sb));
        if (!zEnableMonitorNotificationClick) {
            initPushMonitorSettingsModel();
            boolean z3 = this.mPushMonitorSettingsModel.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onLaunchEvent]enableMonitorNotificationClick from sdk settings:");
            sb2.append(z3);
            C0HZA.LIZIZ("PushSdkMonitorServiceImpl", StringBuilderCache.release(sb2));
            if (!z3) {
                C0HZA.LJIIIZ("PushSdkMonitorServiceImpl", "[onLaunchEvent]enableMonitorNotificationClick is false,do nothing");
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("detect_timeout", z);
            jSONObject.put("success_to_foreground", z2);
            JSONObject jSONObject2 = new JSONObject();
            if (!z) {
                if (z2) {
                    jSONObject2.put("process_launch_to_foreground_time_cost", j);
                    jSONObject2.put("component_launch_to_foreground_time_cost", j2);
                }
                jSONObject2.put("badge_num_when_app_launch", i);
                jSONObject.put("start_type", i2);
                jSONObject.put("component", str);
            }
            monitorEvent("push_monitor_app_launch", jSONObject, jSONObject2, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.PushSdkMonitorServiceImpl", "onLaunchEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PushSdkMonitorServiceImpl", "error when report launch event ", th);
        }
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService
    public void onProcessStartEvent(boolean z, boolean z2, long j, long j2, int i, int i2, String str, boolean z3) {
        initPushMonitorSettingsModel();
        if (this.mPushMonitorSettingsModel != null && this.mPushMonitorSettingsModel.k != null && this.mPushMonitorSettingsModel.k.LIZ) {
            C446320HVj c446320HVj = this.mPushMonitorSettingsModel.k;
            if (z2 && !c446320HVj.LIZIZ) {
                C0HZA.LJIIIZ("PushSdkMonitorServiceImpl", "[onProcessStartEvent]do nothing because cur is foreground process start but enableMonitorForegroundProcess is false");
                return;
            }
            if (!z3 && !c446320HVj.LIZJ) {
                C0HZA.LJIIIZ("PushSdkMonitorServiceImpl", "[onProcessStartEvent]do nothing because cur is not first process and enableMonitorAllProcess is false");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("detect_timeout", z);
                jSONObject.put("process", ToolUtils.LJIIJ(C0HAY.LIZ));
                jSONObject.put("success_to_foreground", z2);
                JSONObject jSONObject2 = new JSONObject();
                if (!z) {
                    if (z2) {
                        jSONObject2.put("process_launch_to_foreground_time_cost", j);
                        jSONObject2.put("component_launch_to_foreground_time_cost", j2);
                    }
                    jSONObject2.put("badge_num_when_process_launch", i);
                    jSONObject2.put("notification_num_when_process_launch", PushServiceManager.get().getIPushNotificationService().getNotificationNum(this.mContext));
                    jSONObject.put("start_type", i2);
                    jSONObject.put("component", str);
                }
                jSONObject.put("is_first_process", z3);
                monitorEvent("push_monitor_process_launch", jSONObject, jSONObject2, null);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.mon.PushSdkMonitorServiceImpl", "onProcessStartEvent", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("PushSdkMonitorServiceImpl", "error when report launch event ", th);
                return;
            }
        }
        C0HZA.LJIIIZ("PushSdkMonitorServiceImpl", "[onProcessStartEvent]do nothing because settings config is invalid");
    }
}
