package com.bytedance.revenue.platform.api.core;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class List_jvmAndroidSharedKt {
    public static final <E> List<E> kmpListOf(E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return ArraysKt___ArraysKt.toList(elements);
    }

    public static final <E> List<E> mutableKmpListOf(E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.length == 0) {
            return new ArrayList();
        }
        return ArraysKt___ArraysKt.toMutableList(elements);
    }
}
