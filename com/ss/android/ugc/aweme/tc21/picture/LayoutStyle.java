package com.ss.android.ugc.aweme.tc21.picture;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LayoutStyle {

    @SerializedName("alignment")
    public final int alignment;

    @SerializedName("font")
    public final float font;

    @SerializedName("height")
    public final float height;

    @SerializedName("hidden")
    public final boolean hidden;

    @SerializedName("left")
    public final float left;

    @SerializedName("textColor")
    public final String textColor;

    @SerializedName("top")
    public final float top;

    @SerializedName("width")
    public final float width;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.left), Float.valueOf(this.top), Float.valueOf(this.width), Float.valueOf(this.height), Float.valueOf(this.font), this.textColor, Integer.valueOf(this.alignment), Boolean.valueOf(this.hidden)};
    }

    public final LayoutStyle copy(float f, float f2, float f3, float f4, float f5, String textColor, int i, boolean z) {
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        return new LayoutStyle(f, f2, f3, f4, f5, textColor, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayoutStyle) {
            return CheckNpe.checkEqual(((LayoutStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LayoutStyle:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAlignment() {
        return this.alignment;
    }

    public final float getFont() {
        return this.font;
    }

    public final float getHeight() {
        return this.height;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    public final float getLeft() {
        return this.left;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidth() {
        return this.width;
    }

    public LayoutStyle() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "", -1, true);
    }

    public LayoutStyle(float f, float f2, float f3, float f4, float f5, String textColor, int i, boolean z) {
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        this.left = f;
        this.top = f2;
        this.width = f3;
        this.height = f4;
        this.font = f5;
        this.textColor = textColor;
        this.alignment = i;
        this.hidden = z;
    }
}
