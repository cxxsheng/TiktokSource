package com.bytedance.bdlocation.network.model;

import com.bytedance.bdlocation.entity.GeoPoiEntity;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes32.dex */
public class Place {

    @SerializedName("AddressLines")
    public List<String> addressLines;

    @SerializedName("AdminArea")
    public String adminArea;

    @SerializedName("AreasOfInterest")
    public List<String> areasOfInterest;

    @SerializedName("FeatureCode")
    public String featureCode;

    @SerializedName("aoi")
    public List<GeoPoiEntity> geoAoiList;

    @SerializedName("FormattedAddress")
    public String geoFormattedAddress;

    @SerializedName("GeoNameID")
    public String geoNameID;

    @SerializedName("poi")
    public List<GeoPoiEntity> geoPoiList;

    @SerializedName("Locality")
    public String locality;

    @SerializedName("Name")
    public String name;

    @SerializedName("PostalCode")
    public String postalCode;

    @SerializedName("SubAdminArea")
    public String subAdminArea;

    @SerializedName("SubLocality")
    public String subLocality;

    @SerializedName("SubThoroughfare")
    public String subThoroughfare;

    @SerializedName("TimeZone")
    public String timeZone;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Place{addressLines=");
        sb.append(this.addressLines);
        sb.append(", adminArea='");
        sb.append(this.adminArea);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", areasOfInterest='");
        sb.append(this.areasOfInterest);
        sb.append('\'');
        sb.append(", subAdminArea='");
        sb.append(this.subAdminArea);
        sb.append('\'');
        sb.append(", locality='");
        sb.append(this.locality);
        sb.append('\'');
        sb.append(", subLocality='");
        sb.append(this.subLocality);
        sb.append('\'');
        sb.append(", subThoroughfare='");
        sb.append(this.subThoroughfare);
        sb.append('\'');
        sb.append(", postalCode='");
        sb.append(this.postalCode);
        sb.append('\'');
        sb.append(", featureCode='");
        sb.append(this.featureCode);
        sb.append('\'');
        sb.append(", geoNameID='");
        sb.append(this.geoNameID);
        sb.append('\'');
        sb.append(", timeZone='");
        sb.append(this.timeZone);
        sb.append('\'');
        sb.append(", geoAoiList='");
        sb.append(this.geoAoiList);
        sb.append('\'');
        sb.append(", geoPoiList='");
        sb.append(this.geoPoiList);
        sb.append('\'');
        sb.append(", geoFormattedAddress='");
        sb.append(this.geoFormattedAddress);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
