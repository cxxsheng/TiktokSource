package com.dragon.reader.lib.util;

import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.monitor.TimeAccumulator;
import com.dragon.reader.lib.monitor.duration.DurationMonitor;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class TimeAccumulatorExKt {
    public static final void recordAll(TimeAccumulator timeAccumulator, IReaderMonitor iReaderMonitor, int i) throws JSONException {
        recordAll(timeAccumulator, iReaderMonitor, false, i);
    }

    public static final void recordAll(TimeAccumulator timeAccumulator, IReaderMonitor iReaderMonitor, boolean z, int i) throws JSONException {
        for (TimeAccumulator.KEY key : TimeAccumulator.KEY.values()) {
            long j = timeAccumulator.LIZ[key.ordinal()];
            if (j != 0) {
                if (z) {
                    String event = key.getEvent();
                    Map mapSingletonMap = Collections.singletonMap("accumulate_count", String.valueOf(timeAccumulator.LIZIZ[key.ordinal()]));
                    HashMap map = new HashMap();
                    DurationMonitor.LIZ.getClass();
                    DurationMonitor.LIZ(iReaderMonitor, event, j, map, mapSingletonMap);
                } else {
                    String event2 = key.getEvent();
                    HashMap map2 = new HashMap();
                    DurationMonitor.LIZ.getClass();
                    DurationMonitor.LIZ(iReaderMonitor, event2, j, map2, null);
                }
            }
        }
    }
}
