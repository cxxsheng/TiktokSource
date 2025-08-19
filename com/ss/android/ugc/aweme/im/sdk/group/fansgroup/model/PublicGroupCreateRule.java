package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateRule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PublicGroupCreateRule implements Parcelable {
    public static final Parcelable.Creator<PublicGroupCreateRule> CREATOR = new Parcelable.Creator<PublicGroupCreateRule>() { // from class: X.0zxr
        @Override // android.os.Parcelable.Creator
        public final PublicGroupCreateRule[] newArray(int i) {
            return new PublicGroupCreateRule[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublicGroupCreateRule createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublicGroupCreateRule();
        }
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String a;

    @SerializedName("desc")
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }
}
