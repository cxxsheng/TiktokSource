package com.ss.ugc.aweme;

import X.C03U4;
import X.C445510HSg;
import X.C900203Wz;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class FriendWatchExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FriendWatchExtraInfo> CREATOR = new C445510HSg(FriendWatchExtraInfo.class);
    public static final C03U4 Companion = new Object() { // from class: X.03U4
    };

    @SerializedName("digg_list")
    public DiggList diggList;

    @SerializedName("friend_watch_id")
    public String friendWatchId;

    @SerializedName("mention")
    public Mention mention;

    @SerializedName("msg")
    public Msg msg;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public Integer type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.friendWatchId);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeParcelable(this.diggList, i);
        parcel.writeParcelable(this.mention, i);
        parcel.writeParcelable(this.msg, i);
        parcel.writeString(this.text);
    }

    public static final class DiggList implements Serializable, Parcelable {
        public static final Parcelable.Creator<DiggList> CREATOR = new C445510HSg(DiggList.class);

        @SerializedName("count")
        public int count;

        @SerializedName("cursor")
        public int cursor;

        @SerializedName("user_list")
        public List<? extends User> userList;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.count);
            parcel.writeTypedList(this.userList);
            parcel.writeInt(this.cursor);
        }

        public DiggList() {
        }

        public final int getCount() {
            return this.count;
        }

        public final int getCursor() {
            return this.cursor;
        }

        public final List<User> getUserList() {
            return this.userList;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setCursor(int i) {
            this.cursor = i;
        }

        public final void setUserList(List<? extends User> list) {
            this.userList = list;
        }

        public DiggList(Parcel parcel) {
            this.count = parcel.readInt();
            this.userList = parcel.createTypedArrayList(User.CREATOR);
            this.cursor = parcel.readInt();
        }
    }

    public static final class Mention implements Serializable, Parcelable {
        public static final Parcelable.Creator<Mention> CREATOR = new C445510HSg(Mention.class);

        @SerializedName("text")
        public String text;

        @SerializedName("user")
        public User user;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.user, i);
            parcel.writeString(this.text);
        }

        public Mention() {
        }

        public final String getText() {
            return this.text;
        }

        public final User getUser() {
            return this.user;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public final void setUser(User user) {
            this.user = user;
        }

        public Mention(Parcel parcel) {
            this.user = (User) parcel.readParcelable(User.class.getClassLoader());
            this.text = parcel.readString();
        }
    }

    public static final class Msg implements Serializable, Parcelable {
        public static final Parcelable.Creator<Msg> CREATOR = new C445510HSg(Msg.class);
        public static final C900203Wz Companion = new Object() { // from class: X.03Wz
        };

        @SerializedName("con_short_id")
        public Long conShortId;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String content;

        @SerializedName("conversation_avatar_url")
        public String conversationAvatarUrl;

        @SerializedName("conversation_id")
        public String conversationId;

        @SerializedName("conversation_name")
        public String conversationName;

        @SerializedName(PushMessageHelper.MESSAGE_TYPE)
        public Integer messageType;

        @SerializedName("msg_id")
        public String msgId;

        @SerializedName("server_message_id")
        public Long serverMessageId;

        @SerializedName("text")
        public String text;

        @SerializedName("type")
        public Integer type;

        @SerializedName("user")
        public User user;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.user, i);
            if (this.conShortId == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeLong(this.conShortId.longValue());
            }
            parcel.writeString(this.msgId);
            if (this.type == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.type.intValue());
            }
            parcel.writeString(this.text);
            parcel.writeString(this.conversationId);
            parcel.writeString(this.conversationAvatarUrl);
            parcel.writeString(this.conversationName);
            if (this.serverMessageId == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeLong(this.serverMessageId.longValue());
            }
            if (this.messageType == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.messageType.intValue());
            }
            parcel.writeString(this.content);
        }

        public Msg() {
        }

        public final Long getConShortId() {
            return this.conShortId;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getConversationAvatarUrl() {
            return this.conversationAvatarUrl;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getConversationName() {
            return this.conversationName;
        }

        public final Integer getMessageType() {
            return this.messageType;
        }

        public final String getMsgId() {
            return this.msgId;
        }

        public final Long getServerMessageId() {
            return this.serverMessageId;
        }

        public final String getText() {
            return this.text;
        }

        public final Integer getType() {
            return this.type;
        }

        public final User getUser() {
            return this.user;
        }

        public final void setConShortId(Long l) {
            this.conShortId = l;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setConversationAvatarUrl(String str) {
            this.conversationAvatarUrl = str;
        }

        public final void setConversationId(String str) {
            this.conversationId = str;
        }

        public final void setConversationName(String str) {
            this.conversationName = str;
        }

        public final void setMessageType(Integer num) {
            this.messageType = num;
        }

        public final void setMsgId(String str) {
            this.msgId = str;
        }

        public final void setServerMessageId(Long l) {
            this.serverMessageId = l;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public final void setType(Integer num) {
            this.type = num;
        }

        public final void setUser(User user) {
            this.user = user;
        }

        public Msg(Parcel parcel) {
            this.user = (User) parcel.readParcelable(User.class.getClassLoader());
            if (parcel.readByte() == 0) {
                this.conShortId = null;
            } else {
                this.conShortId = Long.valueOf(parcel.readLong());
            }
            this.msgId = parcel.readString();
            if (parcel.readByte() == 0) {
                this.type = null;
            } else {
                this.type = Integer.valueOf(parcel.readInt());
            }
            this.text = parcel.readString();
            this.conversationId = parcel.readString();
            this.conversationAvatarUrl = parcel.readString();
            this.conversationName = parcel.readString();
            if (parcel.readByte() == 0) {
                this.serverMessageId = null;
            } else {
                this.serverMessageId = Long.valueOf(parcel.readLong());
            }
            if (parcel.readByte() == 0) {
                this.messageType = null;
            } else {
                this.messageType = Integer.valueOf(parcel.readInt());
            }
            this.content = parcel.readString();
        }
    }

    public FriendWatchExtraInfo() {
    }

    public final DiggList getDiggList() {
        return this.diggList;
    }

    public final String getFriendWatchId() {
        return this.friendWatchId;
    }

    public final Mention getMention() {
        return this.mention;
    }

    public final Msg getMsg() {
        return this.msg;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setDiggList(DiggList diggList) {
        this.diggList = diggList;
    }

    public final void setFriendWatchId(String str) {
        this.friendWatchId = str;
    }

    public final void setMention(Mention mention) {
        this.mention = mention;
    }

    public final void setMsg(Msg msg) {
        this.msg = msg;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public FriendWatchExtraInfo(Parcel parcel) {
        Integer numValueOf;
        this.friendWatchId = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.type = numValueOf;
        this.diggList = (DiggList) parcel.readParcelable(DiggList.class.getClassLoader());
        this.mention = (Mention) parcel.readParcelable(Mention.class.getClassLoader());
        this.msg = (Msg) parcel.readParcelable(Msg.class.getClassLoader());
        this.text = parcel.readString();
    }
}
