package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.sticker.PoiStickerConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PoiStickerConfigCompat extends PoiStickerConfig implements IEffectStickerConfig {
    public static final Parcelable.Creator<PoiStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;
    public Effect effect;

    public static final class Creator implements Parcelable.Creator<PoiStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PoiStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PoiStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(PoiStickerConfigCompat.class.getClassLoader()), (Effect) parcel.readParcelable(PoiStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PoiStickerConfigCompat[] newArray(int i) {
            return new PoiStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.PoiStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
        dest.writeParcelable(this.effect, i);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public Effect getEffect() {
        return this.effect;
    }

    public PoiStickerConfigCompat() {
        this(new BasicConfigCompat(), null);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiStickerConfigCompat(BasicConfigCompat _basic, Effect effect) {
        super(_basic, "", "", new ArrayList());
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
        this.effect = effect;
    }
}
