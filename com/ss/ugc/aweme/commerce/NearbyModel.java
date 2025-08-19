package com.ss.ugc.aweme.commerce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.commerce.NearbyModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class NearbyModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<NearbyModel> CREATOR = new Parcelable.Creator<NearbyModel>() { // from class: X.0Fmi
        @Override // android.os.Parcelable.Creator
        public final NearbyModel[] newArray(int i) {
            return new NearbyModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NearbyModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Integer numValueOf;
            Integer numValueOf2;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf3 = Boolean.valueOf(z4);
            }
            return new NearbyModel(string, boolValueOf, string2, string3, string4, boolValueOf2, z3, numValueOf, numValueOf2, linkedHashMap, boolValueOf3, parcel.readString());
        }
    };

    @SerializedName("default_circle_id")
    public String defaultCircleId;

    @SerializedName("distributed_in_nearby_feed")
    public Boolean distributedInNearbyFeed;

    @SerializedName("douyin_circle_id")
    public String douyinCircleId;

    @SerializedName("douyin_circle_moc_params")
    public Map<String, String> douyinCircleMocParams;

    @SerializedName("douyin_circle_name")
    public String douyinCircleName;

    @SerializedName("douyin_circle_publish_type")
    public Integer douyinCirclePublishType;

    @SerializedName("douyin_nearby_publish_mode")
    public Integer douyinNearbyPublishMode;

    @SerializedName("is_TC_21_video_landing_nearby")
    public boolean isTc21VideoLandingNearby;

    @SerializedName("nearby_publish_desc")
    public String nearbyPublishDesc;

    @SerializedName("nearby_publish_input_guide")
    public String nearbyPublishInputGuide;

    @SerializedName("poi_footprint_video")
    public Boolean poiFootprintVideo;

    @SerializedName("sync_to_nearby_feed")
    public Boolean syncToNearbyFeed;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.nearbyPublishInputGuide);
        Boolean bool = this.distributedInNearbyFeed;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.defaultCircleId);
        dest.writeString(this.douyinCircleId);
        dest.writeString(this.douyinCircleName);
        Boolean bool2 = this.syncToNearbyFeed;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isTc21VideoLandingNearby ? 1 : 0);
        Integer num = this.douyinNearbyPublishMode;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.douyinCirclePublishType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Map<String, String> map = this.douyinCircleMocParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Boolean bool3 = this.poiFootprintVideo;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.nearbyPublishDesc);
    }

    public final String getDefaultCircleId() {
        return this.defaultCircleId;
    }

    public final Boolean getDistributedInNearbyFeed() {
        return this.distributedInNearbyFeed;
    }

    public final String getDouyinCircleId() {
        return this.douyinCircleId;
    }

    public final Map<String, String> getDouyinCircleMocParams() {
        return this.douyinCircleMocParams;
    }

    public final String getDouyinCircleName() {
        return this.douyinCircleName;
    }

    public final Integer getDouyinCirclePublishType() {
        return this.douyinCirclePublishType;
    }

    public final Integer getDouyinNearbyPublishMode() {
        return this.douyinNearbyPublishMode;
    }

    public final String getNearbyPublishDesc() {
        return this.nearbyPublishDesc;
    }

    public final String getNearbyPublishInputGuide() {
        return this.nearbyPublishInputGuide;
    }

    public final Boolean getPoiFootprintVideo() {
        return this.poiFootprintVideo;
    }

    public final Boolean getSyncToNearbyFeed() {
        return this.syncToNearbyFeed;
    }

    public final boolean isTc21VideoLandingNearby() {
        return this.isTc21VideoLandingNearby;
    }

    public NearbyModel() {
        this(null, null, null, null, null, null, false, null, null, new LinkedHashMap(), null, null);
    }

    public final void setDefaultCircleId(String str) {
        this.defaultCircleId = str;
    }

    public final void setDistributedInNearbyFeed(Boolean bool) {
        this.distributedInNearbyFeed = bool;
    }

    public final void setDouyinCircleId(String str) {
        this.douyinCircleId = str;
    }

    public final void setDouyinCircleName(String str) {
        this.douyinCircleName = str;
    }

    public final void setDouyinCirclePublishType(Integer num) {
        this.douyinCirclePublishType = num;
    }

    public final void setDouyinNearbyPublishMode(Integer num) {
        this.douyinNearbyPublishMode = num;
    }

    public final void setNearbyPublishDesc(String str) {
        this.nearbyPublishDesc = str;
    }

    public final void setNearbyPublishInputGuide(String str) {
        this.nearbyPublishInputGuide = str;
    }

    public final void setPoiFootprintVideo(Boolean bool) {
        this.poiFootprintVideo = bool;
    }

    public final void setSyncToNearbyFeed(Boolean bool) {
        this.syncToNearbyFeed = bool;
    }

    public final void setTc21VideoLandingNearby(boolean z) {
        this.isTc21VideoLandingNearby = z;
    }

    public final void setDouyinCircleMocParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.douyinCircleMocParams = map;
    }

    public NearbyModel(String str, Boolean bool, String str2, String str3, String str4, Boolean bool2, boolean z, Integer num, Integer num2, Map<String, String> douyinCircleMocParams, Boolean bool3, String str5) {
        Intrinsics.checkNotNullParameter(douyinCircleMocParams, "douyinCircleMocParams");
        this.nearbyPublishInputGuide = str;
        this.distributedInNearbyFeed = bool;
        this.defaultCircleId = str2;
        this.douyinCircleId = str3;
        this.douyinCircleName = str4;
        this.syncToNearbyFeed = bool2;
        this.isTc21VideoLandingNearby = z;
        this.douyinNearbyPublishMode = num;
        this.douyinCirclePublishType = num2;
        this.douyinCircleMocParams = douyinCircleMocParams;
        this.poiFootprintVideo = bool3;
        this.nearbyPublishDesc = str5;
    }
}
