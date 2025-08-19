package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAdEggData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchAdEggData> CREATOR = new C445510HSg(SearchAdEggData.class);

    @SerializedName("ad_id")
    public String adId;

    @SerializedName("brand_cooperation_config")
    public BrandCooperationConfig brandCooperationConfig;

    @SerializedName("click_track_url_list")
    public UrlModel clickTrackUrlList;

    @SerializedName("compliance_data")
    public String complianceData;

    @SerializedName("countdown_secs")
    public Integer countdownSecs;

    @SerializedName("creative_id")
    public String creativeId;

    @SerializedName("display_type")
    public Long displayType;

    @SerializedName("egg_id")
    public String eggId;

    @SerializedName("height")
    public Integer height;

    @SerializedName("label")
    public AwemeTextLabelModel label;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("material_type")
    public Integer materialType;

    @SerializedName("material_url")
    public String materialUrl;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("track_url_list")
    public UrlModel trackUrlList;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("width")
    public Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.eggId);
        parcel.writeString(this.adId);
        parcel.writeString(this.creativeId);
        if (this.materialType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.materialType.intValue());
        }
        parcel.writeString(this.materialUrl);
        if (this.countdownSecs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.countdownSecs.intValue());
        }
        parcel.writeString(this.mpUrl);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.webTitle);
        parcel.writeString(this.logExtra);
        parcel.writeParcelable(this.label, i);
        parcel.writeParcelable(this.trackUrlList, i);
        parcel.writeParcelable(this.clickTrackUrlList, i);
        parcel.writeParcelable(this.brandCooperationConfig, i);
        parcel.writeString(this.complianceData);
        if (this.width == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.width.intValue());
        }
        if (this.height == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.height.intValue());
        }
        if (this.displayType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.displayType.longValue());
        }
    }

    public SearchAdEggData() {
    }

    public final String getAdId() {
        return this.adId;
    }

    public final BrandCooperationConfig getBrandCooperationConfig() {
        return this.brandCooperationConfig;
    }

    public final UrlModel getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final String getComplianceData() {
        return this.complianceData;
    }

    public final Integer getCountdownSecs() {
        return this.countdownSecs;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final Long getDisplayType() {
        return this.displayType;
    }

    public final String getEggId() {
        return this.eggId;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final AwemeTextLabelModel getLabel() {
        return this.label;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final Integer getMaterialType() {
        return this.materialType;
    }

    public final String getMaterialUrl() {
        return this.materialUrl;
    }

    public final String getMpUrl() {
        return this.mpUrl;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final UrlModel getTrackUrlList() {
        return this.trackUrlList;
    }

    public final String getWebTitle() {
        return this.webTitle;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setAdId(String str) {
        this.adId = str;
    }

    public final void setBrandCooperationConfig(BrandCooperationConfig brandCooperationConfig) {
        this.brandCooperationConfig = brandCooperationConfig;
    }

    public final void setClickTrackUrlList(UrlModel urlModel) {
        this.clickTrackUrlList = urlModel;
    }

    public final void setComplianceData(String str) {
        this.complianceData = str;
    }

    public final void setCountdownSecs(Integer num) {
        this.countdownSecs = num;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setDisplayType(Long l) {
        this.displayType = l;
    }

    public final void setEggId(String str) {
        this.eggId = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setLabel(AwemeTextLabelModel awemeTextLabelModel) {
        this.label = awemeTextLabelModel;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMaterialType(Integer num) {
        this.materialType = num;
    }

    public final void setMaterialUrl(String str) {
        this.materialUrl = str;
    }

    public final void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setTrackUrlList(UrlModel urlModel) {
        this.trackUrlList = urlModel;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public SearchAdEggData(Parcel parcel) {
        this.eggId = parcel.readString();
        this.adId = parcel.readString();
        this.creativeId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.materialType = null;
        } else {
            this.materialType = Integer.valueOf(parcel.readInt());
        }
        this.materialUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.countdownSecs = null;
        } else {
            this.countdownSecs = Integer.valueOf(parcel.readInt());
        }
        this.mpUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.webUrl = parcel.readString();
        this.webTitle = parcel.readString();
        this.logExtra = parcel.readString();
        this.label = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.trackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.clickTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.brandCooperationConfig = (BrandCooperationConfig) parcel.readParcelable(BrandCooperationConfig.class.getClassLoader());
        this.complianceData = parcel.readString();
        if (parcel.readByte() == 0) {
            this.width = null;
        } else {
            this.width = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.height = null;
        } else {
            this.height = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.displayType = null;
        } else {
            this.displayType = Long.valueOf(parcel.readLong());
        }
    }
}
