package com.bytedance.android.shopping.sku.common.monitor.fps;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataFpsMonitor {
    public final SkuParams LIZ;
    public final JSONObject LIZIZ;
    public final MonitorScenes LIZJ;
    public final Lazy LIZLLL;

    public final void LIZIZ() {
        SkuRunCatchExtKt.LIZ(this.LIZ.getMonitorId(), "SkuYataFpsMonitor", new ALambdaS838S0100000_7(this, 953));
    }

    public final void LIZ(RecyclerView recyclerView) {
        SkuRunCatchExtKt.LIZ(this.LIZ.getMonitorId(), "SkuYataFpsMonitor", new ALambdaS532S0200000_7(recyclerView, this, 189));
    }

    public SkuYataFpsMonitor(SkuParams skuParams, JSONObject baseCategory) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(baseCategory, "baseCategory");
        this.LIZ = skuParams;
        this.LIZIZ = baseCategory;
        this.LIZJ = MonitorScenes.FPS_SCENE_YATA_SKU;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 952));
    }
}
