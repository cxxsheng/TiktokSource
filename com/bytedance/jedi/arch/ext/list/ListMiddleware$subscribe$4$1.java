package com.bytedance.jedi.arch.ext.list;

import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes53.dex */
public /* synthetic */ class ListMiddleware$subscribe$4$1 extends PropertyReference1Impl {
    public static final ListMiddleware$subscribe$4$1 INSTANCE = new ListMiddleware$subscribe$4$1();

    public ListMiddleware$subscribe$4$1() {
        super(ListState.class, "refresh", "getRefresh()Lcom/bytedance/jedi/arch/Async;", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return ((ListState) obj).getRefresh();
    }
}
