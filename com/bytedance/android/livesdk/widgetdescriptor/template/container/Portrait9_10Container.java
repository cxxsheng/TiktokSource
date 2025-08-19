package com.bytedance.android.livesdk.widgetdescriptor.template.container;

import X.C06AF;
import X.C06D2;
import X.C1567305y8;
import X.C1612306Cw;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait9_10Container extends C06D2 {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final int customizeContainerId() {
        return R.id._1ff_res_0x7f0ab29b;
    }

    @Override // X.C06IA
    public final ContainerType LJJIFFI() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        return C1612306Cw.LJIIJJI;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_4;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (new SSettingKey<Boolean>() { // from class: X.06ET
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return 0.1d;
        }
        if (new SSettingKey<Boolean>() { // from class: X.06ES
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return 1.1d;
        }
        return 3.9d;
    }

    @Override // X.C06IA
    public final ElementConstraint LJJI(C1567305y8 layerContext) {
        boolean z;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (FoldScreenUtils.LJFF()) {
            return LJIJ(new ALambdaS887S0100000_3(layerContext, 1010));
        }
        ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
        ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
        elementConstraint.LIZJ(side, layerContext.getElementList().getShadowPlayer(), side, 8.0f);
        ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side2, side2, 12.0f);
        elementConstraint.LJIIIIZZ = true;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
            z = true;
        } else {
            z = false;
        }
        if (!C06AF.LIZJ(layerContext) && ((LandscapeNewStyleUtils.LIZ() == 2 && !z) || (LandscapeNewStyleUtils.LIZ() == 3 && !z))) {
            elementConstraint = new ElementConstraint(-2.0f, -2.0f);
            elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext.getElementList().getShadowPlayer(), side, 14.0f);
            elementConstraint.LJ(side2, side2, 12.0f);
            elementConstraint.LJIIIIZZ = true;
        }
        if (FoldScreenUtils.LJFF()) {
            ElementConstraint elementConstraint2 = new ElementConstraint(-2.0f, -2.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.TOP;
            elementConstraint2.LIZJ(side3, layerContext.getElementList().getShadowPlayer(), side3, 60.0f);
            elementConstraint2.LJ(side2, side2, 12.0f);
            elementConstraint2.LJIIIIZZ = true;
            return elementConstraint2;
        }
        return elementConstraint;
    }
}
