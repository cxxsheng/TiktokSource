package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.edit.IBasicConfigDsl;
import com.ss.ugc.aweme.creation.base.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MentionStickerConfigDsl extends MentionStickerConfigCompat implements IBasicConfigDsl {
    public static final Parcelable.Creator<MentionStickerConfigDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<MentionStickerConfigDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MentionStickerConfigDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new MentionStickerConfigDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MentionStickerConfigDsl[] newArray(int i) {
            return new MentionStickerConfigDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.MentionStickerConfigCompat, com.ss.ugc.aweme.sticker.MentionStickerConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public MentionStickerConfigDsl() {
        super(new BasicConfigDsl(), new User("", "", "", 0));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.IBasicConfigDsl
    public BasicConfigCompat basicConfig(Function1<? super BasicConfigDsl, Unit> function1) {
        return IBasicConfigDsl.DefaultImpls.basicConfig(this, function1);
    }

    public final User user(Function1<? super User, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        User user = getUser();
        init.invoke(user);
        return user;
    }
}
