package com.bytedance.android.livesdk.log;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveTeaDynamicConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class LiveLoggerHelper {
    public static final LiveLoggerHelper INSTANCE = new LiveLoggerHelper();
    public static LiveTeaDynamicConfig LIZ;

    public static Map LIZ(List list, Map map) {
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!CollectionsKt___CollectionsKt.contains(list, entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public final Map<String, String> handleLog(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (map != null && StringsKt__StringsJVMKt.startsWith$default(eventName, "livesdk_", false, 2, null)) {
            if (LIZ == null) {
                LIZ = new SettingKey<LiveTeaDynamicConfig>() { // from class: X.0UnO
                    {
                        new LiveTeaDynamicConfig();
                        new LiveTeaDynamicConfig();
                    }
                }.getValue();
            }
            LiveTeaDynamicConfig liveTeaDynamicConfig = LIZ;
            if (liveTeaDynamicConfig == null) {
                ALogger.i("LiveLoggerHelper", "mConfig is null");
                return map;
            }
            if (!liveTeaDynamicConfig.getEnable()) {
                return map;
            }
            if (liveTeaDynamicConfig.getParamBlockList() == null) {
                ALogger.i("LiveLoggerHelper", "paramAllowList is null");
                return map;
            }
            if (!liveTeaDynamicConfig.isTrackAll()) {
                List<String> eventAllowList = liveTeaDynamicConfig.getEventAllowList();
                if (eventAllowList != null && eventAllowList.contains(eventName)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isTrackAll=false, eventName=");
                    sb.append(eventName);
                    ALogger.i("LiveLoggerHelper", StringBuilderCache.release(sb));
                    LiveLoggerHelper liveLoggerHelper = INSTANCE;
                    List<String> paramBlockList = liveTeaDynamicConfig.getParamBlockList();
                    liveLoggerHelper.getClass();
                    return LIZ(paramBlockList, map);
                }
                return map;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isTrackAll=true, eventName=");
            sb2.append(eventName);
            ALogger.i("LiveLoggerHelper", StringBuilderCache.release(sb2));
            LiveLoggerHelper liveLoggerHelper2 = INSTANCE;
            List<String> paramBlockList2 = liveTeaDynamicConfig.getParamBlockList();
            liveLoggerHelper2.getClass();
            return LIZ(paramBlockList2, map);
        }
        return map;
    }
}
