package com.bytedance.caijing.sdk.infra.base.api.trip.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PrefetchTask {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrefetchTask[] $VALUES;
    public static final Companion Companion;
    public final String task;
    public static final PrefetchTask NONE = new PrefetchTask("NONE", 0, "none");
    public static final PrefetchTask PREFETCH_FE_RES = new PrefetchTask("PREFETCH_FE_RES", 1, "prefetch_fe_res");
    public static final PrefetchTask PREFETCH_HOME_PAGE_REQUEST = new PrefetchTask("PREFETCH_HOME_PAGE_REQUEST", 2, "prefetch_home_page_request");
    public static final PrefetchTask PRERENDER_AMAP = new PrefetchTask("PRERENDER_AMAP", 3, "prerender_amap");
    public static final PrefetchTask PREFETCH_ALL = new PrefetchTask("PREFETCH_ALL", 4, "prefetch_all");

    public static final /* synthetic */ PrefetchTask[] $values() {
        return new PrefetchTask[]{NONE, PREFETCH_FE_RES, PREFETCH_HOME_PAGE_REQUEST, PRERENDER_AMAP, PREFETCH_ALL};
    }

    public static EnumEntries<PrefetchTask> getEntries() {
        return $ENTRIES;
    }

    public final String getTask() {
        return this.task;
    }

    public static PrefetchTask[] values() {
        return (PrefetchTask[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.caijing.sdk.infra.base.api.trip.performance.PrefetchTask$Companion] */
    static {
        PrefetchTask[] prefetchTaskArr$values = $values();
        $VALUES = prefetchTaskArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(prefetchTaskArr$values);
        Companion = new Object() { // from class: com.bytedance.caijing.sdk.infra.base.api.trip.performance.PrefetchTask.Companion
            public final PrefetchTask mapTask(String task) {
                Intrinsics.checkNotNullParameter(task, "task");
                PrefetchTask prefetchTask = PrefetchTask.PREFETCH_FE_RES;
                if (!Intrinsics.areEqual(task, prefetchTask.getTask())) {
                    PrefetchTask prefetchTask2 = PrefetchTask.PREFETCH_HOME_PAGE_REQUEST;
                    if (!Intrinsics.areEqual(task, prefetchTask2.getTask())) {
                        PrefetchTask prefetchTask3 = PrefetchTask.PRERENDER_AMAP;
                        if (!Intrinsics.areEqual(task, prefetchTask3.getTask())) {
                            PrefetchTask prefetchTask4 = PrefetchTask.PREFETCH_ALL;
                            if (!Intrinsics.areEqual(task, prefetchTask4.getTask())) {
                                return null;
                            }
                            return prefetchTask4;
                        }
                        return prefetchTask3;
                    }
                    return prefetchTask2;
                }
                return prefetchTask;
            }
        };
    }

    public static PrefetchTask valueOf(String str) {
        return (PrefetchTask) Enum.valueOf(PrefetchTask.class, str);
    }

    public PrefetchTask(String str, int i, String str2) {
        this.task = str2;
    }
}
