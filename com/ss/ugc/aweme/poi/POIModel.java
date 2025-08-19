package com.ss.ugc.aweme.poi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class POIModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<POIModel> CREATOR = new Parcelable.Creator<POIModel>() { // from class: X.0Fly
        @Override // android.os.Parcelable.Creator
        public final POIModel[] newArray(int i) {
            return new POIModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final POIModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Double dValueOf;
            Double dValueOf2;
            Long lValueOf2;
            Integer numValueOf;
            Long lValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                dValueOf2 = null;
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            long j = parcel.readLong();
            String string16 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            String string17 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string18 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            int i5 = parcel.readInt();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                linkedHashMap3.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            return new POIModel(string, string2, string3, string4, string5, string6, lValueOf, string7, string8, string9, dValueOf, dValueOf2, string10, string11, string12, string13, string14, string15, j, string16, lValueOf2, string17, numValueOf, string18, linkedHashMap, linkedHashMap2, linkedHashMap3, lValueOf3, parcel.readString());
        }
    };

    @SerializedName("activity_id")
    public Long activityId;

    @SerializedName("activity_title")
    public String activityTitle;

    @SerializedName("album_with_camera")
    public String albumWithCamera;

    @SerializedName("disable_sync")
    public Long disableSync;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("poi_address")
    public String poiAddress;

    @SerializedName("poi_backend_type")
    public String poiBackendType;

    @SerializedName("poi_content_extra")
    public String poiContentExtra;

    @SerializedName("poi_cps_info")
    public String poiCpsInfo;

    @SerializedName("poi_data")
    public String poiData;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_indirect")
    public String poiIndirect;

    @SerializedName("poi_latitude")
    public Double poiLatitude;

    @SerializedName("poi_list_info")
    public String poiListInfo;

    @SerializedName("poi_longitude")
    public Double poiLongitude;

    @SerializedName("poi_rating_desc")
    public String poiRatingDesc;

    @SerializedName("poi_rating_grade")
    public Long poiRatingGrade;

    @SerializedName("poi_rating_id")
    public String poiRatingId;

    @SerializedName("poi_select_params")
    public Map<String, String> poiSelectParams;

    @SerializedName("poi_tab_id")
    public long poiTabId;

    @SerializedName("poi_tag")
    public String poiTag;

    @SerializedName("poi_video_type")
    public Integer poiVideoType;

    @SerializedName("publish_params")
    public Map<String, String> publishParams;

    @SerializedName("save_location")
    public String saveLocation;

    @SerializedName("search_region_type")
    public String searchRegionType;

    @SerializedName("select_poi_id")
    public String selectPoiId;

    @SerializedName("select_poi_name")
    public String selectPoiName;

    @SerializedName("source_poi_id")
    public String sourcePoiId;

    @SerializedName("source_poi_name")
    public String sourcePoiName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sourcePoiId);
        dest.writeString(this.sourcePoiName);
        dest.writeString(this.selectPoiId);
        dest.writeString(this.selectPoiName);
        dest.writeString(this.poiRatingId);
        dest.writeString(this.poiRatingDesc);
        Long l = this.activityId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.activityTitle);
        dest.writeString(this.poiTag);
        dest.writeString(this.poiIndirect);
        Double d = this.poiLatitude;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.poiLongitude;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeString(this.saveLocation);
        dest.writeString(this.poiData);
        dest.writeString(this.poiId);
        dest.writeString(this.poiBackendType);
        dest.writeString(this.poiAddress);
        dest.writeString(this.poiCpsInfo);
        dest.writeLong(this.poiTabId);
        dest.writeString(this.poiContentExtra);
        Long l2 = this.poiRatingGrade;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.poiListInfo);
        Integer num = this.poiVideoType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.searchRegionType);
        Map<String, String> map = this.extra;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Map<String, String> map2 = this.publishParams;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        Map<String, String> map3 = this.poiSelectParams;
        dest.writeInt(map3.size());
        for (Map.Entry<String, String> entry3 : map3.entrySet()) {
            dest.writeString(entry3.getKey());
            dest.writeString(entry3.getValue());
        }
        Long l3 = this.disableSync;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        dest.writeString(this.albumWithCamera);
    }

    public final Long getActivityId() {
        return this.activityId;
    }

    public final String getActivityTitle() {
        return this.activityTitle;
    }

    public final String getAlbumWithCamera() {
        return this.albumWithCamera;
    }

    public final Long getDisableSync() {
        return this.disableSync;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getPoiAddress() {
        return this.poiAddress;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiContentExtra() {
        return this.poiContentExtra;
    }

    public final String getPoiCpsInfo() {
        return this.poiCpsInfo;
    }

    public final String getPoiData() {
        return this.poiData;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiIndirect() {
        return this.poiIndirect;
    }

    public final Double getPoiLatitude() {
        return this.poiLatitude;
    }

    public final String getPoiListInfo() {
        return this.poiListInfo;
    }

    public final Double getPoiLongitude() {
        return this.poiLongitude;
    }

    public final String getPoiRatingDesc() {
        return this.poiRatingDesc;
    }

    public final Long getPoiRatingGrade() {
        return this.poiRatingGrade;
    }

    public final String getPoiRatingId() {
        return this.poiRatingId;
    }

    public final Map<String, String> getPoiSelectParams() {
        return this.poiSelectParams;
    }

    public final long getPoiTabId() {
        return this.poiTabId;
    }

    public final String getPoiTag() {
        return this.poiTag;
    }

    public final Integer getPoiVideoType() {
        return this.poiVideoType;
    }

    public final Map<String, String> getPublishParams() {
        return this.publishParams;
    }

    public final String getSaveLocation() {
        return this.saveLocation;
    }

    public final String getSearchRegionType() {
        return this.searchRegionType;
    }

    public final String getSelectPoiId() {
        return this.selectPoiId;
    }

    public final String getSelectPoiName() {
        return this.selectPoiName;
    }

    public final String getSourcePoiId() {
        return this.sourcePoiId;
    }

    public final String getSourcePoiName() {
        return this.sourcePoiName;
    }

    public POIModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
    }

    public final void setActivityId(Long l) {
        this.activityId = l;
    }

    public final void setActivityTitle(String str) {
        this.activityTitle = str;
    }

    public final void setAlbumWithCamera(String str) {
        this.albumWithCamera = str;
    }

    public final void setDisableSync(Long l) {
        this.disableSync = l;
    }

    public final void setPoiAddress(String str) {
        this.poiAddress = str;
    }

    public final void setPoiBackendType(String str) {
        this.poiBackendType = str;
    }

    public final void setPoiContentExtra(String str) {
        this.poiContentExtra = str;
    }

    public final void setPoiCpsInfo(String str) {
        this.poiCpsInfo = str;
    }

    public final void setPoiData(String str) {
        this.poiData = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiIndirect(String str) {
        this.poiIndirect = str;
    }

    public final void setPoiLatitude(Double d) {
        this.poiLatitude = d;
    }

    public final void setPoiListInfo(String str) {
        this.poiListInfo = str;
    }

    public final void setPoiLongitude(Double d) {
        this.poiLongitude = d;
    }

    public final void setPoiRatingDesc(String str) {
        this.poiRatingDesc = str;
    }

    public final void setPoiRatingGrade(Long l) {
        this.poiRatingGrade = l;
    }

    public final void setPoiRatingId(String str) {
        this.poiRatingId = str;
    }

    public final void setPoiTabId(long j) {
        this.poiTabId = j;
    }

    public final void setPoiTag(String str) {
        this.poiTag = str;
    }

    public final void setPoiVideoType(Integer num) {
        this.poiVideoType = num;
    }

    public final void setSaveLocation(String str) {
        this.saveLocation = str;
    }

    public final void setSearchRegionType(String str) {
        this.searchRegionType = str;
    }

    public final void setSelectPoiId(String str) {
        this.selectPoiId = str;
    }

    public final void setSelectPoiName(String str) {
        this.selectPoiName = str;
    }

    public final void setSourcePoiId(String str) {
        this.sourcePoiId = str;
    }

    public final void setSourcePoiName(String str) {
        this.sourcePoiName = str;
    }

    public final void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public final void setPoiSelectParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.poiSelectParams = map;
    }

    public final void setPublishParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.publishParams = map;
    }

    public POIModel(String str, String str2, String str3, String str4, String str5, String str6, Long l, String str7, String str8, String str9, Double d, Double d2, String str10, String str11, String str12, String str13, String str14, String str15, long j, String str16, Long l2, String str17, Integer num, String str18, Map<String, String> extra, Map<String, String> publishParams, Map<String, String> poiSelectParams, Long l3, String str19) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(publishParams, "publishParams");
        Intrinsics.checkNotNullParameter(poiSelectParams, "poiSelectParams");
        this.sourcePoiId = str;
        this.sourcePoiName = str2;
        this.selectPoiId = str3;
        this.selectPoiName = str4;
        this.poiRatingId = str5;
        this.poiRatingDesc = str6;
        this.activityId = l;
        this.activityTitle = str7;
        this.poiTag = str8;
        this.poiIndirect = str9;
        this.poiLatitude = d;
        this.poiLongitude = d2;
        this.saveLocation = str10;
        this.poiData = str11;
        this.poiId = str12;
        this.poiBackendType = str13;
        this.poiAddress = str14;
        this.poiCpsInfo = str15;
        this.poiTabId = j;
        this.poiContentExtra = str16;
        this.poiRatingGrade = l2;
        this.poiListInfo = str17;
        this.poiVideoType = num;
        this.searchRegionType = str18;
        this.extra = extra;
        this.publishParams = publishParams;
        this.poiSelectParams = poiSelectParams;
        this.disableSync = l3;
        this.albumWithCamera = str19;
    }
}
