package com.ss.android.downloadlib.addownload.dialog;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DelayInstallModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDownloadDialogSpHelper {
    public void cleanSpKey(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), str, 0).edit().putString(str2, "").apply();
        }
    }

    public CopyOnWriteArrayList<DelayInstallModel> loadInfoFromSp(String str, String str2) {
        CopyOnWriteArrayList<DelayInstallModel> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), str, 0).getString(str2, "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    DelayInstallModel delayInstallModelFromJson = DelayInstallModel.Companion.fromJson(jSONObject.optJSONObject(itKeys.next()));
                    if (delayInstallModelFromJson != null) {
                        copyOnWriteArrayList.add(delayInstallModelFromJson);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.AdDownloadDialogSpHelper", "loadInfoFromSp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return copyOnWriteArrayList;
    }

    public void updateInfoToSp(String str, String str2, CopyOnWriteArrayList<DelayInstallModel> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator<DelayInstallModel> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                DelayInstallModel next = it.next();
                if (next != null) {
                    jSONObject.put(String.valueOf(next.getAdId()), next.toJson());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.AdDownloadDialogSpHelper", "updateInfoToSp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), str, 0).edit().putString(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }
}
