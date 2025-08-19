package com.ss.ugc.effectplatform.task;

import X.C083U;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StrategyCacheClearTask$RequestResourceInfo implements Serializable {
    public static final C083U Companion = new Object() { // from class: X.083U
    };
    public final String panel;
    public final ArrayList<StrategyCacheClearTask$CacheInfo> resources;
    public final String type;

    private Object[] getObjects() {
        return new Object[]{this.type, this.panel, this.resources};
    }

    public final StrategyCacheClearTask$RequestResourceInfo copy(String type, String panel, ArrayList<StrategyCacheClearTask$CacheInfo> resources) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new StrategyCacheClearTask$RequestResourceInfo(type, panel, resources);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrategyCacheClearTask$RequestResourceInfo) {
            return CheckNpe.checkEqual(((StrategyCacheClearTask$RequestResourceInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StrategyCacheClearTask$RequestResourceInfo:%s,%s,%s", getObjects());
    }

    public final String getPanel() {
        return this.panel;
    }

    public final ArrayList<StrategyCacheClearTask$CacheInfo> getResources() {
        return this.resources;
    }

    public final String getType() {
        return this.type;
    }

    public StrategyCacheClearTask$RequestResourceInfo(String type, String panel, ArrayList<StrategyCacheClearTask$CacheInfo> resources) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.type = type;
        this.panel = panel;
        this.resources = resources;
    }
}
