package com.bytedance.android.livesdk.widgetdescriptor.template.container;

import X.AbstractC1612606Cz;
import X.C1567305y8;
import X.C1612306Cw;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Landscape2_10Container extends AbstractC1612606Cz {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final int customizeContainerId() {
        return R.id._1e0_res_0x7f0ab288;
    }

    @Override // X.C06IA
    public final ContainerType LJJIFFI() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        return C1612306Cw.LJJ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // X.C06IA
    public final ElementConstraint LJJI(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJIJ(new ALambdaS887S0100000_3(layerContext, 995));
    }
}
