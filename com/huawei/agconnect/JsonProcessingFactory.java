package com.huawei.agconnect;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public final class JsonProcessingFactory {
    public static final Map<String, JsonProcessor> PROCESSOR_MAP = new HashMap();

    /* loaded from: classes47.dex */
    public interface JsonProcessor {
        String processOption(AGConnectOptions aGConnectOptions);
    }

    public static Map<String, JsonProcessor> getProcessors() {
        return PROCESSOR_MAP;
    }

    public static void registerProcessor(String str, JsonProcessor jsonProcessor) {
        PROCESSOR_MAP.put(str, jsonProcessor);
    }
}
