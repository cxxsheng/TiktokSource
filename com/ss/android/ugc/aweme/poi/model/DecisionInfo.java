package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DecisionInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<DecisionInfo> CREATOR = new C445510HSg(DecisionInfo.class);

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("desc")
    public String desc;

    public final DecisionInfo copy(UrlModel urlModel, String str) {
        return new DecisionInfo(urlModel, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecisionInfo)) {
            return false;
        }
        DecisionInfo decisionInfo = (DecisionInfo) obj;
        return Intrinsics.areEqual(this.avatar, decisionInfo.avatar) && Intrinsics.areEqual(this.desc, decisionInfo.desc);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatar;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.desc;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecisionInfo(avatar=");
        sb.append(this.avatar);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.avatar, i);
        parcel.writeString(this.desc);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getDesc() {
        return this.desc;
    }

    public DecisionInfo() {
        this(null, null);
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public DecisionInfo(Parcel parcel) {
        this(null, null);
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.desc = parcel.readString();
    }

    public DecisionInfo(UrlModel urlModel, String str) {
        this.avatar = urlModel;
        this.desc = str;
    }
}
