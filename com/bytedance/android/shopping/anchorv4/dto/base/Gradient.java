package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Gradient implements Serializable {

    @SerializedName("colors")
    public final List<String> colors;

    @SerializedName("end_point")
    public final Point endPoint;

    @SerializedName("end_position")
    public final Position endPosition;

    @SerializedName("locations")
    public final List<Float> locations;

    @SerializedName("start_point")
    public final Point startPoint;

    @SerializedName("start_position")
    public final Position startPosition;

    public final Gradient copy(List<String> list, Point point, Point point2, List<Float> list2, Position position, Position position2) {
        return new Gradient(list, point, point2, list2, position, position2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gradient)) {
            return false;
        }
        Gradient gradient = (Gradient) obj;
        return Intrinsics.areEqual(this.colors, gradient.colors) && Intrinsics.areEqual(this.startPoint, gradient.startPoint) && Intrinsics.areEqual(this.endPoint, gradient.endPoint) && Intrinsics.areEqual(this.locations, gradient.locations) && Intrinsics.areEqual(this.startPosition, gradient.startPosition) && Intrinsics.areEqual(this.endPosition, gradient.endPosition);
    }

    public int hashCode() {
        List<String> list = this.colors;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Point point = this.startPoint;
        int iHashCode2 = (iHashCode + (point == null ? 0 : point.hashCode())) * 31;
        Point point2 = this.endPoint;
        int iHashCode3 = (iHashCode2 + (point2 == null ? 0 : point2.hashCode())) * 31;
        List<Float> list2 = this.locations;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Position position = this.startPosition;
        int iHashCode5 = (iHashCode4 + (position == null ? 0 : position.hashCode())) * 31;
        Position position2 = this.endPosition;
        return iHashCode5 + (position2 != null ? position2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Gradient(colors=");
        sb.append(this.colors);
        sb.append(", startPoint=");
        sb.append(this.startPoint);
        sb.append(", endPoint=");
        sb.append(this.endPoint);
        sb.append(", locations=");
        sb.append(this.locations);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", endPosition=");
        sb.append(this.endPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getColors() {
        return this.colors;
    }

    public final Point getEndPoint() {
        return this.endPoint;
    }

    public final Position getEndPosition() {
        return this.endPosition;
    }

    public final List<Float> getLocations() {
        return this.locations;
    }

    public final Point getStartPoint() {
        return this.startPoint;
    }

    public final Position getStartPosition() {
        return this.startPosition;
    }

    public Gradient() {
        this(null, null, null, null, null, null);
    }

    public Gradient(List<String> list, Point point, Point point2, List<Float> list2, Position position, Position position2) {
        this.colors = list;
        this.startPoint = point;
        this.endPoint = point2;
        this.locations = list2;
        this.startPosition = position;
        this.endPosition = position2;
    }
}
