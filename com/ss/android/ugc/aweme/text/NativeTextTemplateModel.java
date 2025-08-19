package com.ss.android.ugc.aweme.text;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NativeTextTemplateModel implements Serializable {

    @SerializedName("height")
    public int height;

    @SerializedName("image_url")
    public String imageUri;

    @SerializedName("local_path")
    public String localPath;

    @SerializedName("template_name")
    public String name;

    @SerializedName("padding_bottom")
    public float paddingBottom;

    @SerializedName("padding_left")
    public float paddingLeft;

    @SerializedName("padding_right")
    public float paddingRight;

    @SerializedName("padding_top")
    public float paddingTop;

    @SerializedName("template_id")
    public long templateId;

    @SerializedName("text")
    public String text;

    @SerializedName("width")
    public int width;

    public final NativeTextTemplateModel copy(String str, long j, String str2, String str3, int i, int i2, float f, float f2, float f3, float f4, String str4) {
        return new NativeTextTemplateModel(str, j, str2, str3, i, i2, f, f2, f3, f4, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeTextTemplateModel)) {
            return false;
        }
        NativeTextTemplateModel nativeTextTemplateModel = (NativeTextTemplateModel) obj;
        return Intrinsics.areEqual(this.text, nativeTextTemplateModel.text) && this.templateId == nativeTextTemplateModel.templateId && Intrinsics.areEqual(this.imageUri, nativeTextTemplateModel.imageUri) && Intrinsics.areEqual(this.localPath, nativeTextTemplateModel.localPath) && this.width == nativeTextTemplateModel.width && this.height == nativeTextTemplateModel.height && Float.compare(this.paddingLeft, nativeTextTemplateModel.paddingLeft) == 0 && Float.compare(this.paddingRight, nativeTextTemplateModel.paddingRight) == 0 && Float.compare(this.paddingTop, nativeTextTemplateModel.paddingTop) == 0 && Float.compare(this.paddingBottom, nativeTextTemplateModel.paddingBottom) == 0 && Intrinsics.areEqual(this.name, nativeTextTemplateModel.name);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.templateId;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.imageUri;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.localPath;
        int iHashCode3 = (((((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.width) * 31) + this.height) * 31) + Float.floatToIntBits(this.paddingLeft)) * 31) + Float.floatToIntBits(this.paddingRight)) * 31) + Float.floatToIntBits(this.paddingTop)) * 31) + Float.floatToIntBits(this.paddingBottom)) * 31;
        String str4 = this.name;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "NativeTextTemplateModel(text=" + this.text + ", templateId=" + this.templateId + ", imageUri=" + this.imageUri + ", localPath=" + this.localPath + ", width=" + this.width + ", height=" + this.height + ", paddingLeft=" + this.paddingLeft + ", paddingRight=" + this.paddingRight + ", paddingTop=" + this.paddingTop + ", paddingBottom=" + this.paddingBottom + ", name=" + this.name + ')';
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getName() {
        return this.name;
    }

    public final float getPaddingBottom() {
        return this.paddingBottom;
    }

    public final float getPaddingLeft() {
        return this.paddingLeft;
    }

    public final float getPaddingRight() {
        return this.paddingRight;
    }

    public final float getPaddingTop() {
        return this.paddingTop;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final String getText() {
        return this.text;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImageUri(String str) {
        this.imageUri = str;
    }

    public final void setLocalPath(String str) {
        this.localPath = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPaddingBottom(float f) {
        this.paddingBottom = f;
    }

    public final void setPaddingLeft(float f) {
        this.paddingLeft = f;
    }

    public final void setPaddingRight(float f) {
        this.paddingRight = f;
    }

    public final void setPaddingTop(float f) {
        this.paddingTop = f;
    }

    public final void setTemplateId(long j) {
        this.templateId = j;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public NativeTextTemplateModel(String str, long j, String str2, String str3, int i, int i2, float f, float f2, float f3, float f4, String str4) {
        this.text = str;
        this.templateId = j;
        this.imageUri = str2;
        this.localPath = str3;
        this.width = i;
        this.height = i2;
        this.paddingLeft = f;
        this.paddingRight = f2;
        this.paddingTop = f3;
        this.paddingBottom = f4;
        this.name = str4;
    }
}
