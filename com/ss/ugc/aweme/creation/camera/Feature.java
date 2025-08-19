package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.Feature;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class Feature implements Parcelable, Serializable {
    public static final Parcelable.Creator<Feature> CREATOR = new Parcelable.Creator<Feature>() { // from class: X.0Fm1
        @Override // android.os.Parcelable.Creator
        public final Feature[] newArray(int i) {
            return new Feature[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Feature createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            Integer numValueOf5;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf6;
            Integer numValueOf7;
            boolean z3;
            Boolean boolValueOf3;
            boolean z4;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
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
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf5 = null;
            } else {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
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
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf6 = null;
            } else {
                numValueOf6 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf7 = null;
            } else {
                numValueOf7 = Integer.valueOf(parcel.readInt());
            }
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new Feature(numValueOf, boolValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, boolValueOf2, string, string2, string3, string4, numValueOf6, numValueOf7, linkedHashMap, boolValueOf3, boolValueOf4);
        }
    };

    @SerializedName("album_select_state")
    public Integer albumSelectState;

    @SerializedName("album_ui_visible")
    public Boolean albumUiVisible;

    @SerializedName("aweme_duration")
    public Integer awemeDuration;

    @SerializedName("camera_position")
    public Integer cameraPosition;

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("duration")
    public Integer duration;

    @SerializedName("enable_mic_on_start")
    public Boolean enableMicOnStart;

    @SerializedName("from_scrolling")
    public Boolean fromScrolling;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("images_mode_max_count")
    public Integer imagesModeMaxCount;

    @SerializedName("last_group_id")
    public String lastGroupId;

    @SerializedName("music_origin")
    public String musicOrigin;

    @SerializedName("need_refresh_filter_data")
    public Boolean needRefreshFilterData;

    @SerializedName("star_atlas_config")
    public Map<String, String> starAtlasConfig;

    @SerializedName("video_coding")
    public Integer videoCoding;

    @SerializedName("video_download_duration")
    public Integer videoDownloadDuration;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.imagesModeMaxCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.albumUiVisible;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.cameraPosition;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.albumSelectState;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.videoDownloadDuration;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.duration;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        Boolean bool2 = this.enableMicOnStart;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.musicOrigin);
        dest.writeString(this.groupId);
        dest.writeString(this.lastGroupId);
        dest.writeString(this.challengeId);
        Integer num6 = this.videoCoding;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        Integer num7 = this.awemeDuration;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        Map<String, String> map = this.starAtlasConfig;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Boolean bool3 = this.fromScrolling;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.needRefreshFilterData;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Integer getAlbumSelectState() {
        return this.albumSelectState;
    }

    public final Boolean getAlbumUiVisible() {
        return this.albumUiVisible;
    }

    public final Integer getAwemeDuration() {
        return this.awemeDuration;
    }

    public final Integer getCameraPosition() {
        return this.cameraPosition;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Boolean getEnableMicOnStart() {
        return this.enableMicOnStart;
    }

    public final Boolean getFromScrolling() {
        return this.fromScrolling;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Integer getImagesModeMaxCount() {
        return this.imagesModeMaxCount;
    }

    public final String getLastGroupId() {
        return this.lastGroupId;
    }

    public final String getMusicOrigin() {
        return this.musicOrigin;
    }

    public final Boolean getNeedRefreshFilterData() {
        return this.needRefreshFilterData;
    }

    public final Map<String, String> getStarAtlasConfig() {
        return this.starAtlasConfig;
    }

    public final Integer getVideoCoding() {
        return this.videoCoding;
    }

    public final Integer getVideoDownloadDuration() {
        return this.videoDownloadDuration;
    }

    public Feature() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null);
    }

    public final void setAlbumSelectState(Integer num) {
        this.albumSelectState = num;
    }

    public final void setAlbumUiVisible(Boolean bool) {
        this.albumUiVisible = bool;
    }

    public final void setAwemeDuration(Integer num) {
        this.awemeDuration = num;
    }

    public final void setCameraPosition(Integer num) {
        this.cameraPosition = num;
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setEnableMicOnStart(Boolean bool) {
        this.enableMicOnStart = bool;
    }

    public final void setFromScrolling(Boolean bool) {
        this.fromScrolling = bool;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setImagesModeMaxCount(Integer num) {
        this.imagesModeMaxCount = num;
    }

    public final void setLastGroupId(String str) {
        this.lastGroupId = str;
    }

    public final void setMusicOrigin(String str) {
        this.musicOrigin = str;
    }

    public final void setNeedRefreshFilterData(Boolean bool) {
        this.needRefreshFilterData = bool;
    }

    public final void setVideoCoding(Integer num) {
        this.videoCoding = num;
    }

    public final void setVideoDownloadDuration(Integer num) {
        this.videoDownloadDuration = num;
    }

    public final void setStarAtlasConfig(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.starAtlasConfig = map;
    }

    public Feature(Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool2, String str, String str2, String str3, String str4, Integer num6, Integer num7, Map<String, String> starAtlasConfig, Boolean bool3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(starAtlasConfig, "starAtlasConfig");
        this.imagesModeMaxCount = num;
        this.albumUiVisible = bool;
        this.cameraPosition = num2;
        this.albumSelectState = num3;
        this.videoDownloadDuration = num4;
        this.duration = num5;
        this.enableMicOnStart = bool2;
        this.musicOrigin = str;
        this.groupId = str2;
        this.lastGroupId = str3;
        this.challengeId = str4;
        this.videoCoding = num6;
        this.awemeDuration = num7;
        this.starAtlasConfig = starAtlasConfig;
        this.fromScrolling = bool3;
        this.needRefreshFilterData = bool4;
    }
}
