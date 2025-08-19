package com.bytedance.ies.xbridge.platform.bullet.utils;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XBridgePlatformDataProcessorHolder {
    public static final XBridgePlatformDataProcessorHolder INSTANCE = new XBridgePlatformDataProcessorHolder();
    public static final Map<XBridgePlatformType, IPlatformDataProcessor> platformDataProcessorMap = new LinkedHashMap();

    @JvmStatic
    public static final IPlatformDataProcessor getPlatformDataProcessor(XBridgePlatformType platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        return platformDataProcessorMap.get(platform);
    }

    @JvmStatic
    public static final void unregisterPlatformDataProcessor(XBridgePlatformType platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        platformDataProcessorMap.remove(platform);
    }

    @JvmStatic
    public static final void registerPlatformDataProcessor(XBridgePlatformType platform, IPlatformDataProcessor platformDataProcessor) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(platformDataProcessor, "platformDataProcessor");
        platformDataProcessorMap.put(platform, platformDataProcessor);
    }
}
