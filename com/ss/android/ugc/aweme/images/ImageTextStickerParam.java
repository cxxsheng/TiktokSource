package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageTextStickerParam implements Serializable {

    @SerializedName("alignMode")
    public final int alignMode;

    @SerializedName("applyShadow")
    public final boolean applyShadow;

    @SerializedName("fontSize")
    public final float fontSize;

    @SerializedName("fontType")
    public String fontType;

    @SerializedName("strokeWidth")
    public final float strokeWidth;

    @SerializedName("textColor")
    public final int textColor;

    @SerializedName("textList")
    public final List<String> textList;

    @SerializedName("textMode")
    public final int textMode;

    public final int getAlignMode() {
        return this.alignMode;
    }

    public final boolean getApplyShadow() {
        return this.applyShadow;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final int getTextMode() {
        return this.textMode;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public ImageTextStickerParam(int i, int i2, boolean z, int i3, List<String> textList, float f, float f2, String str) {
        Intrinsics.checkNotNullParameter(textList, "textList");
        this.textMode = i;
        this.textColor = i2;
        this.applyShadow = z;
        this.alignMode = i3;
        this.textList = textList;
        this.fontSize = f;
        this.strokeWidth = f2;
        this.fontType = str;
    }
}
