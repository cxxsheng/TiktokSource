package com.ss.android.ugc.aweme.sticker.data;

import X.C09E0;
import X.C445510HSg;
import X.InterfaceC946280ach;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes16.dex */
public class LiveNoticeStruct implements Serializable, Parcelable {

    @SerializedName("appointment_id")
    public long appointmentId;

    @SerializedName("is_show_btn")
    public boolean canSubscribe;

    @SerializedName("draft_cover_url")
    public List<String> draftCoverUrl;

    @SerializedName("draft_event_name")
    public String draftEventName;

    @SerializedName("draft_schema")
    public String draftSchema;
    public transient LiveNoticeStructExtra extra;

    @SerializedName("has_clicked_btn")
    public boolean hasSubscribe;

    @SerializedName("live_start_time")
    public long liveStartTime;
    public long liveStartTimeInMill;

    @SerializedName("promotion_detail")
    public String promotionDetail;

    @SerializedName("promotion_ids")
    public List<Long> promotionIds;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("status")
    public int status;

    @SerializedName("sticker_extra_info")
    public String stickerExtraInfo;

    @SerializedName("type")
    public int type;
    public static final Parcelable.Creator<LiveNoticeStruct> CREATOR = new C445510HSg(LiveNoticeStruct.class);
    public static int TYPE_LIVE_NOTICE_STRUCT_DEFAULT = 0;
    public static int TYPE_LIVE_NOTICE_STRUCT_AVATAR = 1;
    public static final ProtoAdapter<LiveNoticeStruct> ADAPTER = new ProtobufLivePreviewStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.liveStartTime);
        parcel.writeInt(this.status);
        parcel.writeByte(this.canSubscribe ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasSubscribe ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.roomId);
        parcel.writeInt(this.type);
        parcel.writeLong(this.appointmentId);
        parcel.writeList(this.promotionIds);
        parcel.writeString(this.promotionDetail);
        parcel.writeStringList(this.draftCoverUrl);
        parcel.writeString(this.draftSchema);
        parcel.writeString(this.draftEventName);
        parcel.writeLong(this.liveStartTimeInMill);
        parcel.writeString(this.stickerExtraInfo);
    }

    public static class LiveNoticeStructExtra implements Serializable, InterfaceC946280ach {

        @SerializedName("urls")
        public List<String> avatar;

        @SerializedName("background_urls")
        public List<String> background;

        @SerializedName("camera_id")
        public long cameraId;

        @SerializedName("experiment_background_urls")
        public List<String> experimentBackground;

        @SerializedName("extra_params")
        public String extraParams;

        @SerializedName("has_appointment_ticket")
        public boolean hasAppointmentTicket;

        @SerializedName("is_premiere")
        public int isPremiere;

        @SerializedName("is_vs")
        public int isVs;

        @SerializedName("match_id")
        public long matchId;

        @SerializedName("override_live_time")
        public long overrideLiveTime;

        @SerializedName("promotion_anchor_id")
        public String promotionAnchorId;

        @SerializedName("promotion_describe")
        public String promotionDescribe;

        @SerializedName("promotion_is_subscribe")
        public String promotionIsSubscribe;

        @SerializedName("promotion_not_subscribe")
        public String promotionNotSubscribe;

        @SerializedName("promotion_Subscribed_succeed")
        public String promotionSubscribeSucceed;

        @SerializedName("promotion_title")
        public String promotionTitle;

        @SerializedName("show_count_view")
        public int showCountView;

        @SerializedName("stage_id")
        public long stageId;

        @SerializedName("sticker_owner_uid")
        public String stickerOwnerId;

        @SerializedName("sticker_title")
        public String stickerTitle;

        @SerializedName("subscribe_list")
        public List<SubscribeItem> subscribeList;

        @SerializedName("subscribe_total")
        public Long subscribeTotal;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        @SerializedName("type")
        public int type;

        @Override // X.InterfaceC946280ach
        public List<String> getAvatar() {
            return this.avatar;
        }

        public List<String> getBackground() {
            return this.background;
        }

        @Override // X.InterfaceC946280ach
        public long getCameraId() {
            return this.cameraId;
        }

        @Override // X.InterfaceC946280ach
        public List<String> getExperimentBackground() {
            return this.experimentBackground;
        }

        @Override // X.InterfaceC946280ach
        public long getMatchId() {
            return this.matchId;
        }

        @Override // X.InterfaceC946280ach
        public String getPromotionAnchorId() {
            return this.promotionAnchorId;
        }

        @Override // X.InterfaceC946280ach
        public String getPromotionDescribe() {
            return this.promotionDescribe;
        }

        @Override // X.InterfaceC946280ach
        public String getPromotionIsSubscribe() {
            return this.promotionIsSubscribe;
        }

        @Override // X.InterfaceC946280ach
        public String getPromotionNotSubscribe() {
            return this.promotionNotSubscribe;
        }

        @Override // X.InterfaceC946280ach
        public String getPromotionSubscribeSucceed() {
            return this.promotionSubscribeSucceed;
        }

        @Override // X.InterfaceC946280ach
        public String getPromotionTitle() {
            return this.promotionTitle;
        }

        @Override // X.InterfaceC946280ach
        public int getShowCountView() {
            return this.showCountView;
        }

        @Override // X.InterfaceC946280ach
        public long getStageId() {
            return this.stageId;
        }

        @Override // X.InterfaceC946280ach
        public String getStickerOwnerUid() {
            return this.stickerOwnerId;
        }

        @Override // X.InterfaceC946280ach
        public String getStickerTitle() {
            return this.stickerTitle;
        }

        @Override // X.InterfaceC946280ach
        public List<SubscribeItem> getSubscribeList() {
            return this.subscribeList;
        }

        @Override // X.InterfaceC946280ach
        public Long getSubscribeTotal() {
            return this.subscribeTotal;
        }

        @Override // X.InterfaceC946280ach
        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }

        @Override // X.InterfaceC946280ach
        public boolean hasAppointmentTicket() {
            return this.hasAppointmentTicket;
        }

        @Override // X.InterfaceC946280ach
        public int isPremiere() {
            return this.isPremiere;
        }

        @Override // X.InterfaceC946280ach
        public long getOverrideLiveStartTime() {
            return this.overrideLiveTime * 1000;
        }

        @Override // X.InterfaceC946280ach
        public boolean isAvatarStyle() {
            if (this.type == LiveNoticeStruct.TYPE_LIVE_NOTICE_STRUCT_AVATAR) {
                return true;
            }
            return false;
        }

        public LiveNoticeStructExtra cloneNewExtra() {
            LiveNoticeStructExtra liveNoticeStructExtra = new LiveNoticeStructExtra();
            liveNoticeStructExtra.avatar = this.avatar;
            liveNoticeStructExtra.type = this.type;
            liveNoticeStructExtra.title = this.title;
            liveNoticeStructExtra.showCountView = this.showCountView;
            return liveNoticeStructExtra;
        }

        @Override // X.InterfaceC946280ach
        public boolean isVS() {
            HashMap<String, String> logParams = getLogParams();
            if (logParams != null) {
                return ProfileManager.VERSION.equals(logParams.get("is_vs"));
            }
            return false;
        }

        @Override // X.InterfaceC946280ach
        public HashMap<String, String> getLogParams() {
            HashMap<String, String> map = new HashMap<>();
            if (TextUtils.isEmpty(this.extraParams)) {
                return map;
            }
            try {
                return (HashMap) C09E0.LIZ().fromJson(this.extraParams, new TypeToken<HashMap<String, String>>() { // from class: X.08BE
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.dat.liv446", "glp", "java/lang/Exception", ProfileManager.VERSION);
                return map;
            }
        }

        public void setAvatar(List<String> list) {
            this.avatar = list;
        }

        public void setShowCountView(int i) {
            this.showCountView = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public boolean isContentEqual(LiveNoticeStructExtra liveNoticeStructExtra) {
            if (liveNoticeStructExtra != null && this.type != liveNoticeStructExtra.type && !TextUtils.equals(this.title, liveNoticeStructExtra.title) && this.avatar != liveNoticeStructExtra.avatar) {
                return true;
            }
            return false;
        }
    }

    public LiveNoticeStruct() {
    }

    public long getAppointmentId() {
        return this.appointmentId;
    }

    public long getLiveStartTime() {
        return this.liveStartTime;
    }

    public List<Long> getPromotionIds() {
        return this.promotionIds;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public boolean isCanSubscribe() {
        return this.canSubscribe;
    }

    public boolean isHasSubscribe() {
        return this.hasSubscribe;
    }

    public InterfaceC946280ach getExtra() {
        if (this.extra == null && !TextUtils.isEmpty(this.stickerExtraInfo)) {
            try {
                this.extra = (LiveNoticeStructExtra) C09E0.LIZ().fromJson(this.stickerExtraInfo, LiveNoticeStructExtra.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.dat.liv246", "gex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.extra;
    }

    public long getLiveStartTimeInMill() {
        if (getExtra() != null && getExtra().getOverrideLiveStartTime() > 0) {
            return getExtra().getOverrideLiveStartTime();
        }
        return this.liveStartTime * 1000;
    }

    public void setAppointmentId(long j) {
        this.appointmentId = j;
    }

    public void setCanSubscribe(boolean z) {
        this.canSubscribe = z;
    }

    public void setHasSubscribe(boolean z) {
        this.hasSubscribe = z;
    }

    public void setLiveStartTime(long j) {
        this.liveStartTime = j;
    }

    public void setLiveStartTimeInMill(long j) {
        this.liveStartTimeInMill = j;
    }

    public void setPromotionIds(List<Long> list) {
        this.promotionIds = list;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setExtra(LiveNoticeStructExtra liveNoticeStructExtra) {
        if (liveNoticeStructExtra == null) {
            this.stickerExtraInfo = null;
            return;
        }
        if (!liveNoticeStructExtra.isContentEqual(this.extra)) {
            this.extra = liveNoticeStructExtra;
            try {
                this.stickerExtraInfo = C09E0.LIZ().toJson(liveNoticeStructExtra);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.dat.liv246", "seex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public LiveNoticeStruct(Parcel parcel) {
        boolean z;
        this.liveStartTime = parcel.readLong();
        this.status = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canSubscribe = z;
        this.hasSubscribe = parcel.readByte() != 0;
        this.roomId = parcel.readLong();
        this.type = parcel.readInt();
        this.appointmentId = parcel.readLong();
        this.promotionIds = parcel.readArrayList(LiveNoticeStruct.class.getClassLoader());
        this.promotionDetail = parcel.readString();
        this.draftCoverUrl = parcel.createStringArrayList();
        this.draftSchema = parcel.readString();
        this.draftEventName = parcel.readString();
        this.liveStartTimeInMill = parcel.readLong();
        this.stickerExtraInfo = parcel.readString();
    }
}
