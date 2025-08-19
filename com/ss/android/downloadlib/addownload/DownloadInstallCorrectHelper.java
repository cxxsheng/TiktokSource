package com.ss.android.downloadlib.addownload;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadInstallCorrectHelper {
    public final ConcurrentHashMap<String, String> models;

    public static class SingleTonHolder {
        public static DownloadInstallCorrectHelper INSTANCE = new DownloadInstallCorrectHelper();
    }

    public static DownloadInstallCorrectHelper getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public DownloadInstallCorrectHelper() {
        this.models = new ConcurrentHashMap<>();
    }

    public void recoverInstallCorrectTimeStamp() {
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadInstallCorrectHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_install_correct", 0);
                if (spByName != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(spByName.getString("nativemodel_install_correct_timestamp", ""));
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String strOptString = jSONObject.optString(next, GeckoXAdapter.INVALID_BUCKET_ID);
                            if (!TextUtils.equals(strOptString, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                DownloadInstallCorrectHelper.this.whetherRestartCheckRunnable(Long.valueOf(next).longValue(), Long.valueOf(strOptString).longValue());
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInstallCorrectHelper$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    private void recordInstallCorrectTimeStamp(final String str) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadInstallCorrectHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_install_correct", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.putString("nativemodel_install_correct_timestamp", str);
                    editorEdit.apply();
                }
            }
        });
    }

    public void removeInstallCorrectTimeStamp(NativeDownloadModel nativeDownloadModel) {
        String strValueOf = String.valueOf(nativeDownloadModel.getId());
        if (!this.models.isEmpty() && this.models.containsKey(strValueOf)) {
            this.models.remove(strValueOf);
        }
        recordInstallCorrectTimeStamp(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.models)));
    }

    public void saveInstallCorrectTimeStamp(NativeDownloadModel nativeDownloadModel) {
        String strValueOf = String.valueOf(nativeDownloadModel.getId());
        if (!this.models.containsKey(strValueOf)) {
            this.models.put(strValueOf, String.valueOf(nativeDownloadModel.getInstallCorrectTimeStamp()));
        }
        recordInstallCorrectTimeStamp(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.models)));
    }

    public void whetherRestartCheckRunnable(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("check_install_correct", 1) == 1) {
            if (jCurrentTimeMillis > DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("check_install_correct_delay_time", 1800000L)) {
                AdDownloadCompletedEventHandlerImpl.getInstance().tryListenInstallCorrect(nativeDownloadModel, -1L, true);
            } else {
                AdDownloadCompletedEventHandlerImpl.getInstance().tryListenInstallCorrect(nativeDownloadModel, jCurrentTimeMillis, false);
            }
        }
    }
}
