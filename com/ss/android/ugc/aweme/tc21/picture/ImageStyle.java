package com.ss.android.ugc.aweme.tc21.picture;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImageStyle {

    @SerializedName("avatar_border_color")
    public final String avatar_border_color;

    @SerializedName("font_color")
    public final String font_color;

    private Object[] getObjects() {
        return new Object[]{this.font_color, this.avatar_border_color};
    }

    public final ImageStyle copy(String font_color, String avatar_border_color) {
        Intrinsics.checkNotNullParameter(font_color, "font_color");
        Intrinsics.checkNotNullParameter(avatar_border_color, "avatar_border_color");
        return new ImageStyle(font_color, avatar_border_color);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageStyle) {
            return CheckNpe.checkEqual(((ImageStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageStyle:%s,%s", getObjects());
    }

    public final String getAvatar_border_color() {
        return this.avatar_border_color;
    }

    public final String getFont_color() {
        return this.font_color;
    }

    public ImageStyle() {
        this("", "");
    }

    public ImageStyle(String font_color, String avatar_border_color) {
        Intrinsics.checkNotNullParameter(font_color, "font_color");
        Intrinsics.checkNotNullParameter(avatar_border_color, "avatar_border_color");
        this.font_color = font_color;
        this.avatar_border_color = avatar_border_color;
    }
}
