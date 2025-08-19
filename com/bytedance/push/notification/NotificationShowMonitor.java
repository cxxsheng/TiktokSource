package com.bytedance.push.notification;

import X.C02T0;
import X.C02ZK;
import X.C0HAY;
import X.C0HB5;
import X.C0HI4;
import X.C0HTK;
import X.C0HZA;
import X.C440770HAa;
import X.C448290HbE;
import X.C448340HbJ;
import X.C449590HdK;
import X.RunnableC449640HdP;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.notification.INotificationMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NotificationShowMonitor extends BaseJson implements INotificationMonitorService {
    public static NotificationShowMonitor mNotificationShowMonitor;
    public long mLastMonitorNotificationFromOthersAppTimeStamp;
    public final String TAG = "PushMonitorShowService";
    public final String EVENT_NAME_BD_NOTIFICATION_MONITOR_EVENT = "bdpush_notification_event";
    public final String EVENT_NAME_BD_NOTIFICATION_INTERCEPT_EVENT = "bdpush_notification_intercept_event";
    public final int MAX_SIZE_TARGET_PKG_MAP = 10;
    public final Map<Object, String> mTargetPkgMap = new MaxSizeHashMap(10);
    public final AtomicBoolean mInit = new AtomicBoolean(false);
    public List<String> reportedHistory = new CopyOnWriteArrayList();

    /* renamed from: com_bytedance_push_notification_NotificationShowMonitor_-577514605_android_content_ComponentName_getPackageName, reason: not valid java name */
    public static String m623x1d5059ee(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-577514605);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    @Override // com.bytedance.android.service.manager.push.notification.INotificationMonitorService
    public boolean enableMonitorNotificationShow() {
        return C448290HbE.LIZ().LIZ;
    }

    public static NotificationShowMonitor inst() {
        if (mNotificationShowMonitor == null) {
            synchronized (NotificationShowMonitor.class) {
                if (mNotificationShowMonitor == null) {
                    mNotificationShowMonitor = new NotificationShowMonitor();
                }
            }
        }
        return mNotificationShowMonitor;
    }

    public void init() {
        if (this.mInit.getAndSet(true)) {
            return;
        }
        ThreadPlus.runOnChildThread(new RunnableC449640HdP(this));
    }

    private String getStack() {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
            if (TextUtils.equals(stackTraceElement.getClassName(), "android.app.Service") && TextUtils.equals(stackTraceElement.getMethodName(), "startForeground")) {
                sb.append("android.app.Service#startForeground");
            } else if (TextUtils.equals(stackTraceElement.getClassName(), "android.app.NotificationManager") && TextUtils.equals(stackTraceElement.getMethodName(), "notifyAsUser")) {
                sb.append("android.app.NotificationManager#notifyAsUser");
            } else {
                if (z) {
                    sb.append(String.format(" <- %s#%s#%s", stackTraceElement.getClassName(), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber())));
                }
            }
            z = true;
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:4:0x0003, B:6:0x0014, B:9:0x0031, B:13:0x004c, B:17:0x0054, B:20:0x005e, B:22:0x008e, B:23:0x0094, B:25:0x009a, B:27:0x00a6, B:40:0x012b, B:28:0x00c5, B:30:0x00d1, B:31:0x00d7, B:33:0x00dd, B:35:0x00e9, B:36:0x0108, B:38:0x011b, B:39:0x0123, B:41:0x012f, B:43:0x013b, B:44:0x0140, B:45:0x016d), top: B:53:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0108 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:4:0x0003, B:6:0x0014, B:9:0x0031, B:13:0x004c, B:17:0x0054, B:20:0x005e, B:22:0x008e, B:23:0x0094, B:25:0x009a, B:27:0x00a6, B:40:0x012b, B:28:0x00c5, B:30:0x00d1, B:31:0x00d7, B:33:0x00dd, B:35:0x00e9, B:36:0x0108, B:38:0x011b, B:39:0x0123, B:41:0x012f, B:43:0x013b, B:44:0x0140, B:45:0x016d), top: B:53:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011b A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:4:0x0003, B:6:0x0014, B:9:0x0031, B:13:0x004c, B:17:0x0054, B:20:0x005e, B:22:0x008e, B:23:0x0094, B:25:0x009a, B:27:0x00a6, B:40:0x012b, B:28:0x00c5, B:30:0x00d1, B:31:0x00d7, B:33:0x00dd, B:35:0x00e9, B:36:0x0108, B:38:0x011b, B:39:0x0123, B:41:0x012f, B:43:0x013b, B:44:0x0140, B:45:0x016d), top: B:53:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:4:0x0003, B:6:0x0014, B:9:0x0031, B:13:0x004c, B:17:0x0054, B:20:0x005e, B:22:0x008e, B:23:0x0094, B:25:0x009a, B:27:0x00a6, B:40:0x012b, B:28:0x00c5, B:30:0x00d1, B:31:0x00d7, B:33:0x00dd, B:35:0x00e9, B:36:0x0108, B:38:0x011b, B:39:0x0123, B:41:0x012f, B:43:0x013b, B:44:0x0140, B:45:0x016d), top: B:53:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void monitorNotificationFromOthersApp() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.notification.NotificationShowMonitor.monitorNotificationFromOthersApp():void");
    }

    public void removeContentIntent(PendingIntent pendingIntent) {
        try {
            this.mTargetPkgMap.remove(pendingIntent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationShowMonitor", "removeContentIntent", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PushMonitorShowService", "error when removeContentIntent ", th);
        }
    }

    private boolean isEmptyNotification(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return false;
        }
        if (!TextUtils.isEmpty(bundle.getString("android.title")) && !TextUtils.isEmpty(notification.extras.getString("android.text"))) {
            return false;
        }
        return true;
    }

    public String getContentIntentFromPendingIntent(PendingIntent pendingIntent) {
        try {
            return this.mTargetPkgMap.get(C02ZK.LIZLLL(IntentSender.class, "mTarget").get(pendingIntent.getIntentSender()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationShowMonitor", "getContentIntentFromPendingIntent", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PushMonitorShowService", "error when getContentIntentFromPendingIntent ", th);
            return null;
        }
    }

    public void onOthersAppNotification(StatusBarNotification statusBarNotification) {
        NotificationManager notificationManager;
        Notification notification = statusBarNotification.getNotification();
        C448290HbE c448290HbELIZ = C448290HbE.LIZ();
        C449590HdK c449590HdK = new C449590HdK(notification, 3, c448290HbELIZ.LJIIL);
        try {
            String str = (String) C02ZK.LIZLLL(StatusBarNotification.class, "opPkg").get(statusBarNotification);
            c449590HdK.j = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onOthersAppNotification]opPkg:");
            sb.append(str);
            C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationShowMonitor", "onOthersAppNotification", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PushMonitorShowService", "[onOthersAppNotification]error when get opPkg ", th);
        }
        boolean zIsValidNotificationStyle = isValidNotificationStyle(c449590HdK, notification);
        c449590HdK.e = zIsValidNotificationStyle;
        if (zIsValidNotificationStyle && !c449590HdK.f && !c448290HbELIZ.LIZIZ) {
            C0HZA.LIZIZ("PushMonitorShowService", "[onOthersAppNotification]not report cur notificationEvent because cur notification is valid and mNotificationMonitorSettingsModel.reportValidNotification is false");
            return;
        }
        JSONObject jSONObjectLJJI = c449590HdK.LJJI();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onOthersAppNotification]notificationEvent is ");
        sb2.append(jSONObjectLJJI);
        C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb2));
        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_notification_event", jSONObjectLJJI);
        if (zIsValidNotificationStyle || (notificationManager = (NotificationManager) C0HAY.LIZ.getSystemService("notification")) == null) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[onOthersAppNotification]auto cancel cur invalid notification,tag:");
        sb3.append(statusBarNotification.getTag());
        sb3.append(" id:");
        sb3.append(statusBarNotification.getId());
        C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb3));
        notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
    }

    private void onNotificationIntercept(final C449590HdK c449590HdK, final String str) {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HdL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObjectLJJI = c449590HdK.LJJI();
                try {
                    jSONObjectLJJI.put(MiPushCommandMessage.KEY_REASON, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationShowMonitor$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HZA.LJFF("PushMonitorShowService", "error when put reason to params ", th);
                }
                C0HZA.LIZIZ("PushMonitorShowService", "[onNotificationIntercept]bdpush_notification_intercept_event params is " + jSONObjectLJJI);
                PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_notification_intercept_event", jSONObjectLJJI);
            }
        });
    }

    @Override // com.bytedance.android.service.manager.push.notification.INotificationMonitorService
    public void onPendingIntent(Object obj, Intent intent) {
        ComponentName component;
        if (intent != null && obj != null) {
            String strM623x1d5059ee = intent.getPackage();
            if (TextUtils.isEmpty(strM623x1d5059ee) && (component = intent.getComponent()) != null) {
                strM623x1d5059ee = m623x1d5059ee(component);
            }
            if (!TextUtils.isEmpty(strM623x1d5059ee)) {
                this.mTargetPkgMap.put(obj, strM623x1d5059ee);
            }
        }
    }

    @Override // com.bytedance.android.service.manager.push.notification.INotificationMonitorService
    public boolean onForeGroundNotificationShow(ComponentName componentName, Notification notification) {
        C448290HbE c448290HbELIZ = C448290HbE.LIZ();
        this.reportedHistory.add(getNotificationIdStr("fore_ground", 0, notification));
        final C449590HdK c449590HdK = new C449590HdK(notification, componentName, c448290HbELIZ.LJIIL);
        final boolean zIsValidNotificationStyle = isValidNotificationStyle(c449590HdK, notification);
        c449590HdK.h = getStack();
        if (zIsValidNotificationStyle && !c449590HdK.f && !c448290HbELIZ.LIZIZ) {
            C0HZA.LIZIZ("PushMonitorShowService", "[onForeGroundNotificationShow]not report cur notificationEvent because cur notification is valid and mNotificationMonitorSettingsModel.reportValidNotification is false");
        } else {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HdN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C449590HdK c449590HdK2 = c449590HdK;
                    c449590HdK2.e = zIsValidNotificationStyle;
                    JSONObject jSONObjectLJJI = c449590HdK2.LJJI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onForeGroundNotificationShow]notificationEvent is ");
                    sb.append(jSONObjectLJJI);
                    C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb));
                    PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_notification_event", jSONObjectLJJI);
                }
            });
        }
        if (c448290HbELIZ.LIZLLL) {
            return zIsValidNotificationStyle;
        }
        if (!zIsValidNotificationStyle) {
            C0HZA.LJIIIZ("PushMonitorShowService", "[onForeGroundNotificationShow]cur foreground notification is invalid but  allowInterceptForegroundNotification is false,not intercept");
            return true;
        }
        return true;
    }

    public boolean needInterceptNotificationForTargetText(C449590HdK c449590HdK, Notification notification) {
        if (notification == null) {
            C0HZA.LJ("PushMonitorShowService", "[needInterceptNotificationForTargetText]not target notification because cur notification is null");
            return false;
        }
        List<C0HB5> list = C448290HbE.LIZ().LJIILIIL;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                Bundle bundle = notification.extras;
                if (bundle != null) {
                    String string = bundle.getString("android.title");
                    String string2 = notification.extras.getString("android.text");
                    String string3 = notification.extras.getString("android.bigText");
                    String string4 = notification.extras.getString("android.tickerText");
                    if (C0HZA.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[needInterceptNotificationForTargetText]title:");
                        sb.append(string);
                        sb.append(" text:");
                        sb.append(string2);
                        sb.append(" bigText:");
                        sb.append(string3);
                        sb.append(" tickerText:");
                        sb.append(string4);
                        C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb));
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C0HB5 c0hb5 = (C0HB5) it.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[needInterceptNotificationForTargetText]try match text with targetTextMonitorModel:");
                        sb2.append(c0hb5);
                        C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb2));
                        if (C02T0.LIZ(string, c0hb5.a) || C02T0.LIZ(string2, c0hb5.a) || C02T0.LIZ(string3, c0hb5.a) || C02T0.LIZ(string4, c0hb5.a)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[needInterceptNotificationForTargetText]cur notification match the targetTextReg,targetTextReg:");
                            sb3.append(c0hb5);
                            sb3.append(" title:");
                            sb3.append(string);
                            sb3.append(" text:");
                            sb3.append(string2);
                            sb3.append(" bigText:");
                            sb3.append(string3);
                            sb3.append(" tickerText:");
                            sb3.append(string4);
                            C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb3));
                            c449590HdK.i = c0hb5.b;
                            c449590HdK.g = c0hb5.a;
                            c449590HdK.f = true;
                            return c0hb5.c;
                        }
                    }
                    C0HZA.LJIIIZ("PushMonitorShowService", "[needInterceptNotificationForTargetText]text not match any targetTextReg");
                    return false;
                }
                C0HZA.LJIIIZ("PushMonitorShowService", "[needInterceptNotificationForTargetText]not match target text because notification.extras is null");
                return false;
            }
        }
        C0HZA.LJIIIZ("PushMonitorShowService", "[needInterceptNotificationForTargetText]not match target text because  mNotificationMonitorSettingsModel.targetTextRegList is empty");
        return false;
    }

    public boolean isValidNotificationStyle(C449590HdK c449590HdK, Notification notification) {
        boolean z;
        NotificationChannel notificationChannel;
        Bundle bundle;
        List<String> list;
        int i = 0;
        if (notification == null) {
            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]invalid null notification");
            onNotificationIntercept(c449590HdK, "notification is null");
            return false;
        }
        C448290HbE c448290HbELIZ = C448290HbE.LIZ();
        if (!TextUtils.isEmpty(notification.getGroup()) && c448290HbELIZ.LJ && (list = c448290HbELIZ.LJFF) != null) {
            if (!((ArrayList) list).contains(notification.getGroup())) {
                C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because group is not null:" + notification.getGroup());
                onNotificationIntercept(c449590HdK, "notification has group");
                return false;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < notification.when && c448290HbELIZ.LJI) {
            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because notification#when is in the feature,currentTimeMillis is " + jCurrentTimeMillis + " notification#when is " + notification.when);
            onNotificationIntercept(c449590HdK, "notification want on top");
            return false;
        }
        int i2 = notification.flags;
        if ((i2 & 2) != 0 && c448290HbELIZ.LJII) {
            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because notification is want on top with on_going flag,flag is " + notification.flags);
            onNotificationIntercept(c449590HdK, "notification want on going");
            return false;
        }
        if ((i2 & 16) == 0 && c448290HbELIZ.LJIIIIZZ) {
            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because notification is not auto_cancel, flag is " + notification.flags);
            onNotificationIntercept(c449590HdK, "notification not auto cancel");
            return false;
        }
        if (c448290HbELIZ.LJIIIZ) {
            try {
                String contentIntentFromPendingIntent = getContentIntentFromPendingIntent(notification.contentIntent);
                if (!TextUtils.isEmpty(contentIntentFromPendingIntent) && !TextUtils.equals(contentIntentFromPendingIntent, C0HAY.LIZ.getPackageName())) {
                    onNotificationIntercept(c449590HdK, "target pendingIntent is others pkg");
                    C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because notification#contentIntent is invalid,targetPkg:" + contentIntentFromPendingIntent);
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationShowMonitor", "isValidNotificationStyle", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]error when parse target intent " + th);
            }
        }
        if (c448290HbELIZ.LJIIJJI != null && (bundle = notification.extras) != null) {
            String string = bundle.getString("android.template");
            if (!TextUtils.isEmpty(string) && ((ArrayList) c448290HbELIZ.LJIIJJI).contains(string)) {
                C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because cur template is in  needInterceptStyleList, template is " + string);
                onNotificationIntercept(c449590HdK, "invalid notification style");
                return false;
            }
        }
        int i3 = 1;
        if (c448290HbELIZ.LJIIJ != null) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Iterator it = ((ArrayList) c448290HbELIZ.LJIIJ).iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                if (list2.size() > i3) {
                    int length = stackTrace.length;
                    int i4 = 0;
                    while (i < length) {
                        StackTraceElement stackTraceElement = stackTrace[i];
                        if (i4 == list2.size() - 1) {
                            onNotificationIntercept(c449590HdK, "intercept by stack");
                            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because cur stack match the intercept stack");
                            return false;
                        }
                        if (TextUtils.equals(stackTraceElement.getClassName() + "#" + stackTraceElement.getMethodName() + "#" + stackTraceElement.getLineNumber(), (CharSequence) list2.get(i4))) {
                            i4++;
                        } else if (i4 > 0) {
                            i4 = 0;
                        }
                        i++;
                    }
                }
                i = 0;
                i3 = 1;
            }
        }
        try {
            C448340HbJ c448340HbJLJJJZ = ((PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class)).LJJJZ();
            if (c448340HbJLJJJZ.LIZ && Build.VERSION.SDK_INT >= 26 && C0HI4.LJII() && c448340HbJLJJJZ.LIZIZ == 2) {
                String channelId = notification.getChannelId();
                NotificationManager notificationManager = (NotificationManager) C0HAY.LIZ.getSystemService("notification");
                if (notificationManager != null && (notificationChannel = notificationManager.getNotificationChannel(channelId)) != null && notificationChannel.getImportance() > 2 && notification.extras.getInt("push_sdk_harmony_os4_channel_importance_expectation", 5) < notificationChannel.getImportance()) {
                    z = true;
                } else {
                    z = false;
                }
                if (TextUtils.isEmpty(notification.category)) {
                    z = true;
                }
                String string2 = notification.extras.getString("android.template", "");
                if (!string2.toLowerCase().contains("mediastyle")) {
                    if (!string2.toLowerCase().contains("decoratedmediacustomviewstyle") && z) {
                        return false;
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.no.NotificationShowMonitor", "isValidNotificationStyle", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (needInterceptNotificationForTargetText(c449590HdK, notification)) {
            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because cur is match target reg");
            onNotificationIntercept(c449590HdK, "target reg notification");
            return false;
        }
        if (c448290HbELIZ.LIZJ && isEmptyNotification(notification)) {
            C0HZA.LJ("PushMonitorShowService", "[isInvalidNotificationStyle]notification is invalid because cur is empty notification,intercept it");
            onNotificationIntercept(c449590HdK, "empty notification");
            return false;
        }
        return true;
    }

    public boolean onNotificationShow(String str, int i, Notification notification) {
        this.reportedHistory.add(getNotificationIdStr(str, i, notification));
        C448290HbE c448290HbELIZ = C448290HbE.LIZ();
        final C449590HdK c449590HdK = new C449590HdK(notification, 1, c448290HbELIZ.LJIIL);
        boolean zIsValidNotificationStyle = isValidNotificationStyle(c449590HdK, notification);
        c449590HdK.e = zIsValidNotificationStyle;
        c449590HdK.h = getStack();
        if (zIsValidNotificationStyle && !c449590HdK.f && !c448290HbELIZ.LIZIZ) {
            C0HZA.LIZIZ("PushMonitorShowService", "[onNotificationShow]not report cur notificationEvent because cur notification is valid and mNotificationMonitorSettingsModel.reportValidNotification is false");
            return zIsValidNotificationStyle;
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HdO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObjectLJJI = c449590HdK.LJJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onNotificationShow]notificationEvent is ");
                sb.append(jSONObjectLJJI);
                C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb));
                PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_notification_event", jSONObjectLJJI);
            }
        });
        return zIsValidNotificationStyle;
    }

    private String getNotificationIdStr(String str, int i, Notification notification) {
        try {
            Field fieldLIZLLL = C02ZK.LIZLLL(Notification.class, "creationTime");
            if (fieldLIZLLL != null) {
                return String.format("%s", Long.valueOf(((Long) fieldLIZLLL.get(notification)).longValue()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.NotificationShowMonitor", "getNotificationIdStr", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PushMonitorShowService", "[getNotificationIdStr]error when get creationTime ", th);
        }
        return String.format("%s-%s", str, Integer.valueOf(i));
    }
}
