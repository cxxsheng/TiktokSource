package com.ss.android.ugc.aweme.music.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.TaskAnchorInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public class MusicChallenge implements Serializable, Parcelable, IStickerChallenge {
    public static final Parcelable.Creator<MusicChallenge> CREATOR = new Parcelable.Creator<MusicChallenge>() { // from class: com.ss.android.ugc.aweme.music.model.MusicChallenge.1
        @Override // android.os.Parcelable.Creator
        public final MusicChallenge[] newArray(int i) {
            return new MusicChallenge[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicChallenge createFromParcel(Parcel parcel) {
            return new MusicChallenge(parcel);
        }
    };

    @SerializedName("anchor")
    public TaskAnchorInfo anchor;

    @SerializedName("cha_name")
    public String challengeName;

    @SerializedName("cid")
    public String cid;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("is_commerce")
    public boolean isCommerce;

    @SerializedName("is_status")
    public Boolean mStatus;

    @SerializedName("mentioned_users")
    public List<AVTaskMentionedUser> mentionedUsers;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("mv_id")
    public String mvId;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("tag")
    public int tag;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("type")
    public int type;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("view_count")
    public long viewCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaskAnchorInfo getAnchor() {
        return this.anchor;
    }

    public String getChallengeName() {
        return this.challengeName;
    }

    public String getCid() {
        return this.cid;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<AVTaskMentionedUser> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getMvId() {
        return this.mvId;
    }

    public Boolean getStatus() {
        return this.mStatus;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public boolean isCommerce() {
        return this.isCommerce;
    }

    public MusicChallenge() {
        this.viewCount = -1L;
        this.mStatus = Boolean.FALSE;
    }

    public long getDisplayCount() {
        long viewCount = getViewCount();
        if (viewCount < 0) {
            return getUserCount();
        }
        return viewCount;
    }

    public int hashCode() {
        String str = this.cid;
        if (str != null) {
            return str.hashCode();
        }
        String str2 = this.challengeName;
        if (str2 != null) {
            return str2.hashCode();
        }
        return super.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof MusicChallenge) {
            MusicChallenge musicChallenge = (MusicChallenge) obj;
            if (TextUtils.equals(musicChallenge.cid, this.cid) && TextUtils.equals(musicChallenge.challengeName, this.challengeName)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isNew(String str) {
        if (TextUtils.isEmpty(this.cid) && !TextUtils.isEmpty(str) && str.equals(this.challengeName)) {
            return true;
        }
        return false;
    }

    public MusicChallenge(Parcel parcel) {
        boolean z;
        this.viewCount = -1L;
        this.mStatus = Boolean.FALSE;
        this.cid = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isCommerce = z;
        this.challengeName = parcel.readString();
        this.type = parcel.readInt();
        this.stickerId = parcel.readString();
        this.viewCount = parcel.readLong();
        this.userCount = parcel.readInt();
        this.mentionedUsers = parcel.createTypedArrayList(AVTaskMentionedUser.CREATOR);
        this.musicId = parcel.readString();
        this.mvId = parcel.readString();
        this.taskId = parcel.readString();
        this.mStatus = Boolean.valueOf(parcel.readByte() != 0);
        this.anchor = (TaskAnchorInfo) parcel.readSerializable();
        this.tag = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeString(this.cid);
        parcel.writeByte(this.isCommerce ? (byte) 1 : (byte) 0);
        parcel.writeString(this.challengeName);
        parcel.writeInt(this.type);
        parcel.writeString(this.stickerId);
        parcel.writeLong(this.viewCount);
        parcel.writeInt(this.userCount);
        parcel.writeTypedList(this.mentionedUsers);
        parcel.writeString(this.musicId);
        parcel.writeString(this.mvId);
        parcel.writeString(this.taskId);
        Boolean bool = this.mStatus;
        if (bool != null && bool.booleanValue()) {
            b = 1;
        } else {
            b = 0;
        }
        parcel.writeByte(b);
        parcel.writeSerializable(this.anchor);
        parcel.writeInt(this.tag);
    }
}
