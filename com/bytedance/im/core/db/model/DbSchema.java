package com.bytedance.im.core.db.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbSchema {
    public final String LIZ;
    public final Map<String, TableSchema> LIZIZ;

    public DbSchema(String name, Map<String, TableSchema> tableMap) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tableMap, "tableMap");
        this.LIZ = name;
        this.LIZIZ = tableMap;
    }
}
