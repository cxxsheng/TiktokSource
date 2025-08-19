package com.ss.android.downloadlib.runtime.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdSDKSettingsProviderImpl implements IAdSDKSettingsProvider {
    public static final Companion Companion = new Companion();
    public static AtomicBoolean initialed = new AtomicBoolean();
    public final boolean enableRuntime;
    public JSONObject resultSettings;
    public JSONObject runtimeSettings;
    public final AtomicInteger sendSettingsLog = new AtomicInteger(8);

    public static final class Companion {
        public final AtomicBoolean getInitialed() {
            return AdSDKSettingsProviderImpl.initialed;
        }

        public final void setInitialed(AtomicBoolean atomicBoolean) {
            AdSDKSettingsProviderImpl.initialed = atomicBoolean;
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdSDKSettingsProvider
    public synchronized JSONObject getTTDownloaderAdSettings() {
        JSONObject downloadSettings;
        downloadSettings = GlobalInfo.getDownloadSettings();
        Intrinsics.checkExpressionValueIsNotNull(downloadSettings, "GlobalInfo.getDownloadSettings()");
        if (this.enableRuntime && !initialed.get()) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            tTDownloaderLogger.innerLogD("AdSDKSettingsProviderImpl", "getTTDownloaderSettings", "使用Runtime能力,对初始化注入的settings做补充");
            initialed.set(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("通过Runtime获取的Settings为:");
            sb.append(this.runtimeSettings);
            tTDownloaderLogger.innerLogD("AdSDKSettingsProviderImpl", "getTTDownloaderSettings", StringBuilderCache.release(sb));
            JSONObject jSONObject = this.runtimeSettings;
            if (jSONObject != null) {
                JSONObject jSONObjectMergeJson = ToolUtils.mergeJson(jSONObject, downloadSettings.optJSONObject("ad"));
                Intrinsics.checkExpressionValueIsNotNull(jSONObjectMergeJson, "ToolUtils.mergeJson(\n   …t(\"ad\")\n                )");
                downloadSettings.putOpt("ad", jSONObjectMergeJson);
            } else {
                TTDownloaderMonitor.inst().monitorDataError(false, true, "指定了使用Runtime能力,但是没有从Runtime获取到Settings信息,不符合预期");
            }
            this.resultSettings = downloadSettings;
        }
        JSONObject jSONObject2 = this.resultSettings;
        if (jSONObject2 != null) {
            downloadSettings = jSONObject2;
        }
        return downloadSettings;
    }

    public AdSDKSettingsProviderImpl(boolean z, JSONObject jSONObject) {
        this.enableRuntime = z;
        this.runtimeSettings = jSONObject;
    }
}
