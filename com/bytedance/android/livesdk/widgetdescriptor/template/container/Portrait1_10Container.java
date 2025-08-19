package com.bytedance.android.livesdk.widgetdescriptor.template.container;

import X.C04R7;
import X.C06D2;
import X.C078C;
import X.C1119704Jk;
import X.C1503405np;
import X.C1567305y8;
import X.C1612306Cw;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class Portrait1_10Container extends C06D2 {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final int customizeContainerId() {
        return R.id._1e9_res_0x7f0ab291;
    }

    @Override // X.C06IA
    public final ContainerType LJJIFFI() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        return C1612306Cw.LIZLLL;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // X.C06IA
    public final ElementConstraint LJJI(C1567305y8 layerContext) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZIZ;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
        C078C value2;
        C1119704Jk c1119704JkKc;
        float fLJIIJJI;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl13;
        C078C value3;
        C1119704Jk c1119704JkKc2;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        if ((LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJ()) || LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
            if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                floatRef.element = UtilityKotlinExtentionsKt.LJIIJJI(C1503405np.LIZ(layerContext.LIZ));
            }
            if (OrientationUtils.isUIPhysicalLandscape() && (!PadConfigUtils.LIZLLL() || C04R7.LIZ.getValue().booleanValue())) {
                floatRef.element = 0.0f;
            }
        }
        RoomContext roomContextLIZIZ2 = layerContext.LIZIZ();
        if (roomContextLIZIZ2 != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ2.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.Yb() && (roomContextLIZIZ = layerContext.LIZIZ()) != null && (interfaceC1162704ZyIl12 = roomContextLIZIZ.Il1()) != null && (value2 = interfaceC1162704ZyIl12.getValue()) != null && (c1119704JkKc = value2.kc(null, true)) != null && c1119704JkKc.LIZ > 0) {
            RoomContext roomContextLIZIZ3 = layerContext.LIZIZ();
            if (roomContextLIZIZ3 != null && (interfaceC1162704ZyIl13 = roomContextLIZIZ3.Il1()) != null && (value3 = interfaceC1162704ZyIl13.getValue()) != null && (c1119704JkKc2 = value3.kc(null, true)) != null) {
                fLJIIJJI = UtilityKotlinExtentionsKt.LJIIJJI(c1119704JkKc2.LIZ);
            } else {
                fLJIIJJI = floatRef.element;
            }
            floatRef.element = fLJIIJJI;
        }
        return LJIJ(new ALambdaS226S0300000_3(this, layerContext, floatRef, 23));
    }
}
