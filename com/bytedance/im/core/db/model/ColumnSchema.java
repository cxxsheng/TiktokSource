package com.bytedance.im.core.db.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ColumnSchema {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public ColumnSchema(String name, String tableName, String typeAndConstraint) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(typeAndConstraint, "typeAndConstraint");
        this.LIZ = name;
        this.LIZIZ = tableName;
        this.LIZJ = typeAndConstraint;
    }
}
