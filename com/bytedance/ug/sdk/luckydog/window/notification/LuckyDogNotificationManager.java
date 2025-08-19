package com.bytedance.ug.sdk.luckydog.window.notification;

import X.AnonymousClass1518;
import X.AnonymousClass1535;
import X.AnonymousClass1538;
import X.C153D;
import X.C204986152v;
import X.C204990152z;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogNotificationManager {
    public static final TransmitHandler LIZ;
    public static final Map<Long, Runnable> LIZIZ;
    public static final Set<Long> LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogNotificationManager_<clinit>_sHandler");
        LIZ = transmitHandler;
        LIZIZ = new HashMap();
        LIZJ = new HashSet();
    }

    public static void LIZ(InAppNotificationModel inAppNotificationModel) throws JSONException {
        int i;
        LuckyDogLogger.i("LuckyDogNotificationManager", "pushNotificationQueue is called");
        InAppNotificationEventListener inAppNotificationEventListener = new InAppNotificationEventListener() { // from class: com.bytedance.ug.sdk.luckydog.window.notification.LuckyDogNotificationManager.2
            @Override // com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationEventListener
            public boolean beforeShow(InAppNotificationModel inAppNotificationModel2) {
                if (AnonymousClass1518.LIZLLL(inAppNotificationModel2.notificationId)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notificationId = ");
                    sb.append(inAppNotificationModel2.notificationId);
                    sb.append(" has shown");
                    LuckyDogLogger.i("LuckyDogNotificationManager", StringBuilderCache.release(sb));
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationEventListener
            public void onNotificationClick(Activity activity, InAppNotificationModel inAppNotificationModel2) {
                C204986152v.LIZJ(inAppNotificationModel2.schema);
            }

            @Override // com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationEventListener
            public void afterShow(Activity activity, InAppNotificationModel inAppNotificationModel2) {
                LinkedHashSet<Long> linkedHashSet;
                long j = inAppNotificationModel2.notificationId;
                LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
                if (localSettings == null || (linkedHashSet = localSettings.getShownNotificationIdSet()) == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
                if (linkedHashSet.size() >= 20) {
                    Iterator<Long> it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        if (linkedHashSet.remove(it.next())) {
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                linkedHashSet.add(Long.valueOf(j));
                LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                if (localSettings2 != null) {
                    localSettings2.setShownNotificationIdSet(linkedHashSet);
                }
            }
        };
        Map<String, Object> map = C204990152z.LIZ;
        if (inAppNotificationModel != null && !TextUtils.isEmpty(inAppNotificationModel.title)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare enqueue: enqueueNotification(), before enqueue QUEUE.size: ");
            PriorityBlockingQueue<AnonymousClass1538> priorityBlockingQueue = C204990152z.LJ;
            sb.append(priorityBlockingQueue.size());
            LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb));
            Bundle bundle = new Bundle();
            bundle.putSerializable("inapp_notification", inAppNotificationModel);
            bundle.putLong("key_expire_time_ms", inAppNotificationModel.expireTimeMs);
            bundle.putBoolean("forbid_landscape", inAppNotificationModel.forbidLandscape);
            if (inAppNotificationModel.position == 2) {
                i = -2;
            } else {
                i = 0;
            }
            bundle.putInt("key_scene", i);
            bundle.putStringArrayList("key_position_url", inAppNotificationModel.blockUrls);
            bundle.putInt("position", inAppNotificationModel.position);
            bundle.putStringArrayList("allow_list", inAppNotificationModel.allowList);
            bundle.putStringArrayList("block_list", inAppNotificationModel.blockList);
            if (LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
                LuckyDogLogger.i("NotificationActivityManager", "isTeenMode or isBasicMode return;");
                return;
            }
            AnonymousClass1538 anonymousClass1538 = new AnonymousClass1538(bundle, inAppNotificationEventListener);
            priorityBlockingQueue.offer(anonymousClass1538);
            if (anonymousClass1538.LIZ() != null) {
                long j = anonymousClass1538.LIZ().notificationId;
                String str = anonymousClass1538.LIZ().title;
                String str2 = anonymousClass1538.LIZ().pushKey;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("push_id", j);
                    jSONObject.put("push_name", AnonymousClass1535.LIZ(str));
                    jSONObject.put("push_key", str2);
                    LuckyDogAppLog.onAppLogEvent("luckydog_fake_push_enqueue", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "onLetterRequestEnqueue", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
                }
            }
            TransmitHandler transmitHandler = C204990152z.LJFF;
            C153D c153d = C204990152z.LJII;
            QmiHandler.removeCallbacks2(transmitHandler, c153d);
            transmitHandler.postDelayed(c153d, 5000L);
            C204990152z.LIZJ();
        }
    }
}
