package com.ss.bytertc.base.utils;

import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.RXLogging;

/* loaded from: classes35.dex */
public class RtcBroadCastUtils {
    public static int PLAY_STATE_INIT = 0;
    public static int PLAY_STATE_PAUSE = 2;
    public static int PLAY_STATE_START = 1;
    public static int PLAY_STATE_STOP = 3;
    public static String TAG = "RtcBroadCastUtils";

    public static void sendBroadcast(int i) {
        Context applicationContext = RtcContextUtils.getApplicationContext();
        Intent intent = new Intent("CrossTalkDetectPlayerStatusChangeNotification");
        intent.putExtra("player_type", "RTC");
        intent.putExtra("player_hash", 0);
        intent.putExtra("biz_tag", "");
        intent.putExtra("play_source_id", "Android");
        if (i == 1) {
            intent.putExtra("play_state", PLAY_STATE_START);
        } else if (i == 2) {
            intent.putExtra("play_state", PLAY_STATE_STOP);
        }
        intent.putExtra("play_start_timestamp", System.currentTimeMillis() / 1000);
        intent.putExtra("volume", 1.0f);
        if (i == 1) {
            intent.putExtra("is_mute", false);
        } else {
            intent.putExtra("is_mute", true);
        }
        applicationContext.sendBroadcast(intent);
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TAG);
        sb.append(" :sendBroadcast state after: ");
        sb.append(i);
        RXLogging.w(str, StringBuilderCache.release(sb));
    }
}
