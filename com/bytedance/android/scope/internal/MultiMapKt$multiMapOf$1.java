package com.bytedance.android.scope.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class MultiMapKt$multiMapOf$1 extends FunctionReferenceImpl implements Function0<List<Object>> {
    public static final MultiMapKt$multiMapOf$1 INSTANCE = new MultiMapKt$multiMapOf$1();

    public MultiMapKt$multiMapOf$1() {
        super(0, CollectionsKt.class, "mutableListOf", "mutableListOf()Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<Object> invoke() {
        return new ArrayList();
    }
}
