package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C06FF;
import X.C1567305y8;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Landscape1stDelegate extends ViewLayerDelegate<C1567305y8> {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6960m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 458));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 460));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 459));

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onCreate() {
        super.onCreate();
        ((C06FF) this.o.getValue()).f.observe(this, (Observer) this.n.getValue());
    }
}
