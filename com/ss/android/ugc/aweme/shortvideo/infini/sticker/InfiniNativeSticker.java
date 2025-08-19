package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C734180SkH;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniNativeSticker;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃")
/* loaded from: classes10.dex */
public class InfiniNativeSticker extends InfiniBaseSticker {
    public static final C734180SkH CREATOR = new Parcelable.Creator<InfiniNativeSticker>() { // from class: X.0SkH
        @Override // android.os.Parcelable.Creator
        public final InfiniNativeSticker[] newArray(int i) {
            return new InfiniNativeSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniNativeSticker createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new InfiniNativeSticker(source);
        }
    };

    @SerializedName("params")
    public NativeStickerParams params;

    public NativeStickerParams getParams() {
        return this.params;
    }

    public InfiniNativeSticker() {
        this.params = new NativeStickerParams();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getAnchorX() {
        NativeStickerParams params = getParams();
        if (params != null) {
            return params.getAnchorX();
        }
        return 0.5f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getAnchorY() {
        NativeStickerParams params = getParams();
        if (params != null) {
            return params.getAnchorY();
        }
        return 0.5f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getRotation() {
        NativeStickerParams params = getParams();
        if (params != null) {
            return params.getRotation();
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getScale() {
        NativeStickerParams params = getParams();
        if (params != null) {
            return params.getScale();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getX() {
        NativeStickerParams params = getParams();
        if (params != null) {
            return params.getX();
        }
        return 0.5f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public float getY() {
        NativeStickerParams params = getParams();
        if (params != null) {
            return params.getY();
        }
        return 0.5f;
    }

    public void setParams(NativeStickerParams nativeStickerParams) {
        this.params = nativeStickerParams;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setRotation(float f) {
        NativeStickerParams params = getParams();
        if (params != null) {
            params.setRotation(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public void setScale(float f) {
        float scale;
        NativeStickerParams params = getParams();
        if (params == null) {
            return;
        }
        if (isCanScale(f)) {
            scale = params.getScale() * f;
        } else {
            scale = params.getScale();
        }
        params.setScale(scale);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniNativeSticker(Parcel parcel) {
        NativeStickerParams nativeStickerParams;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.params = new NativeStickerParams();
        Serializable serializable = parcel.readSerializable();
        setParams((!(serializable instanceof NativeStickerParams) || (nativeStickerParams = (NativeStickerParams) serializable) == null) ? new NativeStickerParams() : nativeStickerParams);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeSerializable(getParams());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public Path getBoxPath(int i, int i2) {
        NativeStickerParams params = getParams();
        if (params == null) {
            return super.getBoxPath(i, i2);
        }
        return InfiniBaseSticker.calculateBoxPath$default(this, getDrawWidth(), getDrawHeight(), i, i2, params.getRotation(), params.getX(), params.getY(), params.getAnchorX(), params.getAnchorY(), 0, 512, null);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker
    public RectF getCircumscribedRectF(int i, int i2) {
        NativeStickerParams params = getParams();
        if (params == null) {
            return super.getCircumscribedRectF(i, i2);
        }
        return calculateCircumscribedRectF(getDrawWidth(), getDrawHeight(), i, i2, params.getRotation(), params.getX(), params.getY(), params.getAnchorX(), params.getAnchorY());
    }
}
