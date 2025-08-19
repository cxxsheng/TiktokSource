package com.ss.ugc.android.cachalot.core.async;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Queue;
import kotlin.ranges.IntProgression;

/* loaded from: classes46.dex */
public interface IAsyncPrefetchStrategy {

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        public static PreloadTriggerSource getPreloadTrigger(IAsyncPrefetchStrategy iAsyncPrefetchStrategy) {
            return null;
        }
    }

    Queue LIZ(RecyclerView recyclerView, int i);

    Integer LIZIZ(RecyclerView recyclerView, int i);

    long LIZJ();

    IntProgression LIZLLL(RecyclerView recyclerView);

    boolean LJ();

    IntProgression LJFF(RecyclerView recyclerView);

    IntProgression LJI(RecyclerView recyclerView);

    PreloadTriggerSource getPreloadTrigger();

    Queue<Integer> onScrollStateChanged(RecyclerView recyclerView, int i);

    long timeout();
}
