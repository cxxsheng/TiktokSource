package com.bytedance.jedi.arch.ext.list.differ;

import X.C325830CjC;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediDifferConfigKt {
    public static final <T> JediDifferConfig<T> asDifferConfig(DiffUtil.ItemCallback<T> itemCallback, Executor executor) {
        Intrinsics.checkNotNullParameter(itemCallback, "<this>");
        C325830CjC c325830CjC = new C325830CjC(itemCallback);
        if (executor != null) {
            c325830CjC.LIZIZ = executor;
        }
        return new JediDifferConfig<>(c325830CjC.LIZ, c325830CjC.LIZIZ);
    }
}
