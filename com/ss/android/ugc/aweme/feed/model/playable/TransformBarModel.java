package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class TransformBarModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<TransformBarModel> CREATOR = new C445510HSg(TransformBarModel.class);

    @SerializedName("ad_tag")
    public final AdTag adTag;

    @SerializedName("button_info")
    public final ButtonInfo buttonInfo;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TransformBarModel copy(UrlModel urlModel, AdTag adTag, String str, String str2, ButtonInfo buttonInfo) {
        return new TransformBarModel(urlModel, adTag, str, str2, buttonInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformBarModel)) {
            return false;
        }
        TransformBarModel transformBarModel = (TransformBarModel) obj;
        return Intrinsics.areEqual(this.icon, transformBarModel.icon) && Intrinsics.areEqual(this.adTag, transformBarModel.adTag) && Intrinsics.areEqual(this.title, transformBarModel.title) && Intrinsics.areEqual(this.subtitle, transformBarModel.subtitle) && Intrinsics.areEqual(this.buttonInfo, transformBarModel.buttonInfo);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        AdTag adTag = this.adTag;
        int iHashCode2 = (iHashCode + (adTag == null ? 0 : adTag.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ButtonInfo buttonInfo = this.buttonInfo;
        return iHashCode4 + (buttonInfo != null ? buttonInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransformBarModel(icon=");
        sb.append(this.icon);
        sb.append(", adTag=");
        sb.append(this.adTag);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", buttonInfo=");
        sb.append(this.buttonInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.adTag, i);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeParcelable(this.buttonInfo, i);
    }

    public final AdTag getAdTag() {
        return this.adTag;
    }

    public final ButtonInfo getButtonInfo() {
        return this.buttonInfo;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public TransformBarModel() {
        this(null, null, null, null, null);
    }

    public TransformBarModel(Parcel parcel) {
        this(null, null, null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.adTag = (AdTag) parcel.readParcelable(AdTag.class.getClassLoader());
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.buttonInfo = (ButtonInfo) parcel.readParcelable(ButtonInfo.class.getClassLoader());
    }

    public TransformBarModel(UrlModel urlModel, AdTag adTag, String str, String str2, ButtonInfo buttonInfo) {
        this.icon = urlModel;
        this.adTag = adTag;
        this.title = str;
        this.subtitle = str2;
        this.buttonInfo = buttonInfo;
    }
}
