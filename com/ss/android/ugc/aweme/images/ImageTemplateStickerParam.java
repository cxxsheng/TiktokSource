package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageTemplateStickerParam implements Serializable {

    @SerializedName("align")
    public Integer alignMode;

    @SerializedName("depend_res_id_list")
    public List<String> dependResIDList;

    @SerializedName("depend_res_path_list")
    public List<String> dependResPathList;

    @SerializedName("font_type")
    public String fontType;

    @SerializedName("tab_id")
    public String tabId;

    @SerializedName("template_text")
    public String templateText;

    @SerializedName("color")
    public Integer textColor;

    @SerializedName("text_list")
    public List<String> textList;

    @SerializedName("textMode")
    public Integer textMode;

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    public final ImageTemplateStickerParam copy(String tabId, List<String> dependResIDList, List<String> dependResPathList, float f, float f2, List<String> textList, Integer num, Integer num2, Integer num3, String str, String str2) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(dependResIDList, "dependResIDList");
        Intrinsics.checkNotNullParameter(dependResPathList, "dependResPathList");
        Intrinsics.checkNotNullParameter(textList, "textList");
        return new ImageTemplateStickerParam(tabId, dependResIDList, dependResPathList, f, f2, textList, num, num2, num3, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageTemplateStickerParam)) {
            return false;
        }
        ImageTemplateStickerParam imageTemplateStickerParam = (ImageTemplateStickerParam) obj;
        return Intrinsics.areEqual(this.tabId, imageTemplateStickerParam.tabId) && Intrinsics.areEqual(this.dependResIDList, imageTemplateStickerParam.dependResIDList) && Intrinsics.areEqual(this.dependResPathList, imageTemplateStickerParam.dependResPathList) && Float.compare(this.x, imageTemplateStickerParam.x) == 0 && Float.compare(this.y, imageTemplateStickerParam.y) == 0 && Intrinsics.areEqual(this.textList, imageTemplateStickerParam.textList) && Intrinsics.areEqual(this.textMode, imageTemplateStickerParam.textMode) && Intrinsics.areEqual(this.textColor, imageTemplateStickerParam.textColor) && Intrinsics.areEqual(this.alignMode, imageTemplateStickerParam.alignMode) && Intrinsics.areEqual(this.fontType, imageTemplateStickerParam.fontType) && Intrinsics.areEqual(this.templateText, imageTemplateStickerParam.templateText);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.tabId.hashCode() * 31) + this.dependResIDList.hashCode()) * 31) + this.dependResPathList.hashCode()) * 31) + Float.floatToIntBits(this.x)) * 31) + Float.floatToIntBits(this.y)) * 31) + this.textList.hashCode()) * 31;
        Integer num = this.textMode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.alignMode;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.fontType;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.templateText;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ImageTemplateStickerParam(tabId=" + this.tabId + ", dependResIDList=" + this.dependResIDList + ", dependResPathList=" + this.dependResPathList + ", x=" + this.x + ", y=" + this.y + ", textList=" + this.textList + ", textMode=" + this.textMode + ", textColor=" + this.textColor + ", alignMode=" + this.alignMode + ", fontType=" + this.fontType + ", templateText=" + this.templateText + ')';
    }

    public final Integer getAlignMode() {
        return this.alignMode;
    }

    public final List<String> getDependResIDList() {
        return this.dependResIDList;
    }

    public final List<String> getDependResPathList() {
        return this.dependResPathList;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTemplateText() {
        return this.templateText;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final Integer getTextMode() {
        return this.textMode;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public ImageTemplateStickerParam() {
        this("", new ArrayList(), new ArrayList(), 0.0f, 0.0f, new ArrayList(), null, null, null, null, null);
    }

    public final void setAlignMode(Integer num) {
        this.alignMode = num;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setTemplateText(String str) {
        this.templateText = str;
    }

    public final void setTextColor(Integer num) {
        this.textColor = num;
    }

    public final void setTextMode(Integer num) {
        this.textMode = num;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setDependResIDList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dependResIDList = list;
    }

    public final void setDependResPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dependResPathList = list;
    }

    public final void setTabId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabId = str;
    }

    public final void setTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textList = list;
    }

    public ImageTemplateStickerParam(String tabId, List<String> dependResIDList, List<String> dependResPathList, float f, float f2, List<String> textList, Integer num, Integer num2, Integer num3, String str, String str2) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(dependResIDList, "dependResIDList");
        Intrinsics.checkNotNullParameter(dependResPathList, "dependResPathList");
        Intrinsics.checkNotNullParameter(textList, "textList");
        this.tabId = tabId;
        this.dependResIDList = dependResIDList;
        this.dependResPathList = dependResPathList;
        this.x = f;
        this.y = f2;
        this.textList = textList;
        this.textMode = num;
        this.textColor = num2;
        this.alignMode = num3;
        this.fontType = str;
        this.templateText = str2;
    }
}
