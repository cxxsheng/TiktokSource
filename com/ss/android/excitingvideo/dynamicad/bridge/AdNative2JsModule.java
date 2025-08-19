package com.ss.android.excitingvideo.dynamicad.bridge;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ILynxEventListener;
import com.ss.android.excitingvideo.IDownloadStatus;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdNative2JsModule {
    public ILynxEventListener mLynxEventListener;

    public void sendBackPressedEvent() {
        ILynxEventListener iLynxEventListener = this.mLynxEventListener;
        if (iLynxEventListener != null) {
            iLynxEventListener.sendGlobalEvent("backPress", null);
        }
    }

    public void sendShowEvent() {
        ILynxEventListener iLynxEventListener = this.mLynxEventListener;
        if (iLynxEventListener != null) {
            iLynxEventListener.sendGlobalEvent("show", null);
        }
    }

    public void sendShowOverEvent() {
        ILynxEventListener iLynxEventListener = this.mLynxEventListener;
        if (iLynxEventListener != null) {
            iLynxEventListener.sendGlobalEvent("showOver", null);
        }
    }

    public static class DynamicAdDownloadStatus implements IDownloadStatus {
        public ILynxEventListener mLynxEventListener;

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onDownloadStart() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "START");
                jSONObject.put("total_bytes", GeckoXAdapter.INVALID_BUCKET_ID);
                jSONObject.put("current_bytes", GeckoXAdapter.INVALID_BUCKET_ID);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "onDownloadStart", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onIdle() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "IDLE");
                jSONObject.put("total_bytes", GeckoXAdapter.INVALID_BUCKET_ID);
                jSONObject.put("current_bytes", GeckoXAdapter.INVALID_BUCKET_ID);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "onIdle", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }

        public DynamicAdDownloadStatus(ILynxEventListener iLynxEventListener) {
            this.mLynxEventListener = iLynxEventListener;
        }

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onDownloading(AdDownloadInfo adDownloadInfo) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "ACTIVE");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(adDownloadInfo.getCurrBytes());
                sb.append("");
                jSONObject.put("current_bytes", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(adDownloadInfo.getTotalBytes());
                sb2.append("");
                jSONObject.put("total_bytes", StringBuilderCache.release(sb2));
                if (adDownloadInfo.getPercent() > 0) {
                    jSONObject.put("percent", adDownloadInfo.getPercent());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "onDownloading", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onFail(AdDownloadInfo adDownloadInfo) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "FAILED");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(adDownloadInfo.getCurrBytes());
                sb.append("");
                jSONObject.put("current_bytes", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(adDownloadInfo.getTotalBytes());
                sb2.append("");
                jSONObject.put("total_bytes", StringBuilderCache.release(sb2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "ofa", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onFinish(AdDownloadInfo adDownloadInfo) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "FINISHED");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(adDownloadInfo.getCurrBytes());
                sb.append("");
                jSONObject.put("current_bytes", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(adDownloadInfo.getTotalBytes());
                sb2.append("");
                jSONObject.put("total_bytes", StringBuilderCache.release(sb2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "ofin1", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onInstalled(AdDownloadInfo adDownloadInfo) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "INSTALLED");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(adDownloadInfo.getCurrBytes());
                sb.append("");
                jSONObject.put("current_bytes", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(adDownloadInfo.getTotalBytes());
                sb2.append("");
                jSONObject.put("total_bytes", StringBuilderCache.release(sb2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "oins3", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }

        @Override // com.ss.android.excitingvideo.IDownloadStatus
        public void onPause(AdDownloadInfo adDownloadInfo) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", "PAUSED");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(adDownloadInfo.getCurrBytes());
                sb.append("");
                jSONObject.put("current_bytes", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(adDownloadInfo.getTotalBytes());
                sb2.append("");
                jSONObject.put("total_bytes", StringBuilderCache.release(sb2));
                if (adDownloadInfo.getPercent() > 0) {
                    jSONObject.put("percent", adDownloadInfo.getPercent());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule$DynamicAdDownloadStatus", "opau", "org/json/JSONException", ProfileManager.VERSION);
            }
            ILynxEventListener iLynxEventListener = this.mLynxEventListener;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent("androidDownloadApp", jSONObject);
            }
        }
    }

    public AdNative2JsModule(ILynxEventListener iLynxEventListener) {
        this.mLynxEventListener = iLynxEventListener;
    }

    public void sendPluginStatusEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("plugin_name", str);
            jSONObject.put("status", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.br.AdNative2JsModule", "sendPluginStatusEvent", "org/json/JSONException", ProfileManager.VERSION);
        }
        ILynxEventListener iLynxEventListener = this.mLynxEventListener;
        if (iLynxEventListener != null) {
            iLynxEventListener.sendGlobalEvent("pluginStatus", jSONObject);
        }
    }
}
