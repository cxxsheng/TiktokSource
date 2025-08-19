package com.ss.bytedance.ies.videoclip.api.resource;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class ResourceBitmap {
    public final Bitmap bitmap;
    public final boolean isMixAlpha;
    public final boolean isReuseBitmap;

    private Object[] getObjects() {
        return new Object[]{this.bitmap, Boolean.valueOf(this.isReuseBitmap), Boolean.valueOf(this.isMixAlpha)};
    }

    public final ResourceBitmap copy(Bitmap bitmap, boolean z, boolean z2) {
        return new ResourceBitmap(bitmap, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResourceBitmap) {
            return CheckNpe.checkEqual(((ResourceBitmap) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ResourceBitmap:%s,%s,%s", getObjects());
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final boolean isMixAlpha() {
        return this.isMixAlpha;
    }

    public final boolean isReuseBitmap() {
        return this.isReuseBitmap;
    }

    public ResourceBitmap(Bitmap bitmap, boolean z, boolean z2) {
        this.bitmap = bitmap;
        this.isReuseBitmap = z;
        this.isMixAlpha = z2;
    }
}
