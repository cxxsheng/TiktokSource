package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRetryDetail implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcRetryDetail> CREATOR = new Parcelable.Creator<AigcRetryDetail>() { // from class: X.0GGl
        @Override // android.os.Parcelable.Creator
        public final AigcRetryDetail[] newArray(int i) {
            return new AigcRetryDetail[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRetryDetail createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new AigcRetryDetail(numValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("button_content")
    public final String buttonContent;

    @SerializedName("retry_policy")
    public final Integer retryPolicy;

    @SerializedName("retry_scene")
    public final String retryScene;

    @SerializedName("toast_content")
    public final String toastContent;

    public final AigcRetryDetail copy(Integer num, String str, String str2, String str3) {
        return new AigcRetryDetail(num, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRetryDetail)) {
            return false;
        }
        AigcRetryDetail aigcRetryDetail = (AigcRetryDetail) obj;
        return Intrinsics.areEqual(this.retryPolicy, aigcRetryDetail.retryPolicy) && Intrinsics.areEqual(this.retryScene, aigcRetryDetail.retryScene) && Intrinsics.areEqual(this.toastContent, aigcRetryDetail.toastContent) && Intrinsics.areEqual(this.buttonContent, aigcRetryDetail.buttonContent);
    }

    public int hashCode() {
        Integer num = this.retryPolicy;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.retryScene;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.toastContent;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonContent;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRetryDetail(retryPolicy=");
        sb.append(this.retryPolicy);
        sb.append(", retryScene=");
        sb.append(this.retryScene);
        sb.append(", toastContent=");
        sb.append(this.toastContent);
        sb.append(", buttonContent=");
        sb.append(this.buttonContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.retryPolicy;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.retryScene);
        dest.writeString(this.toastContent);
        dest.writeString(this.buttonContent);
    }

    public final String getButtonContent() {
        return this.buttonContent;
    }

    public final String getButtonContentImpl() {
        return this.buttonContent;
    }

    public final Integer getRetryPolicy() {
        return this.retryPolicy;
    }

    public final Integer getRetryPolicyImpl() {
        return this.retryPolicy;
    }

    public final String getRetryScene() {
        return this.retryScene;
    }

    public final String getRetrySceneImpl() {
        return this.retryScene;
    }

    public final String getToastContent() {
        return this.toastContent;
    }

    public final String getToastContentyImpl() {
        return this.toastContent;
    }

    public AigcRetryDetail(Integer num, String str, String str2, String str3) {
        this.retryPolicy = num;
        this.retryScene = str;
        this.toastContent = str2;
        this.buttonContent = str3;
    }
}
