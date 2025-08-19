package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.sticker.NewHashtagStickerConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class NewHashTagStickerConfigCompat extends NewHashtagStickerConfig {
    public static final Parcelable.Creator<NewHashTagStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;

    public static final class Creator implements Parcelable.Creator<NewHashTagStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NewHashTagStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NewHashTagStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(NewHashTagStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NewHashTagStickerConfigCompat[] newArray(int i) {
            return new NewHashTagStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.NewHashtagStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
    }

    public NewHashTagStickerConfigCompat() {
        this(new BasicConfigCompat());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHashTagStickerConfigCompat(BasicConfigCompat _basic) {
        super(_basic, "", "");
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
    }
}
