package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C06AF;
import X.C1528505rs;
import X.C1567305y8;
import X.InterfaceC1631406Kf;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait10thDelegate extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            boolean z = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, AFLambdaS355S0000000_3.get$arr$(592));
        }
    }
}
