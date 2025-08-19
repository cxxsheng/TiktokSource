package com.bytedance.ies.ugc.aweme.cube.precreate.model;

import X.C1002310c54;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "no longer need")
/* loaded from: classes.dex */
public final class DelegatePreloadHitModel {
    public final Activity activity;
    public final Fragment fragment;
    public AtomicInteger hitCount;
    public boolean mobbed;
    public AtomicInteger preloadCount;

    public final Activity getActivity() {
        return this.activity;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final AtomicInteger getHitCount() {
        return this.hitCount;
    }

    public final AtomicInteger getPreloadCount() {
        return this.preloadCount;
    }

    public final void updateHitCount() {
        this.hitCount.incrementAndGet();
    }

    public final void updatePreloadCount() {
        this.preloadCount.incrementAndGet();
    }

    public DelegatePreloadHitModel() {
        this(null, null, new AtomicInteger(0), new AtomicInteger(0));
    }

    public final void mob() {
        if (this.preloadCount.get() <= 0 || this.hitCount.get() <= 0 || this.mobbed) {
            return;
        }
        this.mobbed = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hit", this.hitCount.get() / this.preloadCount.get());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("lynx_preload_hit_rate", mapBuilder);
    }

    public final void setHitCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.hitCount = atomicInteger;
    }

    public final void setPreloadCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.preloadCount = atomicInteger;
    }

    public DelegatePreloadHitModel(Activity activity, Fragment fragment, AtomicInteger preloadCount, AtomicInteger hitCount) {
        Intrinsics.checkNotNullParameter(preloadCount, "preloadCount");
        Intrinsics.checkNotNullParameter(hitCount, "hitCount");
        this.activity = activity;
        this.fragment = fragment;
        this.preloadCount = preloadCount;
        this.hitCount = hitCount;
    }
}
