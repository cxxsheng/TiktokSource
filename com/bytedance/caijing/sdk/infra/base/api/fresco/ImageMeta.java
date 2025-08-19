package com.bytedance.caijing.sdk.infra.base.api.fresco;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImageMeta {
    public final Bitmap bitmap;
    public final int fileSize;
    public final int from;
    public final int memorySize;
    public final int resolutionHeight;
    public final int resolutionWidth;

    private Object[] getObjects() {
        return new Object[]{this.bitmap, Integer.valueOf(this.from), Integer.valueOf(this.fileSize), Integer.valueOf(this.memorySize), Integer.valueOf(this.resolutionWidth), Integer.valueOf(this.resolutionHeight)};
    }

    public final ImageMeta copy(Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new ImageMeta(bitmap, i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageMeta) {
            return CheckNpe.checkEqual(((ImageMeta) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageMeta:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final int getFrom() {
        return this.from;
    }

    public final int getMemorySize() {
        return this.memorySize;
    }

    public final int getResolutionHeight() {
        return this.resolutionHeight;
    }

    public final int getResolutionWidth() {
        return this.resolutionWidth;
    }

    public ImageMeta(Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.from = i;
        this.fileSize = i2;
        this.memorySize = i3;
        this.resolutionWidth = i4;
        this.resolutionHeight = i5;
    }
}
