package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ShareContent extends View {
    public static final Parcelable.Creator<ShareContent> CREATOR = new Creator();

    @SerializedName("type")
    public final String type = "shareContent";

    public static final class Creator implements Parcelable.Creator<ShareContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShareContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ShareContent();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShareContent[] newArray(int i) {
            return new ShareContent[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.layout.View
    public String getType() {
        return this.type;
    }
}
