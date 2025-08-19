package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerEditType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class QuickFlashStickerConfigCompat extends QuickFlashStickerConfig {
    public static final Parcelable.Creator<QuickFlashStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;

    public static final class Creator implements Parcelable.Creator<QuickFlashStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new QuickFlashStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(QuickFlashStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfigCompat[] newArray(int i) {
            return new QuickFlashStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.QuickFlashStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
    }

    public QuickFlashStickerConfigCompat() {
        this(new BasicConfigCompat());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickFlashStickerConfigCompat(BasicConfigCompat _basic) {
        super(null, null, null, new ArrayList(), _basic, null, QuickFlashStickerEditType.QUICKFLASHSTICKEREDITTYPE_DEFAULT, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
    }
}
