package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class CreativeRecommendMobModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreativeRecommendMobModel> CREATOR = new Parcelable.Creator<CreativeRecommendMobModel>() { // from class: X.0GOB
        @Override // android.os.Parcelable.Creator
        public final CreativeRecommendMobModel[] newArray(int i) {
            return new CreativeRecommendMobModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreativeRecommendMobModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreativeRecommendMobModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (CreativeRecommendEffectMobModel) parcel.readParcelable(CreativeRecommendMobModel.class.getClassLoader()));
        }
    };

    @SerializedName("effect_recommend_model")
    public CreativeRecommendEffectMobModel effectRecommendModel;

    @SerializedName("last_play_gid")
    public String lastPlayGid;

    @SerializedName("lastpage_name")
    public String lastpageName;

    @SerializedName("lastpage_play_author_id")
    public String lastpagePlayAuthorId;

    @SerializedName("lastpage_play_gid")
    public String lastpagePlayGid;

    @SerializedName("lastpage_play_hashtag_names")
    public String lastpagePlayHashtagNames;

    @SerializedName("lastpage_play_music_id")
    public String lastpagePlayMusicId;

    @SerializedName("lastpage_play_prop_ids")
    public String lastpagePlayPropIds;

    @SerializedName("prepage_name")
    public String prepageName;

    @SerializedName("prepage_play_gid")
    public String prepagePlayGid;

    @SerializedName("root_gid")
    public String rootGid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.lastPlayGid);
        dest.writeString(this.lastpagePlayGid);
        dest.writeString(this.prepagePlayGid);
        dest.writeString(this.lastpageName);
        dest.writeString(this.prepageName);
        dest.writeString(this.rootGid);
        dest.writeString(this.lastpagePlayAuthorId);
        dest.writeString(this.lastpagePlayHashtagNames);
        dest.writeString(this.lastpagePlayMusicId);
        dest.writeString(this.lastpagePlayPropIds);
        dest.writeParcelable(this.effectRecommendModel, i);
    }

    public final CreativeRecommendEffectMobModel getEffectRecommendModel() {
        return this.effectRecommendModel;
    }

    public final String getLastPlayGid() {
        return this.lastPlayGid;
    }

    public final String getLastpageName() {
        return this.lastpageName;
    }

    public final String getLastpagePlayAuthorId() {
        return this.lastpagePlayAuthorId;
    }

    public final String getLastpagePlayGid() {
        return this.lastpagePlayGid;
    }

    public final String getLastpagePlayHashtagNames() {
        return this.lastpagePlayHashtagNames;
    }

    public final String getLastpagePlayMusicId() {
        return this.lastpagePlayMusicId;
    }

    public final String getLastpagePlayPropIds() {
        return this.lastpagePlayPropIds;
    }

    public final String getPrepageName() {
        return this.prepageName;
    }

    public final String getPrepagePlayGid() {
        return this.prepagePlayGid;
    }

    public final String getRootGid() {
        return this.rootGid;
    }

    public CreativeRecommendMobModel() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setEffectRecommendModel(CreativeRecommendEffectMobModel creativeRecommendEffectMobModel) {
        this.effectRecommendModel = creativeRecommendEffectMobModel;
    }

    public final void setLastPlayGid(String str) {
        this.lastPlayGid = str;
    }

    public final void setLastpageName(String str) {
        this.lastpageName = str;
    }

    public final void setLastpagePlayAuthorId(String str) {
        this.lastpagePlayAuthorId = str;
    }

    public final void setLastpagePlayGid(String str) {
        this.lastpagePlayGid = str;
    }

    public final void setLastpagePlayHashtagNames(String str) {
        this.lastpagePlayHashtagNames = str;
    }

    public final void setLastpagePlayMusicId(String str) {
        this.lastpagePlayMusicId = str;
    }

    public final void setLastpagePlayPropIds(String str) {
        this.lastpagePlayPropIds = str;
    }

    public final void setPrepageName(String str) {
        this.prepageName = str;
    }

    public final void setPrepagePlayGid(String str) {
        this.prepagePlayGid = str;
    }

    public final void setRootGid(String str) {
        this.rootGid = str;
    }

    public CreativeRecommendMobModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel) {
        this.lastPlayGid = str;
        this.lastpagePlayGid = str2;
        this.prepagePlayGid = str3;
        this.lastpageName = str4;
        this.prepageName = str5;
        this.rootGid = str6;
        this.lastpagePlayAuthorId = str7;
        this.lastpagePlayHashtagNames = str8;
        this.lastpagePlayMusicId = str9;
        this.lastpagePlayPropIds = str10;
        this.effectRecommendModel = creativeRecommendEffectMobModel;
    }
}
