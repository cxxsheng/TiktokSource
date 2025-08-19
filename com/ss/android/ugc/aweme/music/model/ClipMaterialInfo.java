package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes54.dex */
public final class ClipMaterialInfo {

    @SerializedName("use_count")
    public final long useCount;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.useCount)};
    }

    public final ClipMaterialInfo copy(long j) {
        return new ClipMaterialInfo(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClipMaterialInfo) {
            return CheckNpe.checkEqual(((ClipMaterialInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipMaterialInfo:%s", getObjects());
    }

    public final long getUseCount() {
        return this.useCount;
    }

    public ClipMaterialInfo() {
        this(0L);
    }

    public ClipMaterialInfo(long j) {
        this.useCount = j;
    }
}
