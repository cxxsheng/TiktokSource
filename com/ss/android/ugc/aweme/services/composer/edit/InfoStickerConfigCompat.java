package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.sticker.InfoStickerConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class InfoStickerConfigCompat extends InfoStickerConfig implements IEffectStickerConfig {
    public static final Parcelable.Creator<InfoStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;
    public Effect animEffect;
    public Effect effect;

    public static final class Creator implements Parcelable.Creator<InfoStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfoStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(InfoStickerConfigCompat.class.getClassLoader()), (Effect) parcel.readParcelable(InfoStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoStickerConfigCompat[] newArray(int i) {
            return new InfoStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.InfoStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
        dest.writeParcelable(this.effect, i);
    }

    public final Effect getAnimEffect() {
        return this.animEffect;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public Effect getEffect() {
        return this.effect;
    }

    public InfoStickerConfigCompat() {
        this(new BasicConfigCompat(), null);
    }

    public final void setAnimEffect(Effect effect) {
        this.animEffect = effect;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerConfigCompat(BasicConfigCompat _basic, Effect effect) {
        super(_basic, "", null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
        this.effect = effect;
    }
}
