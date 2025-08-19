package com.bytedance.android.livesdk.widgetdescriptor;

import X.C1567205y7;
import X.C1618306Fe;
import X.InterfaceC1566005xv;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractionDelegateConfig implements InterfaceC1566005xv<C1567205y7> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(406));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(405));

    @Override // X.InterfaceC1566005xv
    public final Class LIZ(LayerIndex layerIndex, LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LJIIJ(layerContext2)) {
            return (Class) ((Map) this.LIZ.getValue()).get(layerIndex);
        }
        return (Class) ((Map) this.LIZIZ.getValue()).get(layerIndex);
    }
}
