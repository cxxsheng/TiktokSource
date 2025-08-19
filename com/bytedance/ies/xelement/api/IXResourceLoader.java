package com.bytedance.ies.xelement.api;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes52.dex */
public interface IXResourceLoader<T> {
    void loadResource(String str, Function1<? super T, Unit> function1, Function2<? super Throwable, ? super Boolean, Unit> function2);
}
