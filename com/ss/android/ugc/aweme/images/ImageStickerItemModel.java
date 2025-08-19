package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageStickerItemModel implements Serializable {
    public transient int a;

    @SerializedName("angle")
    public final float angle;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("extras")
    public String[] extras;

    @SerializedName("filePath")
    public String filePath;

    @SerializedName("has_text_sticker")
    public boolean hasTextSticker;

    @SerializedName("height")
    public final float height;

    @SerializedName("mob_params")
    public StickerMobParams mobParams;

    @SerializedName("offsetX")
    public final float offsetX;

    @SerializedName("offsetY")
    public final float offsetY;

    @SerializedName("scale")
    public final float scale;

    @SerializedName("sticker_id")
    public final String stickerId;

    @SerializedName("subLayer")
    public int subLayer;

    @SerializedName("textParam")
    public final ImageTextStickerParam textParam;

    @SerializedName("text_template_para")
    public ImageTemplateStickerParam textTemplateParam;

    @SerializedName("type")
    public final int type;

    @SerializedName("width")
    public final float width;

    public final float getAngle() {
        return this.angle;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String[] getExtras() {
        return this.extras;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final boolean getHasTextSticker() {
        return this.hasTextSticker;
    }

    public final float getHeight() {
        return this.height;
    }

    public final StickerMobParams getMobParams() {
        return this.mobParams;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float getScale() {
        return this.scale;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final int getSubLayer() {
        return this.subLayer;
    }

    public final ImageTextStickerParam getTextParam() {
        return this.textParam;
    }

    public final ImageTemplateStickerParam getTextTemplateParam() {
        return this.textTemplateParam;
    }

    public final int getType() {
        return this.type;
    }

    public final int getVeIndex() {
        return this.a;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setExtras(String[] strArr) {
        this.extras = strArr;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setHasTextSticker(boolean z) {
        this.hasTextSticker = z;
    }

    public final void setMobParams(StickerMobParams stickerMobParams) {
        this.mobParams = stickerMobParams;
    }

    public final void setSubLayer(int i) {
        this.subLayer = i;
    }

    public final void setTextTemplateParam(ImageTemplateStickerParam imageTemplateStickerParam) {
        this.textTemplateParam = imageTemplateStickerParam;
    }

    public final void setVeIndex(int i) {
        this.a = i;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public ImageStickerItemModel(int i, float f, float f2, float f3, float f4, float f5, float f6, String str, ImageTextStickerParam imageTextStickerParam, String stickerId, boolean z, int i2, String[] strArr, ImageTemplateStickerParam imageTemplateStickerParam, int i3, String extra, StickerMobParams stickerMobParams) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.type = i;
        this.width = f;
        this.height = f2;
        this.offsetX = f3;
        this.offsetY = f4;
        this.scale = f5;
        this.angle = f6;
        this.filePath = str;
        this.textParam = imageTextStickerParam;
        this.stickerId = stickerId;
        this.hasTextSticker = z;
        this.subLayer = i2;
        this.extras = strArr;
        this.textTemplateParam = imageTemplateStickerParam;
        this.a = i3;
        this.extra = extra;
        this.mobParams = stickerMobParams;
    }
}
