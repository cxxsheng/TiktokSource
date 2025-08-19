package com.ss.android.ugc.aweme.poi.anchor.settings;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoPredownloadGeckoConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoPredownloadGeckoConfig> CREATOR = new C445510HSg(VideoPredownloadGeckoConfig.class);

    @SerializedName("app_launch_schema_list")
    public final List<String> appLaunchSchemaList;

    @SerializedName("poi_combo_anchor_show")
    public final List<String> poiComboAnchorShow;

    @SerializedName("video_publish_general")
    public final List<String> videoPublishGeneral;

    @SerializedName("video_publish_non_ugc")
    public final List<String> videoPublishNonUgc;

    public final VideoPredownloadGeckoConfig copy(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        return new VideoPredownloadGeckoConfig(list, list2, list3, list4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPredownloadGeckoConfig)) {
            return false;
        }
        VideoPredownloadGeckoConfig videoPredownloadGeckoConfig = (VideoPredownloadGeckoConfig) obj;
        return Intrinsics.areEqual(this.videoPublishGeneral, videoPredownloadGeckoConfig.videoPublishGeneral) && Intrinsics.areEqual(this.videoPublishNonUgc, videoPredownloadGeckoConfig.videoPublishNonUgc) && Intrinsics.areEqual(this.poiComboAnchorShow, videoPredownloadGeckoConfig.poiComboAnchorShow) && Intrinsics.areEqual(this.appLaunchSchemaList, videoPredownloadGeckoConfig.appLaunchSchemaList);
    }

    public int hashCode() {
        List<String> list = this.videoPublishGeneral;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.videoPublishNonUgc;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.poiComboAnchorShow;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.appLaunchSchemaList;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPredownloadGeckoConfig(videoPublishGeneral=");
        sb.append(this.videoPublishGeneral);
        sb.append(", videoPublishNonUgc=");
        sb.append(this.videoPublishNonUgc);
        sb.append(", poiComboAnchorShow=");
        sb.append(this.poiComboAnchorShow);
        sb.append(", appLaunchSchemaList=");
        sb.append(this.appLaunchSchemaList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.videoPublishGeneral);
        parcel.writeStringList(this.videoPublishNonUgc);
        parcel.writeStringList(this.poiComboAnchorShow);
        parcel.writeStringList(this.appLaunchSchemaList);
    }

    public final List<String> getAppLaunchSchemaList() {
        return this.appLaunchSchemaList;
    }

    public final List<String> getPoiComboAnchorShow() {
        return this.poiComboAnchorShow;
    }

    public final List<String> getVideoPublishGeneral() {
        return this.videoPublishGeneral;
    }

    public final List<String> getVideoPublishNonUgc() {
        return this.videoPublishNonUgc;
    }

    public VideoPredownloadGeckoConfig() {
        this(null, null, null, null);
    }

    public VideoPredownloadGeckoConfig(Parcel parcel) {
        this(null, null, null, null);
        this.videoPublishGeneral = parcel.createStringArrayList();
        this.videoPublishNonUgc = parcel.createStringArrayList();
        this.poiComboAnchorShow = parcel.createStringArrayList();
        this.appLaunchSchemaList = parcel.createStringArrayList();
    }

    public VideoPredownloadGeckoConfig(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.videoPublishGeneral = list;
        this.videoPublishNonUgc = list2;
        this.poiComboAnchorShow = list3;
        this.appLaunchSchemaList = list4;
    }
}
