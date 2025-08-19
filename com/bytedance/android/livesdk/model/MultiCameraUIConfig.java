package com.bytedance.android.livesdk.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraUIConfig {
    public HashMap<String, Long> LIZ;
    public HashMap<String, Long> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MultiCameraUIConfig) {
            return CheckNpe.checkEqual(((MultiCameraUIConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiCameraUIConfig:%s,%s", LIZ());
    }

    public final HashMap<String, Long> getOpenPanelFromUser() {
        return this.LIZIZ;
    }

    public final HashMap<String, Long> getPanelAutoShowMap() {
        return this.LIZ;
    }

    public final void setOpenPanelFromUser(HashMap<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZIZ = map;
    }

    public final void setPanelAutoShowMap(HashMap<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZ = map;
    }

    public MultiCameraUIConfig(HashMap<String, Long> panelAutoShowMap, HashMap<String, Long> openPanelFromUser) {
        Intrinsics.checkNotNullParameter(panelAutoShowMap, "panelAutoShowMap");
        Intrinsics.checkNotNullParameter(openPanelFromUser, "openPanelFromUser");
        this.LIZ = panelAutoShowMap;
        this.LIZIZ = openPanelFromUser;
    }
}
