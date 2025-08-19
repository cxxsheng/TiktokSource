package com.bytedance.locallife.dito.common.plugin;

import X.C1906080zal;
import X.C1906380zbF;
import X.C1911950zkE;
import X.C1916390zrO;
import android.view.View;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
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
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 158));

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        for (View view : ((Map) this.d.getValue()).keySet()) {
            if (view != null) {
                view.removeOnLayoutChangeListener(this);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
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
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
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
                c1916390zrO.d("DitoContainerSizeChangePlugin", StringBuilderCache.release(sb));
                LJI().i.LIZLLL(C1911950zkE.LIZ("dito_ak_container_size_did_change", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", str), TuplesKt.to("previous_width", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i9)))), TuplesKt.to("new_width", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i11)))), TuplesKt.to("previous_height", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i10)))), TuplesKt.to("new_height", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i12)))))));
            }
        }
    }
}
