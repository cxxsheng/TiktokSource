package com.bytedance.android.shopping.collect.monitor.fps;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.shopping.collect.monitor.error.CollectRunCatchExtKt;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CollectYataFpsMonitor {
    public final CollectParams LIZ;
    public final JSONObject LIZIZ;
    public final MonitorScenes LIZJ;
    public final Lazy LIZLLL;

    public final void LIZ(RecyclerView recyclerView) {
        CollectRunCatchExtKt.LIZ(this.LIZ.getMonitorId(), "CollectYataFpsMonitor", new ALambdaS532S0200000_7(recyclerView, this, 96));
    }

    public CollectYataFpsMonitor(CollectParams collectParams, JSONObject baseCategory) {
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
        Intrinsics.checkNotNullParameter(baseCategory, "baseCategory");
        this.LIZ = collectParams;
        this.LIZIZ = baseCategory;
        this.LIZJ = MonitorScenes.FPS_SCENE_COLLECT;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 533));
    }
}
