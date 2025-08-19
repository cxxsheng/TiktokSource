package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.sticker.MentionStickerConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class MentionStickerConfigCompat extends MentionStickerConfig {
    public static final Parcelable.Creator<MentionStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;
    public final User _user;

    public static final class Creator implements Parcelable.Creator<MentionStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MentionStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MentionStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(MentionStickerConfigCompat.class.getClassLoader()), (User) parcel.readParcelable(MentionStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MentionStickerConfigCompat[] newArray(int i) {
            return new MentionStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.MentionStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
        dest.writeParcelable(this._user, i);
    }

    public MentionStickerConfigCompat() {
        this(new BasicConfigCompat(), new User("", "", "", 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionStickerConfigCompat(BasicConfigCompat _basic, User _user) {
        super(_basic, _user);
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        Intrinsics.checkNotNullParameter(_user, "_user");
        this._basic = _basic;
        this._user = _user;
    }
}
