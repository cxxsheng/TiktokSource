package com.bytedance.novel;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.bytedance.novel.open_novel_api.service.NovelHostManager;

/* loaded from: classes42.dex */
public final class OpenNovelUtils {
    public static final OpenNovelUtils LIZ = new OpenNovelUtils();

    public static boolean LIZ() {
        NotificationManager notificationManager;
        NotificationChannel notificationChannel;
        NovelHostManager novelHostManager = NovelHostManager.LIZ;
        if (!NotificationManagerCompat.from(novelHostManager.getAppContext()).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        Object systemService = novelHostManager.getAppContext().getSystemService("notification");
        if (!(systemService instanceof NotificationManager) || (notificationManager = (NotificationManager) systemService) == null || (notificationChannel = notificationManager.getNotificationChannel("AWE_MEDIA_PLAY_SERVICE_NOVEL_AUDIO")) == null || notificationChannel.getImportance() == 0) {
            return false;
        }
        return true;
    }
}
