package com.bytedance.bdp.appbase.service.protocol.media.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ImageInfo {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final ImageInfo copy(int i, int i2, String path, String type, String orientation) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        return new ImageInfo(i, i2, path, type, orientation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageInfo) {
            return CheckNpe.checkEqual(((ImageInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getHeight() {
        return this.LIZIZ;
    }

    public final String getOrientation() {
        return this.LJ;
    }

    public final String getPath() {
        return this.LIZJ;
    }

    public final String getType() {
        return this.LIZLLL;
    }

    public final int getWidth() {
        return this.LIZ;
    }

    public final void setHeight(int i) {
        this.LIZIZ = i;
    }

    public final void setWidth(int i) {
        this.LIZ = i;
    }

    public final void setOrientation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public ImageInfo(int i, int i2, String path, String type, String orientation) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = path;
        this.LIZLLL = type;
        this.LJ = orientation;
    }
}
