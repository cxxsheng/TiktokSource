package com.bytedance.notification;

import O.O;
import X.C0HAY;
import X.C0HZA;
import X.C440770HAa;
import X.C449720HdX;
import X.C451300Hg5;
import X.C451370HgC;
import X.C451390HgE;
import X.C451570HgW;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.notification.AsyncImageDownloader;
import com.bytedance.android.service.manager.push.notification.IPushNotification;
import com.bytedance.android.service.manager.push.notification.IPushNotificationService;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.notification.extra.ProxyNotificationExtra;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.bytedance.notification.model.PushNotification;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushNotificationService implements IPushNotificationService {
    public final String TAG = "PushNotificationService";
    public final String NOTIFICATION_TAG = "app_notify";

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public boolean isSupportProxyNotification() {
        return true;
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public void tryClearSomeNotification() {
        C0HZA.LJI("PushNotificationService", "[tryClearSomeNotification]");
        ActivityLifecycleObserver.getIns().runAfterUserLaunch(new Runnable() { // from class: X.0HfF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HZA.LJI("PushNotificationService", "[tryClearSomeNotification]runAfterUserLaunch");
                ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0HfE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C451370HgC c451370HgC = (C451370HgC) C451370HgC.LJJ();
                        if (c451370HgC.g == null) {
                            synchronized (c451370HgC) {
                                if (c451370HgC.g == null) {
                                    c451370HgC.g = new C449720HdX();
                                }
                            }
                        }
                        final C449720HdX c449720HdX = c451370HgC.g;
                        c449720HdX.getClass();
                        C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotifications]");
                        ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0HdW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                int responseCode;
                                C449720HdX c449720HdX2 = c449720HdX;
                                c449720HdX2.getClass();
                                C448560Hbf c448560HbfLJJJI = ((PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class)).LJJJI();
                                boolean z = c448560HbfLJJJI.LIZ;
                                C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]enableNotificationClear:" + z);
                                if (!z) {
                                    C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]do nothing because enableNotificationClear is false");
                                    return;
                                }
                                StatusBarNotification[] activeNotifications = ((NotificationManager) C0HAY.LIZ.getSystemService("notification")).getActiveNotifications();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[getAllStatusBarNotification]activeNotifications size:");
                                sb.append(activeNotifications.length);
                                C0HZA.LIZIZ("NotificationClearServiceImpl", StringBuilderCache.release(sb));
                                if (activeNotifications.length == 0) {
                                    C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]do nothing because allStatusBarNotificationList len is 0");
                                    return;
                                }
                                boolean z2 = c448560HbfLJJJI.LIZIZ;
                                C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]needClearNotificationAfterLaunch:" + z2);
                                JSONArray jSONArray = new JSONArray();
                                HashMap map = new HashMap();
                                for (StatusBarNotification statusBarNotification : activeNotifications) {
                                    StringBuilder sb2 = new StringBuilder("[clearSomeNotificationsInternal]itemNotification:");
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        c449720HdX2.add(jSONObject, "id", String.valueOf(statusBarNotification.getId()));
                                        String string = statusBarNotification.getNotification().extras.getString("message_id");
                                        if (!TextUtils.isEmpty(string)) {
                                            c449720HdX2.add(jSONObject, "pid", string);
                                        }
                                        String string2 = statusBarNotification.getNotification().extras.getString("msgId");
                                        if (!TextUtils.isEmpty(string2)) {
                                            c449720HdX2.add(jSONObject, "pid", string2);
                                        }
                                        long j = statusBarNotification.getNotification().extras.getLong("pushId", -1L);
                                        if (j != -1) {
                                            c449720HdX2.add(jSONObject, "pid", String.valueOf(j));
                                        }
                                        c449720HdX2.add(jSONObject, "group_key", statusBarNotification.getNotification().getGroup());
                                        c449720HdX2.add(jSONObject, "tag", statusBarNotification.getTag());
                                        c449720HdX2.add(jSONObject, "str", statusBarNotification.toString());
                                        c449720HdX2.add(jSONObject, c449720HdX2.LJJ(statusBarNotification.getNotification().extras));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.no.supporter.im.NotificationClearServiceImpl", "statusBarNotificationToStr", "java/lang/Throwable", ProfileManager.VERSION);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("[clearSomeNotificationsInternal]error:");
                                        sb3.append(th.getLocalizedMessage());
                                        C0HZA.LJ("NotificationClearServiceImpl", StringBuilderCache.release(sb3));
                                    }
                                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    C0HZA.LJI("NotificationClearServiceImpl", sb2.toString());
                                    statusBarNotification.getTag();
                                    if (c449720HdX2.LJJII(statusBarNotification)) {
                                        C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]do nothing because cur statusBarNotification is ranker");
                                    } else if (z2) {
                                        c449720HdX2.LJJI(statusBarNotification.getId(), "client", statusBarNotification.getTag());
                                    } else {
                                        JSONObject jSONObject2 = new JSONObject();
                                        c449720HdX2.add(jSONObject2, "nid", statusBarNotification.getId());
                                        c449720HdX2.add(jSONObject2, "group_key", statusBarNotification.getGroupKey());
                                        c449720HdX2.add(jSONObject2, "tag", statusBarNotification.getTag());
                                        String string3 = statusBarNotification.getNotification().extras.getString("message_id");
                                        if (!TextUtils.isEmpty(string3)) {
                                            c449720HdX2.add(jSONObject2, "pid", string3);
                                        }
                                        String string4 = statusBarNotification.getNotification().extras.getString("msgId");
                                        if (!TextUtils.isEmpty(string4)) {
                                            c449720HdX2.add(jSONObject2, "pid", string4);
                                        }
                                        long j2 = statusBarNotification.getNotification().extras.getLong("pushId", -1L);
                                        if (j2 != -1) {
                                            c449720HdX2.add(jSONObject2, "pid", String.valueOf(j2));
                                        }
                                        jSONArray.put(jSONObject2);
                                        String tag = statusBarNotification.getTag();
                                        if (!TextUtils.isEmpty(tag)) {
                                            map.put(Integer.valueOf(statusBarNotification.getId()), tag);
                                        }
                                    }
                                }
                                if (z2) {
                                    C0HZA.LJI("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]clearNotificationAfterLaunch is true so not request server");
                                    return;
                                }
                                Map<String, String> httpCommonParams = PushCommonSupport.getInstance().getPushCommonParamService().getHttpCommonParams();
                                String strLIZ = C441060HBd.LIZ("/cloudpush/clear_notification/");
                                NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                                reqContext.addCommonParams = false;
                                String strLIZJ = ToolUtils.LIZJ(strLIZ, httpCommonParams);
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    C0HZA.LIZIZ("NotificationClearServiceImpl", "[requestNeedClearNotificationList]request failed because server return empty");
                                    arrayList.add(new Pair("notification_list", jSONArray.toString()));
                                    String strPost = PushNetworkClient.getDefault().post(strLIZJ, arrayList, ToolUtils.LIZ(null), reqContext);
                                    if (TextUtils.isEmpty(strPost)) {
                                        C0HZA.LJ("NotificationClearServiceImpl", "[requestNeedClearNotificationList]request failed because server return empty");
                                        return;
                                    }
                                    JSONObject jSONObject3 = new JSONObject(strPost);
                                    if (!TextUtils.equals("success", jSONObject3.optString("message"))) {
                                        C0HZA.LJ("NotificationClearServiceImpl", "[requestNeedClearNotificationList]request failed because server response is not success");
                                        return;
                                    }
                                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("need_clear_nid_list");
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[requestNeedClearNotificationList]request success,needClearList:");
                                    sb4.append(jSONArrayOptJSONArray);
                                    C0HZA.LIZIZ("NotificationClearServiceImpl", StringBuilderCache.release(sb4));
                                    if (jSONArrayOptJSONArray == null) {
                                        return;
                                    }
                                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                        try {
                                            int i2 = JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, i);
                                            c449720HdX2.LJJI(i2, "server", (String) map.get(Integer.valueOf(i2)));
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.no.supporter.im.NotificationClearServiceImpl", "clearSomeNotificationsInternal", "org/json/JSONException", ProfileManager.VERSION);
                                            C0HZA.LJ("NotificationClearServiceImpl", "[clearSomeNotificationsInternal]error when parse needClearNotificationList:" + e.getLocalizedMessage());
                                        }
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.no.supporter.im.NotificationClearServiceImpl", "requestNeedClearNotificationList", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (th2 instanceof CommonHttpException) {
                                        responseCode = th2.getResponseCode();
                                    } else {
                                        responseCode = -100;
                                    }
                                    C0HZA.LJ("NotificationClearServiceImpl", String.format("[requestNeedClearNotificationList]request failed,errorCode: %s errorMsg: %s", Integer.valueOf(responseCode), th2.getMessage()));
                                }
                            }
                        });
                    }
                });
            }
        });
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public PendingIntent getNotificationDeleteIntent(long j) {
        return getNotificationDeleteIntent(j, null);
    }

    private boolean wakeUpAndComposeMessage(ProxyNotificationExtra proxyNotificationExtra) {
        C0HZA.LIZ("wake up for proxy push");
        if (proxyNotificationExtra.l != 1 || proxyNotificationExtra.f8077m == null) {
            return false;
        }
        PushServiceManager.get().getIAllianceService().wakeUpTargetPartner(proxyNotificationExtra.f8077m);
        return true;
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public Bitmap downloadImage(String str) {
        return ((C451300Hg5) ((C451370HgC) C451370HgC.LJJ()).LJJI()).LIZ(str);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public boolean isClickByBanner(long j) {
        C451370HgC c451370HgC = (C451370HgC) C451370HgC.LJJ();
        if (c451370HgC.d == null) {
            synchronized (c451370HgC) {
                if (c451370HgC.d == null) {
                    c451370HgC.d = new C451390HgE();
                }
            }
        }
        return ((HashSet) c451370HgC.d.LIZ).contains(Long.valueOf(j));
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public void setAsyncImageDownloader(final AsyncImageDownloader asyncImageDownloader) {
        if (ToolUtils.LJJIIZ(C0HAY.LIZ)) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hg6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C451300Hg5) ((C451370HgC) C451370HgC.LJJ()).LJJI()).LIZ = asyncImageDownloader;
                }
            });
        } else {
            ((C451300Hg5) ((C451370HgC) C451370HgC.LJJ()).LJJI()).LIZ = asyncImageDownloader;
        }
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public int getNotificationNum(Context context) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                int i = 0;
                for (StatusBarNotification statusBarNotification : notificationManager.getActiveNotifications()) {
                    C451370HgC c451370HgC = (C451370HgC) C451370HgC.LJJ();
                    if (c451370HgC.g == null) {
                        synchronized (c451370HgC) {
                            if (c451370HgC.g == null) {
                                c451370HgC.g = new C449720HdX();
                            }
                        }
                    }
                    if (!c451370HgC.g.LJJII(statusBarNotification)) {
                        i++;
                    }
                }
                return i;
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.PushNotificationService", "getNotificationNum", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("PushNotificationService", O.C("error when getNotificationNum:", th.getLocalizedMessage()));
            return -1;
        }
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public PendingIntent getNotificationDeleteIntent(long j, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putString("msg_type", "notification");
        bundle.putLong("msg_id", j);
        return getNotificationDeleteIntent(j, bundle, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public void showNotification(final Context context, final Intent intent, final NotificationBody notificationBody) {
        if (context != null && intent != null && notificationBody != null) {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HgB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NotificationBody notificationBody2 = notificationBody;
                    if (notificationBody2.imageType != 0 && notificationBody2.imageBitmap == null) {
                        notificationBody2.imageBitmap = ((C451300Hg5) ((C451370HgC) C451370HgC.LJJ()).LJJI()).LIZ(notificationBody.imageUrl);
                    }
                    this.d.showNotificationInternal(context, intent, notificationBody);
                }
            });
        }
    }

    public void showNotificationInternal(Context context, Intent intent, NotificationBody notificationBody) {
        int i = ((int) notificationBody.id) % UserPublishActiveness.INVALID_VALUE;
        IPushNotification iPushNotificationBuildNotification = buildNotification(context, intent, notificationBody, (Notification) null, i, "app_notify");
        if (iPushNotificationBuildNotification == null) {
            C0HZA.LJ("PushNotificationService", "failed show notification because pushNotificationModel is null");
        } else {
            iPushNotificationBuildNotification.show("app_notify", i);
        }
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public boolean tryShowPushNotification(Context context, Intent intent, NotificationBody notificationBody) {
        if (notificationBody == null) {
            return false;
        }
        PushNotificationExtra pushNotificationExtra = new PushNotificationExtra(notificationBody.bdPushStr);
        if (!pushNotificationExtra.x) {
            return false;
        }
        ProxyNotificationExtra proxyNotificationExtra = pushNotificationExtra.z;
        if (proxyNotificationExtra != null) {
            int i = proxyNotificationExtra.l;
            if (i == 1) {
                return wakeUpAndComposeMessage(proxyNotificationExtra);
            }
            if (i != 2) {
                return false;
            }
        }
        if (intent == null) {
            return false;
        }
        showNotification(context, intent, notificationBody);
        return true;
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public PendingIntent getNotificationDeleteIntent(long j, Bundle bundle, JSONObject jSONObject) {
        Class cls;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        Application application = pushCommonConfiguration.mApplication;
        if (ToolUtils.LJJIIZ(C0HAY.LIZ)) {
            cls = SmpNotificationDeleteBroadcastReceiver.class;
        } else {
            cls = NotificationDeleteBroadcastReceiver.class;
        }
        Intent intent = new Intent(application, (Class<?>) cls);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pushCommonConfiguration.mApplication.getPackageName());
        sb.append(NotificationDeleteBroadcastReceiver.LIZIZ());
        intent.setAction(StringBuilderCache.release(sb));
        if (jSONObject != null) {
            bundle.putString(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        intent.putExtras(bundle);
        return PendingIntent.getBroadcast(pushCommonConfiguration.mApplication, (int) (j % 2147483647L), intent, 1140850688);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, NotificationBody notificationBody, Notification notification) {
        return buildNotification(context, intent, (Notification.Builder) null, notificationBody, notification, true);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, Notification.Builder builder, NotificationBody notificationBody) {
        return buildNotification(context, intent, builder, notificationBody, true);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, Notification.Builder builder, NotificationBody notificationBody, boolean z) {
        return buildNotification(context, intent, builder, notificationBody, (Notification) null, z);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, Notification.Builder builder, NotificationBody notificationBody, Notification notification, boolean z) {
        return buildNotification(context, intent, builder, notificationBody, notification, z, 0, "");
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, NotificationBody notificationBody, Notification notification, int i, String str) {
        return buildNotification(context, intent, null, notificationBody, notification, true, i, str);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, Notification.Builder builder, NotificationBody notificationBody, int i, String str) {
        return buildNotification(context, intent, builder, notificationBody, true, i, str);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, Notification.Builder builder, NotificationBody notificationBody, boolean z, int i, String str) {
        return buildNotification(context, intent, builder, notificationBody, null, z, i, str);
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotificationService
    public IPushNotification buildNotification(Context context, Intent intent, Notification.Builder builder, NotificationBody notificationBody, Notification notification, boolean z, int i, String str) {
        if (notification != null) {
            C451370HgC c451370HgC = (C451370HgC) C451370HgC.LJJ();
            if (c451370HgC.b == null) {
                synchronized (c451370HgC) {
                    if (c451370HgC.b == null) {
                        c451370HgC.b = new C451570HgW();
                    }
                }
            }
            c451370HgC.b.LIZ(context, notification, notificationBody);
            return new PushNotification(context, notification, null, null, notificationBody, intent);
        }
        if (context != null && intent != null && notificationBody != null) {
            if (notificationBody.imageType != 0 && notificationBody.imageBitmap == null) {
                notificationBody.imageBitmap = ((C451300Hg5) ((C451370HgC) C451370HgC.LJJ()).LJJI()).LIZ(notificationBody.imageUrl);
            }
            return ((C451570HgW) ((C451370HgC) C451370HgC.LJJ()).LJJII()).LIZIZ(context, intent, builder, notificationBody, z, i, str);
        }
        return null;
    }
}
