package com.ss.android.ugc.aweme.feed.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public class NearbyCityBean implements Comparable<NearbyCityBean>, Parcelable {
    public static final Parcelable.Creator<NearbyCityBean> CREATOR = new Parcelable.Creator<NearbyCityBean>() { // from class: com.ss.android.ugc.aweme.feed.model.NearbyCityBean.1
        @Override // android.os.Parcelable.Creator
        public final NearbyCityBean[] newArray(int i) {
            return new NearbyCityBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NearbyCityBean createFromParcel(Parcel parcel) {
            return new NearbyCityBean(parcel);
        }
    };

    @SerializedName("ad_code")
    public String adCode;

    @SerializedName("asci_name")
    public String asciName;
    public String belongCity;
    public String belongCityCode;
    public String belongCountry;
    public String belongProvince;
    public String belongProvinceCode;

    @SerializedName("center")
    public List<Float> center;

    @SerializedName("city_name")
    public String cityName;

    @SerializedName("cn_pinyin")
    public String cnPinyin;
    public String code;

    @SerializedName("code_local")
    public String codeLocal;

    @SerializedName("country")
    public String country;

    @SerializedName("country_code")
    public String countryCode;

    @SerializedName("current_position_name")
    public String currentPositionName;

    @SerializedName("district_code")
    public String districtCode;

    @SerializedName("district_type")
    public String districtType;

    @SerializedName("districts")
    public List<NearbyCityBean> districts;
    public String en;

    @SerializedName("geoname_id")
    public String geonameId;

    @SerializedName("groupon_city_name")
    public String grouponCityName;
    public boolean isL3;
    public String l2Name = "";

    @SerializedName("l2_re_code")
    public String l2ReCode;

    @SerializedName("l2_re_code_list")
    public List<String> l2ReCodeList;

    @SerializedName("level")
    public String level;
    public String name;

    @SerializedName("name_en")
    public String nameEn;

    @SerializedName("nearby_label_name")
    public String nearbyLabelName;

    @SerializedName("nearby_tab_name")
    public String nearbyTabName;

    @SerializedName("roam_city_code")
    public String roamCityCode;

    @SerializedName("show_name")
    public String showName;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("sub_region")
    public List<NearbyCityBean> subRegion;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdCode() {
        return this.adCode;
    }

    public String getBelongCity() {
        return this.belongCity;
    }

    public String getBelongCityCode() {
        return this.belongCityCode;
    }

    public String getBelongCountry() {
        return this.belongCountry;
    }

    public String getBelongProvince() {
        return this.belongProvince;
    }

    public String getBelongProvinceCode() {
        return this.belongProvinceCode;
    }

    public String getCityName() {
        return this.cityName;
    }

    public String getCnPinyin() {
        return this.cnPinyin;
    }

    public String getCode() {
        return this.code;
    }

    public String getDistrictCode() {
        return this.districtCode;
    }

    public String getDistrictType() {
        return this.districtType;
    }

    public String getEn() {
        return this.en;
    }

    public String getName() {
        return this.name;
    }

    public NearbyCityBean() {
    }

    public void setBelongCity(String str) {
        this.belongCity = str;
    }

    public void setBelongCityCode(String str) {
        this.belongCityCode = str;
    }

    public void setBelongCountry(String str) {
        this.belongCountry = str;
    }

    public void setBelongProvince(String str) {
        this.belongProvince = str;
    }

    public void setBelongProvinceCode(String str) {
        this.belongProvinceCode = str;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public void setCnPinyin(String str) {
        this.cnPinyin = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setEn(String str) {
        this.en = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public NearbyCityBean(Parcel parcel) {
        this.name = parcel.readString();
        this.code = parcel.readString();
        this.en = parcel.readString();
    }

    @Override // java.lang.Comparable
    public int compareTo(NearbyCityBean nearbyCityBean) {
        boolean z = this.isL3;
        if (z && !nearbyCityBean.isL3) {
            return 1;
        }
        if ((!z && nearbyCityBean.isL3) || TextUtils.isEmpty(this.cnPinyin)) {
            return -1;
        }
        if (TextUtils.isEmpty(nearbyCityBean.getCnPinyin())) {
            return 1;
        }
        return this.cnPinyin.compareTo(nearbyCityBean.getCnPinyin());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.code);
        parcel.writeString(this.en);
    }
}
