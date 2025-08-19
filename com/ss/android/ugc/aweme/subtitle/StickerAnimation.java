package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StickerAnimation implements Serializable {

    @SerializedName("duration")
    public final int duration;

    @SerializedName("key")
    public final String key;

    @SerializedName("materialInfo")
    public final MaterialInfoXXX materialInfo;

    @SerializedName("name")
    public final String name;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.duration), this.key, this.materialInfo, this.name};
    }

    public final StickerAnimation copy(int i, String key, MaterialInfoXXX materialInfo, String name) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(name, "name");
        return new StickerAnimation(i, key, materialInfo, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerAnimation) {
            return CheckNpe.checkEqual(((StickerAnimation) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickerAnimation:%s,%s,%s,%s", getObjects());
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getKey() {
        return this.key;
    }

    public final MaterialInfoXXX getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getName() {
        return this.name;
    }

    public StickerAnimation(int i, String key, MaterialInfoXXX materialInfo, String name) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(name, "name");
        this.duration = i;
        this.key = key;
        this.materialInfo = materialInfo;
        this.name = name;
    }
}
