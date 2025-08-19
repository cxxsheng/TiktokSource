package com.bytedance.ug.sdk.luckydog.window.keep;

import X.C204990152z;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.bytedance.ug.sdk.luckydog.window.notification.LuckyDogNotificationManager;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* loaded from: classes37.dex */
public final class LuckyNotificationCleanCacheImpl implements ILuckyCleanCacheService {
    public final String TAG = "LuckyNotificationCleanCacheImpl";

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService
    public String modelName() {
        return "notification";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService
    public void onClean() {
        LinkedHashSet<String> notificationSet;
        long jValueOf;
        TransmitHandler transmitHandler;
        LuckyDogLogger.i(this.TAG, "onClean");
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null) {
                notificationSet = localSettings.getNotificationSet();
            } else {
                notificationSet = null;
            }
            LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings2 != null) {
                localSettings2.setNotificationSet(new LinkedHashSet<>());
            }
            if (notificationSet != null) {
                Iterator<String> it = notificationSet.iterator();
                while (it.hasNext()) {
                    InAppNotificationModel inAppNotificationModel = (InAppNotificationModel) new Gson().fromJson(it.next(), InAppNotificationModel.class);
                    Map<Long, Runnable> map = LuckyDogNotificationManager.LIZIZ;
                    if (inAppNotificationModel != null) {
                        jValueOf = Long.valueOf(inAppNotificationModel.notificationId);
                    } else {
                        jValueOf = 0L;
                    }
                    Runnable runnable = (Runnable) ((HashMap) map).get(jValueOf);
                    if (runnable != null && (transmitHandler = LuckyDogNotificationManager.LIZ) != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, runnable);
                    }
                }
            }
            Map<Long, Runnable> map2 = LuckyDogNotificationManager.LIZIZ;
            if (map2 != null) {
                ((HashMap) map2).clear();
            }
            C204990152z.LJ.clear();
            LuckyDogLogger.i("NotificationActivityManager", "onClean");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.keep.LuckyNotificationCleanCacheImpl", "onClean", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(this.TAG, "onClean", e);
        }
        LuckyDogLogger.i(this.TAG, "onClean finished");
    }
}
