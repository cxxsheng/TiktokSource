package com.ss.android.ugc.aweme.infoSticker.customsticker.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Coordinate;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutoutData {
    public List<? extends List<Coordinate>> contours;
    public File image;
    public Location location;

    public final CutoutData copy(File file, List<? extends List<Coordinate>> contours, Location location) {
        Intrinsics.checkNotNullParameter(contours, "contours");
        return new CutoutData(file, contours, location);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutoutData)) {
            return false;
        }
        CutoutData cutoutData = (CutoutData) obj;
        return Intrinsics.areEqual(this.image, cutoutData.image) && Intrinsics.areEqual(this.contours, cutoutData.contours) && Intrinsics.areEqual(this.location, cutoutData.location);
    }

    public int hashCode() {
        File file = this.image;
        int iHashCode = (((file == null ? 0 : file.hashCode()) * 31) + this.contours.hashCode()) * 31;
        Location location = this.location;
        return iHashCode + (location != null ? location.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutoutData(image=");
        sb.append(this.image);
        sb.append(", contours=");
        sb.append(this.contours);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<Coordinate>> getContours() {
        return this.contours;
    }

    public final File getImage() {
        return this.image;
    }

    public final Location getLocation() {
        return this.location;
    }

    public CutoutData() {
        this(null, new ArrayList(), null);
    }

    public final boolean checkDataV2() {
        if (this.location != null && this.image != null) {
            return true;
        }
        return false;
    }

    public final boolean checkData() {
        if (this.location != null && (!this.contours.isEmpty()) && this.image != null) {
            return true;
        }
        return false;
    }

    public final void setImage(File file) {
        this.image = file;
    }

    public final void setLocation(Location location) {
        this.location = location;
    }

    public final void setContours(List<? extends List<Coordinate>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contours = list;
    }

    public CutoutData(File file, List<? extends List<Coordinate>> contours, Location location) {
        Intrinsics.checkNotNullParameter(contours, "contours");
        this.image = file;
        this.contours = contours;
        this.location = location;
    }
}
