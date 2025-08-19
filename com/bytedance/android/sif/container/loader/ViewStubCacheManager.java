package com.bytedance.android.sif.container.loader;

import android.util.SparseArray;
import com.bytedance.android.sif.container.SifContainerView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class ViewStubCacheManager {
    public static final Lazy<ViewStubCacheManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(86));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(87));

    public final SparseArray<WeakReference<SifContainerView>> LIZ() {
        return (SparseArray) this.LIZ.getValue();
    }
}
