package com.bytedance.jedi.arch;

import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public interface ViewModelInitializer<S> {
    void initialize(Function1<? super S, ? extends S> function1);
}
