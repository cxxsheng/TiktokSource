package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.AVCheckHashTagResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AVCheckHashTagResponse implements Parcelable {
    public static final Parcelable.Creator<AVCheckHashTagResponse> CREATOR = new Parcelable.Creator<AVCheckHashTagResponse>() { // from class: X.0Srv
        @Override // android.os.Parcelable.Creator
        public final AVCheckHashTagResponse[] newArray(int i) {
            return new AVCheckHashTagResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AVCheckHashTagResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AVCheckHashTagResponse();
        }
    };

    @SerializedName("is_ugc_challenge")
    public Boolean a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Boolean LIZ() {
        return this.a;
    }
}
