package com.bytedance.caijing.sdk.infra.base.api.trip.performance;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class TripPrefetchModel {
    public AMapPreRenderModel aMapPreRenderModel;
    public List<? extends PrefetchTask> prefetchTask = CollectionsKt__CollectionsJVMKt.listOf(PrefetchTask.NONE);
    public final String tripSchema;

    public final AMapPreRenderModel getAMapPreRenderModel() {
        return this.aMapPreRenderModel;
    }

    public final List<PrefetchTask> getPrefetchTask() {
        return this.prefetchTask;
    }

    public final String getTripSchema() {
        return this.tripSchema;
    }

    public final void setAMapPreRenderModel(AMapPreRenderModel aMapPreRenderModel) {
        this.aMapPreRenderModel = aMapPreRenderModel;
    }

    public final void setPrefetchTask(List<? extends PrefetchTask> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prefetchTask = list;
    }

    public TripPrefetchModel(String str) {
        this.tripSchema = str;
    }
}
