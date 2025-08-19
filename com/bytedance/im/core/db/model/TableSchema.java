package com.bytedance.im.core.db.model;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TableSchema {
    public final String LIZ;
    public final Map<String, ColumnSchema> LIZIZ;
    public final Map<String, IndexSchema> LIZJ;
    public final Map<String, TriggerSchema> LIZLLL;
    public final List<String> LJ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TableSchema(String name, Map<String, ColumnSchema> columnMap, Map<String, IndexSchema> indexMap, Map<String, TriggerSchema> triggerMap, String createSql) {
        this(name, columnMap, indexMap, triggerMap, createSql, CollectionsKt__CollectionsJVMKt.listOf(createSql));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columnMap, "columnMap");
        Intrinsics.checkNotNullParameter(indexMap, "indexMap");
        Intrinsics.checkNotNullParameter(triggerMap, "triggerMap");
        Intrinsics.checkNotNullParameter(createSql, "createSql");
    }

    public TableSchema(String name, Map<String, ColumnSchema> columnMap, Map<String, IndexSchema> indexMap, Map<String, TriggerSchema> triggerMap, String creator, List<String> fixCreator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columnMap, "columnMap");
        Intrinsics.checkNotNullParameter(indexMap, "indexMap");
        Intrinsics.checkNotNullParameter(triggerMap, "triggerMap");
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(fixCreator, "fixCreator");
        this.LIZ = name;
        this.LIZIZ = columnMap;
        this.LIZJ = indexMap;
        this.LIZLLL = triggerMap;
        this.LJ = fixCreator;
    }
}
