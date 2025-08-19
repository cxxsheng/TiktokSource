package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Video implements Serializable {

    @SerializedName("hasAudio")
    public final boolean hasAudio;

    @SerializedName("height")
    public final int height;

    @SerializedName("id")
    public final String id;

    @SerializedName("scale")
    public final double scale;

    @SerializedName("sourceTimerange")
    public final SourceTimerange sourceTimerange;

    @SerializedName("targetTimerange")
    public final TargetTimerange targetTimerange;

    @SerializedName("transform")
    public final TransformXX transform;

    @SerializedName("type")
    public final int type;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasAudio), Integer.valueOf(this.height), this.id, Double.valueOf(this.scale), this.sourceTimerange, this.targetTimerange, this.transform, Integer.valueOf(this.type), Integer.valueOf(this.width)};
    }

    public final Video copy(boolean z, int i, String id, double d, SourceTimerange sourceTimerange, TargetTimerange targetTimerange, TransformXX transform, int i2, int i3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sourceTimerange, "sourceTimerange");
        Intrinsics.checkNotNullParameter(targetTimerange, "targetTimerange");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new Video(z, i, id, d, sourceTimerange, targetTimerange, transform, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Video) {
            return CheckNpe.checkEqual(((Video) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Video:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getHasAudio() {
        return this.hasAudio;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final double getScale() {
        return this.scale;
    }

    public final SourceTimerange getSourceTimerange() {
        return this.sourceTimerange;
    }

    public final TargetTimerange getTargetTimerange() {
        return this.targetTimerange;
    }

    public final TransformXX getTransform() {
        return this.transform;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public Video(boolean z, int i, String id, double d, SourceTimerange sourceTimerange, TargetTimerange targetTimerange, TransformXX transform, int i2, int i3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sourceTimerange, "sourceTimerange");
        Intrinsics.checkNotNullParameter(targetTimerange, "targetTimerange");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.hasAudio = z;
        this.height = i;
        this.id = id;
        this.scale = d;
        this.sourceTimerange = sourceTimerange;
        this.targetTimerange = targetTimerange;
        this.transform = transform;
        this.type = i2;
        this.width = i3;
    }
}
