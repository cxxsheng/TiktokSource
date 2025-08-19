package com.ss.android.ugc.aweme.shortvideo.infini;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Deprecated;

/* loaded from: classes11.dex */
public final class InfiniEditStateData implements Serializable {

    @CCG(draftName = "edit_twice_in_edit_page", owner = "daiyiming")
    public boolean editTwiceWhenBackToEditPageFromPublishPage;

    @SerializedName("has_edited")
    public boolean hasEdited;

    @SuppressSaveToDraft
    public boolean hasEditedFromStage;

    @SuppressSaveToDraft
    public boolean hasMusicEditedFromStage;

    @SerializedName("has_nle_edited")
    public boolean hasNLEEdited;

    @SerializedName("has_pixel_template_edited")
    public boolean hasPixelTemplateEdited;

    @SerializedName("has_pixel_template_sticker_edited")
    public boolean hasPixelTemplateStickerEdited;

    @SerializedName("has_pixel_template_text_sticker_edited")
    public boolean hasPixelTemplateTextStickerEdited;

    @SuppressSaveToDraft
    public boolean hasSkipEditedFromStage;

    @SerializedName("is_cropped")
    public boolean isCropped;

    @SerializedName("is_manual_cropped")
    public boolean isManualCropped;

    @SerializedName("is_mirrored")
    public boolean isMirrored;

    @SerializedName("is_transformed")
    public boolean isTransformed;

    @SerializedName("is_trimmed")
    public boolean isTrimmed;

    @SerializedName("modify_in_crop")
    public boolean modifyInCrop;

    @SerializedName("modify_in_trim")
    public boolean modifyInTrim;

    @SerializedName("modify_in_trim_crop")
    public boolean modifyInTrimCrop;

    @Deprecated(message = "trim、crop 两个功能拆分后分开记录")
    public static /* synthetic */ void getModifyInTrimCrop$annotations() {
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isTransformed), Boolean.valueOf(this.isMirrored), Boolean.valueOf(this.isTrimmed), Boolean.valueOf(this.isCropped), Boolean.valueOf(this.isManualCropped), Boolean.valueOf(this.hasNLEEdited), Boolean.valueOf(this.hasEdited), Boolean.valueOf(this.modifyInTrimCrop), Boolean.valueOf(this.modifyInTrim), Boolean.valueOf(this.modifyInCrop), Boolean.valueOf(this.editTwiceWhenBackToEditPageFromPublishPage), Boolean.valueOf(this.hasPixelTemplateEdited), Boolean.valueOf(this.hasPixelTemplateStickerEdited), Boolean.valueOf(this.hasPixelTemplateTextStickerEdited)};
    }

    public final InfiniEditStateData copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new InfiniEditStateData(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniEditStateData) {
            return CheckNpe.checkEqual(((InfiniEditStateData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniEditStateData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getEditTwiceWhenBackToEditPageFromPublishPage() {
        return this.editTwiceWhenBackToEditPageFromPublishPage;
    }

    public final boolean getHasEdited() {
        return this.hasEdited;
    }

    public final boolean getHasEditedFromStage() {
        return this.hasEditedFromStage;
    }

    public final boolean getHasMusicEditedFromStage() {
        return this.hasMusicEditedFromStage;
    }

    public final boolean getHasNLEEdited() {
        return this.hasNLEEdited;
    }

    public final boolean getHasPixelTemplateEdited() {
        return this.hasPixelTemplateEdited;
    }

    public final boolean getHasPixelTemplateStickerEdited() {
        return this.hasPixelTemplateStickerEdited;
    }

    public final boolean getHasPixelTemplateTextStickerEdited() {
        return this.hasPixelTemplateTextStickerEdited;
    }

    public final boolean getHasSkipEditedFromStage() {
        return this.hasSkipEditedFromStage;
    }

    public final boolean getModifyInCrop() {
        return this.modifyInCrop;
    }

    public final boolean getModifyInTrim() {
        return this.modifyInTrim;
    }

    public final boolean getModifyInTrimCrop() {
        return this.modifyInTrimCrop;
    }

    public final boolean isCropped() {
        return this.isCropped;
    }

    public final boolean isManualCropped() {
        return this.isManualCropped;
    }

    public final boolean isMirrored() {
        return this.isMirrored;
    }

    public final boolean isTransformed() {
        return this.isTransformed;
    }

    public final boolean isTrimmed() {
        return this.isTrimmed;
    }

    public InfiniEditStateData() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false);
    }

    public final void setCropped(boolean z) {
        this.isCropped = z;
    }

    public final void setEditTwiceWhenBackToEditPageFromPublishPage(boolean z) {
        this.editTwiceWhenBackToEditPageFromPublishPage = z;
    }

    public final void setHasEdited(boolean z) {
        this.hasEdited = z;
    }

    public final void setHasEditedFromStage(boolean z) {
        this.hasEditedFromStage = z;
    }

    public final void setHasMusicEditedFromStage(boolean z) {
        this.hasMusicEditedFromStage = z;
    }

    public final void setHasNLEEdited(boolean z) {
        this.hasNLEEdited = z;
    }

    public final void setHasPixelTemplateEdited(boolean z) {
        this.hasPixelTemplateEdited = z;
    }

    public final void setHasPixelTemplateStickerEdited(boolean z) {
        this.hasPixelTemplateStickerEdited = z;
    }

    public final void setHasPixelTemplateTextStickerEdited(boolean z) {
        this.hasPixelTemplateTextStickerEdited = z;
    }

    public final void setHasSkipEditedFromStage(boolean z) {
        this.hasSkipEditedFromStage = z;
    }

    public final void setManualCropped(boolean z) {
        this.isManualCropped = z;
    }

    public final void setMirrored(boolean z) {
        this.isMirrored = z;
    }

    public final void setModifyInCrop(boolean z) {
        this.modifyInCrop = z;
    }

    public final void setModifyInTrim(boolean z) {
        this.modifyInTrim = z;
    }

    public final void setModifyInTrimCrop(boolean z) {
        this.modifyInTrimCrop = z;
    }

    public final void setTransformed(boolean z) {
        this.isTransformed = z;
    }

    public final void setTrimmed(boolean z) {
        this.isTrimmed = z;
    }

    public InfiniEditStateData(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.isTransformed = z;
        this.isMirrored = z2;
        this.isTrimmed = z3;
        this.isCropped = z4;
        this.isManualCropped = z5;
        this.hasNLEEdited = z6;
        this.hasEdited = z7;
        this.modifyInTrimCrop = z8;
        this.modifyInTrim = z9;
        this.modifyInCrop = z10;
        this.editTwiceWhenBackToEditPageFromPublishPage = z11;
        this.hasPixelTemplateEdited = z12;
        this.hasPixelTemplateStickerEdited = z13;
        this.hasPixelTemplateTextStickerEdited = z14;
    }
}
