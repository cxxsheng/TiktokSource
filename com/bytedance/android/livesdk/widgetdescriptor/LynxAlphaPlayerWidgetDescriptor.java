package com.bytedance.android.livesdk.widgetdescriptor;

import X.C067E;
import X.C1567305y8;
import X.C15961066q;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LynxAlphaPlayerWidgetDescriptor extends C067E<C1567305y8> {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(407));

    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        Class<? extends Widget> cls = (Class) this.LIZJ.getValue();
        Intrinsics.checkNotNull(cls);
        return cls;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_4;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getLynxAlphaPlayer();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15961066q.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (this.LIZJ.getValue() != null) {
            return true;
        }
        return false;
    }
}
