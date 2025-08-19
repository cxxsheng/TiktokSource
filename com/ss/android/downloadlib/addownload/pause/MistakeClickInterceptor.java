package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class MistakeClickInterceptor implements IPauseInterceptor {
    private boolean enable(int i) {
        if (DownloadSetting.obtain(i).optInt("pause_optimise_mistake_click_interval_switch", 0) != 1) {
            return false;
        }
        return true;
    }

    private long getMistakeClickInterval(int i) {
        return DownloadSetting.obtain(i).optInt("pause_optimise_mistake_click_interval", 300);
    }

    @Override // com.ss.android.downloadlib.addownload.pause.IPauseInterceptor
    public boolean interceptor(NativeDownloadModel nativeDownloadModel, int i, IPauseCallback iPauseCallback, boolean z, Context context, DownloadInfo downloadInfo) throws JSONException {
        if (nativeDownloadModel == null || !enable(nativeDownloadModel.getDownloadId())) {
            return false;
        }
        if (System.currentTimeMillis() - nativeDownloadModel.getClickDownloadTime() > getMistakeClickInterval(nativeDownloadModel.getDownloadId())) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "mistake_click");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.MistakeClickInterceptor", "interceptor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("pause_optimise", jSONObject, nativeDownloadModel);
        return true;
    }
}
