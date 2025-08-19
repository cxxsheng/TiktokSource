package com.ss.ugc.android.editor.core.api.params;

import android.graphics.PointF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImageCoverInfo {
    public final PointF cropLeftBottom;
    public final PointF cropLeftTop;
    public final PointF cropRightBottom;
    public final PointF cropRightTop;
    public final String path;

    private Object[] getObjects() {
        return new Object[]{this.path, this.cropLeftTop, this.cropRightTop, this.cropLeftBottom, this.cropRightBottom};
    }

    public final ImageCoverInfo copy(String path, PointF cropLeftTop, PointF cropRightTop, PointF cropLeftBottom, PointF cropRightBottom) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(cropLeftTop, "cropLeftTop");
        Intrinsics.checkNotNullParameter(cropRightTop, "cropRightTop");
        Intrinsics.checkNotNullParameter(cropLeftBottom, "cropLeftBottom");
        Intrinsics.checkNotNullParameter(cropRightBottom, "cropRightBottom");
        return new ImageCoverInfo(path, cropLeftTop, cropRightTop, cropLeftBottom, cropRightBottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageCoverInfo) {
            return CheckNpe.checkEqual(((ImageCoverInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageCoverInfo:%s,%s,%s,%s,%s", getObjects());
    }

    public final PointF getCropLeftBottom() {
        return this.cropLeftBottom;
    }

    public final PointF getCropLeftTop() {
        return this.cropLeftTop;
    }

    public final PointF getCropRightBottom() {
        return this.cropRightBottom;
    }

    public final PointF getCropRightTop() {
        return this.cropRightTop;
    }

    public final String getPath() {
        return this.path;
    }

    public ImageCoverInfo(String path, PointF cropLeftTop, PointF cropRightTop, PointF cropLeftBottom, PointF cropRightBottom) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(cropLeftTop, "cropLeftTop");
        Intrinsics.checkNotNullParameter(cropRightTop, "cropRightTop");
        Intrinsics.checkNotNullParameter(cropLeftBottom, "cropLeftBottom");
        Intrinsics.checkNotNullParameter(cropRightBottom, "cropRightBottom");
        this.path = path;
        this.cropLeftTop = cropLeftTop;
        this.cropRightTop = cropRightTop;
        this.cropLeftBottom = cropLeftBottom;
        this.cropRightBottom = cropRightBottom;
    }
}
