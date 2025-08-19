package com.bytedance.jedi.arch.ext.list;

import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes53.dex */
public /* synthetic */ class ListMiddleware$subscribe$6$1 extends PropertyReference1Impl {
    public static final ListMiddleware$subscribe$6$1 INSTANCE = new ListMiddleware$subscribe$6$1();

    public ListMiddleware$subscribe$6$1() {
        super(ListState.class, "list", "getList()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return ((ListState) obj).getList();
    }
}
