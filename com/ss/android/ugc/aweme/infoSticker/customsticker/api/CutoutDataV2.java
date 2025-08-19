package com.ss.android.ugc.aweme.infoSticker.customsticker.api;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Coordinate;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutoutDataV2 {
    public List<? extends List<Coordinate>> contours;
    public final Integer height;
    public Bitmap image;
    public Location location;
    public final Integer width;

    public final CutoutDataV2 copy(Bitmap bitmap, List<? extends List<Coordinate>> contours, Location location, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(contours, "contours");
        return new CutoutDataV2(bitmap, contours, location, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutoutDataV2)) {
            return false;
        }
        CutoutDataV2 cutoutDataV2 = (CutoutDataV2) obj;
        return Intrinsics.areEqual(this.image, cutoutDataV2.image) && Intrinsics.areEqual(this.contours, cutoutDataV2.contours) && Intrinsics.areEqual(this.location, cutoutDataV2.location) && Intrinsics.areEqual(this.width, cutoutDataV2.width) && Intrinsics.areEqual(this.height, cutoutDataV2.height);
    }

    public int hashCode() {
        Bitmap bitmap = this.image;
        int iHashCode = (((bitmap == null ? 0 : bitmap.hashCode()) * 31) + this.contours.hashCode()) * 31;
        Location location = this.location;
        int iHashCode2 = (iHashCode + (location == null ? 0 : location.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutoutDataV2(image=");
        sb.append(this.image);
        sb.append(", contours=");
        sb.append(this.contours);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<Coordinate>> getContours() {
        return this.contours;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Bitmap getImage() {
        return this.image;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final boolean checkData() {
        Integer num;
        Integer num2;
        if (this.location != null && this.image != null && (num = this.width) != null && num.intValue() >= 0 && (num2 = this.height) != null && num2.intValue() >= 0) {
            return true;
        }
        return false;
    }

    public CutoutDataV2() {
        this(null, new ArrayList(), null, 0, 0);
    }

    public final void setImage(Bitmap bitmap) {
        this.image = bitmap;
    }

    public final void setLocation(Location location) {
        this.location = location;
    }

    public final void setContours(List<? extends List<Coordinate>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contours = list;
    }

    public CutoutDataV2(Bitmap bitmap, List<? extends List<Coordinate>> contours, Location location, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(contours, "contours");
        this.image = bitmap;
        this.contours = contours;
        this.location = location;
        this.width = num;
        this.height = num2;
    }
}
