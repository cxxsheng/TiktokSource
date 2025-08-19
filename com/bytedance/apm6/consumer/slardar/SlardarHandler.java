package com.bytedance.apm6.consumer.slardar;

import X.C1283360jON;
import X.C1284320jPv;
import X.C1284350jPy;
import X.C1284380jQ1;
import X.C436890Gxw;
import X.InterfaceC1283950jPK;
import X.InterfaceC1283960jPL;
import X.InterfaceC436900Gxx;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfig;
import com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfigService;
import com.bytedance.apm6.consumer.slardar.header.HeaderManager;
import com.bytedance.apm6.consumer.slardar.header.HeaderUtils;
import com.bytedance.apm6.consumer.slardar.persistent.PersistentBuffer;
import com.bytedance.apm6.consumer.slardar.send.LogReportController;
import com.bytedance.apm6.consumer.slardar.send.LogSender;
import com.bytedance.apm6.consumer.slardar.send.NetworkSender;
import com.bytedance.apm6.consumer.slardar.send.downgrade.DowngradeController;
import com.bytedance.apm6.consumer.slardar.weedout.WeedOutManager;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IDeviceInfoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SlardarHandler implements InterfaceC1283960jPL {
    public static volatile SlardarHandler sInstance = new SlardarHandler();
    public IDeviceInfoBridge deviceInfoBridge;
    public final InterfaceC436900Gxx<Context, Integer> deviceInfoDelegate = new InterfaceC436900Gxx<Context, Integer>() { // from class: com.bytedance.apm6.consumer.slardar.SlardarHandler.1
        @Override // X.InterfaceC436900Gxx
        public Integer invoke(Context context) {
            IDeviceInfoBridge iDeviceInfoBridge = SlardarHandler.this.deviceInfoBridge;
            if (iDeviceInfoBridge != null) {
                return Integer.valueOf(iDeviceInfoBridge.TelephonyManager_getNetworkType(context));
            }
            return -1;
        }
    };
    public volatile boolean inited;
    public SlardarHandlerConfig mSlardarHandlerConfig;
    public PersistentBuffer persistentBuffer;

    public static SlardarHandler getInstance() {
        return sInstance;
    }

    private synchronized void ensureInited() {
        if (this.inited) {
            return;
        }
        if (C1284350jPy.LIZ()) {
            C1284320jPv.LIZ(Constants.TAG, "Initializing SlardarHandler...");
        }
        HeaderManager.getInstance().init();
        DowngradeController.getInstance().init(C1284350jPy.LIZIZ);
        SlardarHandlerConfigService slardarHandlerConfigService = (SlardarHandlerConfigService) C1283360jON.LIZ(SlardarHandlerConfigService.class);
        if (slardarHandlerConfigService != null) {
            setSlardarHandlerConfig(slardarHandlerConfigService.getConfig());
        }
        if (this.deviceInfoBridge == null) {
            this.deviceInfoBridge = (IDeviceInfoBridge) C1283360jON.LIZ(IDeviceInfoBridge.class);
        }
        this.persistentBuffer = new PersistentBuffer(HeaderUtils.getUniqueHeaderId(), DiskEnvironmentHelper.getPersistentFile(), DiskEnvironmentHelper.getFlushDirectory());
        LogReporter.getInstance().setPersistentBuffer(this.persistentBuffer);
        WeedOutManager.getInstance().addStrategy(LogReporter.getInstance());
        WeedOutManager.getInstance().addStrategy(LogSender.getInstance());
        WeedOutManager.getInstance().init();
        LogReporter.getInstance().init();
        LogSender.getInstance().init();
        this.inited = true;
    }

    @Override // X.InterfaceC1283960jPL
    public void handle(InterfaceC1283950jPK interfaceC1283950jPK) throws JSONException {
        if (!this.inited) {
            ensureInited();
        }
        JSONObject jsonObject = interfaceC1283950jPK.toJsonObject();
        if (!Constants.EXCEPTION_TYPE.contains(interfaceC1283950jPK.getLogType()) && !"tracing".equals(interfaceC1283950jPK.getLogType())) {
            if (!DowngradeController.getInstance().uploadEnabled(jsonObject, ApmContext.getAid())) {
                if (C1284350jPy.LIZ()) {
                    C1284380jQ1.onDowngradeEvent(interfaceC1283950jPK.getLogType(), jsonObject);
                    String str = Constants.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("push failed: event(aid=");
                    sb.append(ApmContext.getAid());
                    sb.append(" is downgraded: ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject));
                    C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            addExtension(jsonObject, true);
        } else {
            addExtension(jsonObject, false);
        }
        if (C1284350jPy.LIZ()) {
            C1284380jQ1.onReceivedEvent(interfaceC1283950jPK.getLogType(), jsonObject, true);
        }
        this.persistentBuffer.push(jsonObject);
    }

    public synchronized void setSlardarHandlerConfig(SlardarHandlerConfig slardarHandlerConfig) {
        this.mSlardarHandlerConfig = slardarHandlerConfig;
        if (slardarHandlerConfig != null) {
            LogReportController.getInstance().updateConfig(slardarHandlerConfig);
            LogReporter.getInstance().setLoopInterval(slardarHandlerConfig.getReportInterval());
            LogReporter.getInstance().setOnceReportMaxSizeBytes(slardarHandlerConfig.getOnceReportMaxSizeBytes());
            WeedOutManager.getInstance().setWeedOutConfig(slardarHandlerConfig.getMaxSizeMB(), slardarHandlerConfig.getKeepDays());
            NetworkSender.setCompressType(slardarHandlerConfig.getCompressType());
        }
        if (C1284350jPy.LIZ()) {
            String str = Constants.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSlardarHandlerConfig:");
            sb.append(slardarHandlerConfig);
            C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
        }
    }

    private void addExtension(JSONObject jSONObject, boolean z) throws JSONException {
        int iLIZ;
        try {
            if (!TextUtils.isEmpty(ApmContext.getSessionId())) {
                jSONObject.put("session_id", ApmContext.getSessionId());
            }
            if (jSONObject.isNull("network_type")) {
                NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(C1284350jPy.LIZIZ);
                jSONObject.put("network_type", networkTypeFast.getValue());
                if ((networkTypeFast.is2G() || networkTypeFast.is3GOrHigher()) && (iLIZ = C436890Gxw.LIZ(C1284350jPy.LIZIZ, this.deviceInfoDelegate)) != -10000) {
                    jSONObject.put("network_type_code", iLIZ);
                }
            }
            if (jSONObject.isNull("timestamp") || jSONObject.optLong("timestamp") <= 0) {
                jSONObject.put("timestamp", System.currentTimeMillis());
            }
            if (jSONObject.isNull("sid")) {
                jSONObject.put("sid", ApmContext.getStartId());
            }
            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
            if (z) {
                jSONObject.put("seq_no", SeqNumGenerator.getInstance().next());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.SlardarHandler", "addExtension", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
