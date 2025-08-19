package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class HashTagStickerConfigCompat extends HashtagStickerConfig {
    public static final Parcelable.Creator<HashTagStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;

    public static final class Creator implements Parcelable.Creator<HashTagStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HashTagStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HashTagStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(HashTagStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HashTagStickerConfigCompat[] newArray(int i) {
            return new HashTagStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.HashtagStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
    }

    public HashTagStickerConfigCompat() {
        this(new BasicConfigCompat());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagStickerConfigCompat(BasicConfigCompat _basic) {
        super(_basic, "");
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
    }
}
