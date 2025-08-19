package com.ss.android.ugc.aweme.simradar.lancet;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.util.DebugUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class AudioManagerLancet {
    public static ConcurrentHashMap<Integer, Integer> maxMap = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<Integer, Integer> minMap = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<Integer, Integer> currentMap = new ConcurrentHashMap<>();
    public static boolean isCurrentVolumeValid = true;
    public static long lastIntentHashCode = -1;

    public static float cost(long j) {
        return (DebugUtils.time() - j) / 1000000.0f;
    }

    public static void dealWithVolumeChangedActionReceive(Intent intent) {
        if (!isCurrentVolumeValid || intent == null || !"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || !PlayerSettingCenter.isEnableAudioManagerLancet()) {
            return;
        }
        try {
            int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", Integer.MIN_VALUE);
            int intExtra2 = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", Integer.MIN_VALUE);
            if (intExtra != Integer.MIN_VALUE && intExtra2 != Integer.MIN_VALUE) {
                currentMap.put(Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sim31.la.aud82", "deawvocha1actrec1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        isCurrentVolumeValid = false;
    }

    public int getStreamMaxVolume(int i) {
        DebugUtils.time();
        if (!PlayerSettingCenter.isEnableAudioManagerLancet()) {
            return ((Integer) Origin.call()).intValue();
        }
        if (!maxMap.containsKey(Integer.valueOf(i))) {
            int iIntValue = ((Integer) Origin.call()).intValue();
            maxMap.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
            return iIntValue;
        }
        return maxMap.get(Integer.valueOf(i)).intValue();
    }

    public int getStreamMinVolume(int i) {
        DebugUtils.time();
        if (!PlayerSettingCenter.isEnableAudioManagerLancet()) {
            return ((Integer) Origin.call()).intValue();
        }
        if (!minMap.containsKey(Integer.valueOf(i))) {
            int iIntValue = ((Integer) Origin.call()).intValue();
            minMap.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
            return iIntValue;
        }
        return minMap.get(Integer.valueOf(i)).intValue();
    }

    public int getStreamVolume(int i) {
        DebugUtils.time();
        if (PlayerSettingCenter.isEnableAudioManagerLancet() && isCurrentVolumeValid) {
            if (!currentMap.containsKey(Integer.valueOf(i))) {
                int iIntValue = ((Integer) Origin.call()).intValue();
                currentMap.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
                return iIntValue;
            }
            return currentMap.get(Integer.valueOf(i)).intValue();
        }
        return ((Integer) Origin.call()).intValue();
    }
}
