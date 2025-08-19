package com.tt.miniapp.trade;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MicroAppCommentTagModel {

    @SerializedName("height")
    public int height;

    @SerializedName("image")
    public String image;

    @SerializedName("width")
    public int width;

    public final MicroAppCommentTagModel copy(String str, int i, int i2) {
        return new MicroAppCommentTagModel(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MicroAppCommentTagModel)) {
            return false;
        }
        MicroAppCommentTagModel microAppCommentTagModel = (MicroAppCommentTagModel) obj;
        return Intrinsics.areEqual(this.image, microAppCommentTagModel.image) && this.width == microAppCommentTagModel.width && this.height == microAppCommentTagModel.height;
    }

    public int hashCode() {
        String str = this.image;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppCommentTagModel(image=");
        sb.append(this.image);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getWidth() {
        return this.width;
    }

    public MicroAppCommentTagModel() {
        this(null, 0, 0);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public MicroAppCommentTagModel(String str, int i, int i2) {
        this.image = str;
        this.width = i;
        this.height = i2;
    }
}
