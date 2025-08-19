package com.bytedance.ies.ugc.aweme.slides.minidetail.utils;

import X.C1071530dsi;
import X.InterfaceC1667280tNb;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosFlowMonitor extends ViewModel {
    public static final Map<String, Long> g = new LinkedHashMap();
    public static final Map<String, Long> h = new LinkedHashMap();
    public String b;
    public final SparseArray<InterfaceC1667280tNb> a = new SparseArray<>();
    public final HashMap<String, Long> c = new HashMap<>();
    public final HashMap<String, Object> d = new HashMap<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 166));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 165));

    public final long Zk1() {
        return ((Number) this.f.getValue()).longValue();
    }

    public final void cl1() {
        if (al1(StepType.FIRST_PHOTO_LOAD) && al1(StepType.PRE_DRAW)) {
            this.c.put("first_frame", Long.valueOf(SystemClock.elapsedRealtime() - Zk1()));
        }
    }

    public final void dl1() {
        if (al1(StepType.FIRST_PHOTO_LOAD) && al1(StepType.WINDOW_FOCUS) && al1(StepType.ACTIVITY_CREATE) && al1(StepType.COMMENT_NETWORK_FINISHED)) {
            this.c.put("total_duration_by_click", Long.valueOf(SystemClock.elapsedRealtime() - Zk1()));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            Yk1(this.d, eventMapBuilderNewBuilder);
            Yk1(this.c, eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("minidetail_launch_monitor", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor", "com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor", "realReportLaunch", "()V", "0");
            this.c.clear();
        }
    }

    public final boolean al1(StepType stepType) {
        if (this.c.containsKey(stepType.getStepName()) && ((Number) MapsKt__MapsKt.getValue(this.c, stepType.getStepName())).longValue() > 0) {
            return true;
        }
        return false;
    }

    public final EventMapBuilder Yk1(Map map, EventMapBuilder eventMapBuilder) {
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        return eventMapBuilder;
    }

    public final void bl1(StepType type, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Zk1() >= 0 && ((Number) this.e.getValue()).longValue() >= 0) {
            this.c.put(type.getStepName(), Long.valueOf(SystemClock.elapsedRealtime() - Zk1()));
            if (map != null) {
                this.d.putAll(map);
            }
            int i = C1071530dsi.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            dl1();
                            return;
                        }
                        return;
                    }
                    dl1();
                    return;
                }
                cl1();
                this.c.put("total_duration", Long.valueOf(SystemClock.elapsedRealtime() - ((Number) this.e.getValue()).longValue()));
                dl1();
                return;
            }
            cl1();
        }
    }
}
