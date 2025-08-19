package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C750780TQj;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.edit.LivePublishModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class LivePublishModel implements Serializable, Parcelable {
    public static final C750780TQj CREATOR = new Parcelable.Creator<LivePublishModel>() { // from class: X.0TQj
        @Override // android.os.Parcelable.Creator
        public final LivePublishModel[] newArray(int i) {
            return new LivePublishModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LivePublishModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LivePublishModel(parcel);
        }
    };

    @SerializedName("live_record_anchor_id")
    public String anchorId;

    @SerializedName("live_author")
    public User author;

    @SerializedName("record_end_time")
    public String endTime;

    @SerializedName("file_path")
    @DraftTransMark
    public String filePath;

    @SerializedName("fragment_id")
    public String fragmentId;

    @SerializedName("from_promote_live")
    public int fromPromoteLive;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("public_mission_param")
    public String publicMissionParam;

    @SerializedName("publish_channel")
    public int publishChannel;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("video_rotate")
    public Integer rotate;

    @SerializedName("self_video")
    public Boolean selfVideo;

    @SerializedName("shopping_extras")
    public String shoppingExtras;

    @SerializedName("record_start_time")
    public String startTime;

    @SerializedName("live_time")
    public String time;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_extras")
    public Map<String, String> trackExtras;

    @SerializedName("live_type")
    public String type;

    @SerializedName("live_user_number")
    public String usernumber;

    @SerializedName("watermark_location")
    public Float[] watermarkLocation;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final User getAuthor() {
        return this.author;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final int getFromPromoteLive() {
        return this.fromPromoteLive;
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

    public final String getRoomId() {
        return this.roomId;
    }

    public final Integer getRotate() {
        return this.rotate;
    }

    public final Boolean getSelfVideo() {
        return this.selfVideo;
    }

    public final String getShoppingExtras() {
        return this.shoppingExtras;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> getTrackExtras() {
        return this.trackExtras;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUsernumber() {
        return this.usernumber;
    }

    public final Float[] getWatermarkLocation() {
        return this.watermarkLocation;
    }

    public final boolean isHighlight() {
        return Intrinsics.areEqual(this.type, EnterInfiniBlockUtil.LIVE_HIGHLIGHT);
    }

    public final boolean isLiveDuet() {
        return Intrinsics.areEqual(this.type, "live_duet");
    }

    public final String getTaskId() {
        try {
            return new JSONObject(this.publicMissionParam).optString("task_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.liv468", "gtaid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final boolean isEmptyShoppingExtra() {
        String str = this.shoppingExtras;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.shoppingExtras, "{}")) {
            return false;
        }
        return true;
    }

    public final boolean isRecord() {
        if (!Intrinsics.areEqual(this.type, "live_record") && !Intrinsics.areEqual(this.type, EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
            return false;
        }
        return true;
    }

    public LivePublishModel() {
        this.type = "live_record";
        this.time = "";
        this.selfVideo = Boolean.FALSE;
        this.rotate = 0;
        this.startTime = "";
        this.endTime = "";
        this.anchorId = "";
        this.fragmentId = "";
        this.nickname = "";
        this.usernumber = "";
        this.shoppingExtras = "{}";
        this.title = "";
        this.trackExtras = new HashMap();
        this.publicMissionParam = "";
    }

    public final int getTypeIndex() {
        String str = this.type;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1078782204) {
                if (iHashCode != -804491306) {
                    if (iHashCode == -435027679 && str.equals(EnterInfiniBlockUtil.LIVE_HIGHLIGHT)) {
                        return 2;
                    }
                    return 0;
                }
                if (str.equals(EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
                    return 3;
                }
                return 0;
            }
            if (str.equals("live_record")) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setAuthor(User user) {
        this.author = user;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFragmentId(String str) {
        this.fragmentId = str;
    }

    public final void setFromPromoteLive(int i) {
        this.fromPromoteLive = i;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPublishChannel(int i) {
        this.publishChannel = i;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setRotate(Integer num) {
        this.rotate = num;
    }

    public final void setSelfVideo(Boolean bool) {
        this.selfVideo = bool;
    }

    public final void setShoppingExtras(String str) {
        this.shoppingExtras = str;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setWatermarkLocation(Float[] fArr) {
        this.watermarkLocation = fArr;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setPublicMissionParam(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publicMissionParam = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTrackExtras(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.trackExtras = map;
    }

    public final void setUsernumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.usernumber = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LivePublishModel(Parcel parcel) {
        User user;
        Boolean bool;
        Float[] fArr;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Serializable serializable = parcel.readSerializable();
        if (serializable instanceof User) {
            user = (User) serializable;
        } else {
            user = null;
        }
        this.author = user;
        this.type = parcel.readString();
        this.time = parcel.readString();
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        if (value instanceof Boolean) {
            bool = (Boolean) value;
        } else {
            bool = null;
        }
        this.selfVideo = bool;
        Object value2 = parcel.readValue(Float[].class.getClassLoader());
        if (value2 instanceof Float[]) {
            fArr = (Float[]) value2;
        } else {
            fArr = null;
        }
        this.watermarkLocation = fArr;
        this.roomId = parcel.readString();
        this.filePath = parcel.readString();
        Object value3 = parcel.readValue(Integer.TYPE.getClassLoader());
        this.rotate = value3 instanceof Integer ? (Integer) value3 : null;
        this.startTime = parcel.readString();
        this.endTime = parcel.readString();
        this.anchorId = parcel.readString();
        this.fragmentId = parcel.readString();
        this.shoppingExtras = parcel.readString();
        this.promotionId = parcel.readString();
        parcel.readMap(this.trackExtras, LivePublishModel.class.getClassLoader());
        String string = parcel.readString();
        this.title = string == null ? "" : string;
        String string2 = parcel.readString();
        this.nickname = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.usernumber = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.publicMissionParam = string4 != null ? string4 : "";
        this.publishChannel = parcel.readInt();
        this.fromPromoteLive = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.author);
        parcel.writeString(this.type);
        parcel.writeString(this.time);
        parcel.writeValue(this.selfVideo);
        parcel.writeValue(this.watermarkLocation);
        parcel.writeString(this.roomId);
        parcel.writeString(this.filePath);
        parcel.writeValue(this.rotate);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.fragmentId);
        parcel.writeString(this.shoppingExtras);
        parcel.writeString(this.promotionId);
        parcel.writeMap(this.trackExtras);
        parcel.writeString(this.title);
        parcel.writeString(this.nickname);
        parcel.writeString(this.usernumber);
        parcel.writeString(this.publicMissionParam);
        parcel.writeInt(this.publishChannel);
        parcel.writeInt(this.fromPromoteLive);
    }
}
