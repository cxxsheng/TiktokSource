package com.vivo.push.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.vivo.push.g.u;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.util.List;

/* loaded from: classes43.dex */
public class NotifyAdapterUtil {
    public static NotificationManager sNotificationManager = null;
    public static int sNotifyId = 20000000;

    public static boolean isPullService() {
        if (m.a) {
            if (Build.VERSION.SDK_INT < 31) {
                return true;
            }
            return false;
        }
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        return false;
    }

    public static void setNotifyId(int i) {
        sNotifyId = i;
    }

    public static void cancelNotify(Context context) {
        cancelNotify(context, sNotifyId);
    }

    public static boolean isZh(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage().endsWith("zh");
    }

    public static synchronized void initAdapter(Context context) {
        NotificationManager notificationManager;
        boolean z;
        String str;
        if (sNotificationManager == null) {
            sNotificationManager = (NotificationManager) context.getSystemService("notification");
        }
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = sNotificationManager) != null) {
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("default");
            if (notificationChannel != null) {
                CharSequence name = notificationChannel.getName();
                if ("推送通知".equals(name) || "PUSH".equals(name)) {
                    sNotificationManager.deleteNotificationChannel("default");
                }
            }
            NotificationChannel notificationChannel2 = sNotificationManager.getNotificationChannel("vivo_push_channel");
            StringBuilder sb = new StringBuilder("initAdapter PRIMARY_CHANNEL yi exist ？= ");
            if (notificationChannel2 == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" 是否支持创建推送通知渠道= ");
            sb.append(com.vivo.push.restructure.a.a().g().e());
            t.c("NotifyManager", sb.toString());
            if (!com.vivo.push.restructure.a.a().g().e() || notificationChannel2 == null) {
                if (isZh(context)) {
                    str = "推送通知";
                } else {
                    str = "PUSH";
                }
                NotificationChannel notificationChannel3 = new NotificationChannel("vivo_push_channel", str, 4);
                notificationChannel3.setLightColor(-16711936);
                notificationChannel3.enableVibration(true);
                notificationChannel3.setLockscreenVisibility(1);
                sNotificationManager.createNotificationChannel(notificationChannel3);
            }
        }
    }

    public static boolean cancelNotify(Context context, int i) {
        initAdapter(context);
        NotificationManager notificationManager = sNotificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(i);
            return true;
        }
        return false;
    }

    public static boolean repealNotifyById(Context context, long j) {
        int iJ = com.vivo.push.m.a().j();
        if (iJ == 0) {
            long jB = ac.c().b("com.vivo.push.notify_key", -1L);
            if (jB == j) {
                t.d("NotifyManager", "undo showed message ".concat(String.valueOf(j)));
                t.a(context, "回收已展示的通知： ".concat(String.valueOf(j)));
                return cancelNotify(context, sNotifyId);
            }
            t.d("NotifyManager", "current showing message id " + jB + " not match " + j);
            t.a(context, "与已展示的通知" + jB + "与待回收的通知" + j + "不匹配");
            return false;
        }
        if (iJ == 1) {
            return cancelNotify(context, (int) j);
        }
        t.a("NotifyManager", "unknow cancle notify style ".concat(String.valueOf(iJ)));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void pushNotificationByCustom(android.content.Context r16, java.util.List<android.graphics.Bitmap> r17, com.vivo.push.model.InsideNotificationItem r18, long r19, com.vivo.push.model.NotifyArriveCallbackByUser r21, com.vivo.push.g.u.a r22) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.NotifyAdapterUtil.pushNotificationByCustom(android.content.Context, java.util.List, com.vivo.push.model.InsideNotificationItem, long, com.vivo.push.model.NotifyArriveCallbackByUser, com.vivo.push.g.u$a):void");
    }

    public static void pushNotification(Context context, List<Bitmap> list, InsideNotificationItem insideNotificationItem, long j, int i, NotifyArriveCallbackByUser notifyArriveCallbackByUser, u.a aVar) {
        t.d("NotifyManager", "pushNotification");
        initAdapter(context);
        int notifyMode = NotifyUtil.getNotifyDataAdapter(context).getNotifyMode(insideNotificationItem);
        if (TextUtils.isEmpty(insideNotificationItem.getPurePicUrl()) || list == null || list.size() <= 1 || list.get(1) == null) {
            if (notifyMode == 2) {
                pushNotificationBySystem(context, list, insideNotificationItem, j, i, notifyArriveCallbackByUser, aVar);
                return;
            } else if (notifyMode != 1) {
                return;
            }
        }
        pushNotificationByCustom(context, list, insideNotificationItem, j, notifyArriveCallbackByUser, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static void pushNotificationBySystem(Context context, List<Bitmap> list, InsideNotificationItem insideNotificationItem, long j, int i, NotifyArriveCallbackByUser notifyArriveCallbackByUser, u.a aVar) {
        Bitmap bitmapA;
        Notification.Builder builder;
        long jCurrentTimeMillis;
        ?? r6;
        Bitmap bitmap;
        Bitmap bitmapDecodeResource;
        String packageName = context.getPackageName();
        String title = insideNotificationItem.getTitle();
        String content = insideNotificationItem.getContent();
        int i2 = context.getApplicationInfo().icon;
        boolean zIsShowTime = insideNotificationItem.isShowTime();
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int defaultNotifyIcon = NotifyUtil.getNotifyDataAdapter(context).getDefaultNotifyIcon();
        if (list != null && !list.isEmpty()) {
            bitmapA = list.get(0);
            if (bitmapA != null && defaultNotifyIcon > 0 && (bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), defaultNotifyIcon)) != null) {
                int width = bitmapDecodeResource.getWidth();
                int height = bitmapDecodeResource.getHeight();
                bitmapDecodeResource.recycle();
                bitmapA = d.a(bitmapA, width, height);
            }
        } else {
            bitmapA = null;
        }
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(context, "vivo_push_channel");
            if (defaultNotifyIcon > 0) {
                bundle.putInt("vivo.summaryIconRes", defaultNotifyIcon);
            }
            if (bitmapA != null) {
                builder.setLargeIcon(bitmapA);
            }
        } else {
            builder = new Notification.Builder(context);
            if (bitmapA != null) {
                builder.setLargeIcon(bitmapA);
            }
        }
        if (com.vivo.push.restructure.a.a().e().l().isOpenMultiUser()) {
            bundle.putInt("sysUserId", v.a());
        }
        bundle.putInt("extra_vpush_type", 1);
        bundle.putLong("pushId", j);
        builder.setExtras(bundle);
        int defaultSmallIconId = NotifyUtil.getNotifyDataAdapter(context).getDefaultSmallIconId();
        if (defaultSmallIconId > 0) {
            i2 = defaultSmallIconId;
        }
        builder.setSmallIcon(i2);
        if (insideNotificationItem.getCompatibleType() != 1) {
            builder.setContentTitle(title);
        }
        builder.setPriority(2);
        builder.setContentText(content);
        if (zIsShowTime) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        builder.setWhen(jCurrentTimeMillis);
        builder.setShowWhen(zIsShowTime);
        builder.setTicker(title);
        int ringerMode = audioManager.getRingerMode();
        int notifyType = insideNotificationItem.getNotifyType();
        if (notifyType != 2) {
            if (notifyType != 3) {
                if (notifyType == 4) {
                    if (ringerMode == 2) {
                        builder.setDefaults(3);
                        builder.setVibrate(new long[]{0, 100, 200, 300});
                    } else if (ringerMode == 1) {
                        builder.setDefaults(2);
                        builder.setVibrate(new long[]{0, 100, 200, 300});
                    } else {
                        r6 = 1;
                    }
                }
            } else if (ringerMode == 2) {
                builder.setDefaults(2);
                builder.setVibrate(new long[]{0, 100, 200, 300});
            }
            r6 = 1;
        } else if (ringerMode != 2) {
            r6 = 1;
        } else {
            r6 = 1;
            builder.setDefaults(1);
        }
        if (list != null && list.size() > r6) {
            bitmap = list.get(r6);
        } else {
            bitmap = null;
        }
        if (i != r6) {
            Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
            bigTextStyle.setBigContentTitle(title);
            bigTextStyle.bigText(content);
            builder.setStyle(bigTextStyle);
        }
        if (bitmap != null) {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.setBigContentTitle(title);
            bigPictureStyle.setSummaryText(content);
            bigPictureStyle.bigPicture(bitmap);
            builder.setStyle(bigPictureStyle);
        }
        builder.setAutoCancel(r6);
        i iVar = new i();
        Intent intentA = iVar.a(context, packageName, j, insideNotificationItem, notifyArriveCallbackByUser);
        if (intentA != null) {
            if (isPullService()) {
                builder.setContentIntent(PendingIntent.getService(context, (int) SystemClock.uptimeMillis(), b.a(context, packageName, j, intentA, insideNotificationItem), 201326592));
            } else {
                new com.vivo.push.b.p(packageName, j, insideNotificationItem).b(intentA);
                builder.setContentIntent(iVar.a(context, intentA));
            }
            Notification notificationBuild = builder.build();
            int iJ = com.vivo.push.m.a().j();
            NotificationManager notificationManager = sNotificationManager;
            if (notificationManager != null) {
                try {
                    if (iJ == 0) {
                        notificationManager.notify(sNotifyId, notificationBuild);
                        if (aVar != null) {
                            aVar.a();
                            return;
                        }
                        return;
                    }
                    if (iJ == 1) {
                        notificationManager.notify((int) j, notificationBuild);
                        if (aVar != null) {
                            aVar.a();
                            return;
                        }
                        return;
                    }
                    t.a("NotifyManager", "unknow notify style ".concat(String.valueOf(iJ)));
                    return;
                } catch (Exception e) {
                    t.a("NotifyManager", e);
                    if (aVar != null) {
                        aVar.b();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        t.a("NotifyManager", "make notify intent error  ");
    }
}
