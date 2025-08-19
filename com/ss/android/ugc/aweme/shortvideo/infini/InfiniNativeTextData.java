package com.ss.android.ugc.aweme.shortvideo.infini;

import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniNativeTextData implements Serializable {

    @SerializedName("background_color")
    public final int backgroundColor;

    @SerializedName("font_align_type")
    public final int fontAlignType;

    @SerializedName("font_bg_color")
    public final int fontBgColor;

    @SerializedName("font_color")
    public final int fontColor;

    @SerializedName("font_mode")
    public final TextStickerEditText.FillMode fontMode;

    @SerializedName("font_size")
    public final float fontSize;

    @SerializedName("font_type")
    public final String fontType;

    @SerializedName("publish_interact_struct")
    public final List<InteractStickerStruct> publishInteractStruct;

    @SerializedName("tempCoverPathWithNoTemplate")
    public final String tempCoverPathWithNoTemplate;

    @SerializedName("template_item")
    public final NativeTextTemplateModel templateItem;

    @SerializedName("text_content")
    public final NativeTextContentData textContent;

    @SerializedName(UserBox.TYPE)
    public final String uuid;

    public InfiniNativeTextData() {
        this(null, null, null, 0.0f, null, 0, 0, 0, null, 0, null, null, 4095, null);
    }

    public final InfiniNativeTextData copy(NativeTextContentData textContent, String uuid, NativeTextTemplateModel nativeTextTemplateModel, float f, String fontType, int i, int i2, int i3, TextStickerEditText.FillMode fontMode, int i4, String tempCoverPathWithNoTemplate, List<? extends InteractStickerStruct> list) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        Intrinsics.checkNotNullParameter(tempCoverPathWithNoTemplate, "tempCoverPathWithNoTemplate");
        return new InfiniNativeTextData(textContent, uuid, nativeTextTemplateModel, f, fontType, i, i2, i3, fontMode, i4, tempCoverPathWithNoTemplate, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniNativeTextData)) {
            return false;
        }
        InfiniNativeTextData infiniNativeTextData = (InfiniNativeTextData) obj;
        return Intrinsics.areEqual(this.textContent, infiniNativeTextData.textContent) && Intrinsics.areEqual(this.uuid, infiniNativeTextData.uuid) && Intrinsics.areEqual(this.templateItem, infiniNativeTextData.templateItem) && Float.compare(this.fontSize, infiniNativeTextData.fontSize) == 0 && Intrinsics.areEqual(this.fontType, infiniNativeTextData.fontType) && this.fontColor == infiniNativeTextData.fontColor && this.fontBgColor == infiniNativeTextData.fontBgColor && this.backgroundColor == infiniNativeTextData.backgroundColor && this.fontMode == infiniNativeTextData.fontMode && this.fontAlignType == infiniNativeTextData.fontAlignType && Intrinsics.areEqual(this.tempCoverPathWithNoTemplate, infiniNativeTextData.tempCoverPathWithNoTemplate) && Intrinsics.areEqual(this.publishInteractStruct, infiniNativeTextData.publishInteractStruct);
    }

    public int hashCode() {
        int iHashCode = ((this.textContent.hashCode() * 31) + this.uuid.hashCode()) * 31;
        NativeTextTemplateModel nativeTextTemplateModel = this.templateItem;
        int iHashCode2 = (((((((((((((((((iHashCode + (nativeTextTemplateModel == null ? 0 : nativeTextTemplateModel.hashCode())) * 31) + Float.floatToIntBits(this.fontSize)) * 31) + this.fontType.hashCode()) * 31) + this.fontColor) * 31) + this.fontBgColor) * 31) + this.backgroundColor) * 31) + this.fontMode.hashCode()) * 31) + this.fontAlignType) * 31) + this.tempCoverPathWithNoTemplate.hashCode()) * 31;
        List<InteractStickerStruct> list = this.publishInteractStruct;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "InfiniNativeTextData(textContent=" + this.textContent + ", uuid=" + this.uuid + ", templateItem=" + this.templateItem + ", fontSize=" + this.fontSize + ", fontType=" + this.fontType + ", fontColor=" + this.fontColor + ", fontBgColor=" + this.fontBgColor + ", backgroundColor=" + this.backgroundColor + ", fontMode=" + this.fontMode + ", fontAlignType=" + this.fontAlignType + ", tempCoverPathWithNoTemplate=" + this.tempCoverPathWithNoTemplate + ", publishInteractStruct=" + this.publishInteractStruct + ')';
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getFontAlignType() {
        return this.fontAlignType;
    }

    public final int getFontBgColor() {
        return this.fontBgColor;
    }

    public final int getFontColor() {
        return this.fontColor;
    }

    public final TextStickerEditText.FillMode getFontMode() {
        return this.fontMode;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final List<InteractStickerStruct> getPublishInteractStruct() {
        return this.publishInteractStruct;
    }

    public final String getTempCoverPathWithNoTemplate() {
        return this.tempCoverPathWithNoTemplate;
    }

    public final NativeTextTemplateModel getTemplateItem() {
        return this.templateItem;
    }

    public final NativeTextContentData getTextContent() {
        return this.textContent;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final boolean isUsingTemplate() {
        if (this.templateItem != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniNativeTextData(NativeTextContentData textContent, String uuid, NativeTextTemplateModel nativeTextTemplateModel, float f, String fontType, int i, int i2, int i3, TextStickerEditText.FillMode fontMode, int i4, String tempCoverPathWithNoTemplate, List<? extends InteractStickerStruct> list) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        Intrinsics.checkNotNullParameter(tempCoverPathWithNoTemplate, "tempCoverPathWithNoTemplate");
        this.textContent = textContent;
        this.uuid = uuid;
        this.templateItem = nativeTextTemplateModel;
        this.fontSize = f;
        this.fontType = fontType;
        this.fontColor = i;
        this.fontBgColor = i2;
        this.backgroundColor = i3;
        this.fontMode = fontMode;
        this.fontAlignType = i4;
        this.tempCoverPathWithNoTemplate = tempCoverPathWithNoTemplate;
        this.publishInteractStruct = list;
    }

    public InfiniNativeTextData(NativeTextContentData nativeTextContentData, String str, NativeTextTemplateModel nativeTextTemplateModel, float f, String str2, int i, int i2, int i3, TextStickerEditText.FillMode fillMode, int i4, String str3, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? new NativeTextContentData(CollectionsKt__CollectionsJVMKt.listOf(""), CollectionsKt__CollectionsKt.emptyList(), "", 0) : nativeTextContentData, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? null : nativeTextTemplateModel, (i5 & 8) != 0 ? 28.0f : f, (i5 & 16) != 0 ? "default" : str2, (i5 & 32) != 0 ? -197380 : i, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? -15395563 : i3, (i5 & 256) != 0 ? BaseNativeTextInputScene.w : fillMode, (i5 & 512) != 0 ? 1 : i4, (i5 & 1024) == 0 ? str3 : "", (i5 & 2048) == 0 ? list : null);
    }
}
