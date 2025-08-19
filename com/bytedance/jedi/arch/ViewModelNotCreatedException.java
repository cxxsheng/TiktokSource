package com.bytedance.jedi.arch;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ViewModelNotCreatedException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModelNotCreatedException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
