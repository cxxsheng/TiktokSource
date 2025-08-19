package com.ss.android.ugc.aweme.images;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.model.ImageExtraBizModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageEditBean implements Serializable {

    @SerializedName("filterInfo")
    public final ImageFilterInfo filterInfo;

    @SerializedName("hdrInfo")
    public final HDRInfo hdrInfo;

    @SerializedName("height")
    public int height;

    @SerializedName("imageAdjustInfo")
    public ImageAdjustInfo imageAdjustInfo;

    @SerializedName("imageExtraBizModel")
    public ImageExtraBizModel imageExtraBizModel;

    @SerializedName("imageQualityInfo")
    public ImageQualityInfo imageQualityInfo;

    @SerializedName("imageTemplateInfo")
    public ImageTemplateModel imageTemplateInfo;

    @SerializedName("tosUri")
    public String imageUri;

    @SerializedName("originalImageInfo")
    public final OriginalImageInfo originalImageInfo;

    @SerializedName("previewInfo")
    public PreviewImageInfo previewInfo;

    @SerializedName("stickerInfo")
    public final ImageStickerInfo stickerInfo;

    @SerializedName("syntheticData")
    public ImageSyntheticData syntheticData;

    @SerializedName("width")
    public int width;

    public final ImageFilterInfo getFilterInfo() {
        return this.filterInfo;
    }

    public final HDRInfo getHdrInfo() {
        return this.hdrInfo;
    }

    public final int getHeight() {
        return this.height;
    }

    public final ImageAdjustInfo getImageAdjustInfo() {
        return this.imageAdjustInfo;
    }

    public final ImageExtraBizModel getImageExtraBizModel() {
        return this.imageExtraBizModel;
    }

    public final ImageQualityInfo getImageQualityInfo() {
        return this.imageQualityInfo;
    }

    public final ImageTemplateModel getImageTemplateInfo() {
        return this.imageTemplateInfo;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final OriginalImageInfo getOriginalImageInfo() {
        return this.originalImageInfo;
    }

    public final PreviewImageInfo getPreviewInfo() {
        return this.previewInfo;
    }

    public final ImageStickerInfo getStickerInfo() {
        return this.stickerInfo;
    }

    public final ImageSyntheticData getSyntheticData() {
        return this.syntheticData;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String getEditPath() {
        return this.originalImageInfo.getFilePath();
    }

    public final boolean hasStickers() {
        if (this.stickerInfo.getStickers().size() > 0) {
            return true;
        }
        return false;
    }

    public final boolean hasCropped() {
        String originFilePathBeforeCheck;
        OriginalImageInfo originalImageInfo = this.originalImageInfo;
        if (originalImageInfo != null) {
            originFilePathBeforeCheck = originalImageInfo.getOriginFilePathBeforeCheck();
        } else {
            originFilePathBeforeCheck = null;
        }
        if (TextUtils.isEmpty(getEditPath())) {
            return false;
        }
        return !r1.equals(originFilePathBeforeCheck);
    }

    public final ImageEditBean dCopy() {
        String compareKey;
        ImageTemplateModel imageTemplateModel;
        ImageQualityInfo imageQualityInfo;
        String filterId = this.filterInfo.getFilterId();
        String filterLabel = this.filterInfo.getFilterLabel();
        String filterResId = this.filterInfo.getFilterResId();
        float filterIntensityRatio = this.filterInfo.getFilterIntensityRatio();
        ImageFilterInfo imageFilterInfo = this.filterInfo;
        ImageSyntheticData imageSyntheticData = null;
        if (imageFilterInfo != null) {
            compareKey = imageFilterInfo.getCompareKey();
        } else {
            compareKey = null;
        }
        ImageFilterInfo imageFilterInfo2 = new ImageFilterInfo(filterId, filterLabel, filterResId, filterIntensityRatio, compareKey, "");
        HDRInfo hDRInfo = new HDRInfo(this.hdrInfo.getEnableHDRNet());
        String filePath = this.originalImageInfo.getFilePath();
        int width = this.originalImageInfo.getWidth();
        int height = this.originalImageInfo.getHeight();
        float scale = this.originalImageInfo.getScale();
        String originPath = this.originalImageInfo.getOriginPath();
        if (originPath == null) {
            originPath = "";
        }
        OriginalImageInfo originalImageInfo = new OriginalImageInfo(filePath, width, height, scale, originPath, this.originalImageInfo.getOriginFilePath());
        if (this.imageAdjustInfo == null) {
            this.imageAdjustInfo = new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f);
        }
        ImageTemplateModel imageTemplateModel2 = this.imageTemplateInfo;
        if (imageTemplateModel2 != null) {
            imageTemplateModel = new ImageTemplateModel(imageTemplateModel2.getTemplateId(), imageTemplateModel2.getMediaId(), imageTemplateModel2.getOriginImagePath(), imageTemplateModel2.getUniqueId(), imageTemplateModel2.getPrevEditDataPath(), imageTemplateModel2.getTemplateDir());
        } else {
            imageTemplateModel = null;
        }
        ImageQualityInfo imageQualityInfo2 = this.imageQualityInfo;
        if (imageQualityInfo2 != null) {
            imageQualityInfo = new ImageQualityInfo(imageQualityInfo2.getImageOriginInfo(), imageQualityInfo2.getImageEditInfo(), imageQualityInfo2.getImagePublishInfo());
        } else {
            imageQualityInfo = null;
        }
        ImageSyntheticData imageSyntheticData2 = this.syntheticData;
        if (imageSyntheticData2 != null) {
            imageSyntheticData = new ImageSyntheticData(imageSyntheticData2.getSyntheticPath(), imageSyntheticData2.getUiWidth(), imageSyntheticData2.getUiHeight(), imageSyntheticData2.getImageWidth(), imageSyntheticData2.getImageHeight(), imageSyntheticData2.getSyntheticScene());
        }
        return new ImageEditBean(originalImageInfo, imageFilterInfo2, hDRInfo, new ImageStickerInfo(new ArrayList(this.stickerInfo.getStickers())), this.width, this.height, this.imageAdjustInfo, "", new PreviewImageInfo(null, false, null, false, null), imageTemplateModel, null, imageQualityInfo, imageSyntheticData);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImageAdjustInfo(ImageAdjustInfo imageAdjustInfo) {
        this.imageAdjustInfo = imageAdjustInfo;
    }

    public final void setImageExtraBizModel(ImageExtraBizModel imageExtraBizModel) {
        this.imageExtraBizModel = imageExtraBizModel;
    }

    public final void setImageQualityInfo(ImageQualityInfo imageQualityInfo) {
        this.imageQualityInfo = imageQualityInfo;
    }

    public final void setImageTemplateInfo(ImageTemplateModel imageTemplateModel) {
        this.imageTemplateInfo = imageTemplateModel;
    }

    public final void setSyntheticData(ImageSyntheticData imageSyntheticData) {
        this.syntheticData = imageSyntheticData;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setImageUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUri = str;
    }

    public final void setPreviewInfo(PreviewImageInfo previewImageInfo) {
        Intrinsics.checkNotNullParameter(previewImageInfo, "<set-?>");
        this.previewInfo = previewImageInfo;
    }

    public ImageEditBean(OriginalImageInfo originalImageInfo, ImageFilterInfo filterInfo, HDRInfo hdrInfo, ImageStickerInfo stickerInfo, int i, int i2, ImageAdjustInfo imageAdjustInfo, String imageUri, PreviewImageInfo previewInfo, ImageTemplateModel imageTemplateModel, ImageExtraBizModel imageExtraBizModel, ImageQualityInfo imageQualityInfo, ImageSyntheticData imageSyntheticData) {
        Intrinsics.checkNotNullParameter(originalImageInfo, "originalImageInfo");
        Intrinsics.checkNotNullParameter(filterInfo, "filterInfo");
        Intrinsics.checkNotNullParameter(hdrInfo, "hdrInfo");
        Intrinsics.checkNotNullParameter(stickerInfo, "stickerInfo");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(previewInfo, "previewInfo");
        this.originalImageInfo = originalImageInfo;
        this.filterInfo = filterInfo;
        this.hdrInfo = hdrInfo;
        this.stickerInfo = stickerInfo;
        this.width = i;
        this.height = i2;
        this.imageAdjustInfo = imageAdjustInfo;
        this.imageUri = imageUri;
        this.previewInfo = previewInfo;
        this.imageTemplateInfo = imageTemplateModel;
        this.imageExtraBizModel = imageExtraBizModel;
        this.imageQualityInfo = imageQualityInfo;
        this.syntheticData = imageSyntheticData;
    }
}
