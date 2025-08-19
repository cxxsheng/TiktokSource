package com.bytedance.ug.sdk.luckydog.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class SchemaProxyModel {
    public final Map<String, List<Time>> LIZ;

    public Map<String, List<Time>> getConfig() {
        return Collections.unmodifiableMap(this.LIZ);
    }

    public SchemaProxyModel(Map<String, List<Time>> map) {
        this.LIZ = map;
    }

    public static final class Time {
        public final long endTime;
        public final long startTime;
        public final String targetSchema;

        public Time(long j, long j2, String str) {
            this.startTime = j;
            this.endTime = j2;
            this.targetSchema = str;
        }
    }
}
