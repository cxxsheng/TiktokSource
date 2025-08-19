package com.ss.android.ugc.aweme.lancet;

import android.text.TextUtils;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.player.ab.PlayerABEValueReadOpt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class DefaultSettingLancet {
    public static final Map<String, Integer> mIntSettingOptCache;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        mIntSettingOptCache = concurrentHashMap;
        concurrentHashMap.put("player_v3_up_enable", 1);
        concurrentHashMap.put("player_prerender_enable", 1);
    }

    public static boolean isNeedUseDefaultCacheValue(String str) {
        if (((Boolean) PlayerABEValueReadOpt.LJ.getValue()).booleanValue()) {
            if (mIntSettingOptCache.containsKey(str) && TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId())) {
                return true;
            }
            return false;
        }
        if (TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()) && mIntSettingOptCache.containsKey(str)) {
            return true;
        }
        return false;
    }

    public int getIntValue(String str, int i, boolean z) {
        if (isNeedUseDefaultCacheValue(str)) {
            return mIntSettingOptCache.get(str).intValue();
        }
        return ((Integer) Origin.call()).intValue();
    }
}
