package com.ss.android.ugc.awemepushlib.interaction;

import X.C5646021x;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class NotificationChannelManager {
    public static final Map<String, Integer> LIZ = new HashMap<String, Integer>() { // from class: com.ss.android.ugc.awemepushlib.interaction.NotificationChannelManager.1
        {
            put("digg_push", Integer.valueOf(R.string.__res_0x7f117fd4));
            put("comment_push", Integer.valueOf(R.string.__res_0x7f117fd0));
            put("follow_push", Integer.valueOf(R.string.__res_0x7f117fd2));
            put("mention_push", Integer.valueOf(R.string.__res_0x7f117fd7));
            put("im_push", Integer.valueOf(R.string.__res_0x7f117fd1));
            put("follow_new_video_push", Integer.valueOf(R.string.__res_0x7f117fe3));
            put("recommend_video_push", Integer.valueOf(R.string.__res_0x7f117fe4));
            put("live_push", Integer.valueOf(R.string.__res_0x7f117fd5));
            put("other_channel", Integer.valueOf(R.string.__res_0x7f117fdb));
        }
    };

    public static void LIZ(int i, NotificationManager notificationManager, Context context, String str) {
        String strRelease;
        Uri uriLIZ;
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            do {
                if (i2 != 0) {
                    if (i2 == ABManager.getInstance().getIntValue(true, "push_sound_type", 31744, 0)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append("_associated_");
                        sb.append(i2);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    i2++;
                } else {
                    strRelease = str;
                }
                if (notificationManager.getNotificationChannel(strRelease) == null) {
                    NotificationChannel notificationChannel = new NotificationChannel(strRelease, "Notification", i);
                    notificationChannel.enableLights(true);
                    notificationChannel.enableVibration(true);
                    notificationChannel.setLockscreenVisibility(1);
                    notificationChannel.setShowBadge(true);
                    notificationChannel.setLightColor(-16711936);
                    if (Build.VERSION.SDK_INT >= 26 && i2 != 0 && (uriLIZ = C5646021x.LIZ(i2, context)) != null) {
                        notificationChannel.setSound(uriLIZ, null);
                    }
                    arrayList.add(notificationChannel);
                }
                i2++;
            } while (i2 <= 7);
            if (!arrayList.isEmpty()) {
                notificationManager.createNotificationChannels(arrayList);
            }
        }
    }
}
