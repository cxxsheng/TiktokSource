package com.bytedance.im.core.search;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FTSCleanUtil {
    public static final FTSCleanUtil LIZ = new FTSCleanUtil();

    public static void LIZ(String ftsTableName, List createSql) {
        Intrinsics.checkNotNullParameter(ftsTableName, "ftsTableName");
        Intrinsics.checkNotNullParameter(createSql, "createSql");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DROP TABLE IF EXISTS ");
        sb.append(ftsTableName);
        ArrayList arrayList = (ArrayList) createSql;
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DROP TABLE IF EXISTS ");
        sb2.append(ftsTableName);
        sb2.append("_content");
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DROP TABLE IF EXISTS ");
        sb3.append(ftsTableName);
        sb3.append("_docsize");
        arrayList.add(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("DROP TABLE IF EXISTS ");
        sb4.append(ftsTableName);
        sb4.append("_segdir");
        arrayList.add(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("DROP TABLE IF EXISTS ");
        sb5.append(ftsTableName);
        sb5.append("_segments");
        arrayList.add(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("DROP TABLE IF EXISTS ");
        sb6.append(ftsTableName);
        sb6.append("_stat");
        arrayList.add(StringBuilderCache.release(sb6));
    }
}
