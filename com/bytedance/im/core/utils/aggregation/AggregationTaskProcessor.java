package com.bytedance.im.core.utils.aggregation;

import java.util.List;

/* loaded from: classes37.dex */
public interface AggregationTaskProcessor<T> {

    public static final class Companion {
        static {
            new Companion();
        }
    }

    void L0(List list);

    long LLLLLLIL(BaseAggregationTask baseAggregationTask);

    AggregationType k0();

    boolean y(List<? extends T> list);
}
