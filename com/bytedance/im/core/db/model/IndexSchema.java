package com.bytedance.im.core.db.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IndexSchema {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE INDEX IF NOT EXISTS ");
        sb2.append(this.LIZ);
        sb2.append(" ON ");
        sb2.append(this.LIZIZ);
        sb2.append('(');
        sb.append(StringBuilderCache.release(sb2));
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append(")");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        return strRelease;
    }

    public IndexSchema(String name, String tableName, List<String> columnList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(columnList, "columnList");
        this.LIZ = name;
        this.LIZIZ = tableName;
        this.LIZJ = columnList;
    }
}
