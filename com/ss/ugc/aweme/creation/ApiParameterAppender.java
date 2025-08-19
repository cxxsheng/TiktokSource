package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.ApiParameterAppender;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ApiParameterAppender implements Parcelable, Serializable {
    public static final Parcelable.Creator<ApiParameterAppender> CREATOR = new Parcelable.Creator<ApiParameterAppender>() { // from class: X.0RFr
        @Override // android.os.Parcelable.Creator
        public final ApiParameterAppender[] newArray(int i) {
            return new ApiParameterAppender[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ApiParameterAppender createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ApiParameterAppender(parcel.readString());
        }
    };

    @SerializedName("anchor_publish_alllist_biz_map")
    public String anchorPublishAlllistBizMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.anchorPublishAlllistBizMap);
    }

    public final String getAnchorPublishAlllistBizMap() {
        return this.anchorPublishAlllistBizMap;
    }

    public ApiParameterAppender() {
        this(null);
    }

    public final void setAnchorPublishAlllistBizMap(String str) {
        this.anchorPublishAlllistBizMap = str;
    }

    public ApiParameterAppender(String str) {
        this.anchorPublishAlllistBizMap = str;
    }
}
