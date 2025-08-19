package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Material implements Serializable {

    @SerializedName("effect_id")
    public final String effect_id;

    @SerializedName("name")
    public final String name;

    @SerializedName("resourceId")
    public final String resourceId;

    @SerializedName("sourcePlatform")
    public final int sourcePlatform;

    private Object[] getObjects() {
        return new Object[]{this.effect_id, this.name, this.resourceId, Integer.valueOf(this.sourcePlatform)};
    }

    public final Material copy(String effect_id, String name, String resourceId, int i) {
        Intrinsics.checkNotNullParameter(effect_id, "effect_id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        return new Material(effect_id, name, resourceId, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Material) {
            return CheckNpe.checkEqual(((Material) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Material:%s,%s,%s,%s", getObjects());
    }

    public final String getEffect_id() {
        return this.effect_id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSourcePlatform() {
        return this.sourcePlatform;
    }

    public Material(String effect_id, String name, String resourceId, int i) {
        Intrinsics.checkNotNullParameter(effect_id, "effect_id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.effect_id = effect_id;
        this.name = name;
        this.resourceId = resourceId;
        this.sourcePlatform = i;
    }
}
