package com.ss.android.ugc.aweme.poi.utils.backtopage;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class PoiPageControl implements ByteXGenericLifecycleObserver {
    public static final Lazy<Integer> a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(459));
    public static final Lazy<PageStackLifecycle> b = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(460));

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }
}
