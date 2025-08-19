package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes40.dex */
public final class CoCreatorStruct extends Message<CoCreatorStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar_thumb")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel avatarThumb;

    @SerializedName("custom_verify")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String customVerify;

    @SerializedName("enterprise_verify_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String enterpriseVerifyReason;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String extra;

    @SerializedName("follow_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int followStatus;

    @SerializedName("follower_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public long followerCount;

    @SerializedName("follower_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int followerStatus;

    @SerializedName("index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public int index;

    @SerializedName("invite_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int inviteStatus;

    @SerializedName("live_room")
    @WireField(adapter = "com.ss.ugc.aweme.LiveRoomStruct#ADAPTER", tag = 15)
    public LiveRoomStruct liveRoom;

    @SerializedName("nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String nickname;

    @SerializedName("role_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int roleId;

    @SerializedName("role_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String roleTitle;

    @SerializedName("sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String secUid;

    @SerializedName("uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uid;
    public static final Parcelable.Creator<CoCreatorStruct> CREATOR = new C445510HSg(CoCreatorStruct.class);
    public static final ProtoAdapter<CoCreatorStruct> ADAPTER = new ProtoAdapter_CoCreatorStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uid);
        parcel.writeString(this.secUid);
        parcel.writeString(this.nickname);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeInt(this.roleId);
        parcel.writeString(this.roleTitle);
        parcel.writeInt(this.inviteStatus);
        parcel.writeInt(this.index);
        parcel.writeInt(this.followStatus);
        parcel.writeInt(this.followerStatus);
        parcel.writeString(this.extra);
        parcel.writeLong(this.followerCount);
        parcel.writeString(this.customVerify);
        parcel.writeString(this.enterpriseVerifyReason);
        parcel.writeParcelable(this.liveRoom, i);
    }

    public static final class ProtoAdapter_CoCreatorStruct extends ProtoAdapter<CoCreatorStruct> {
        public ProtoAdapter_CoCreatorStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CoCreatorStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CoCreatorStruct coCreatorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, coCreatorStruct.uid) + protoAdapter.encodedSizeWithTag(2, coCreatorStruct.secUid) + protoAdapter.encodedSizeWithTag(3, coCreatorStruct.nickname) + UrlModel.ADAPTER.encodedSizeWithTag(4, coCreatorStruct.avatarThumb);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(coCreatorStruct.roleId)) + protoAdapter.encodedSizeWithTag(6, coCreatorStruct.roleTitle) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(coCreatorStruct.inviteStatus)) + protoAdapter2.encodedSizeWithTag(8, Integer.valueOf(coCreatorStruct.index)) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(coCreatorStruct.followStatus)) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(coCreatorStruct.followerStatus)) + protoAdapter.encodedSizeWithTag(11, coCreatorStruct.extra) + ProtoAdapter.INT64.encodedSizeWithTag(12, Long.valueOf(coCreatorStruct.followerCount)) + protoAdapter.encodedSizeWithTag(13, coCreatorStruct.customVerify) + protoAdapter.encodedSizeWithTag(14, coCreatorStruct.enterpriseVerifyReason) + LiveRoomStruct.ADAPTER.encodedSizeWithTag(15, coCreatorStruct.liveRoom) + coCreatorStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CoCreatorStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.nickname(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.avatar_thumb(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.role_id(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.role_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.invite_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.index(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 9:
                            builder.follow_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.follower_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.follower_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 13:
                            builder.custom_verify(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.enterprise_verify_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.live_room(LiveRoomStruct.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CoCreatorStruct coCreatorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, coCreatorStruct.uid);
            protoAdapter.encodeWithTag(protoWriter, 2, coCreatorStruct.secUid);
            protoAdapter.encodeWithTag(protoWriter, 3, coCreatorStruct.nickname);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, coCreatorStruct.avatarThumb);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(coCreatorStruct.roleId));
            protoAdapter.encodeWithTag(protoWriter, 6, coCreatorStruct.roleTitle);
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(coCreatorStruct.inviteStatus));
            protoAdapter2.encodeWithTag(protoWriter, 8, Integer.valueOf(coCreatorStruct.index));
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(coCreatorStruct.followStatus));
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(coCreatorStruct.followerStatus));
            protoAdapter.encodeWithTag(protoWriter, 11, coCreatorStruct.extra);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 12, Long.valueOf(coCreatorStruct.followerCount));
            protoAdapter.encodeWithTag(protoWriter, 13, coCreatorStruct.customVerify);
            protoAdapter.encodeWithTag(protoWriter, 14, coCreatorStruct.enterpriseVerifyReason);
            LiveRoomStruct.ADAPTER.encodeWithTag(protoWriter, 15, coCreatorStruct.liveRoom);
            protoWriter.writeBytes(coCreatorStruct.unknownFields());
        }
    }

    public CoCreatorStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CoCreatorStruct, Builder> {
        public UrlModel avatar_thumb;
        public String custom_verify;
        public String enterprise_verify_reason;
        public String extra;
        public int follow_status;
        public long follower_count;
        public int follower_status;
        public int index;
        public int invite_status;
        public LiveRoomStruct live_room;
        public String nickname;
        public int role_id;
        public String role_title;
        public String sec_uid;
        public String uid;

        @Override // com.squareup.wire.Message.Builder
        public CoCreatorStruct build() {
            return new CoCreatorStruct(this.uid, this.sec_uid, this.nickname, this.avatar_thumb, Integer.valueOf(this.role_id), this.role_title, Integer.valueOf(this.invite_status), Integer.valueOf(this.index), Integer.valueOf(this.follow_status), Integer.valueOf(this.follower_status), this.extra, Long.valueOf(this.follower_count), this.custom_verify, this.enterprise_verify_reason, this.live_room, buildUnknownFields());
        }

        public Builder avatar_thumb(UrlModel urlModel) {
            this.avatar_thumb = urlModel;
            return this;
        }

        public Builder custom_verify(String str) {
            this.custom_verify = str;
            return this;
        }

        public Builder enterprise_verify_reason(String str) {
            this.enterprise_verify_reason = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder live_room(LiveRoomStruct liveRoomStruct) {
            this.live_room = liveRoomStruct;
            return this;
        }

        public Builder nickname(String str) {
            this.nickname = str;
            return this;
        }

        public Builder role_title(String str) {
            this.role_title = str;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }

        public Builder follow_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.follow_status = num.intValue();
            return this;
        }

        public Builder follower_count(Long l) {
            if (l == null) {
                return this;
            }
            this.follower_count = l.longValue();
            return this;
        }

        public Builder follower_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.follower_status = num.intValue();
            return this;
        }

        public Builder index(Integer num) {
            if (num == null) {
                return this;
            }
            this.index = num.intValue();
            return this;
        }

        public Builder invite_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.invite_status = num.intValue();
            return this;
        }

        public Builder role_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.role_id = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.sec_uid = this.secUid;
        builder.nickname = this.nickname;
        builder.avatar_thumb = this.avatarThumb;
        builder.role_id = this.roleId;
        builder.role_title = this.roleTitle;
        builder.invite_status = this.inviteStatus;
        builder.index = this.index;
        builder.follow_status = this.followStatus;
        builder.follower_status = this.followerStatus;
        builder.extra = this.extra;
        builder.follower_count = this.followerCount;
        builder.custom_verify = this.customVerify;
        builder.enterprise_verify_reason = this.enterpriseVerifyReason;
        builder.live_room = this.liveRoom;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uid, this.secUid, this.nickname, this.avatarThumb, Integer.valueOf(this.roleId), this.roleTitle, Integer.valueOf(this.inviteStatus), Integer.valueOf(this.index), Integer.valueOf(this.followStatus), Integer.valueOf(this.followerStatus), this.extra, Long.valueOf(this.followerCount), this.customVerify, this.enterpriseVerifyReason, this.liveRoom);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (this.secUid != null) {
            sb.append(", sec_uid=");
            sb.append(this.secUid);
        }
        if (this.nickname != null) {
            sb.append(", nickname=");
            sb.append(this.nickname);
        }
        if (this.avatarThumb != null) {
            sb.append(", avatar_thumb=");
            sb.append(this.avatarThumb);
        }
        sb.append(", role_id=");
        sb.append(this.roleId);
        if (this.roleTitle != null) {
            sb.append(", role_title=");
            sb.append(this.roleTitle);
        }
        sb.append(", invite_status=");
        sb.append(this.inviteStatus);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", follow_status=");
        sb.append(this.followStatus);
        sb.append(", follower_status=");
        sb.append(this.followerStatus);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", follower_count=");
        sb.append(this.followerCount);
        if (this.customVerify != null) {
            sb.append(", custom_verify=");
            sb.append(this.customVerify);
        }
        if (this.enterpriseVerifyReason != null) {
            sb.append(", enterprise_verify_reason=");
            sb.append(this.enterpriseVerifyReason);
        }
        if (this.liveRoom != null) {
            sb.append(", live_room=");
            sb.append(this.liveRoom);
        }
        sb.replace(0, 2, "CoCreatorStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CoCreatorStruct(Parcel parcel) {
        super(parcel);
        this.uid = parcel.readString();
        this.secUid = parcel.readString();
        this.nickname = parcel.readString();
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.roleId = parcel.readInt();
        this.roleTitle = parcel.readString();
        this.inviteStatus = parcel.readInt();
        this.index = parcel.readInt();
        this.followStatus = parcel.readInt();
        this.followerStatus = parcel.readInt();
        this.extra = parcel.readString();
        this.followerCount = parcel.readLong();
        this.customVerify = parcel.readString();
        this.enterpriseVerifyReason = parcel.readString();
        this.liveRoom = (LiveRoomStruct) parcel.readParcelable(LiveRoomStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CoCreatorStruct)) {
            return false;
        }
        CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
        if (unknownFields().equals(coCreatorStruct.unknownFields()) && Internal.equals(this.uid, coCreatorStruct.uid) && Internal.equals(this.secUid, coCreatorStruct.secUid) && Internal.equals(this.nickname, coCreatorStruct.nickname) && Internal.equals(this.avatarThumb, coCreatorStruct.avatarThumb) && Internal.equals(Integer.valueOf(this.roleId), Integer.valueOf(coCreatorStruct.roleId)) && Internal.equals(this.roleTitle, coCreatorStruct.roleTitle) && Internal.equals(Integer.valueOf(this.inviteStatus), Integer.valueOf(coCreatorStruct.inviteStatus)) && Internal.equals(Integer.valueOf(this.index), Integer.valueOf(coCreatorStruct.index)) && Internal.equals(Integer.valueOf(this.followStatus), Integer.valueOf(coCreatorStruct.followStatus)) && Internal.equals(Integer.valueOf(this.followerStatus), Integer.valueOf(coCreatorStruct.followerStatus)) && Internal.equals(this.extra, coCreatorStruct.extra) && Internal.equals(Long.valueOf(this.followerCount), Long.valueOf(coCreatorStruct.followerCount)) && Internal.equals(this.customVerify, coCreatorStruct.customVerify) && Internal.equals(this.enterpriseVerifyReason, coCreatorStruct.enterpriseVerifyReason) && Internal.equals(this.liveRoom, coCreatorStruct.liveRoom)) {
            return true;
        }
        return false;
    }

    public CoCreatorStruct(String str, String str2, String str3, UrlModel urlModel, Integer num, String str4, Integer num2, Integer num3, Integer num4, Integer num5, String str5, Long l, String str6, String str7, LiveRoomStruct liveRoomStruct) {
        this(str, str2, str3, urlModel, num, str4, num2, num3, num4, num5, str5, l, str6, str7, liveRoomStruct, ByteString.EMPTY);
    }

    public CoCreatorStruct(String str, String str2, String str3, UrlModel urlModel, Integer num, String str4, Integer num2, Integer num3, Integer num4, Integer num5, String str5, Long l, String str6, String str7, LiveRoomStruct liveRoomStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = str;
        this.secUid = str2;
        this.nickname = str3;
        this.avatarThumb = urlModel;
        this.roleId = num.intValue();
        this.roleTitle = str4;
        this.inviteStatus = num2.intValue();
        this.index = num3.intValue();
        this.followStatus = num4.intValue();
        this.followerStatus = num5.intValue();
        this.extra = str5;
        this.followerCount = l.longValue();
        this.customVerify = str6;
        this.enterpriseVerifyReason = str7;
        this.liveRoom = liveRoomStruct;
    }
}
