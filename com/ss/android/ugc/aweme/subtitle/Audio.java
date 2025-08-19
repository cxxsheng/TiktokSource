package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Audio implements Serializable {

    @SerializedName("clipID")
    public final String clipID;

    @SerializedName("effect_id")
    public final String effect_id;

    @SerializedName("fadeParam")
    public final FadeParam fadeParam;

    @SerializedName("file")
    public final File file;

    @SerializedName("material_duration")
    public final int material_duration;

    @SerializedName("name")
    public final String name;

    @SerializedName("sourceTimerange")
    public final SourceTimerange sourceTimerange;

    @SerializedName("targetTimerange")
    public final TargetTimerange targetTimerange;

    @SerializedName("targetTrackIndex")
    public final int targetTrackIndex;

    @SerializedName("type")
    public final String type;

    @SerializedName("volume")
    public final double volume;

    private Object[] getObjects() {
        return new Object[]{this.clipID, this.effect_id, this.fadeParam, this.file, Integer.valueOf(this.material_duration), this.name, this.sourceTimerange, this.targetTimerange, Integer.valueOf(this.targetTrackIndex), this.type, Double.valueOf(this.volume)};
    }

    public final Audio copy(String clipID, String effect_id, FadeParam fadeParam, File file, int i, String name, SourceTimerange sourceTimerange, TargetTimerange targetTimerange, int i2, String type, double d) {
        Intrinsics.checkNotNullParameter(clipID, "clipID");
        Intrinsics.checkNotNullParameter(effect_id, "effect_id");
        Intrinsics.checkNotNullParameter(fadeParam, "fadeParam");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceTimerange, "sourceTimerange");
        Intrinsics.checkNotNullParameter(targetTimerange, "targetTimerange");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Audio(clipID, effect_id, fadeParam, file, i, name, sourceTimerange, targetTimerange, i2, type, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Audio) {
            return CheckNpe.checkEqual(((Audio) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Audio:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getClipID() {
        return this.clipID;
    }

    public final String getEffect_id() {
        return this.effect_id;
    }

    public final FadeParam getFadeParam() {
        return this.fadeParam;
    }

    public final File getFile() {
        return this.file;
    }

    public final int getMaterial_duration() {
        return this.material_duration;
    }

    public final String getName() {
        return this.name;
    }

    public final SourceTimerange getSourceTimerange() {
        return this.sourceTimerange;
    }

    public final TargetTimerange getTargetTimerange() {
        return this.targetTimerange;
    }

    public final int getTargetTrackIndex() {
        return this.targetTrackIndex;
    }

    public final String getType() {
        return this.type;
    }

    public final double getVolume() {
        return this.volume;
    }

    public Audio(String clipID, String effect_id, FadeParam fadeParam, File file, int i, String name, SourceTimerange sourceTimerange, TargetTimerange targetTimerange, int i2, String type, double d) {
        Intrinsics.checkNotNullParameter(clipID, "clipID");
        Intrinsics.checkNotNullParameter(effect_id, "effect_id");
        Intrinsics.checkNotNullParameter(fadeParam, "fadeParam");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceTimerange, "sourceTimerange");
        Intrinsics.checkNotNullParameter(targetTimerange, "targetTimerange");
        Intrinsics.checkNotNullParameter(type, "type");
        this.clipID = clipID;
        this.effect_id = effect_id;
        this.fadeParam = fadeParam;
        this.file = file;
        this.material_duration = i;
        this.name = name;
        this.sourceTimerange = sourceTimerange;
        this.targetTimerange = targetTimerange;
        this.targetTrackIndex = i2;
        this.type = type;
        this.volume = d;
    }
}
