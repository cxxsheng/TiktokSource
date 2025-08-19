package com.example.ug.explore.api.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TaskPageWidgetCommonConfig {

    @SerializedName("cant_auto_expand_screen_space_devices")
    public final List<CantAutoExpandScreenSpaceDevice> cantAutoExpandScreenSpaceDevices;

    public final TaskPageWidgetCommonConfig copy(List<CantAutoExpandScreenSpaceDevice> list) {
        return new TaskPageWidgetCommonConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TaskPageWidgetCommonConfig) && Intrinsics.areEqual(this.cantAutoExpandScreenSpaceDevices, ((TaskPageWidgetCommonConfig) obj).cantAutoExpandScreenSpaceDevices);
    }

    public int hashCode() {
        List<CantAutoExpandScreenSpaceDevice> list = this.cantAutoExpandScreenSpaceDevices;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPageWidgetCommonConfig(cantAutoExpandScreenSpaceDevices=");
        sb.append(this.cantAutoExpandScreenSpaceDevices);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CantAutoExpandScreenSpaceDevice> getCantAutoExpandScreenSpaceDevices() {
        return this.cantAutoExpandScreenSpaceDevices;
    }

    public TaskPageWidgetCommonConfig() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new CantAutoExpandScreenSpaceDevice[]{new CantAutoExpandScreenSpaceDevice("huawei", 26, -1), new CantAutoExpandScreenSpaceDevice("honor", 26, -1)}));
    }

    public TaskPageWidgetCommonConfig(List<CantAutoExpandScreenSpaceDevice> list) {
        this.cantAutoExpandScreenSpaceDevices = list;
    }
}
