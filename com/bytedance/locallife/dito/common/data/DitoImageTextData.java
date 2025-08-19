package com.bytedance.locallife.dito.common.data;

import X.C964900b6j;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DitoImageTextData implements Serializable {
    public static final C964900b6j Companion = new Object() { // from class: X.0b6j
    };

    @SerializedName("clickEvent")
    public final String clickEvent;
    public final int height;
    public final DitoIconData icon;
    public final DitoToolbarStyle style;
    public final DitoTextData text;
    public final int type;
    public final int width;

    public final DitoImageTextData copy(int i, DitoIconData ditoIconData, DitoToolbarStyle ditoToolbarStyle, DitoTextData ditoTextData, String str, int i2, int i3) {
        return new DitoImageTextData(i, ditoIconData, ditoToolbarStyle, ditoTextData, str, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoImageTextData)) {
            return false;
        }
        DitoImageTextData ditoImageTextData = (DitoImageTextData) obj;
        return this.type == ditoImageTextData.type && Intrinsics.areEqual(this.icon, ditoImageTextData.icon) && Intrinsics.areEqual(this.style, ditoImageTextData.style) && Intrinsics.areEqual(this.text, ditoImageTextData.text) && Intrinsics.areEqual(this.clickEvent, ditoImageTextData.clickEvent) && this.height == ditoImageTextData.height && this.width == ditoImageTextData.width;
    }

    public int hashCode() {
        int i = this.type * 31;
        DitoIconData ditoIconData = this.icon;
        int iHashCode = (i + (ditoIconData == null ? 0 : ditoIconData.hashCode())) * 31;
        DitoToolbarStyle ditoToolbarStyle = this.style;
        int iHashCode2 = (iHashCode + (ditoToolbarStyle == null ? 0 : ditoToolbarStyle.hashCode())) * 31;
        DitoTextData ditoTextData = this.text;
        int iHashCode3 = (iHashCode2 + (ditoTextData == null ? 0 : ditoTextData.hashCode())) * 31;
        String str = this.clickEvent;
        return ((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.height) * 31) + this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoImageTextData(type=");
        sb.append(this.type);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", clickEvent=");
        sb.append(this.clickEvent);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClickEvent() {
        return this.clickEvent;
    }

    public final int getHeight() {
        return this.height;
    }

    public final DitoIconData getIcon() {
        return this.icon;
    }

    public final DitoToolbarStyle getStyle() {
        return this.style;
    }

    public final DitoTextData getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public DitoImageTextData() {
        this(0, null, null, null, null, 0, 0);
    }

    public DitoImageTextData(int i, DitoIconData ditoIconData, DitoToolbarStyle ditoToolbarStyle, DitoTextData ditoTextData, String str, int i2, int i3) {
        this.type = i;
        this.icon = ditoIconData;
        this.style = ditoToolbarStyle;
        this.text = ditoTextData;
        this.clickEvent = str;
        this.height = i2;
        this.width = i3;
    }
}
