package com.bytedance.android.livesdk.widgetdescriptor;

import X.C067E;
import X.C06AF;
import X.C1567305y8;
import X.C15961066q;
import X.InterfaceC15965066u;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorGameWidgetDescriptor extends C067E<C1567305y8> {
    public SimpleWidgetFactory LIZJ;

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return null;
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_1;
    }

    public static final class SimpleWidgetFactory implements InterfaceC15965066u<C1567305y8> {
        public final Lazy LIZ;

        @Override // X.InterfaceC15965066u
        public final Widget LIZ(LayerContext layerContext) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            return (Widget) this.LIZ.getValue();
        }

        public SimpleWidgetFactory(C1567305y8 layerContext) {
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(layerContext, 455));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getBroadcastGameWidget();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15961066q.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        SimpleWidgetFactory simpleWidgetFactory;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C06AF.LIZ(layerContext2)) {
            if (!LiveFlavorUtils.isDouyin && !((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).isHotsoonR()) {
                return false;
            }
            DataCenter dataCenter = layerContext2.getDataCenter();
            Object obj = null;
            if (dataCenter != null) {
                obj = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
            }
            if (this.LIZJ == null) {
                this.LIZJ = new SimpleWidgetFactory(layerContext2);
            }
            if ((obj != LiveMode.VIDEO && obj != LiveMode.AUDIO && obj != LiveMode.SCREEN_RECORD) || (simpleWidgetFactory = this.LIZJ) == null || simpleWidgetFactory.LIZ(layerContext2) == null) {
                return false;
            }
            return true;
        }
        return false;
    }
}
