package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.sticker.CustomStickerConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CustomStickerConfigCompat extends CustomStickerConfig implements IEffectStickerConfig {
    public static final Parcelable.Creator<CustomStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;
    public Effect effect;

    public static final class Creator implements Parcelable.Creator<CustomStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CustomStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(CustomStickerConfigCompat.class.getClassLoader()), (Effect) parcel.readParcelable(CustomStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomStickerConfigCompat[] newArray(int i) {
            return new CustomStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.CustomStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
        dest.writeParcelable(this.effect, i);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public Effect getEffect() {
        return this.effect;
    }

    public CustomStickerConfigCompat() {
        this(new BasicConfigCompat(), null);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IEffectStickerConfig
    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomStickerConfigCompat(BasicConfigCompat _basic, Effect effect) {
        super(_basic, new ArrayList(), null, null, null);
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
        this.effect = effect;
    }
}
