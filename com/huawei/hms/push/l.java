package com.huawei.hms.push;

import O.O;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.api.push.TransActivity;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* loaded from: classes3.dex */
public class l {
    public static int a;

    public static Intent a(Context context, m mVar, int[] iArr, String str, int i) {
        Intent intent = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        intent.putExtra("selfshow_info", mVar.o()).putExtra("selfshow_token", mVar.y()).putExtra("selfshow_event_id", str).putExtra("selfshow_notify_id", iArr[0]).putExtra("selfshow_auto_clear_id", iArr[3]).setPackage(context.getPackageName()).setFlags(i);
        return intent;
    }

    public static boolean a(m mVar) {
        if (mVar != null) {
            return TextUtils.isEmpty(mVar.u()) && TextUtils.isEmpty(mVar.j());
        }
        return true;
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static void a(Notification.Builder builder) {
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
    }

    public static void c(m mVar, Notification.Builder builder) {
        builder.setTicker(mVar.x());
    }

    public static void a(m mVar, Notification.Builder builder) {
        boolean z = true;
        if (mVar.e() != 1) {
            z = false;
        }
        builder.setAutoCancel(z);
        builder.setOngoing(false);
    }

    public static void b(m mVar, Notification.Builder builder) {
        String strT = mVar.t();
        if (!TextUtils.isEmpty(strT)) {
            builder.setSubText(strT);
        }
    }

    public static void d(m mVar, Notification.Builder builder) {
        String strU = mVar.u();
        String strJ = mVar.j();
        if (TextUtils.isEmpty(strJ)) {
            builder.setContentText(strU);
            return;
        }
        builder.setContentText(strJ);
        if (!TextUtils.isEmpty(strU)) {
            builder.setContentTitle(strU);
        }
    }

    public static synchronized void a(Context context, m mVar) {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        Notification notificationA;
        if (context != null) {
            if (!a(mVar)) {
                HMSLog.d("PushSelfShowLog", "showNotification, the msg id = " + mVar.p());
                if (a == 0) {
                    a = (context.getPackageName() + System.currentTimeMillis()).hashCode();
                }
                if (TextUtils.isEmpty(mVar.l())) {
                    String strQ = mVar.q();
                    if (!TextUtils.isEmpty(strQ)) {
                        int iHashCode4 = strQ.hashCode();
                        mVar.a(iHashCode4);
                        HMSLog.d("PushSelfShowLog", "notification msgTag = " + iHashCode4);
                    }
                    if (mVar.s() != -1) {
                        iHashCode = mVar.s();
                        iHashCode2 = (mVar.k() + System.currentTimeMillis()).hashCode();
                        i = iHashCode2 + 1;
                        iHashCode3 = (mVar.s() + mVar.k() + context.getPackageName()).hashCode();
                    } else {
                        iHashCode = a + 1;
                        iHashCode2 = iHashCode + 1;
                        i = iHashCode2 + 1;
                        iHashCode3 = i + 1;
                        a = iHashCode3;
                    }
                } else {
                    iHashCode = (mVar.l() + mVar.k()).hashCode();
                    iHashCode2 = a + 1;
                    i = iHashCode2 + 1;
                    a = i;
                    iHashCode3 = (mVar.l() + mVar.k() + context.getPackageName()).hashCode();
                }
                HMSLog.d("PushSelfShowLog", "notifyId:" + iHashCode + ",openNotifyId:" + iHashCode2 + ",delNotifyId:" + i + ",alarmNotifyId:" + iHashCode3);
                int[] iArr = new int[4];
                iArr[0] = iHashCode;
                iArr[1] = iHashCode2;
                iArr[2] = i;
                if (mVar.f() <= 0) {
                    iHashCode3 = 0;
                }
                iArr[3] = iHashCode3;
                if (d.f()) {
                    notificationA = a(context, mVar, iArr);
                } else {
                    notificationA = null;
                }
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null && notificationA != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        notificationManager.createNotificationChannel(new NotificationChannel("HwPushChannelID", context.getString(ResourceLoaderUtil.getStringId("hms_push_channel")), 3));
                    }
                    notificationManager.notify(iHashCode, notificationA);
                    d(context, mVar, iArr);
                    j.a(context, mVar.p(), mVar.b(), "100");
                }
            }
        }
    }

    public static PendingIntent b(Context context, m mVar, int[] iArr) {
        return PendingIntent.getBroadcast(context, iArr[2], a(context, mVar, iArr, "2", 268435456), d.b());
    }

    public static void a(Context context, m mVar, Notification.Builder builder) {
        Bitmap bitmapA = f.a(context, mVar);
        if (bitmapA != null) {
            builder.setLargeIcon(bitmapA);
        }
    }

    public static void b(Context context, Notification.Builder builder, m mVar) {
        if ("com.huawei.android.pushagent".equals(context.getPackageName())) {
            Bundle bundle = new Bundle();
            String strK = mVar.k();
            if (!TextUtils.isEmpty(strK)) {
                bundle.putString("hw_origin_sender_package_name", strK);
                builder.setExtras(bundle);
            }
        }
    }

    public static PendingIntent c(Context context, m mVar, int[] iArr) {
        Intent intentA = a(context, mVar, iArr, ProfileManager.VERSION, 268435456);
        if (a()) {
            intentA.setClass(context, TransActivity.class);
            intentA.setFlags(268468224);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, iArr[1], intentA, d.b());
        }
        return PendingIntent.getBroadcast(context, iArr[1], intentA, d.b());
    }

    public static void d(Context context, m mVar, int[] iArr) {
        HMSLog.i("PushSelfShowLog", "setAutoClear time is: " + mVar.f());
        if (mVar.f() <= 0) {
            return;
        }
        a(context, a(context, mVar, iArr, GeckoXAdapter.INVALID_BUCKET_ID, 32), mVar.f(), iArr[3]);
    }

    public static void a(Context context, Notification.Builder builder, m mVar) {
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11 && d.a(context)) {
            Bundle bundle = new Bundle();
            String strK = mVar.k();
            HMSLog.i("PushSelfShowLog", O.C("the package name of notification is:", strK));
            if (!TextUtils.isEmpty(strK)) {
                String strA = d.a(context, strK);
                HMSLog.i("PushSelfShowLog", O.C("the app name is:", strA));
                if (strA != null) {
                    bundle.putCharSequence("android.extraAppName", strA);
                }
            }
            builder.setExtras(bundle);
        }
    }

    public static Notification a(Context context, m mVar, int[] iArr) {
        Notification.Builder builder = new Notification.Builder(context);
        if (h.a(mVar) == i.STYLE_BIGTEXT) {
            h.a(builder, mVar.g(), mVar);
        }
        f.a(context, builder, mVar);
        b(mVar, builder);
        d(mVar, builder);
        a(context, mVar, builder);
        a(builder);
        a(mVar, builder);
        c(mVar, builder);
        builder.setContentIntent(c(context, mVar, iArr));
        builder.setDeleteIntent(b(context, mVar, iArr));
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setChannelId("HwPushChannelID");
        }
        b(context, builder, mVar);
        a(context, builder, mVar);
        return builder.build();
    }

    public static void a(Context context, Intent intent, long j, int i) {
        try {
            HMSLog.d("PushSelfShowLog", "enter setDelayAlarm(interval:" + j + "ms.");
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.set(0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(context, i, intent, d.b()));
            }
        } catch (Exception e) {
            HMSLog.w("PushSelfShowLog", "set DelayAlarm error." + e.toString());
        }
    }
}
