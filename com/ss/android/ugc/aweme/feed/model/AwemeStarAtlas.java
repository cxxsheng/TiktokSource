package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.ugc.aweme.StarAtlasLiveInfoForBarStruct;
import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AwemeStarAtlas implements Serializable, Parcelable {

    @SerializedName("click_track_url_list")
    public List<String> clickTrackUrlList;

    @SerializedName("live_attract_info")
    public StarAtlasLiveInfoForBarStruct liveAttractInfo;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("review_status")
    public int reviewStatus;

    @SerializedName("link_info")
    public StarAtlasLink starAtlasLink;

    @SerializedName("track_url_list")
    public List<String> trackUrlList;
    public static final Parcelable.Creator<AwemeStarAtlas> CREATOR = new C445510HSg(AwemeStarAtlas.class);
    public static final ProtoAdapter<AwemeStarAtlas> ADAPTER = new ProtobufAwemeStarAtlasStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.reviewStatus);
        parcel.writeParcelable(this.starAtlasLink, i);
        parcel.writeString(this.logExtra);
        parcel.writeParcelable(this.liveAttractInfo, i);
        parcel.writeStringList(this.clickTrackUrlList);
        parcel.writeStringList(this.trackUrlList);
    }

    public AwemeStarAtlas() {
    }

    public StarAtlasLiveInfoForBarStruct getLiveAttractInfo() {
        return this.liveAttractInfo;
    }

    public int getReviewStatus() {
        return this.reviewStatus;
    }

    public StarAtlasLink getStarAtlasLink() {
        return this.starAtlasLink;
    }

    public String getStarAtlasLogExtra() {
        return this.logExtra;
    }

    public boolean isDyStar() {
        if (TextUtils.isEmpty(this.logExtra)) {
            return false;
        }
        try {
            return new JSONObject(this.logExtra).optBoolean("is_star", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe92", "isdysta11", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public void setLiveAttractInfo(StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct) {
        this.liveAttractInfo = starAtlasLiveInfoForBarStruct;
    }

    public void setReviewStatus(int i) {
        this.reviewStatus = i;
    }

    public void setStarAtlasLink(StarAtlasLink starAtlasLink) {
        this.starAtlasLink = starAtlasLink;
    }

    public void setStarAtlasLogExtra(String str) {
        this.logExtra = str;
    }

    public AwemeStarAtlas(Parcel parcel) {
        this.reviewStatus = parcel.readInt();
        this.starAtlasLink = (StarAtlasLink) parcel.readParcelable(StarAtlasLink.class.getClassLoader());
        this.logExtra = parcel.readString();
        this.liveAttractInfo = (StarAtlasLiveInfoForBarStruct) parcel.readParcelable(StarAtlasLiveInfoForBarStruct.class.getClassLoader());
        this.clickTrackUrlList = parcel.createStringArrayList();
        this.trackUrlList = parcel.createStringArrayList();
    }
}
