package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.InterfaceC729100Sc5;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcel;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "")
/* loaded from: classes10.dex */
public abstract class InfiniVESticker extends InfiniBaseSticker {

    @SuppressSaveToDraft
    public InterfaceC729100Sc5 editorRuntime;

    @SerializedName(UserBox.TYPE)
    public String stickerUuid;

    public final InterfaceC729100Sc5 getEditorRuntime() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public boolean renderByVe() {
        return true;
    }

    public final void setEditorRuntime(InterfaceC729100Sc5 interfaceC729100Sc5) {
    }

    public final String getStickerUuid() {
        return this.stickerUuid;
    }

    public InfiniVESticker() {
        this.stickerUuid = "";
    }

    public final void setStickerUuid(String str) {
        this.stickerUuid = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniVESticker(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.stickerUuid = "";
        String string = parcel.readString();
        this.stickerUuid = string != null ? string : "";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public Path getBoxPath(int i, int i2) {
        return super.getBoxPath(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public RectF getCircumscribedRectF(int i, int i2) {
        return super.getCircumscribedRectF(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.stickerUuid);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public Path getBoxPath(float[] widthHeight, int i, int i2) {
        Intrinsics.checkNotNullParameter(widthHeight, "widthHeight");
        setDrawWidth(widthHeight[0] * i);
        setDrawHeight(widthHeight[1] * i2);
        return InfiniBaseSticker.calculateBoxPath$default(this, getDrawWidth(), getDrawHeight(), i, i2, -getRotation(), getX(), getY(), 0.0f, 0.0f, 0, 896, null);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public RectF getCircumscribedRectF(float[] boundingBox, int i, int i2) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        float f = i;
        float f2 = i2;
        RectF rectF = new RectF(boundingBox[0] * f, boundingBox[3] * f2, boundingBox[2] * f, boundingBox[1] * f2);
        if (rectF.isEmpty()) {
            return super.getCircumscribedRectF(i, i2);
        }
        return rectF;
    }
}
