package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MaterialInfo implements Serializable {

    @SerializedName("effectId")
    public final String effectId;

    @SerializedName("resourceId")
    public final String resourceId;

    @SerializedName("sourcePlatform")
    public final int sourcePlatform;

    private Object[] getObjects() {
        return new Object[]{this.effectId, this.resourceId, Integer.valueOf(this.sourcePlatform)};
    }

    public final MaterialInfo copy(String str, String str2, int i) {
        return new MaterialInfo(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MaterialInfo) {
            return CheckNpe.checkEqual(((MaterialInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MaterialInfo:%s,%s,%s", getObjects());
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSourcePlatform() {
        return this.sourcePlatform;
    }

    public MaterialInfo(String str, String str2, int i) {
        this.effectId = str;
        this.resourceId = str2;
        this.sourcePlatform = i;
    }
}
