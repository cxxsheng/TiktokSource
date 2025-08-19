package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C734190SkI;
import android.graphics.Path;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTagSticker;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用TagSticker 代替")
/* loaded from: classes10.dex */
public final class InfiniTagSticker extends InfiniNativeSticker {
    public static final C734190SkI CREATOR = new Parcelable.Creator<InfiniTagSticker>() { // from class: X.0SkI
        @Override // android.os.Parcelable.Creator
        public final InfiniTagSticker[] newArray(int i) {
            return new InfiniTagSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniTagSticker createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new InfiniTagSticker(source);
        }
    };

    @SerializedName("anchor_x")
    public float anchorXInWh;

    @SerializedName("anchor_y")
    public float anchorYInWh;

    @SerializedName("struct")
    public TagInteractionStickerStruct struct;

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public boolean getHasSafeArea() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniNativeSticker, com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setRotation(float f) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniNativeSticker, com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setScale(float f) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public boolean synthesizeIntoVe() {
        return false;
    }

    public final float getAnchorXInWh() {
        return this.anchorXInWh;
    }

    public final float getAnchorYInWh() {
        return this.anchorYInWh;
    }

    public final TagInteractionStickerStruct getStruct() {
        return this.struct;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public int getBubbleMargin() {
        return super.getBubbleMargin() + DuxUnitExtensionKt.dp2px(10);
    }

    public InfiniTagSticker() {
        setStickerType(2019);
        this.struct = new TagInteractionStickerStruct();
        this.anchorXInWh = 0.5f;
        this.anchorYInWh = 0.5f;
    }

    public final void setAnchorXInWh(float f) {
        this.anchorXInWh = f;
    }

    public final void setAnchorYInWh(float f) {
        this.anchorYInWh = f;
    }

    public final void setStruct(TagInteractionStickerStruct tagInteractionStickerStruct) {
        this.struct = tagInteractionStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniTagSticker(Parcel parcel) {
        TagInteractionStickerStruct tagInteractionStickerStruct;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        setStickerType(2019);
        this.struct = new TagInteractionStickerStruct();
        this.anchorXInWh = 0.5f;
        this.anchorYInWh = 0.5f;
        Serializable serializable = parcel.readSerializable();
        this.struct = (!(serializable instanceof TagInteractionStickerStruct) || (tagInteractionStickerStruct = (TagInteractionStickerStruct) serializable) == null) ? new TagInteractionStickerStruct() : tagInteractionStickerStruct;
        this.anchorXInWh = parcel.readFloat();
        this.anchorYInWh = parcel.readFloat();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniNativeSticker, com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeSerializable(this.struct);
        parcel.writeFloat(this.anchorXInWh);
        parcel.writeFloat(this.anchorYInWh);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniNativeSticker, com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public Path getBoxPath(int i, int i2) {
        NativeStickerParams params = getParams();
        if (params == null) {
            return super.getBoxPath(i, i2);
        }
        return calculateBoxPath(getDrawWidth(), getDrawHeight(), i, i2, params.getRotation(), params.getX(), params.getY(), params.getAnchorX(), params.getAnchorY(), DuxUnitExtensionKt.dp2px(10));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public Point getBubbleShowPoint(int i, int i2, int i3, int i4) {
        NativeStickerParams params = getParams();
        if (params == null) {
            return super.getBubbleShowPoint(i, i2, i3, i4);
        }
        Point bubbleShowPoint = super.getBubbleShowPoint(i, i2, i3, i4);
        bubbleShowPoint.x -= (int) (params.getAnchorX() * getDrawWidth());
        bubbleShowPoint.y -= (int) (params.getAnchorY() * getDrawHeight());
        bubbleShowPoint.x += (int) (getDrawWidth() * 0.5f);
        bubbleShowPoint.y += (int) (getDrawHeight() * 0.5f);
        return bubbleShowPoint;
    }
}
