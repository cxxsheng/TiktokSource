package com.ss.android.ugc.aweme.infoSticker.customsticker.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Coordinate;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CutoutResult {
    public Location bbox;
    public String content;

    @SerializedName("contours_point")
    public List<? extends List<Coordinate>> contoursPoint;

    public final CutoutResult copy(String content, List<? extends List<Coordinate>> contoursPoint, Location location) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contoursPoint, "contoursPoint");
        return new CutoutResult(content, contoursPoint, location);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutoutResult)) {
            return false;
        }
        CutoutResult cutoutResult = (CutoutResult) obj;
        return Intrinsics.areEqual(this.content, cutoutResult.content) && Intrinsics.areEqual(this.contoursPoint, cutoutResult.contoursPoint) && Intrinsics.areEqual(this.bbox, cutoutResult.bbox);
    }

    public int hashCode() {
        int iHashCode = ((this.content.hashCode() * 31) + this.contoursPoint.hashCode()) * 31;
        Location location = this.bbox;
        return iHashCode + (location == null ? 0 : location.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutoutResult(content=");
        sb.append(this.content);
        sb.append(", contoursPoint=");
        sb.append(this.contoursPoint);
        sb.append(", bbox=");
        sb.append(this.bbox);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Location getBbox() {
        return this.bbox;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<List<Coordinate>> getContoursPoint() {
        return this.contoursPoint;
    }

    public CutoutResult() {
        this("", new ArrayList(), null);
    }

    public final void setBbox(Location location) {
        this.bbox = location;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setContoursPoint(List<? extends List<Coordinate>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contoursPoint = list;
    }

    public CutoutResult(String content, List<? extends List<Coordinate>> contoursPoint, Location location) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contoursPoint, "contoursPoint");
        this.content = content;
        this.contoursPoint = contoursPoint;
        this.bbox = location;
    }
}
