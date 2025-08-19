package com.bytedance.jedi.arch.ext.list;

import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes53.dex */
public /* synthetic */ class ListMiddleware$subscribe$2$1 extends PropertyReference1Impl {
    public static final ListMiddleware$subscribe$2$1 INSTANCE = new ListMiddleware$subscribe$2$1();

    public ListMiddleware$subscribe$2$1() {
        super(ListState.class, "hasMore", "getHasMore()Lcom/bytedance/jedi/arch/ext/list/DistinctBoolean;", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return ((ListState) obj).getHasMore();
    }
}
