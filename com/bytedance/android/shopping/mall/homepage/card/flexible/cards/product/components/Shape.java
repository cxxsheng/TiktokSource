package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class Shape {

    @SerializedName("shape_color")
    public final String shapeColor;

    @SerializedName("radius")
    public final List<Float> shapeRadius;

    @SerializedName("stroke_color")
    public final String strokeColor;

    @SerializedName("stroke_width")
    public final Float strokeWidth;

    public final Shape copy(List<Float> list, String str, Float f, String str2) {
        return new Shape(list, str, f, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shape)) {
            return false;
        }
        Shape shape = (Shape) obj;
        return Intrinsics.areEqual(this.shapeRadius, shape.shapeRadius) && Intrinsics.areEqual(this.strokeColor, shape.strokeColor) && Intrinsics.areEqual((Object) this.strokeWidth, (Object) shape.strokeWidth) && Intrinsics.areEqual(this.shapeColor, shape.shapeColor);
    }

    public int hashCode() {
        List<Float> list = this.shapeRadius;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.strokeColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.strokeWidth;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.shapeColor;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Shape(shapeRadius=");
        sb.append(this.shapeRadius);
        sb.append(", strokeColor=");
        sb.append(this.strokeColor);
        sb.append(", strokeWidth=");
        sb.append(this.strokeWidth);
        sb.append(", shapeColor=");
        sb.append(this.shapeColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getShapeColor() {
        return this.shapeColor;
    }

    public final List<Float> getShapeRadius() {
        return this.shapeRadius;
    }

    public final String getStrokeColor() {
        return this.strokeColor;
    }

    public final Float getStrokeWidth() {
        return this.strokeWidth;
    }

    public Shape() {
        this(null, null, null, null);
    }

    public Shape(List<Float> list, String str, Float f, String str2) {
        this.shapeRadius = list;
        this.strokeColor = str;
        this.strokeWidth = f;
        this.shapeColor = str2;
    }
}
