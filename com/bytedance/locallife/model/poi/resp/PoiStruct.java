package com.bytedance.locallife.model.poi.resp;

import android.text.TextUtils;
import com.bytedance.locallife.common.adapter.StringJsonAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiStruct implements Serializable {

    @SerializedName("address_info")
    public Address address;

    @SerializedName("anchor_post_ext")
    public AnchorPostExtra anchorPostExtra;

    @SerializedName("coin_label")
    public PoiCoinLabel coinLabel;

    @SerializedName("collect_stat")
    public int collectStatus;

    @SerializedName("poi_backend_type")
    public PoiBackendType poiBackendType;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("ext_json")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public PoiExtJsonStruct poiJsonStruct;

    @SerializedName("poi_latitude")
    public Double poiLatitude;

    @SerializedName("poi_longitude")
    public Double poiLongitude;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("type_code")
    public String typeCode;

    public Address getAddress() {
        return this.address;
    }

    public int getCollectStatus() {
        return this.collectStatus;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public String getPoiLatitude() {
        return String.valueOf(this.poiLatitude);
    }

    public String getPoiLongitude() {
        return String.valueOf(this.poiLongitude);
    }

    public String getBackendTypeCode() {
        PoiBackendType poiBackendType = this.poiBackendType;
        if (poiBackendType != null) {
            return poiBackendType.getCode();
        }
        return "";
    }

    public String getAddressStr() {
        Address address = this.address;
        if (address == null) {
            return this.poiName;
        }
        if (TextUtils.isEmpty(address.simpleAddr)) {
            return this.poiName;
        }
        return this.address.simpleAddr;
    }

    public String getCityCode() {
        Address address = this.address;
        if (address == null || TextUtils.isEmpty(address.getCityCode())) {
            return null;
        }
        return this.address.getCityCode();
    }

    public void setBackendType(PoiBackendType poiBackendType) {
        this.poiBackendType = poiBackendType;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }
}
