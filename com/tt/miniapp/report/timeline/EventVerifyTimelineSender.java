package com.tt.miniapp.report.timeline;

import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.event.ICallHostEvent;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.util.NetUtil;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class EventVerifyTimelineSender extends AbsTimeLineSender {
    public static final Companion Companion = new Companion();
    public static volatile int hasSparrow = -1;
    public ICallHostEvent callHostEvent;
    public boolean isEnableTrace;
    public boolean mIsActivityCreated;

    public static final class Companion {
    }

    public final void markActivityCreated() {
        this.mIsActivityCreated = true;
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public boolean isEnableTrace() {
        return this.isEnableTrace;
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public boolean isReadySend() {
        return this.mIsActivityCreated;
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public boolean isEnableRawTrace() {
        return isEnableTrace();
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public boolean isThreshold() {
        return !getMStashPointList().isEmpty();
    }

    private final boolean getDebug() {
        if (hasSparrow == -1) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdp.app.simpleapp.eventverify.EventVerifyActivity");
                hasSparrow = 1;
                BdpLogger.i("EventVerifyTimelineSender", "Sparrow exists.");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ti.eve22", "getDebug", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                hasSparrow = 0;
                BdpLogger.i("EventVerifyTimelineSender", "Sparrow does not exist.");
            }
        }
        if (hasSparrow != 1) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public void realSendData(JSONArray ja) {
        Intrinsics.checkNotNullParameter(ja, "ja");
        String string = ja.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ja.toString()");
        realSendData(string);
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public void onAppInfoInited(IAppInfo appInfo) {
        SchemaInfo schemeInfo;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        boolean z = false;
        if (getDebug() && (schemeInfo = appInfo.getSchemeInfo()) != null && schemeInfo.getBooleanCustomField("verify")) {
            z = true;
        }
        this.isEnableTrace = z;
        if (!z) {
            release();
        } else {
            flush();
        }
    }

    @Override // com.tt.miniapp.report.timeline.AbsTimeLineSender
    public void realSendData(String content) throws JSONException {
        Intrinsics.checkNotNullParameter(content, "content");
        final JSONObject jSONObjectPackData = packData(content);
        final ICallHostEvent iCallHostEvent = this.callHostEvent;
        if (iCallHostEvent == null) {
            iCallHostEvent = (ICallHostEvent) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostEvent.class);
            this.callHostEvent = iCallHostEvent;
        }
        BdpPoolUtils.postEventTask(new Runnable() { // from class: com.tt.miniapp.report.timeline.EventVerifyTimelineSender.realSendData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iCallHostEvent.sendEventV3Async("mp_load_timeline", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackData));
            }
        });
    }

    private final JSONObject packData(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        IAppInfo appInfo = getAppContext().getAppInfo();
        Application applicationContext = getAppContext().getApplicationContext();
        try {
            jSONObject.put("points", str);
            jSONObject.put("mp_id", appInfo.getAppId());
            jSONObject.put("mp_name", appInfo.getAppName());
            jSONObject.put("index", getMGroupIndex().getAndIncrement());
            jSONObject.put("_param_for_special", "micro_app");
            jSONObject.put("cpu_time", SystemClock.elapsedRealtime());
            jSONObject.put("unique_id", getMUniqueId());
            jSONObject.put("lib_version", ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundleVerString());
            jSONObject.put("miniapp_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
            jSONObject.put("launch_from", appInfo.getLaunchFrom());
            jSONObject.put(Scene.SCENE_SERVICE, appInfo.getScene());
            jSONObject.put("location", appInfo.getLocation());
            jSONObject.put(Constants.APP_ID, BdpAppInfoUtil.getInstance().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, BdpAppInfoUtil.getInstance().getVersionCode());
            jSONObject.put("version_code", BdpAppInfoUtil.getInstance().getUpdateVersionCode());
            jSONObject.put("channel", BdpAppInfoUtil.getInstance().getChannel());
            jSONObject.put("user_id", ((HostInfoService) getAppContext().getService(HostInfoService.class)).getHostAppUserInfo().getSecUserId());
            jSONObject.put("device_id", BdpAppInfoUtil.getInstance().getDeviceId(appInfo.getAppId()));
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("os_type", "Android");
            jSONObject.put("os_version", DevicesUtil.getSystem());
            jSONObject.put("access", NetUtil.getNewNetType(applicationContext));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ti.eve22", "pac1d", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e(EventVerifyTimelineSender.class.getName(), "", e);
            return jSONObject;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventVerifyTimelineSender(BdpAppContext appContext, Looper looper) {
        super(appContext, looper);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.isEnableTrace = getDebug();
    }
}
