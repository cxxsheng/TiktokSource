package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C734200SkJ;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTextSticker;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "", replaceWith = @ReplaceWith(expression = "TextStickerV2", imports = {}))
/* loaded from: classes10.dex */
public final class InfiniTextSticker extends InfiniBaseSticker {
    public static final C734200SkJ CREATOR = new Parcelable.Creator<InfiniTextSticker>() { // from class: X.0SkJ
        @Override // android.os.Parcelable.Creator
        public final InfiniTextSticker[] newArray(int i) {
            return new InfiniTextSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniTextSticker createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new InfiniTextSticker(source);
        }
    };

    @CreativeSuppressCheck
    public boolean enableRender;

    @SerializedName("hasReadTextAudio")
    public final boolean hasReadTextAudio;

    @SerializedName("isPin")
    public boolean isPin;

    @SerializedName("params")
    public TextStickerParams params;

    @SerializedName("pinAlgorithmFile")
    public String pinAlgorithmFile;

    @SerializedName("speakerID")
    public final String speakerID;

    @SerializedName("useDefaultFontBackup")
    public boolean useDefaultFontBackup;

    public final boolean getEnableRender() {
        return this.enableRender;
    }

    public final boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public final TextStickerParams getParams() {
        return this.params;
    }

    public final String getPinAlgorithmFile() {
        return this.pinAlgorithmFile;
    }

    public final String getSpeakerID() {
        return this.speakerID;
    }

    public final boolean getUseDefaultFontBackup() {
        return this.useDefaultFontBackup;
    }

    public final boolean isPin() {
        return this.isPin;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getRotation() {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams != null) {
            return textStickerParams.getRotation();
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getScale() {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams != null) {
            return textStickerParams.getScale();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getX() {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams != null) {
            return textStickerParams.getX();
        }
        return 0.5f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getY() {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams != null) {
            return textStickerParams.getY();
        }
        return 0.5f;
    }

    public InfiniTextSticker() {
        this.params = new TextStickerParams();
        this.enableRender = true;
        setStickerType(2);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public int getBubbleMargin() {
        return (int) (Math.min(getDrawWidth(), getDrawHeight()) / 2);
    }

    public final int renderHash() {
        int iRenderHash;
        int iHashCode = hashCode() * 31;
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams != null) {
            iRenderHash = textStickerParams.renderHash();
        } else {
            iRenderHash = 0;
        }
        return iHashCode + iRenderHash;
    }

    public final void setEnableRender(boolean z) {
        this.enableRender = z;
    }

    public final void setParams(TextStickerParams textStickerParams) {
        this.params = textStickerParams;
    }

    public final void setPin(boolean z) {
        this.isPin = z;
    }

    public final void setPinAlgorithmFile(String str) {
        this.pinAlgorithmFile = str;
    }

    public final void setUseDefaultFontBackup(boolean z) {
        this.useDefaultFontBackup = z;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setRotation(float f) {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams != null) {
            textStickerParams.setRotation(f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfiniTextSticker(TextStickerParams params) {
        this();
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setScale(float f) {
        float scale;
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams == null) {
            return;
        }
        if (isCanScale(f)) {
            scale = textStickerParams.getScale() * f;
        } else {
            scale = textStickerParams.getScale();
        }
        textStickerParams.setScale(scale);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniTextSticker(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.params = new TextStickerParams();
        this.enableRender = true;
        setStickerType(2);
        TextStickerParams textStickerParams = (TextStickerParams) source.readParcelable(TextStickerParams.class.getClassLoader());
        this.params = textStickerParams == null ? new TextStickerParams() : textStickerParams;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.params, i);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public Path getBoxPath(int i, int i2) {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams == null) {
            return super.getBoxPath(i, i2);
        }
        return InfiniBaseSticker.calculateBoxPath$default(this, getDrawWidth(), getDrawHeight(), i, i2, textStickerParams.getRotation(), textStickerParams.getX(), textStickerParams.getY(), 0.0f, 0.0f, 0, 896, null);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public RectF getCircumscribedRectF(int i, int i2) {
        TextStickerParams textStickerParams = this.params;
        if (textStickerParams == null) {
            return super.getCircumscribedRectF(i, i2);
        }
        return InfiniBaseSticker.calculateCircumscribedRectF$default(this, getDrawWidth(), getDrawHeight(), i, i2, textStickerParams.getRotation(), textStickerParams.getX(), textStickerParams.getY(), 0.0f, 0.0f, 384, null);
    }
}
