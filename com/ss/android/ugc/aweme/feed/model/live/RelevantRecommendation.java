package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class RelevantRecommendation implements Serializable, Parcelable {
    public static final Parcelable.Creator<RelevantRecommendation> CREATOR = new C445510HSg(RelevantRecommendation.class);

    @SerializedName("bottom_bar_category")
    public Integer bottomBarType;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("bar_text_postfix")
    public String nextText;

    @SerializedName("bar_text_prefix")
    public String preText;

    @SerializedName("relevant_type")
    public Integer relevantType;

    @SerializedName("vs_info")
    public VsInfo vsInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.relevantType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.relevantType.intValue());
        }
        if (this.bottomBarType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bottomBarType.intValue());
        }
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.preText);
        parcel.writeString(this.nextText);
        parcel.writeParcelable(this.vsInfo, i);
    }

    public RelevantRecommendation() {
    }

    public final Integer getBottomBarType() {
        return this.bottomBarType;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getNextText() {
        return this.nextText;
    }

    public final String getPreText() {
        return this.preText;
    }

    public final Integer getRelevantType() {
        return this.relevantType;
    }

    public final VsInfo getVsInfo() {
        return this.vsInfo;
    }

    public final void setBottomBarType(Integer num) {
        this.bottomBarType = num;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setNextText(String str) {
        this.nextText = str;
    }

    public final void setPreText(String str) {
        this.preText = str;
    }

    public final void setRelevantType(Integer num) {
        this.relevantType = num;
    }

    public final void setVsInfo(VsInfo vsInfo) {
        this.vsInfo = vsInfo;
    }

    public RelevantRecommendation(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.relevantType = null;
        } else {
            this.relevantType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.bottomBarType = null;
        } else {
            this.bottomBarType = Integer.valueOf(parcel.readInt());
        }
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.preText = parcel.readString();
        this.nextText = parcel.readString();
        this.vsInfo = (VsInfo) parcel.readParcelable(VsInfo.class.getClassLoader());
    }
}
