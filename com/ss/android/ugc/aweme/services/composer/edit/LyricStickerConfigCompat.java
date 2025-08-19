package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.sticker.LyricStickerConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class LyricStickerConfigCompat extends LyricStickerConfig implements IEffectStickerConfig {
    public static final Parcelable.Creator<LyricStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;
    public Effect effect;
    public int lyricColor;
    public String lyricInfo;
    public int previewStartTime;

    public static final class Creator implements Parcelable.Creator<LyricStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LyricStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LyricStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(LyricStickerConfigCompat.class.getClassLoader()), (Effect) parcel.readParcelable(LyricStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LyricStickerConfigCompat[] newArray(int i) {
            return new LyricStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.LyricStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
        dest.writeParcelable(this.effect, i);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public Effect getEffect() {
        return this.effect;
    }

    public final int getLyricColor() {
        return this.lyricColor;
    }

    public final String getLyricInfo() {
        return this.lyricInfo;
    }

    public final int getPreviewStartTime() {
        return this.previewStartTime;
    }

    public LyricStickerConfigCompat() {
        this(new BasicConfigCompat(), null);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setLyricColor(int i) {
        this.lyricColor = i;
    }

    public final void setLyricInfo(String str) {
        this.lyricInfo = str;
    }

    public final void setPreviewStartTime(int i) {
        this.previewStartTime = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricStickerConfigCompat(BasicConfigCompat _basic, Effect effect) {
        super(_basic, "", null, null, null, null);
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
        this.effect = effect;
    }
}
