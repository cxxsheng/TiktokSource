package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C1911930zkC;
import X.C1916670zrq;
import android.view.View;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoContainerSizeChangePlugin extends AbsDitoLifeCyclePlugin implements View.OnLayoutChangeListener {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 103));

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        for (View view : ((Map) this.d.getValue()).keySet()) {
            if (view != null) {
                view.removeOnLayoutChangeListener(this);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        for (View view : ((Map) this.d.getValue()).keySet()) {
            if (view != null) {
                view.addOnLayoutChangeListener(this);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        String str = (String) ((Map) this.d.getValue()).get(view);
        if (str != null) {
            int i9 = i7 - i5;
            int i10 = i8 - i6;
            int i11 = i3 - i;
            int i12 = i4 - i2;
            if (i11 != i9 || i12 != i10) {
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("containerType:");
                sb.append(str);
                sb.append(",oldWidth:");
                sb.append(i9);
                sb.append(",newWidth:");
                sb.append(i11);
                sb.append(",oldHeight:");
                sb.append(i10);
                sb.append(",newHeight:");
                sb.append(i12);
                c1916670zrq.d("DitoContainerSizeChangePlugin", StringBuilderCache.release(sb));
                LJ().i.LIZJ(C1911930zkC.LIZ("dito_ak_container_size_did_change", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", str), TuplesKt.to("previous_width", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i9)))), TuplesKt.to("new_width", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i11)))), TuplesKt.to("previous_height", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i10)))), TuplesKt.to("new_height", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i12)))))));
            }
        }
    }
}
