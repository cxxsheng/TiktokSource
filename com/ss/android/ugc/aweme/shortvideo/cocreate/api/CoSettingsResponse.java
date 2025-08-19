package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.CoSettingsResponse;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoSettingsResponse extends BaseResponse {
    public static final Parcelable.Creator<CoSettingsResponse> CREATOR = new Parcelable.Creator<CoSettingsResponse>() { // from class: X.0GnP
        @Override // android.os.Parcelable.Creator
        public final CoSettingsResponse[] newArray(int i) {
            return new CoSettingsResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoSettingsResponse createFromParcel(Parcel parcel) {
            CoSettingDataStruct coSettingDataStructCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                coSettingDataStructCreateFromParcel = null;
            } else {
                coSettingDataStructCreateFromParcel = CoSettingDataStruct.CREATOR.createFromParcel(parcel);
            }
            return new CoSettingsResponse(coSettingDataStructCreateFromParcel);
        }
    };

    @SerializedName("data")
    public CoSettingDataStruct a;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CoSettingsResponse) && Intrinsics.areEqual(this.a, ((CoSettingsResponse) obj).a);
    }

    public final int hashCode() {
        CoSettingDataStruct coSettingDataStruct = this.a;
        if (coSettingDataStruct == null) {
            return 0;
        }
        return coSettingDataStruct.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoSettingsResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        CoSettingDataStruct coSettingDataStruct = this.a;
        if (coSettingDataStruct == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            coSettingDataStruct.writeToParcel(dest, i);
        }
    }

    public final CoSettingDataStruct LJJLIIIJLJLI() {
        return this.a;
    }

    public CoSettingsResponse() {
        this(null);
    }

    public CoSettingsResponse(CoSettingDataStruct coSettingDataStruct) {
        this.a = coSettingDataStruct;
    }
}
