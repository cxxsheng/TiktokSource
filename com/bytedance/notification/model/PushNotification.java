package com.bytedance.notification.model;

import X.AbstractViewOnTouchListenerC452020HhF;
import X.C02ZK;
import X.C0HAY;
import X.C0HLN;
import X.C0HZA;
import X.C451370HgC;
import X.C451400HgF;
import X.C451440HgJ;
import X.C451500HgP;
import X.InterfaceC450790HfG;
import X.InterfaceC451430HgI;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.IPushNotification;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.notification.NotificationDeleteBroadcastReceiver;
import com.bytedance.notification.SmpNotificationDeleteBroadcastReceiver;
import com.bytedance.notification.extra.ProxyNotificationExtra;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.bytedance.notification.supporter.impl.NotificationReminderServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class PushNotification implements IPushNotification {
    public final C451500HgP mBannerNotification;
    public Context mContext;
    public final Notification mNotification;
    public final NotificationBody mNotificationBody;
    public PushNotificationExtra mPushNotificationExtra;
    public final Intent mTargetIntent;
    public final String TAG = "PushNotification";
    public final String APP_NOTIFY_TAG = "app_notify";

    public static void com_bytedance_notification_model_PushNotification_1526206590_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo, String str) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            applicationInfo.packageName = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            applicationInfo.packageName = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1526206590);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            applicationInfo.packageName = str;
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, null, extraInfo, true);
        }
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotification
    public Notification getNotification() {
        return this.mNotification;
    }

    @Override // com.bytedance.android.service.manager.push.notification.IPushNotification
    public void show() throws JSONException, IllegalAccessException, IllegalArgumentException {
        show("app_notify", (int) (this.mNotificationBody.id % 2147483647L));
    }

    /* JADX WARN: Type inference failed for: r17v0, types: [X.0HgN] */
    @Override // com.bytedance.android.service.manager.push.notification.IPushNotification
    public void show(final String str, final int i) throws JSONException, IllegalAccessException, IllegalArgumentException {
        Field field;
        PendingIntent pendingIntentLJIIL;
        final Notification notification = this.mNotification;
        if (notification == null) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (notification.contentIntent == null) {
            notification.contentIntent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this.mContext, i, this.mTargetIntent, 67108864);
        }
        final NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        PushNotificationExtra pushNotificationExtra = this.mPushNotificationExtra;
        Uri sound = null;
        if (pushNotificationExtra != null) {
            ProxyNotificationExtra proxyNotificationExtra = pushNotificationExtra.z;
            if (proxyNotificationExtra != null && proxyNotificationExtra.l == 2) {
                Iterator<String> itKeys = proxyNotificationExtra.g.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = proxyNotificationExtra.g.opt(next);
                    if (objOpt != null) {
                        if (objOpt instanceof Boolean) {
                            notification.extras.putBoolean(next, ((Boolean) objOpt).booleanValue());
                        } else if (objOpt instanceof String) {
                            notification.extras.putString(next, (String) objOpt);
                        }
                    }
                }
                ApplicationInfo applicationInfo = new ApplicationInfo();
                com_bytedance_notification_model_PushNotification_1526206590_android_content_pm_ApplicationInfo_packageName(applicationInfo, proxyNotificationExtra.h);
                notification.extras.putParcelable("android.appInfo", applicationInfo);
                C451400HgF c451400HgF = (C451400HgF) ((C451370HgC) C451370HgC.LJJ()).LJJIII();
                if (c451400HgF.LIZ == null) {
                    try {
                        c451400HgF.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJIIIIZZ(NotificationManager.class, "getService", new Class[0]), null, new Object[0]);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.no.supporter.im.SystemServiceImpl", "getNotificationService", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJFF("SystemServiceImpl", "error when get mNotificationService ", th);
                    }
                }
                Object obj = c451400HgF.LIZ;
                InterfaceC451430HgI interfaceC451430HgILJJIII = ((C451370HgC) C451370HgC.LJJ()).LJJIII();
                Context context = this.mContext;
                C451400HgF c451400HgF2 = (C451400HgF) interfaceC451430HgILJJIII;
                if (c451400HgF2.LIZIZ == -1) {
                    try {
                        c451400HgF2.LIZIZ = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJIIIIZZ(UserHandle.class, "getIdentifier", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJIIIIZZ(Context.class, "getUser", new Class[0]), context, new Object[0]), new Object[0])).intValue();
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.no.supporter.im.SystemServiceImpl", "getCurUid", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJFF("SystemServiceImpl", "error when get mCurUid ", th2);
                    }
                }
                int i3 = c451400HgF2.LIZIZ;
                if (obj != null && i3 != -1) {
                    Object[] objArr = {proxyNotificationExtra.j, proxyNotificationExtra.k, null, Integer.valueOf(i), notification, Integer.valueOf(i3)};
                    Method method = C02ZK.LIZ;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LIZIZ(obj.getClass(), objArr), obj, objArr);
                        return;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.ut.DoubleReflectUtils", "callInstanceMethod", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        throw new IllegalAccessError(e.getMessage());
                    } catch (IllegalArgumentException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.pus.ut.DoubleReflectUtils", "callInstanceMethod", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        throw e2;
                    } catch (InvocationTargetException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.pus.ut.DoubleReflectUtils", "callInstanceMethod", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        throw new IllegalStateException(e3.getCause());
                    }
                }
                return;
            }
            C451500HgP c451500HgP = this.mBannerNotification;
            if (c451500HgP != null && pushNotificationExtra.p == 1 && (pendingIntentLJIIL = c451500HgP.LJIIL(this.mContext)) != null) {
                notification.priority = 2;
                notification.category = "call";
                notification.fullScreenIntent = pendingIntentLJIIL;
                notification.flags |= 128;
            }
            if (pushNotificationExtra.I > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pushNotificationExtra.flags is :");
                sb.append(pushNotificationExtra.I);
                C0HZA.LIZIZ("PushNotification", StringBuilderCache.release(sb));
                notification.flags |= pushNotificationExtra.I;
            }
            if (pushNotificationExtra.LIZJ()) {
                InterfaceC450790HfG interfaceC450790HfGLJJ = C451370HgC.LJJ();
                Context context2 = this.mContext;
                C451370HgC c451370HgC = (C451370HgC) interfaceC450790HfGLJJ;
                if (c451370HgC.e == null) {
                    synchronized (c451370HgC) {
                        if (c451370HgC.e == null) {
                            c451370HgC.e = new NotificationReminderServiceImpl(context2);
                        }
                    }
                }
                NotificationReminderServiceImpl notificationReminderServiceImpl = c451370HgC.e;
                long j = this.mNotificationBody.id;
                ?? r17 = new Object() { // from class: X.0HgN
                    public final void LIZ() {
                        this.LJ.showNotificationInternal(notificationManager, str, i, notification);
                    }
                };
                notificationReminderServiceImpl.getClass();
                if (pushNotificationExtra.LIZJ() && i2 >= 26) {
                    Context context3 = notificationReminderServiceImpl.LJFF;
                    NotificationManager notificationManager2 = (NotificationManager) context3.getSystemService("notification");
                    boolean z = true;
                    boolean z2 = true;
                    for (NotificationChannel notificationChannel : notificationManager2.getNotificationChannels()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((Object) notificationChannel.getName());
                        sb2.append(Constants.COLON_SEPARATOR);
                        sb2.append(notificationChannel.getImportance());
                        sb2.append(" ");
                        sb2.append(notificationChannel.getSound());
                        sb2.append(" ");
                        sb2.append(notificationChannel.shouldVibrate());
                        C0HZA.LIZIZ("NotificationReminderServiceImpl", StringBuilderCache.release(sb2));
                        if (notificationChannel.getSound() != null) {
                            sound = notificationChannel.getSound();
                            z = false;
                        }
                        if (notificationChannel.shouldVibrate()) {
                            z2 = false;
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[onReminderResult]allOfSoundIsNull:");
                    sb3.append(z);
                    sb3.append(" allOfVibrateIsNull:");
                    sb3.append(z2);
                    C0HZA.LIZIZ("NotificationReminderServiceImpl", StringBuilderCache.release(sb3));
                    NotificationChannel notificationChannel2 = notificationManager2.getNotificationChannel("push");
                    if (ToolUtils.LIZLLL(context3) != 1) {
                        NotificationReminderServiceImpl.LIZ(j, "all", "notification are not enabled", false);
                        pushNotificationExtra.B = false;
                        pushNotificationExtra.C = false;
                        pushNotificationExtra.D = false;
                    } else if (notificationChannel2 != null && notificationChannel2.getImportance() != 0) {
                        notificationReminderServiceImpl.LIZJ = notificationChannel2.getSound();
                        long[] vibrationPattern = notificationChannel2.getVibrationPattern();
                        if (vibrationPattern != null) {
                            notificationReminderServiceImpl.LIZLLL = vibrationPattern;
                        }
                        notificationReminderServiceImpl.LJ = notificationChannel2.shouldVibrate();
                        if (notificationReminderServiceImpl.LIZJ == null) {
                            if (!z) {
                                NotificationReminderServiceImpl.LIZ(j, "sound", "notification sound is null", false);
                                pushNotificationExtra.B = false;
                            } else if (sound != null) {
                                notificationReminderServiceImpl.LIZJ = sound;
                            } else {
                                notificationReminderServiceImpl.LIZJ = Uri.parse("content://settings/system/notification_sound");
                            }
                        }
                        AudioManager audioManager = notificationReminderServiceImpl.LJI;
                        if (audioManager == null) {
                            NotificationReminderServiceImpl.LIZ(j, "sound", "audio manager is null", false);
                            pushNotificationExtra.B = false;
                        } else {
                            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 1);
                            int ringerMode = notificationReminderServiceImpl.LJI.getRingerMode();
                            if (pushNotificationExtra.B) {
                                if (ringerMode < 2) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("ringerMode<=RINGER_MODE_NORMAL,ringerMode is ");
                                    sb4.append(ringerMode);
                                    NotificationReminderServiceImpl.LIZ(j, "sound", StringBuilderCache.release(sb4), false);
                                    pushNotificationExtra.B = false;
                                } else if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume <= 0) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("systemVolume<=0,systemVolume is ");
                                    sb5.append(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume);
                                    NotificationReminderServiceImpl.LIZ(j, "sound", StringBuilderCache.release(sb5), false);
                                    pushNotificationExtra.B = false;
                                } else {
                                    int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(notificationReminderServiceImpl.LJI, 3);
                                    int i4 = notificationReminderServiceImpl.LJIIIIZZ;
                                    if (i4 == 0) {
                                        if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 <= 0) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("mediaVolume<=0 when mNotificationSoundMode==SOUND_WHEN_MEDIA_NOT_MUTE,mediaVolume is ");
                                            sb6.append(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2);
                                            NotificationReminderServiceImpl.LIZ(j, "sound", StringBuilderCache.release(sb6), false);
                                            pushNotificationExtra.B = false;
                                        }
                                    } else if (i4 == 1) {
                                        if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 < iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume) {
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("mediaVolume<=systemVolume when mNotificationSoundMode==SOUND_WHEN_MEDIA_BIGGER_SYSTEM,mediaVolume is ");
                                            sb7.append(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2);
                                            NotificationReminderServiceImpl.LIZ(j, "sound", StringBuilderCache.release(sb7), false);
                                            pushNotificationExtra.B = false;
                                        }
                                    } else {
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("NotificationSoundMode is invalid,NotificationSoundMode is ");
                                        sb8.append(notificationReminderServiceImpl.LJIIIIZZ);
                                        NotificationReminderServiceImpl.LIZ(j, "sound", StringBuilderCache.release(sb8), false);
                                        pushNotificationExtra.B = false;
                                    }
                                }
                            }
                            if (!notificationReminderServiceImpl.LJ && z2) {
                                notificationReminderServiceImpl.LJ = true;
                            }
                            if (!notificationReminderServiceImpl.LJ) {
                                NotificationReminderServiceImpl.LIZ(j, "vibration", "push channel's vibrate be closed", false);
                                pushNotificationExtra.C = false;
                            } else if (ringerMode < 1) {
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("ringerMode<=RINGER_MODE_VIBRATE,ringerMode is ");
                                sb9.append(ringerMode);
                                NotificationReminderServiceImpl.LIZ(j, "vibration", StringBuilderCache.release(sb9), false);
                                pushNotificationExtra.C = false;
                            } else if (!notificationReminderServiceImpl.LJIIJJI.hasVibrator()) {
                                NotificationReminderServiceImpl.LIZ(j, "vibration", "cur device not support vibrate", false);
                                pushNotificationExtra.C = false;
                            } else if (pushNotificationExtra.C && notificationReminderServiceImpl.LIZLLL == null) {
                                if (ToolUtils.LJJIIZI("vivo")) {
                                    notificationReminderServiceImpl.LIZLLL = notificationReminderServiceImpl.LIZIZ;
                                } else {
                                    notificationReminderServiceImpl.LIZLLL = notificationReminderServiceImpl.LIZ;
                                }
                            }
                        }
                    } else {
                        NotificationReminderServiceImpl.LIZ(j, "all", "push channel is close", false);
                        pushNotificationExtra.B = false;
                        pushNotificationExtra.C = false;
                        pushNotificationExtra.D = false;
                    }
                    if (!pushNotificationExtra.LIZJ()) {
                        C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]useSelfReminder after checkDeviceStatus is false,show notification directly");
                        r17.LIZ();
                        return;
                    }
                    Context context4 = notificationReminderServiceImpl.LJFF;
                    if (notificationReminderServiceImpl.LJII.getNotificationChannel("important_push") == null) {
                        NotificationChannel notificationChannel3 = new NotificationChannel("important_push", context4.getString(R.string.__res_0x7f114df0), 4);
                        notificationChannel3.setShowBadge(false);
                        notificationChannel3.enableVibration(false);
                        notificationChannel3.setSound(null, null);
                        notificationChannel3.enableLights(true);
                        notificationReminderServiceImpl.LJII.createNotificationChannel(notificationChannel3);
                    }
                    NotificationChannel notificationChannel4 = notificationReminderServiceImpl.LJII.getNotificationChannel("important_push");
                    if (notificationChannel4 != null && notificationChannel4.getImportance() > 0) {
                        C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]everything is ready,reminder user cur notification");
                        if (pushNotificationExtra.D) {
                            C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]mBrightScreen is true,wakeup screen");
                            if (!pushNotificationExtra.D) {
                                C0HZA.LJIIIZ("NotificationReminderServiceImpl", "[wakeupScreen]enable is false,do nothing");
                            } else {
                                PowerManager powerManager = notificationReminderServiceImpl.LJIIL;
                                if (powerManager == null) {
                                    C0HZA.LJIIIZ("NotificationReminderServiceImpl", "[wakeupScreen]mPowerManager is null,do nothing");
                                    NotificationReminderServiceImpl.LIZ(j, "bright_screen", "power manager is null", false);
                                } else if (powerManager.isScreenOn()) {
                                    C0HZA.LJIIIZ("NotificationReminderServiceImpl", "[wakeupScreen]cur is screen on,do nothing");
                                    NotificationReminderServiceImpl.LIZ(j, "bright_screen", "cur is screen on", false);
                                } else {
                                    C0HZA.LIZIZ("NotificationReminderServiceImpl", "[playSound]final wakeup screen");
                                    try {
                                        PowerManager.WakeLock wakeLockNewWakeLock = notificationReminderServiceImpl.LJIIL.newWakeLock(268435466, "BDPush:NotificationReminderServiceImpl");
                                        wakeLockNewWakeLock.acquire(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                        wakeLockNewWakeLock.release();
                                        NotificationReminderServiceImpl.LIZ(j, "bright_screen", "success", true);
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.b.no.supporter.im.NotificationReminderServiceImpl", "wakeupScreen", "java/lang/Throwable", ProfileManager.VERSION);
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("exception:");
                                        sb10.append(th3.getMessage());
                                        NotificationReminderServiceImpl.LIZ(j, "bright_screen", StringBuilderCache.release(sb10), false);
                                        C0HZA.LJFF("NotificationReminderServiceImpl", "[playSound]error when wakeup screen ", th3);
                                    }
                                }
                            }
                        }
                        if ((pushNotificationExtra.B || pushNotificationExtra.C) && (field = notificationReminderServiceImpl.LJIIIZ) != null) {
                            try {
                                field.set(notification, "important_push");
                            } catch (IllegalAccessException e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.no.supporter.im.NotificationReminderServiceImpl", "showNotificationWithReminder", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            }
                        }
                        C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]show notification to notification bar");
                        r17.LIZ();
                        if (!TextUtils.equals(notification.getChannelId(), "important_push")) {
                            C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]notification.getChannelId is not IMPORTANT_PUSH_CHANNEL_ID,maybe change channel failed,cancel reminder");
                            return;
                        } else if (ToolUtils.LJJIIZI("oppo")) {
                            notificationReminderServiceImpl.LIZIZ(j, pushNotificationExtra.B);
                            notificationReminderServiceImpl.LIZJ(j, pushNotificationExtra.C);
                            return;
                        } else {
                            notificationReminderServiceImpl.LIZJ(j, pushNotificationExtra.C);
                            notificationReminderServiceImpl.LIZIZ(j, pushNotificationExtra.B);
                            return;
                        }
                    }
                    C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]important notification channel is null,show notification directly");
                    r17.LIZ();
                    return;
                }
                C0HZA.LIZIZ("NotificationReminderServiceImpl", "[showNotificationWithReminder]useSelfReminder is false,show notification directly");
                r17.LIZ();
                return;
            }
        }
        showNotificationInternal(notificationManager, str, i, notification);
    }

    public void showNotificationInternal(NotificationManager notificationManager, String str, int i, Notification notification) {
        Boolean bool;
        AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF;
        notificationManager.notify(str, i, notification);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show  notification , notificationId is ");
        sb.append(i);
        C0HZA.LIZIZ("PushNotification", StringBuilderCache.release(sb));
        C451500HgP c451500HgP = this.mBannerNotification;
        if (c451500HgP != null && (abstractViewOnTouchListenerC452020HhF = c451500HgP.a) != null) {
            abstractViewOnTouchListenerC452020HhF.LJJIII(i, str);
        }
        if (!TextUtils.isEmpty(this.mNotificationBody.androidGroup)) {
            C451440HgJ c451440HgJLIZ = C451440HgJ.LIZ();
            String str2 = this.mNotificationBody.androidGroup;
            c451440HgJLIZ.getClass();
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("on notification show , group is ");
                sb2.append(str2);
                C0HZA.LIZIZ("NotificationGroupHelper", StringBuilderCache.release(sb2));
                synchronized (c451440HgJLIZ.LIZIZ) {
                    Integer num = (Integer) ((ConcurrentHashMap) c451440HgJLIZ.LIZIZ).get(str2);
                    if (num == null) {
                        num = 0;
                    }
                    ((ConcurrentHashMap) c451440HgJLIZ.LIZIZ).put(str2, Integer.valueOf(num.intValue() + 1));
                }
            }
            C451440HgJ c451440HgJLIZ2 = C451440HgJ.LIZ();
            NotificationBody notificationBody = this.mNotificationBody;
            String str3 = notificationBody.androidGroup;
            int i2 = notificationBody.groupFoldNum;
            Integer num2 = (Integer) ((ConcurrentHashMap) c451440HgJLIZ2.LIZIZ).get(str3);
            if (num2 != null && num2.intValue() == i2 && ((bool = (Boolean) ((ConcurrentHashMap) c451440HgJLIZ2.LIZ).get(str3)) == null || !bool.booleanValue())) {
                ((ConcurrentHashMap) c451440HgJLIZ2.LIZ).put(str3, Boolean.TRUE);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("need show summary notification for  ");
                sb3.append(str3);
                C0HZA.LIZIZ("NotificationGroupHelper", StringBuilderCache.release(sb3));
                int iCurrentTimeMillis = (int) ((System.currentTimeMillis() + i) % 2147483647L);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("show groupSummary notification :");
                sb4.append(this.mNotificationBody.androidGroup);
                sb4.append(" notificationId is ");
                sb4.append(iCurrentTimeMillis);
                C0HZA.LIZIZ("PushNotification", StringBuilderCache.release(sb4));
                String str4 = this.mNotificationBody.channelId;
                if (!C0HLN.LIZ(this.mContext, str4)) {
                    str4 = "push";
                }
                Notification notificationBuildGroupSummaryNotification = buildGroupSummaryNotification(this.mContext, str4, this.mNotificationBody.androidGroup, notification, iCurrentTimeMillis);
                if (notificationBuildGroupSummaryNotification != null) {
                    notificationManager.notify(str, iCurrentTimeMillis, notificationBuildGroupSummaryNotification);
                    return;
                }
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("need't show summary notification for  ");
            sb5.append(str3);
            sb5.append(" groupCount is ");
            sb5.append(num2);
            sb5.append(" groupFoldNum is ");
            sb5.append(i2);
            C0HZA.LIZIZ("NotificationGroupHelper", StringBuilderCache.release(sb5));
        }
    }

    private Notification buildGroupSummaryNotification(Context context, String str, String str2, Notification notification, int i) {
        Class cls;
        if (ToolUtils.LJJIIZ(C0HAY.LIZ)) {
            cls = SmpNotificationDeleteBroadcastReceiver.class;
        } else {
            cls = NotificationDeleteBroadcastReceiver.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(NotificationDeleteBroadcastReceiver.LIZIZ());
        intent.setAction(StringBuilderCache.release(sb));
        intent.putExtra("msg_type", "summary_notification");
        intent.putExtra("group", str2);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, 67108864);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, str);
        builder.setContentText("");
        builder.setContentTitle("");
        builder.setGroup(str2);
        builder.setSmallIcon(R.drawable.status_icon);
        builder.setAutoCancel(false);
        builder.setDeleteIntent(broadcast);
        builder.setGroupSummary(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = notification.when;
        if (j > jCurrentTimeMillis) {
            builder.setWhen(j + 1);
            builder.setShowWhen(false);
        }
        return builder.build();
    }

    public PushNotification(Context context, Notification notification, PushNotificationExtra pushNotificationExtra, C451500HgP c451500HgP, NotificationBody notificationBody, Intent intent) {
        this.mContext = context;
        this.mNotification = notification;
        this.mPushNotificationExtra = pushNotificationExtra;
        this.mBannerNotification = c451500HgP;
        this.mNotificationBody = notificationBody;
        this.mTargetIntent = intent;
    }
}
