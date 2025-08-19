package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C718800S1j;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniInfoSticker;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "", replaceWith = @ReplaceWith(expression = "InfoSticker", imports = {}))
/* loaded from: classes10.dex */
public final class InfiniInfoSticker extends InfiniVESticker {
    public static final C718800S1j CREATOR = new Parcelable.Creator<InfiniInfoSticker>() { // from class: X.0S1j
        @Override // android.os.Parcelable.Creator
        public final InfiniInfoSticker[] newArray(int i) {
            return new InfiniInfoSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniInfoSticker createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new InfiniInfoSticker(source);
        }
    };

    @SerializedName("is_dynamic_sticker")
    public boolean isDynamicSticker;

    @SuppressSaveToDraft
    public InfoStickerParams params;

    @SerializedName("biz_model")
    public StickerBizModel stickerBizModel;

    @SerializedName("res_id")
    public String stickerId;

    public final InfoStickerParams getParams() {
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

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public boolean shouldShowBottomHint() {
        StickerBizModel stickerBizModel = this.stickerBizModel;
        if (stickerBizModel != null) {
            return stickerBizModel.getShouldDrawBottomHint();
        }
        return false;
    }

    public InfiniInfoSticker() {
        this.stickerId = "";
        this.params = new InfoStickerParams(BaseStickerParams.Type.INFO);
        this.stickerBizModel = new StickerBizModel(null, true);
        setStickerType(0);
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

    public final void setParams(InfoStickerParams infoStickerParams) {
        Intrinsics.checkNotNullParameter(infoStickerParams, "<set-?>");
        this.params = infoStickerParams;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setShouldShowBottomHint(boolean z) {
        StickerBizModel stickerBizModel = this.stickerBizModel;
        if (stickerBizModel != null) {
            stickerBizModel.setShouldDrawBottomHint(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniInfoSticker(Parcel parcel) {
        boolean z;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.stickerId = "";
        this.params = new InfoStickerParams(BaseStickerParams.Type.INFO);
        this.stickerBizModel = new StickerBizModel(null, true);
        setStickerType(0);
        String string = parcel.readString();
        this.stickerId = string != null ? string : "";
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isDynamicSticker = z;
        InfoStickerParams infoStickerParams = (InfoStickerParams) parcel.readParcelable(InfoStickerParams.class.getClassLoader());
        this.params = infoStickerParams == null ? new InfoStickerParams(BaseStickerParams.Type.INFO) : infoStickerParams;
        StickerBizModel stickerBizModel = (StickerBizModel) parcel.readParcelable(StickerBizModel.class.getClassLoader());
        this.stickerBizModel = stickerBizModel == null ? new StickerBizModel(null, true) : stickerBizModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniVESticker, com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.stickerId);
        parcel.writeByte(this.isDynamicSticker ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.params, i);
        parcel.writeParcelable(this.stickerBizModel, i);
    }
}
