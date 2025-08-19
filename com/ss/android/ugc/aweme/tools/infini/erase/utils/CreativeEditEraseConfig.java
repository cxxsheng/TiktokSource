package com.ss.android.ugc.aweme.tools.infini.erase.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CreativeEditEraseConfig {

    @SerializedName("auto_erase_tab_text")
    public final String autoEraseTabText;

    @SerializedName("auto_select_erase_algorithm_json")
    public final String autoReqJson;

    @SerializedName("compress_max_side")
    public final int compressMaxSide;

    @SerializedName("dilate_size")
    public final int dilateSize;

    @SerializedName("enable_debug_info")
    public final boolean enableDebugInfo;

    @SerializedName("enable_edit_erase")
    public final boolean enableEditErase;

    @SerializedName("h_split_parse_block")
    public final int hSplitParseBlock;

    @SerializedName("landing_tab")
    public final int landingTab;

    @SerializedName("limit_max_entity")
    public final int limitMaxEntity;

    @SerializedName("limit_max_node")
    public final int limitMaxNode;

    @SerializedName("manual_erase_tab_text")
    public final String manualEraseTabText;

    @SerializedName("manual_select_erase_algorithm_json")
    public final String manualReqJson;

    @SerializedName("mosaic_block_size")
    public final int mosaicBlockSize;

    @SerializedName("mosaic_compress_max_side")
    public final int mosaicCompressMaxSide;

    @SerializedName("quality")
    public final String quality;

    @SerializedName("upload_mask_in_binary")
    public final boolean uploadMaskInBinary;

    @SerializedName("upload_max_size")
    public final int uploadMaxSide;

    @SerializedName("w_split_parse_block")
    public final int wSplitParseBlock;

    public final String getAutoEraseTabText() {
        return this.autoEraseTabText;
    }

    public final String getAutoReqJson() {
        return this.autoReqJson;
    }

    public final int getCompressMaxSide() {
        return this.compressMaxSide;
    }

    public final int getDilateSize() {
        return this.dilateSize;
    }

    public final boolean getEnableDebugInfo() {
        return this.enableDebugInfo;
    }

    public final boolean getEnableEditErase() {
        return this.enableEditErase;
    }

    public final int getHSplitParseBlock() {
        return this.hSplitParseBlock;
    }

    public final int getLandingTab() {
        return this.landingTab;
    }

    public final int getLimitMaxEntity() {
        return this.limitMaxEntity;
    }

    public final int getLimitMaxNode() {
        return this.limitMaxNode;
    }

    public final String getManualEraseTabText() {
        return this.manualEraseTabText;
    }

    public final String getManualReqJson() {
        return this.manualReqJson;
    }

    public final int getMosaicBlockSize() {
        return this.mosaicBlockSize;
    }

    public final int getMosaicCompressMaxSide() {
        return this.mosaicCompressMaxSide;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final boolean getUploadMaskInBinary() {
        return this.uploadMaskInBinary;
    }

    public final int getUploadMaxSide() {
        return this.uploadMaxSide;
    }

    public final int getWSplitParseBlock() {
        return this.wSplitParseBlock;
    }

    public CreativeEditEraseConfig() {
        this(false, 840, 30, 30, 3, 3, false, CameraPositionConfigMaxFrameSize.DEFAULT, 3, null, 9, 1, 1024, "点选消除", "涂抹消除", true, null, null);
    }

    public CreativeEditEraseConfig(boolean z, int i, int i2, int i3, int i4, int i5, boolean z2, int i6, int i7, String str, int i8, int i9, int i10, String autoEraseTabText, String manualEraseTabText, boolean z3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(autoEraseTabText, "autoEraseTabText");
        Intrinsics.checkNotNullParameter(manualEraseTabText, "manualEraseTabText");
        this.enableEditErase = z;
        this.compressMaxSide = i;
        this.limitMaxEntity = i2;
        this.limitMaxNode = i3;
        this.wSplitParseBlock = i4;
        this.hSplitParseBlock = i5;
        this.enableDebugInfo = z2;
        this.uploadMaxSide = i6;
        this.dilateSize = i7;
        this.quality = str;
        this.mosaicBlockSize = i8;
        this.landingTab = i9;
        this.mosaicCompressMaxSide = i10;
        this.autoEraseTabText = autoEraseTabText;
        this.manualEraseTabText = manualEraseTabText;
        this.uploadMaskInBinary = z3;
        this.autoReqJson = str2;
        this.manualReqJson = str3;
    }
}
