package com.bytedance.android.livesdkapi.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes52.dex */
public final class KotlinTypeUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R extends T> List<R> LIZ(List<? extends T> list) {
        if (list == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, RV extends V> Map<K, RV> LIZIZ(Map<K, ? extends V> map) {
        if (map == 0) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static final <T, R extends T> List<R> castMutableElementType(List<T> list) {
        List<R> listAsMutableList = TypeIntrinsics.asMutableList(list);
        if (listAsMutableList == null) {
            return new ArrayList();
        }
        return listAsMutableList;
    }
}
