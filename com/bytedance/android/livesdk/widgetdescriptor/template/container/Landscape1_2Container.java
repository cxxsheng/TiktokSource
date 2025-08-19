package com.bytedance.android.livesdk.widgetdescriptor.template.container;

import X.C06IA;
import X.C1567305y8;
import X.C1612306Cw;
import X.C1618306Fe;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomTitle;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Landscape1_2Container extends C06IA {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final int customizeContainerId() {
        return R.id._1ex_res_0x7f0ab285;
    }

    @Override // X.C06IA
    public final ContainerType LJJIFFI() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        return C1612306Cw.LJIIZILJ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // X.C06IA
    public final ElementConstraint LJJI(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Companion.LIZ(14.0f, layerContext);
    }

    @Override // X.C06IA
    public final boolean LJJ(C1567305y8 layerContext) {
        Room roomLJIJ;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomTitle roomTitle;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (PadConfigUtils.LIZJ() || C1618306Fe.LJIIJ(layerContext) || (roomLJIJ = C1618306Fe.LJIJ(layerContext)) == null || (roomPlatformComponentsData = roomLJIJ.roomPlatformComponentsData) == null || (roomTitle = roomPlatformComponentsData.getRoomTitle()) == null || (boolValueOf = Boolean.valueOf(roomTitle.getLandscapeShow())) == null || !boolValueOf.booleanValue() || C1618306Fe.LJIIIZ(layerContext)) {
            return false;
        }
        return true;
    }

    public static final class Companion {
        public static ElementConstraint LIZ(float f, C1567305y8 layerContext) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            ElementConstraint elementConstraint = new ElementConstraint(0.0f, 52.0f);
            elementConstraint.LJII(C1612306Cw.LJIILLIIL, AFLambdaS355S0000000_3.get$arr$(625));
            elementConstraint.LJIIL(ElementType.LIZLLL, new ALambdaS887S0100000_3(layerContext, 993));
            ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
            elementConstraint.LJ(side, side, f);
            return elementConstraint;
        }
    }
}
