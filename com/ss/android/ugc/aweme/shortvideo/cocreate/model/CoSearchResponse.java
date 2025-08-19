package com.ss.android.ugc.aweme.shortvideo.cocreate.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoSearchResponse extends BaseResponse {
    public static final Parcelable.Creator<CoSearchResponse> CREATOR = new Parcelable.Creator<CoSearchResponse>() { // from class: X.0GnV
        @Override // android.os.Parcelable.Creator
        public final CoSearchResponse[] newArray(int i) {
            return new CoSearchResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoSearchResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CoSearchResponse();
        }
    };

    @SerializedName("search_user_info")
    public List<CoSearchUser> a = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<CoSearchUser> LJJLIIIJLJLI() {
        return this.a;
    }
}
