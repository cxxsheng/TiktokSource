package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C718790S1i;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniImageSticker;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "", replaceWith = @ReplaceWith(expression = "InfoSticker", imports = {}))
/* loaded from: classes10.dex */
public final class InfiniImageSticker extends InfiniVESticker {
    public static final C718790S1i CREATOR = new Parcelable.Creator<InfiniImageSticker>() { // from class: X.0S1i
        @Override // android.os.Parcelable.Creator
        public final InfiniImageSticker[] newArray(int i) {
            return new InfiniImageSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniImageSticker createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new InfiniImageSticker(source);
        }
    };

    @SerializedName("file_path")
    public String filePath;

    @SerializedName("is_dynamic_sticker")
    public boolean isDynamicSticker;

    @SuppressSaveToDraft
    public ImageStickerParams params;

    @SerializedName("biz_model")
    public StickerBizModel stickerBizModel;

    @SerializedName("res_id")
    public String stickerId;

    public final String getFilePath() {
        return this.filePath;
    }

    public final ImageStickerParams getParams() {
        return this.params;
    }

    public final StickerBizModel getStickerBizModel() {
        return this.stickerBizModel;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public boolean isDynamicSticker() {
        return this.isDynamicSticker;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getRotation() {
        return this.params.getRotation();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getRotationInAndroidView() {
        return -getRotation();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getScale() {
        return this.params.getScale();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getX() {
        return this.params.getX();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getY() {
        return this.params.getY();
    }

    public InfiniImageSticker() {
        this.stickerId = "";
        this.stickerBizModel = new StickerBizModel(null, true);
        this.filePath = "";
        this.params = new ImageStickerParams(0);
        setStickerType(11);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public int getBubbleMargin() {
        return (int) (Math.min(getDrawWidth(), getDrawHeight()) / 2);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public String getUuid() {
        if (TextUtils.isEmpty(this.params.getUuid())) {
            String stickerUuid = getStickerUuid();
            if (stickerUuid == null) {
                return "";
            }
            return stickerUuid;
        }
        String uuid = this.params.getUuid();
        Intrinsics.checkNotNull(uuid);
        return uuid;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setIsDynamicSticker(boolean z) {
        this.isDynamicSticker = z;
    }

    public final void setStickerBizModel(StickerBizModel stickerBizModel) {
        this.stickerBizModel = stickerBizModel;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setParams(ImageStickerParams imageStickerParams) {
        Intrinsics.checkNotNullParameter(imageStickerParams, "<set-?>");
        this.params = imageStickerParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniImageSticker(Parcel parcel) {
        boolean z;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.stickerId = "";
        this.stickerBizModel = new StickerBizModel(null, true);
        this.filePath = "";
        this.params = new ImageStickerParams(0);
        setStickerType(11);
        String string = parcel.readString();
        this.stickerId = string == null ? "" : string;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isDynamicSticker = z;
        ImageStickerParams imageStickerParams = (ImageStickerParams) parcel.readParcelable(ImageStickerParams.class.getClassLoader());
        this.params = imageStickerParams == null ? new ImageStickerParams(0) : imageStickerParams;
        StickerBizModel stickerBizModel = (StickerBizModel) parcel.readParcelable(StickerBizModel.class.getClassLoader());
        this.stickerBizModel = stickerBizModel == null ? new StickerBizModel(null, true) : stickerBizModel;
        String string2 = parcel.readString();
        this.filePath = string2 != null ? string2 : "";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniVESticker, com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.stickerId);
        parcel.writeByte(this.isDynamicSticker ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.params, i);
        parcel.writeParcelable(this.stickerBizModel, i);
        parcel.writeString(this.filePath);
    }
}
