package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public class TextPieceImage extends FlexModelBase<ITextPieceImage> implements ITextPieceImage {
    public boolean enableTextWhenFailed;
    public ITextPieceImage.ExtraOpt extraOpt;
    public int height;

    @SerializedName("image")
    public IImageModel imageModel;
    public int localResId;
    public boolean needExtraSpace;
    public ITextPieceImage.ResourceType resourceType;
    public ITextPieceImage.ScaleType scaleType;
    public float scaleX;
    public float scaleY;

    @SerializedName("scaling_rate")
    public float scalingRate;
    public int width;

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public boolean getEnableTextWhenFailed() {
        return this.enableTextWhenFailed;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public ITextPieceImage.ExtraOpt getExtraOpt() {
        return this.extraOpt;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public int getHeight() {
        return this.height;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public IImageModel getImageModel() {
        return this.imageModel;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public int getLocalResId() {
        return this.localResId;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public ITextPieceImage.ResourceType getResourceType() {
        return this.resourceType;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public ITextPieceImage.ScaleType getScaleType() {
        return this.scaleType;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public float getScalingRate() {
        return this.scalingRate;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public int getWidth() {
        return this.width;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public boolean isNeedExtraSpace() {
        return this.needExtraSpace;
    }

    public TextPieceImage() {
        super(ITextPieceImage.class);
        this.resourceType = ITextPieceImage.ResourceType.NetWork;
        this.extraOpt = ITextPieceImage.ExtraOpt.NONE;
        this.scaleType = ITextPieceImage.ScaleType.DEFAULT;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public ITextPieceImage doClone() {
        TextPieceImage textPieceImage = new TextPieceImage();
        textPieceImage.imageModel = this.imageModel;
        textPieceImage.scalingRate = this.scalingRate;
        textPieceImage.width = this.width;
        textPieceImage.height = this.height;
        textPieceImage.scaleX = this.scaleX;
        textPieceImage.scaleY = this.scaleY;
        textPieceImage.resourceType = this.resourceType;
        textPieceImage.extraOpt = this.extraOpt;
        textPieceImage.scaleType = this.scaleType;
        textPieceImage.localResId = this.localResId;
        textPieceImage.needExtraSpace = this.needExtraSpace;
        textPieceImage.enableTextWhenFailed = this.enableTextWhenFailed;
        return textPieceImage;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setEnableTextWhenFailed(boolean z) {
        this.enableTextWhenFailed = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setExtraOpt(ITextPieceImage.ExtraOpt extraOpt) {
        this.extraOpt = extraOpt;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setHeight(int i) {
        this.height = i;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setImageModel(IImageModel iImageModel) {
        this.imageModel = iImageModel;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setLocalResId(int i) {
        this.localResId = i;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setNeedExtraSpace(boolean z) {
        this.needExtraSpace = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setResourceType(ITextPieceImage.ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setScaleType(ITextPieceImage.ScaleType scaleType) {
        this.scaleType = scaleType;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setScaleX(float f) {
        this.scaleX = f;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setScaleY(float f) {
        this.scaleY = f;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setScalingRate(float f) {
        this.scalingRate = f;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage
    public void setWidth(int i) {
        this.width = i;
    }
}
