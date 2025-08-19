package com.ss.ugc.aweme.live;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.live.LiveModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class LiveModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LiveModel> CREATOR = new Parcelable.Creator<LiveModel>() { // from class: X.0FtJ
        @Override // android.os.Parcelable.Creator
        public final LiveModel[] newArray(int i) {
            return new LiveModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(Float.valueOf(parcel.readFloat()));
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new LiveModel(string, string2, string3, z, arrayList, string4, string5, string6, string7, string8, string9, string10, string11, linkedHashMap, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), (User) parcel.readSerializable(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("checksum_salt")
    public String checksumSalt;

    @SerializedName("display_id")
    public String displayId;

    @SerializedName("file_path")
    public String filePath;

    @SerializedName("from_promote_live")
    public int fromPromoteLive;

    @SerializedName("highlight_id")
    public String highlightId;

    @SerializedName("live_author")
    public User liveAuthor;

    @SerializedName("live_id")
    public String liveId;

    @SerializedName("live_shoot_screen_checksum")
    public String liveShootScreenChecksum;

    @SerializedName("live_time")
    public String liveTime;

    @SerializedName("live_type")
    public String liveType;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("public_mission_param")
    public String publicMissionParam;

    @SerializedName("publish_channel")
    public int publishChannel;

    @SerializedName("record_end_time")
    public String recordEndTime;

    @SerializedName("record_start_time")
    public String recordStartTime;

    @SerializedName("self_video")
    public boolean selfVideo;

    @SerializedName("shopping_extras")
    public String shoppingExtras;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_extras")
    public Map<String, String> trackExtras;

    @SerializedName("uid")
    public String uid;

    @SerializedName("video_rotate")
    public int videoRotate;

    @SerializedName("watermark_location")
    public List<Float> watermarkLocation;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.liveType);
        dest.writeString(this.liveId);
        dest.writeString(this.liveTime);
        dest.writeInt(this.selfVideo ? 1 : 0);
        List<Float> list = this.watermarkLocation;
        dest.writeInt(list.size());
        Iterator<Float> it = list.iterator();
        while (it.hasNext()) {
            dest.writeFloat(it.next().floatValue());
        }
        dest.writeString(this.highlightId);
        dest.writeString(this.promotionId);
        dest.writeString(this.recordStartTime);
        dest.writeString(this.recordEndTime);
        dest.writeString(this.anchorId);
        dest.writeString(this.nickname);
        dest.writeString(this.uid);
        dest.writeString(this.displayId);
        Map<String, String> map = this.trackExtras;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeString(this.title);
        dest.writeString(this.filePath);
        dest.writeInt(this.videoRotate);
        dest.writeString(this.publicMissionParam);
        dest.writeString(this.shoppingExtras);
        dest.writeSerializable(this.liveAuthor);
        dest.writeInt(this.fromPromoteLive);
        dest.writeInt(this.publishChannel);
        dest.writeString(this.checksumSalt);
        dest.writeString(this.liveShootScreenChecksum);
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getChecksumSalt() {
        return this.checksumSalt;
    }

    public final String getDisplayId() {
        return this.displayId;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getFromPromoteLive() {
        return this.fromPromoteLive;
    }

    public final String getHighlightId() {
        return this.highlightId;
    }

    public final User getLiveAuthor() {
        return this.liveAuthor;
    }

    public final String getLiveId() {
        return this.liveId;
    }

    public final String getLiveShootScreenChecksum() {
        return this.liveShootScreenChecksum;
    }

    public final String getLiveTime() {
        return this.liveTime;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getPublicMissionParam() {
        return this.publicMissionParam;
    }

    public final int getPublishChannel() {
        return this.publishChannel;
    }

    public final String getRecordEndTime() {
        return this.recordEndTime;
    }

    public final String getRecordStartTime() {
        return this.recordStartTime;
    }

    public final boolean getSelfVideo() {
        return this.selfVideo;
    }

    public final String getShoppingExtras() {
        return this.shoppingExtras;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> getTrackExtras() {
        return this.trackExtras;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getVideoRotate() {
        return this.videoRotate;
    }

    public final List<Float> getWatermarkLocation() {
        return this.watermarkLocation;
    }

    public LiveModel() {
        this("live_record", null, "", false, new ArrayList(), null, null, "", "", "", "", null, "", new LinkedHashMap(), "", null, 0, null, null, null, 0, 0, null, null);
    }

    public final void setChecksumSalt(String str) {
        this.checksumSalt = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFromPromoteLive(int i) {
        this.fromPromoteLive = i;
    }

    public final void setHighlightId(String str) {
        this.highlightId = str;
    }

    public final void setLiveAuthor(User user) {
        this.liveAuthor = user;
    }

    public final void setLiveId(String str) {
        this.liveId = str;
    }

    public final void setLiveShootScreenChecksum(String str) {
        this.liveShootScreenChecksum = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPublicMissionParam(String str) {
        this.publicMissionParam = str;
    }

    public final void setPublishChannel(int i) {
        this.publishChannel = i;
    }

    public final void setSelfVideo(boolean z) {
        this.selfVideo = z;
    }

    public final void setShoppingExtras(String str) {
        this.shoppingExtras = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setVideoRotate(int i) {
        this.videoRotate = i;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorId = str;
    }

    public final void setDisplayId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayId = str;
    }

    public final void setLiveTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveTime = str;
    }

    public final void setLiveType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveType = str;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setRecordEndTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordEndTime = str;
    }

    public final void setRecordStartTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordStartTime = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTrackExtras(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.trackExtras = map;
    }

    public final void setWatermarkLocation(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.watermarkLocation = list;
    }

    public LiveModel(String liveType, String str, String liveTime, boolean z, List<Float> watermarkLocation, String str2, String str3, String recordStartTime, String recordEndTime, String anchorId, String nickname, String str4, String displayId, Map<String, String> trackExtras, String title, String str5, int i, String str6, String str7, User user, int i2, int i3, String str8, String str9) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(liveTime, "liveTime");
        Intrinsics.checkNotNullParameter(watermarkLocation, "watermarkLocation");
        Intrinsics.checkNotNullParameter(recordStartTime, "recordStartTime");
        Intrinsics.checkNotNullParameter(recordEndTime, "recordEndTime");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(displayId, "displayId");
        Intrinsics.checkNotNullParameter(trackExtras, "trackExtras");
        Intrinsics.checkNotNullParameter(title, "title");
        this.liveType = liveType;
        this.liveId = str;
        this.liveTime = liveTime;
        this.selfVideo = z;
        this.watermarkLocation = watermarkLocation;
        this.highlightId = str2;
        this.promotionId = str3;
        this.recordStartTime = recordStartTime;
        this.recordEndTime = recordEndTime;
        this.anchorId = anchorId;
        this.nickname = nickname;
        this.uid = str4;
        this.displayId = displayId;
        this.trackExtras = trackExtras;
        this.title = title;
        this.filePath = str5;
        this.videoRotate = i;
        this.publicMissionParam = str6;
        this.shoppingExtras = str7;
        this.liveAuthor = user;
        this.fromPromoteLive = i2;
        this.publishChannel = i3;
        this.checksumSalt = str8;
        this.liveShootScreenChecksum = str9;
    }
}
