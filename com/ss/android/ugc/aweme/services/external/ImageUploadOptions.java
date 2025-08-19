package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class ImageUploadOptions {
    public final boolean compressWithWhiteBg;
    public final boolean useOriginalImage;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.useOriginalImage), Boolean.valueOf(this.compressWithWhiteBg)};
    }

    public final ImageUploadOptions copy(boolean z, boolean z2) {
        return new ImageUploadOptions(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageUploadOptions) {
            return CheckNpe.checkEqual(((ImageUploadOptions) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageUploadOptions:%s,%s", getObjects());
    }

    public final boolean getCompressWithWhiteBg() {
        return this.compressWithWhiteBg;
    }

    public final boolean getUseOriginalImage() {
        return this.useOriginalImage;
    }

    public ImageUploadOptions() {
        this(false, false);
    }

    public ImageUploadOptions(boolean z, boolean z2) {
        this.useOriginalImage = z;
        this.compressWithWhiteBg = z2;
    }
}
