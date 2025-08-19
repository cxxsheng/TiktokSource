package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SkylightCapsule implements Serializable, Parcelable {
    public static final Parcelable.Creator<SkylightCapsule> CREATOR = new C445510HSg(SkylightCapsule.class);

    @SerializedName("custom_text")
    public final String customText;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("button_name_l3")
    public final String nameL3;

    @SerializedName("outer_show_req")
    public final String outerShowReq;

    public final SkylightCapsule copy(String str, UrlModel urlModel, String str2, String str3) {
        return new SkylightCapsule(str, urlModel, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkylightCapsule)) {
            return false;
        }
        SkylightCapsule skylightCapsule = (SkylightCapsule) obj;
        return Intrinsics.areEqual(this.customText, skylightCapsule.customText) && Intrinsics.areEqual(this.icon, skylightCapsule.icon) && Intrinsics.areEqual(this.outerShowReq, skylightCapsule.outerShowReq) && Intrinsics.areEqual(this.nameL3, skylightCapsule.nameL3);
    }

    public int hashCode() {
        String str = this.customText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.outerShowReq;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nameL3;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightCapsule(customText=");
        sb.append(this.customText);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", outerShowReq=");
        sb.append(this.outerShowReq);
        sb.append(", nameL3=");
        sb.append(this.nameL3);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.customText);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.outerShowReq);
        parcel.writeString(this.nameL3);
    }

    public final String getCustomText() {
        return this.customText;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getNameL3() {
        return this.nameL3;
    }

    public final String getOuterShowReq() {
        return this.outerShowReq;
    }

    public SkylightCapsule() {
        this(null, null, null, null);
    }

    public SkylightCapsule(Parcel parcel) {
        this(null, null, null, null);
        this.customText = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.outerShowReq = parcel.readString();
        this.nameL3 = parcel.readString();
    }

    public SkylightCapsule(String str, UrlModel urlModel, String str2, String str3) {
        this.customText = str;
        this.icon = urlModel;
        this.outerShowReq = str2;
        this.nameL3 = str3;
    }
}
