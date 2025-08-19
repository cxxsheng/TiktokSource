package com.bytedance.livesdk.preview.layer;

import X.C06IE;
import X.InterfaceC1566005xv;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PreviewLayerDelegateConfig implements InterfaceC1566005xv<C06IE> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(414));

    @Override // X.InterfaceC1566005xv
    public final Class LIZ(LayerIndex layerIndex, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return (Class) ((Map) this.LIZ.getValue()).get(layerIndex);
    }
}
