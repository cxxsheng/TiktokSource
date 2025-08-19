package com.bytedance.android.sdk.bdticketguard.init;

import X.C812990Vo6;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes13.dex */
public enum InitTask {
    InitTee("tee"),
    InitRee("ree"),
    InitEncryption("encryption");

    public static final C812990Vo6 Companion = new Object() { // from class: X.0Vo6
    };
    public static final Map<String, InitTask> statusMap;
    public final String type;

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Vo6] */
    static {
        InitTask[] initTaskArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(initTaskArrValues.length), 16));
        for (InitTask initTask : initTaskArrValues) {
            linkedHashMap.put(initTask.type, initTask);
        }
        statusMap = linkedHashMap;
    }

    InitTask(String str) {
        this.type = str;
    }
}
