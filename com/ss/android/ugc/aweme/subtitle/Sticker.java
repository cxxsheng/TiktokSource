package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Sticker implements Serializable {

    @SerializedName("key")
    public final String key;

    @SerializedName("materialInfo")
    public final MaterialInfo materialInfo;

    @SerializedName("move_flag")
    public final String move_flag;

    @SerializedName("name")
    public final String name;

    @SerializedName("scale")
    public final double scale;

    @SerializedName("stickerAnimations")
    public final List<StickerAnimation> stickerAnimations;

    @SerializedName("timerange")
    public final Timerange timerange;

    @SerializedName("transform")
    public final Transform transform;

    private Object[] getObjects() {
        return new Object[]{this.key, this.materialInfo, this.move_flag, this.name, Double.valueOf(this.scale), this.stickerAnimations, this.timerange, this.transform};
    }

    public final Sticker copy(String key, MaterialInfo materialInfo, String move_flag, String name, double d, List<StickerAnimation> stickerAnimations, Timerange timerange, Transform transform) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(move_flag, "move_flag");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stickerAnimations, "stickerAnimations");
        Intrinsics.checkNotNullParameter(timerange, "timerange");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new Sticker(key, materialInfo, move_flag, name, d, stickerAnimations, timerange, transform);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Sticker) {
            return CheckNpe.checkEqual(((Sticker) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Sticker:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final MaterialInfo getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getMove_flag() {
        return this.move_flag;
    }

    public final String getName() {
        return this.name;
    }

    public final double getScale() {
        return this.scale;
    }

    public final List<StickerAnimation> getStickerAnimations() {
        return this.stickerAnimations;
    }

    public final Timerange getTimerange() {
        return this.timerange;
    }

    public final Transform getTransform() {
        return this.transform;
    }

    public Sticker(String key, MaterialInfo materialInfo, String move_flag, String name, double d, List<StickerAnimation> stickerAnimations, Timerange timerange, Transform transform) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(move_flag, "move_flag");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stickerAnimations, "stickerAnimations");
        Intrinsics.checkNotNullParameter(timerange, "timerange");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.key = key;
        this.materialInfo = materialInfo;
        this.move_flag = move_flag;
        this.name = name;
        this.scale = d;
        this.stickerAnimations = stickerAnimations;
        this.timerange = timerange;
        this.transform = transform;
    }
}
