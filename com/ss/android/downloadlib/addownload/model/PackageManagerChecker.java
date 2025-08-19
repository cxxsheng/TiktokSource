package com.ss.android.downloadlib.addownload.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class PackageManagerChecker {
    public static volatile PackageManagerChecker sInstance;

    public static PackageManagerChecker getInstance() {
        if (sInstance == null) {
            synchronized (InstalledAppManager.class) {
                if (sInstance == null) {
                    sInstance = new PackageManagerChecker();
                }
            }
        }
        return sInstance;
    }

    public void checkVersionCode(int i, int i2, NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return;
        }
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(nativeDownloadModel.getDownloadId());
        if (downloadSettingObtain.optInt("report_api_hijack", 0) == 0) {
            return;
        }
        int i3 = i2 - i;
        if (i > 0 && i3 > downloadSettingObtain.optInt("check_api_hijack_version_code_diff", LivePhotoEditExperiments.DEFAULT)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("version_code_diff", i3);
                jSONObject.put("installed_version_code", i2);
                jSONObject.put("hijack_type", 1);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.PackageManagerChecker", "checkVersionCode", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            AdEventHandler.getInstance().sendEvent("api_hijack", jSONObject, nativeDownloadModel);
        }
    }
}
