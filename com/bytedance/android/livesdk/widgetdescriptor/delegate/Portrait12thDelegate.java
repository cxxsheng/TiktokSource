package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C06AF;
import X.C06EH;
import X.C1567305y8;
import X.C1612306Cw;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait12thDelegate extends ViewLayerDelegate<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            boolean z = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, AFLambdaS355S0000000_3.get$arr$(593));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        if (Intrinsics.areEqual(elementType, C1612306Cw.LJIILL)) {
            LJIILIIL(element);
            return;
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getDraggableComponent())) {
            LJIILIIL(element);
            return;
        }
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getTempDraggableWindow())) {
            LJIILIIL(element);
            return;
        }
        ((MiddlewareBaseLayerContext) LJFF()).getElementList().getClass();
        if (!Intrinsics.areEqual(elementType, MiddlewareBaseLayerContext.MiddlewareElements.n) || !C06EH.LIZ.getValue().booleanValue()) {
            return;
        }
        LJIILIIL(element);
    }
}
