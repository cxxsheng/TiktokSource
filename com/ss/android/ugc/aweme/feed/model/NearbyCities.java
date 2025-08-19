package com.ss.android.ugc.aweme.feed.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public class NearbyCities implements Parcelable {
    public static final Parcelable.Creator<NearbyCities> CREATOR = new Parcelable.Creator<NearbyCities>() { // from class: com.ss.android.ugc.aweme.feed.model.NearbyCities.1
        @Override // android.os.Parcelable.Creator
        public final NearbyCities[] newArray(int i) {
            return new NearbyCities[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NearbyCities createFromParcel(Parcel parcel) {
            return new NearbyCities(parcel);
        }
    };
    public List<CityBean> all;
    public CityBean current;
    public List<CityBean> history;
    public List<CityBean> hot;

    @SerializedName("log_pb")
    public com.bytedance.locallife.model.groupon.LogPbBean logPb;
    public List<CityBean> old;
    public List<CityBean> quickAccessList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class CityBean implements Comparable<CityBean>, Parcelable {
        public static final Parcelable.Creator<CityBean> CREATOR = new Parcelable.Creator<CityBean>() { // from class: com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean.1
            @Override // android.os.Parcelable.Creator
            public final CityBean[] newArray(int i) {
                return new CityBean[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CityBean createFromParcel(Parcel parcel) {
                return new CityBean(parcel);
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
        public List<CityBean> districts;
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
        public List<CityBean> subRegion;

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

        public CityBean() {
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

        public CityBean(Parcel parcel) {
            this.name = parcel.readString();
            this.code = parcel.readString();
            this.en = parcel.readString();
        }

        @Override // java.lang.Comparable
        public int compareTo(CityBean cityBean) {
            boolean z = this.isL3;
            if (z && !cityBean.isL3) {
                return 1;
            }
            if ((!z && cityBean.isL3) || TextUtils.isEmpty(this.cnPinyin)) {
                return -1;
            }
            if (TextUtils.isEmpty(cityBean.getCnPinyin())) {
                return 1;
            }
            return this.cnPinyin.compareTo(cityBean.getCnPinyin());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.name);
            parcel.writeString(this.code);
            parcel.writeString(this.en);
        }
    }

    public NearbyCities() {
    }

    public List<CityBean> getAll() {
        return this.all;
    }

    public CityBean getCurrent() {
        return this.current;
    }

    public List<CityBean> getHistory() {
        return this.history;
    }

    public List<CityBean> getHot() {
        return this.hot;
    }

    public com.bytedance.locallife.model.groupon.LogPbBean getLogPb() {
        return this.logPb;
    }

    public List<CityBean> getOld() {
        return this.old;
    }

    public List<CityBean> getQuickAccessList() {
        return this.quickAccessList;
    }

    public void setAll(List<CityBean> list) {
        this.all = list;
    }

    public void setCurrent(CityBean cityBean) {
        this.current = cityBean;
    }

    public void setHot(List<CityBean> list) {
        this.hot = list;
    }

    public void setLogPb(com.bytedance.locallife.model.groupon.LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setOld(List<CityBean> list) {
        this.old = list;
    }

    public void setQuickAccessList(List<CityBean> list) {
        this.quickAccessList = list;
    }

    public NearbyCities(Parcel parcel) {
        this.current = (CityBean) parcel.readParcelable(CityBean.class.getClassLoader());
        Parcelable.Creator<CityBean> creator = CityBean.CREATOR;
        this.all = parcel.createTypedArrayList(creator);
        this.hot = parcel.createTypedArrayList(creator);
        this.old = parcel.createTypedArrayList(creator);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.current, i);
        parcel.writeTypedList(this.all);
        parcel.writeTypedList(this.hot);
        parcel.writeTypedList(this.old);
    }
}
