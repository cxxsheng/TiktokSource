package com.bytedance.ies.bullet.service.schema;

import java.util.Map;

/* loaded from: classes26.dex */
public interface ISchemaMonitor {
    void log(String str);

    void report(SchemaMonitorEvent schemaMonitorEvent, ISchemaData iSchemaData, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3);
}
