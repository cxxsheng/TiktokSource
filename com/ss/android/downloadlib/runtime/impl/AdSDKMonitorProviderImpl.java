package com.ss.android.downloadlib.runtime.impl;

import com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.ss.android.download.api.runtime.IAdSDKMonitorProvider;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.TTSlardarMonitor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdSDKMonitorProviderImpl implements IAdSDKMonitorProvider {
    public static final Companion Companion = new Companion();
    public static AtomicBoolean initialed = new AtomicBoolean();
    public final boolean enableRuntime;
    public SDKMonitor runtimeMonitor;

    public static final class Companion {
        public final AtomicBoolean getInitialed() {
            return AdSDKMonitorProviderImpl.initialed;
        }

        public final void setInitialed(AtomicBoolean atomicBoolean) {
            AdSDKMonitorProviderImpl.initialed = atomicBoolean;
        }
    }

    public AdSDKMonitorProviderImpl(boolean z) {
        this.enableRuntime = z;
    }

    @Override // com.ss.android.download.api.runtime.IAdSDKMonitorProvider
    public void ttMonitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.enableRuntime) {
            if (!initialed.get() && this.runtimeMonitor == null) {
                TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "ttMonitorDuration", "执行事件时发现还没有初始化,重新进行初始化,只有接入Runtime的场景需要类似逻辑");
                registerSDKMonitor(6103, "5.2.0", null, null, null);
            }
            SDKMonitor sDKMonitor = this.runtimeMonitor;
            if (sDKMonitor != null) {
                sDKMonitor.monitorDuration(str, jSONObject, jSONObject2);
                return;
            } else {
                TTSlardarMonitor.getInstance().monitorDuration(str, jSONObject, jSONObject2, false);
                return;
            }
        }
        TTSlardarMonitor.getInstance().monitorDuration(str, jSONObject, jSONObject2, true);
    }

    @Override // com.ss.android.download.api.runtime.IAdSDKMonitorProvider
    public void ttMonitorStatusRate(String str, int i, JSONObject jSONObject) {
        if (this.enableRuntime) {
            if (!initialed.get() && this.runtimeMonitor == null) {
                TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "ttMonitorStatusRate", "执行事件时发现还没有初始化,重新进行初始化,只有接入Runtime的场景需要类似逻辑");
                registerSDKMonitor(6103, "5.2.0", null, null, null);
            }
            SDKMonitor sDKMonitor = this.runtimeMonitor;
            if (sDKMonitor != null) {
                sDKMonitor.monitorStatusRate(str, i, jSONObject);
                return;
            } else {
                TTSlardarMonitor.getInstance().monitorStatusRate(str, i, jSONObject, false);
                return;
            }
        }
        TTSlardarMonitor.getInstance().monitorStatusRate(str, i, jSONObject, true);
    }

    @Override // com.ss.android.download.api.runtime.IAdSDKMonitorProvider
    public void ttMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (this.enableRuntime) {
            if (!initialed.get()) {
                TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "ttMonitorEvent", "发送埋点时发现还没有初始化,重新进行初始化,只有接入Runtime的场景需要类似逻辑");
                registerSDKMonitor(6103, "5.2.0", null, null, null);
            }
            TTSlardarMonitor.getInstance().ttMonitorEvent(str, jSONObject, jSONObject2, jSONObject3, false);
            return;
        }
        TTSlardarMonitor.getInstance().ttMonitorEvent(str, jSONObject, jSONObject2, jSONObject3, true);
    }

    @Override // com.ss.android.download.api.runtime.IAdSDKMonitorProvider
    public void ttMonitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.enableRuntime) {
            if (!initialed.get() && this.runtimeMonitor == null) {
                TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "ttMonitorStatusAndDuration", "执行事件时发现还没有初始化,重新进行初始化,只有接入Runtime的场景需要类似逻辑");
                registerSDKMonitor(6103, "5.2.0", null, null, null);
            }
            SDKMonitor sDKMonitor = this.runtimeMonitor;
            if (sDKMonitor != null) {
                sDKMonitor.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
                return;
            } else {
                TTSlardarMonitor.getInstance().monitorStatusAndDuration(str, i, jSONObject, jSONObject2, false);
                return;
            }
        }
        TTSlardarMonitor.getInstance().monitorStatusAndDuration(str, i, jSONObject, jSONObject2, true);
    }

    @Override // com.ss.android.download.api.runtime.IAdSDKMonitorProvider
    public SDKMonitor registerSDKMonitor(int i, String str, Map<String, String> map, List<String> list, List<String> list2) {
        SDKMonitor sDKMonitorRegisterSDKMonitor = null;
        if (this.enableRuntime) {
            if (!initialed.get()) {
                TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "registerSDKMonitor", "采用Runtime提供的能力对Slardar进行初始化");
                initialed.set(true);
            }
            TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "registerSDKMonitor", "测试:5.2.0,5020090,5.2.0");
            IAdSDKMonitorDepend iAdSDKMonitorDepend = (IAdSDKMonitorDepend) BDASdkServiceManager.Companion.getService(IAdSDKMonitorDepend.class, null);
            if (iAdSDKMonitorDepend != null) {
                sDKMonitorRegisterSDKMonitor = iAdSDKMonitorDepend.registerSDKMonitor(6103, "5.2.0", null, null, null);
            }
            this.runtimeMonitor = sDKMonitorRegisterSDKMonitor;
            return sDKMonitorRegisterSDKMonitor;
        }
        if (!initialed.get()) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdSDKMonitorProviderImpl", "registerSDKMonitor", "未采用Runtime能力,由TTDownloader本地进行Slardar能力的初始化");
            TTSlardarMonitor.getInstance().checkInit();
            initialed.set(true);
        }
        return null;
    }
}
