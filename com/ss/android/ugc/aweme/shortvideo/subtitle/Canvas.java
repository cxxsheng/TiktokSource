package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class Canvas {

    @SerializedName("height")
    public final int height;

    @SerializedName("ratio")
    public final String ratio;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.ratio, Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final Canvas copy(String ratio, int i, int i2) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        return new Canvas(ratio, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Canvas) {
            return CheckNpe.checkEqual(((Canvas) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Canvas:%s,%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getRatio() {
        return this.ratio;
    }

    public final int getWidth() {
        return this.width;
    }

    public Canvas() {
        this("9:16", 0, 0);
    }

    public Canvas(String ratio, int i, int i2) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        this.ratio = ratio;
        this.width = i;
        this.height = i2;
    }
}
