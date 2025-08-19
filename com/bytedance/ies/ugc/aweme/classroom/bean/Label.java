package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Label implements Serializable {

    @SerializedName("icon")
    public final ImageInfo icon;

    @SerializedName("label_type")
    public final int labelType;

    @SerializedName("selling_point_user_num")
    public final int sellingPointUserNum;

    @SerializedName("text")
    public final String text;

    public final Label copy(int i, String str, int i2, ImageInfo imageInfo) {
        return new Label(i, str, i2, imageInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Label)) {
            return false;
        }
        Label label = (Label) obj;
        return this.labelType == label.labelType && Intrinsics.areEqual(this.text, label.text) && this.sellingPointUserNum == label.sellingPointUserNum && Intrinsics.areEqual(this.icon, label.icon);
    }

    public int hashCode() {
        int i = this.labelType * 31;
        String str = this.text;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.sellingPointUserNum) * 31;
        ImageInfo imageInfo = this.icon;
        return iHashCode + (imageInfo != null ? imageInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Label(labelType=");
        sb.append(this.labelType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", sellingPointUserNum=");
        sb.append(this.sellingPointUserNum);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageInfo getIcon() {
        return this.icon;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final int getSellingPointUserNum() {
        return this.sellingPointUserNum;
    }

    public final String getText() {
        return this.text;
    }

    public Label() {
        this(0, null, 0, null);
    }

    public Label(int i, String str, int i2, ImageInfo imageInfo) {
        this.labelType = i;
        this.text = str;
        this.sellingPointUserNum = i2;
        this.icon = imageInfo;
    }
}
