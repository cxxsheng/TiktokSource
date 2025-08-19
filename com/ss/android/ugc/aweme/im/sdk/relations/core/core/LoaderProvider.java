package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LoaderProvider<R> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(655));

    public final List<Loader<?, R>> LIZIZ() {
        return (List) this.LIZ.getValue();
    }

    public final Loader LIZJ() {
        for (Loader<?, R> loader : LIZIZ()) {
            if (loader.LJII) {
                return loader;
            }
        }
        return null;
    }

    public final void LIZ(Loader loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        LIZIZ().add(loader);
    }
}
