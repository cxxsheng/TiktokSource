package com.ss.android.ugc.aweme.infini;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes11.dex */
public final class LivePhotoCompileSwitchConfig {

    @SerializedName("ai_creation_lora_support")
    public final boolean aiCreationLoraSupport;

    @SerializedName("crop_x")
    public final Float cropX;

    @SerializedName("crop_y")
    public final Float cropY;

    @SerializedName("edit_pre_publish")
    public final boolean editPrePublish;

    @SerializedName("enable_compile_separate")
    public final boolean enableCompileSeparate;

    @SerializedName("image_improved_quality")
    public final boolean imageImprovedQuality;

    @SerializedName("image_size")
    public final String imageSize;

    @SerializedName("move_up_arouse_thumbnail_panel")
    public final boolean moveUpArouseThumbnailPanel;

    @SerializedName("only_use_commerce_fill_creation_data")
    public final boolean onlyUseCommerceFillCreationData;

    @SerializedName("refactor_live_composer_builder")
    public final boolean refactorLiveComposerBuilder;

    @SerializedName("support_pinch")
    public final boolean supportPinch;

    public final boolean getAiCreationLoraSupport() {
        return this.aiCreationLoraSupport;
    }

    public final Float getCropX() {
        return this.cropX;
    }

    public final Float getCropY() {
        return this.cropY;
    }

    public final boolean getEditPrePublish() {
        return this.editPrePublish;
    }

    public final boolean getEnableCompileSeparate() {
        return this.enableCompileSeparate;
    }

    public final boolean getImageImprovedQuality() {
        return this.imageImprovedQuality;
    }

    public final String getImageSize() {
        return this.imageSize;
    }

    public final boolean getMoveUpArouseThumbnailPanel() {
        return this.moveUpArouseThumbnailPanel;
    }

    public final boolean getOnlyUseCommerceFillCreationData() {
        return this.onlyUseCommerceFillCreationData;
    }

    public final boolean getRefactorLiveComposerBuilder() {
        return this.refactorLiveComposerBuilder;
    }

    public final boolean getSupportPinch() {
        return this.supportPinch;
    }

    public LivePhotoCompileSwitchConfig() {
        this(false, Float.valueOf(0.0f), Float.valueOf(0.0f), false, false, false, false, false, null, true, true);
    }

    public LivePhotoCompileSwitchConfig(boolean z, Float f, Float f2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8) {
        this.enableCompileSeparate = z;
        this.cropX = f;
        this.cropY = f2;
        this.moveUpArouseThumbnailPanel = z2;
        this.supportPinch = z3;
        this.editPrePublish = z4;
        this.refactorLiveComposerBuilder = z5;
        this.imageImprovedQuality = z6;
        this.imageSize = str;
        this.onlyUseCommerceFillCreationData = z7;
        this.aiCreationLoraSupport = z8;
    }
}
