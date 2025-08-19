package com.tt.miniapp.video.plugin.feature.debug;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DebugItem implements Serializable {
    public final String label;
    public final boolean override;
    public final String value;

    private Object[] getObjects() {
        return new Object[]{this.label, this.value, Boolean.valueOf(this.override)};
    }

    public final DebugItem copy(String label, String value, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        return new DebugItem(label, value, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DebugItem) {
            return CheckNpe.checkEqual(((DebugItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DebugItem:%s,%s,%s", getObjects());
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getOverride() {
        return this.override;
    }

    public final String getValue() {
        return this.value;
    }

    public DebugItem(String label, String value, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        this.label = label;
        this.value = value;
        this.override = z;
    }
}
