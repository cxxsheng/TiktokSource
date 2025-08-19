package com.bytedance.creativex.mediaimport.repository.internal.cursor;

import X.C0M9M;
import X.C568020M9l;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class DefaultQueryParamsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(22));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(21));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(23));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(24));

    public static final C0M9M LIZ() {
        return (C0M9M) LIZ.getValue();
    }

    public static final List<String> LIZIZ() {
        String str;
        if (C568020M9l.LIZLLL()) {
            str = "relative_path";
        } else {
            str = "_data";
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"_id", str, "date_modified", "_display_name", "_size", "date_added", "datetaken", "width", "height", "orientation", "mime_type", "bucket_display_name", "bucket_id"});
    }

    public static final List<String> LIZJ() {
        String str;
        if (C568020M9l.LIZLLL()) {
            str = "relative_path";
        } else {
            str = "_data";
        }
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("_id", str, "date_modified", "_display_name", "_size", "date_added", "datetaken", "width", "height", "duration", "mime_type", "bucket_display_name", "bucket_id");
        if (C568020M9l.LIZLLL()) {
            listMutableListOf.add("orientation");
        }
        return listMutableListOf;
    }
}
