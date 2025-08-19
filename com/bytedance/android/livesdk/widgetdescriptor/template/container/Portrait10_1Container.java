package com.bytedance.android.livesdk.widgetdescriptor.template.container;

import X.C06AF;
import X.C06D2;
import X.C1567305y8;
import X.C1612306Cw;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait10_1Container extends C06D2 {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final int customizeContainerId() {
        return R.id._1e5_res_0x7f0ab28d;
    }

    @Override // X.C06IA
    public final ContainerType LJJIFFI() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        return C1612306Cw.LJIIL;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_10;
    }

    @Override // X.C06IA
    public final ElementConstraint LJJI(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJIJ(new ALambdaS887S0100000_3(layerContext, 998));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C06AF.LIZJ(layerContext2)) {
            return 0.1d;
        }
        return super.audiencePortraitPriority(layerContext2);
    }
}
