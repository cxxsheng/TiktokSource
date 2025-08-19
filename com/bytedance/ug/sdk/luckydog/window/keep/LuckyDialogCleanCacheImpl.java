package com.bytedance.ug.sdk.luckydog.window.keep;

import X.C151E;
import X.C204989152y;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public final class LuckyDialogCleanCacheImpl implements ILuckyCleanCacheService {
    public final String TAG = "LuckyDialogCleanCacheImpl";

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService
    public String modelName() {
        return "popup";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService
    public void onClean() {
        LinkedHashSet<String> popupSet;
        long jValueOf;
        TransmitHandler transmitHandler;
        LuckyDogLogger.i(this.TAG, "onClean");
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null) {
                popupSet = localSettings.getPopupSet();
            } else {
                popupSet = null;
            }
            LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings2 != null) {
                localSettings2.setPopupSet(new LinkedHashSet<>());
            }
            LuckyDogLocalSettings localSettings3 = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings3 != null) {
                localSettings3.setColdPopupSet("");
            }
            if (popupSet != null) {
                Iterator<String> it = popupSet.iterator();
                while (it.hasNext()) {
                    PopupModel popupModel = (PopupModel) new Gson().fromJson(it.next(), PopupModel.class);
                    Map<Long, Runnable> map = C151E.LIZJ;
                    if (popupModel != null) {
                        jValueOf = Long.valueOf(popupModel.getPopupId());
                    } else {
                        jValueOf = 0L;
                    }
                    Runnable runnable = (Runnable) ((ConcurrentHashMap) map).get(jValueOf);
                    if (runnable != null && (transmitHandler = C151E.LIZIZ) != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, runnable);
                    }
                }
            }
            Map<Long, Runnable> map2 = C151E.LIZJ;
            if (map2 != null) {
                ((ConcurrentHashMap) map2).clear();
            }
            C204989152y.LJI.clear();
            LuckyDogLogger.i("DialogActivityManager", "onClean");
            LuckyDogRainDialogUtils.INSTANCE.clearData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.keep.LuckyDialogCleanCacheImpl", "onClean", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(this.TAG, "onClean", e);
        }
        LuckyDogLogger.i(this.TAG, "onClean finished");
    }
}
