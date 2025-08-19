package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes26.dex */
public final class State {
    public AtomicBoolean LJ;
    public String LJFF;
    public int LJI;
    public long LJII;
    public Stage LIZ = Stage.STAGE_INIT;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final Timestamp LJIIIIZZ = new Timestamp();
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);

    public final Map<String, Object> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stage", this.LIZ.getDesc());
        Timestamp timestamp = this.LJIIIIZZ;
        timestamp.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("cj_open_time", Long.valueOf(timestamp.LIZ));
        linkedHashMap2.put("container_create_start", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LIZIZ - timestamp.LIZ, 0L)));
        linkedHashMap2.put("container_create_end", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LIZJ - timestamp.LIZ, 0L)));
        linkedHashMap2.put("container_load_start", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LIZLLL - timestamp.LIZ, 0L)));
        linkedHashMap2.put("container_load_template_start", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LJ - timestamp.LIZ, 0L)));
        linkedHashMap2.put("container_load_end", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LJFF - timestamp.LIZ, 0L)));
        linkedHashMap2.put("container_load_failed", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LJI - timestamp.LIZ, 0L)));
        linkedHashMap2.put("contaier_destory_latency", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LJII - timestamp.LIZ, 0L)));
        linkedHashMap2.put("container_destory_latency", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(timestamp.LJII - timestamp.LIZ, 0L)));
        linkedHashMap.putAll(linkedHashMap2);
        return linkedHashMap;
    }
}
