package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CommonCommentStruct extends Message<CommonCommentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_share")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public boolean canShare;

    @SerializedName("cid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String cid;

    @SerializedName("content_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 19)
    public int contentType;

    @SerializedName("create_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long createTime;

    @SerializedName("digg_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int diggCount;

    @SerializedName("forward_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String forwardId;

    @SerializedName("is_author_digged")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_LTRIGGER)
    public boolean isAuthorDigged;

    @SerializedName("item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String itemId;

    @SerializedName("level")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public int level;

    @SerializedName("reply_comment")
    @WireField(adapter = "com.ss.ugc.aweme.CommonCommentStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public List<CommonCommentStruct> replyComment;

    @SerializedName("reply_comment_total")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public long replyCommentTotal;

    @SerializedName("reply_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String replyId;

    @SerializedName("reply_to_reply_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String replyToReplyId;

    @SerializedName("reply_to_user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public String replyToUserId;

    @SerializedName("reply_to_user_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public String replyToUserName;

    @SerializedName("reply_to_user_sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GAS)
    public String replyToUserSecUid;

    @SerializedName("reply_to_userid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public String replyToUserid;

    @SerializedName("reply_to_username")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_BRAKE)
    public String replyToUsername;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int status;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;

    @SerializedName("text_extra")
    @WireField(adapter = "com.ss.android.ugc.aweme.model.TextExtraStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public List<TextExtraStruct> textExtra;

    @SerializedName("user")
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.RelationLabelUser#ADAPTER", tag = 7)
    public RelationLabelUser user;

    @SerializedName("user_buried")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public boolean userBuried;

    @SerializedName("user_digged")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int userDigged;
    public static final Parcelable.Creator<CommonCommentStruct> CREATOR = new C445510HSg(CommonCommentStruct.class);
    public static final ProtoAdapter<CommonCommentStruct> ADAPTER = new ProtoAdapter_CommonCommentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cid);
        parcel.writeString(this.text);
        parcel.writeString(this.itemId);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.diggCount);
        parcel.writeInt(this.status);
        parcel.writeParcelable(this.user, i);
        parcel.writeString(this.replyId);
        parcel.writeInt(this.userDigged);
        parcel.writeTypedList(this.replyComment);
        parcel.writeTypedList(this.textExtra);
        parcel.writeString(this.forwardId);
        parcel.writeLong(this.replyCommentTotal);
        parcel.writeString(this.replyToReplyId);
        parcel.writeString(this.replyToUserName);
        parcel.writeString(this.replyToUserId);
        parcel.writeByte(this.isAuthorDigged ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.level);
        parcel.writeInt(this.contentType);
        parcel.writeByte(this.canShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.userBuried ? (byte) 1 : (byte) 0);
        parcel.writeString(this.replyToUserSecUid);
        parcel.writeString(this.replyToUsername);
        parcel.writeString(this.replyToUserid);
    }

    public static final class ProtoAdapter_CommonCommentStruct extends ProtoAdapter<CommonCommentStruct> {
        public ProtoAdapter_CommonCommentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonCommentStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommonCommentStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.cid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.item_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.digg_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.user(RelationLabelUser.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.reply_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.user_digged(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.reply_comment.add(CommonCommentStruct.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.text_extra.add(TextExtraStruct.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.forward_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.reply_comment_total(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 14:
                            builder.reply_to_reply_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.reply_to_user_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.reply_to_user_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.is_author_digged(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 18:
                            builder.level(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 19:
                            builder.content_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 20:
                            builder.can_share(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 21:
                            builder.user_buried(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.reply_to_user_sec_uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.reply_to_username(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 24:
                            builder.reply_to_userid(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(CommonCommentStruct commonCommentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, commonCommentStruct.cid) + protoAdapter.encodedSizeWithTag(2, commonCommentStruct.text) + protoAdapter.encodedSizeWithTag(3, commonCommentStruct.itemId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Long.valueOf(commonCommentStruct.createTime));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, Integer.valueOf(commonCommentStruct.diggCount)) + protoAdapter3.encodedSizeWithTag(6, Integer.valueOf(commonCommentStruct.status)) + RelationLabelUser.ADAPTER.encodedSizeWithTag(7, commonCommentStruct.user) + protoAdapter.encodedSizeWithTag(8, commonCommentStruct.replyId) + protoAdapter3.encodedSizeWithTag(9, Integer.valueOf(commonCommentStruct.userDigged)) + CommonCommentStruct.ADAPTER.asRepeated().encodedSizeWithTag(10, commonCommentStruct.replyComment) + TextExtraStruct.ADAPTER.asRepeated().encodedSizeWithTag(11, commonCommentStruct.textExtra) + protoAdapter.encodedSizeWithTag(12, commonCommentStruct.forwardId) + protoAdapter2.encodedSizeWithTag(13, Long.valueOf(commonCommentStruct.replyCommentTotal)) + protoAdapter.encodedSizeWithTag(14, commonCommentStruct.replyToReplyId) + protoAdapter.encodedSizeWithTag(15, commonCommentStruct.replyToUserName) + protoAdapter.encodedSizeWithTag(16, commonCommentStruct.replyToUserId);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(17, Boolean.valueOf(commonCommentStruct.isAuthorDigged)) + protoAdapter3.encodedSizeWithTag(18, Integer.valueOf(commonCommentStruct.level)) + protoAdapter3.encodedSizeWithTag(19, Integer.valueOf(commonCommentStruct.contentType)) + protoAdapter4.encodedSizeWithTag(20, Boolean.valueOf(commonCommentStruct.canShare)) + protoAdapter4.encodedSizeWithTag(21, Boolean.valueOf(commonCommentStruct.userBuried)) + protoAdapter.encodedSizeWithTag(22, commonCommentStruct.replyToUserSecUid) + protoAdapter.encodedSizeWithTag(23, commonCommentStruct.replyToUsername) + protoAdapter.encodedSizeWithTag(24, commonCommentStruct.replyToUserid) + commonCommentStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommonCommentStruct commonCommentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, commonCommentStruct.cid);
            protoAdapter.encodeWithTag(protoWriter, 2, commonCommentStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 3, commonCommentStruct.itemId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 4, Long.valueOf(commonCommentStruct.createTime));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 5, Integer.valueOf(commonCommentStruct.diggCount));
            protoAdapter3.encodeWithTag(protoWriter, 6, Integer.valueOf(commonCommentStruct.status));
            RelationLabelUser.ADAPTER.encodeWithTag(protoWriter, 7, commonCommentStruct.user);
            protoAdapter.encodeWithTag(protoWriter, 8, commonCommentStruct.replyId);
            protoAdapter3.encodeWithTag(protoWriter, 9, Integer.valueOf(commonCommentStruct.userDigged));
            CommonCommentStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, commonCommentStruct.replyComment);
            TextExtraStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, commonCommentStruct.textExtra);
            protoAdapter.encodeWithTag(protoWriter, 12, commonCommentStruct.forwardId);
            protoAdapter2.encodeWithTag(protoWriter, 13, Long.valueOf(commonCommentStruct.replyCommentTotal));
            protoAdapter.encodeWithTag(protoWriter, 14, commonCommentStruct.replyToReplyId);
            protoAdapter.encodeWithTag(protoWriter, 15, commonCommentStruct.replyToUserName);
            protoAdapter.encodeWithTag(protoWriter, 16, commonCommentStruct.replyToUserId);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            protoAdapter4.encodeWithTag(protoWriter, 17, Boolean.valueOf(commonCommentStruct.isAuthorDigged));
            protoAdapter3.encodeWithTag(protoWriter, 18, Integer.valueOf(commonCommentStruct.level));
            protoAdapter3.encodeWithTag(protoWriter, 19, Integer.valueOf(commonCommentStruct.contentType));
            protoAdapter4.encodeWithTag(protoWriter, 20, Boolean.valueOf(commonCommentStruct.canShare));
            protoAdapter4.encodeWithTag(protoWriter, 21, Boolean.valueOf(commonCommentStruct.userBuried));
            protoAdapter.encodeWithTag(protoWriter, 22, commonCommentStruct.replyToUserSecUid);
            protoAdapter.encodeWithTag(protoWriter, 23, commonCommentStruct.replyToUsername);
            protoAdapter.encodeWithTag(protoWriter, 24, commonCommentStruct.replyToUserid);
            protoWriter.writeBytes(commonCommentStruct.unknownFields());
        }
    }

    public CommonCommentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommonCommentStruct, Builder> {
        public boolean can_share;
        public String cid;
        public int content_type;
        public long create_time;
        public int digg_count;
        public String forward_id;
        public boolean is_author_digged;
        public String item_id;
        public int level;
        public long reply_comment_total;
        public String reply_id;
        public String reply_to_reply_id;
        public String reply_to_user_id;
        public String reply_to_user_name;
        public String reply_to_user_sec_uid;
        public String reply_to_userid;
        public String reply_to_username;
        public int status;
        public String text;
        public RelationLabelUser user;
        public boolean user_buried;
        public int user_digged;
        public List<CommonCommentStruct> reply_comment = Internal.newMutableList();
        public List<TextExtraStruct> text_extra = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CommonCommentStruct build() {
            return new CommonCommentStruct(this, buildUnknownFields());
        }

        public Builder cid(String str) {
            this.cid = str;
            return this;
        }

        public Builder forward_id(String str) {
            this.forward_id = str;
            return this;
        }

        public Builder item_id(String str) {
            this.item_id = str;
            return this;
        }

        public Builder reply_id(String str) {
            this.reply_id = str;
            return this;
        }

        public Builder reply_to_reply_id(String str) {
            this.reply_to_reply_id = str;
            return this;
        }

        public Builder reply_to_user_id(String str) {
            this.reply_to_user_id = str;
            return this;
        }

        public Builder reply_to_user_name(String str) {
            this.reply_to_user_name = str;
            return this;
        }

        public Builder reply_to_user_sec_uid(String str) {
            this.reply_to_user_sec_uid = str;
            return this;
        }

        public Builder reply_to_userid(String str) {
            this.reply_to_userid = str;
            return this;
        }

        public Builder reply_to_username(String str) {
            this.reply_to_username = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder user(RelationLabelUser relationLabelUser) {
            this.user = relationLabelUser;
            return this;
        }

        public Builder reply_comment(List<CommonCommentStruct> list) {
            Internal.checkElementsNotNull(list);
            this.reply_comment = list;
            return this;
        }

        public Builder text_extra(List<TextExtraStruct> list) {
            Internal.checkElementsNotNull(list);
            this.text_extra = list;
            return this;
        }

        public Builder can_share(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_share = bool.booleanValue();
            return this;
        }

        public Builder content_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.content_type = num.intValue();
            return this;
        }

        public Builder create_time(Long l) {
            if (l == null) {
                return this;
            }
            this.create_time = l.longValue();
            return this;
        }

        public Builder digg_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.digg_count = num.intValue();
            return this;
        }

        public Builder is_author_digged(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_author_digged = bool.booleanValue();
            return this;
        }

        public Builder level(Integer num) {
            if (num == null) {
                return this;
            }
            this.level = num.intValue();
            return this;
        }

        public Builder reply_comment_total(Long l) {
            if (l == null) {
                return this;
            }
            this.reply_comment_total = l.longValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }

        public Builder user_buried(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.user_buried = bool.booleanValue();
            return this;
        }

        public Builder user_digged(Integer num) {
            if (num == null) {
                return this;
            }
            this.user_digged = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cid = this.cid;
        builder.text = this.text;
        builder.item_id = this.itemId;
        builder.create_time = this.createTime;
        builder.digg_count = this.diggCount;
        builder.status = this.status;
        builder.user = this.user;
        builder.reply_id = this.replyId;
        builder.user_digged = this.userDigged;
        builder.reply_comment = Internal.copyOf("replyComment", this.replyComment);
        builder.text_extra = Internal.copyOf("textExtra", this.textExtra);
        builder.forward_id = this.forwardId;
        builder.reply_comment_total = this.replyCommentTotal;
        builder.reply_to_reply_id = this.replyToReplyId;
        builder.reply_to_user_name = this.replyToUserName;
        builder.reply_to_user_id = this.replyToUserId;
        builder.is_author_digged = this.isAuthorDigged;
        builder.level = this.level;
        builder.content_type = this.contentType;
        builder.can_share = this.canShare;
        builder.user_buried = this.userBuried;
        builder.reply_to_user_sec_uid = this.replyToUserSecUid;
        builder.reply_to_username = this.replyToUsername;
        builder.reply_to_userid = this.replyToUserid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cid, this.text, this.itemId, Long.valueOf(this.createTime), Integer.valueOf(this.diggCount), Integer.valueOf(this.status), this.user, this.replyId, Integer.valueOf(this.userDigged), this.replyComment, this.textExtra, this.forwardId, Long.valueOf(this.replyCommentTotal), this.replyToReplyId, this.replyToUserName, this.replyToUserId, Boolean.valueOf(this.isAuthorDigged), Integer.valueOf(this.level), Integer.valueOf(this.contentType), Boolean.valueOf(this.canShare), Boolean.valueOf(this.userBuried), this.replyToUserSecUid, this.replyToUsername, this.replyToUserid);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cid != null) {
            sb.append(", cid=");
            sb.append(this.cid);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.itemId != null) {
            sb.append(", item_id=");
            sb.append(this.itemId);
        }
        sb.append(", create_time=");
        sb.append(this.createTime);
        sb.append(", digg_count=");
        sb.append(this.diggCount);
        sb.append(", status=");
        sb.append(this.status);
        if (this.user != null) {
            sb.append(", user=");
            sb.append(this.user);
        }
        if (this.replyId != null) {
            sb.append(", reply_id=");
            sb.append(this.replyId);
        }
        sb.append(", user_digged=");
        sb.append(this.userDigged);
        List<CommonCommentStruct> list = this.replyComment;
        if (list != null && !list.isEmpty()) {
            sb.append(", reply_comment=");
            sb.append(this.replyComment);
        }
        List<TextExtraStruct> list2 = this.textExtra;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", text_extra=");
            sb.append(this.textExtra);
        }
        if (this.forwardId != null) {
            sb.append(", forward_id=");
            sb.append(this.forwardId);
        }
        sb.append(", reply_comment_total=");
        sb.append(this.replyCommentTotal);
        if (this.replyToReplyId != null) {
            sb.append(", reply_to_reply_id=");
            sb.append(this.replyToReplyId);
        }
        if (this.replyToUserName != null) {
            sb.append(", reply_to_user_name=");
            sb.append(this.replyToUserName);
        }
        if (this.replyToUserId != null) {
            sb.append(", reply_to_user_id=");
            sb.append(this.replyToUserId);
        }
        sb.append(", is_author_digged=");
        sb.append(this.isAuthorDigged);
        sb.append(", level=");
        sb.append(this.level);
        sb.append(", content_type=");
        sb.append(this.contentType);
        sb.append(", can_share=");
        sb.append(this.canShare);
        sb.append(", user_buried=");
        sb.append(this.userBuried);
        if (this.replyToUserSecUid != null) {
            sb.append(", reply_to_user_sec_uid=");
            sb.append(this.replyToUserSecUid);
        }
        if (this.replyToUsername != null) {
            sb.append(", reply_to_username=");
            sb.append(this.replyToUsername);
        }
        if (this.replyToUserid != null) {
            sb.append(", reply_to_userid=");
            sb.append(this.replyToUserid);
        }
        sb.replace(0, 2, "CommonCommentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommonCommentStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.cid = parcel.readString();
        this.text = parcel.readString();
        this.itemId = parcel.readString();
        this.createTime = parcel.readLong();
        this.diggCount = parcel.readInt();
        this.status = parcel.readInt();
        this.user = (RelationLabelUser) parcel.readParcelable(RelationLabelUser.class.getClassLoader());
        this.replyId = parcel.readString();
        this.userDigged = parcel.readInt();
        this.replyComment = parcel.createTypedArrayList(CREATOR);
        this.textExtra = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.forwardId = parcel.readString();
        this.replyCommentTotal = parcel.readLong();
        this.replyToReplyId = parcel.readString();
        this.replyToUserName = parcel.readString();
        this.replyToUserId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAuthorDigged = z;
        this.level = parcel.readInt();
        this.contentType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.canShare = z2;
        this.userBuried = parcel.readByte() != 0;
        this.replyToUserSecUid = parcel.readString();
        this.replyToUsername = parcel.readString();
        this.replyToUserid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonCommentStruct)) {
            return false;
        }
        CommonCommentStruct commonCommentStruct = (CommonCommentStruct) obj;
        if (unknownFields().equals(commonCommentStruct.unknownFields()) && Internal.equals(this.cid, commonCommentStruct.cid) && Internal.equals(this.text, commonCommentStruct.text) && Internal.equals(this.itemId, commonCommentStruct.itemId) && Internal.equals(Long.valueOf(this.createTime), Long.valueOf(commonCommentStruct.createTime)) && Internal.equals(Integer.valueOf(this.diggCount), Integer.valueOf(commonCommentStruct.diggCount)) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(commonCommentStruct.status)) && Internal.equals(this.user, commonCommentStruct.user) && Internal.equals(this.replyId, commonCommentStruct.replyId) && Internal.equals(Integer.valueOf(this.userDigged), Integer.valueOf(commonCommentStruct.userDigged)) && Internal.equals(this.replyComment, commonCommentStruct.replyComment) && Internal.equals(this.textExtra, commonCommentStruct.textExtra) && Internal.equals(this.forwardId, commonCommentStruct.forwardId) && Internal.equals(Long.valueOf(this.replyCommentTotal), Long.valueOf(commonCommentStruct.replyCommentTotal)) && Internal.equals(this.replyToReplyId, commonCommentStruct.replyToReplyId) && Internal.equals(this.replyToUserName, commonCommentStruct.replyToUserName) && Internal.equals(this.replyToUserId, commonCommentStruct.replyToUserId) && Internal.equals(Boolean.valueOf(this.isAuthorDigged), Boolean.valueOf(commonCommentStruct.isAuthorDigged)) && Internal.equals(Integer.valueOf(this.level), Integer.valueOf(commonCommentStruct.level)) && Internal.equals(Integer.valueOf(this.contentType), Integer.valueOf(commonCommentStruct.contentType)) && Internal.equals(Boolean.valueOf(this.canShare), Boolean.valueOf(commonCommentStruct.canShare)) && Internal.equals(Boolean.valueOf(this.userBuried), Boolean.valueOf(commonCommentStruct.userBuried)) && Internal.equals(this.replyToUserSecUid, commonCommentStruct.replyToUserSecUid) && Internal.equals(this.replyToUsername, commonCommentStruct.replyToUsername) && Internal.equals(this.replyToUserid, commonCommentStruct.replyToUserid)) {
            return true;
        }
        return false;
    }

    public CommonCommentStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cid = builder.cid;
        this.text = builder.text;
        this.itemId = builder.item_id;
        this.createTime = builder.create_time;
        this.diggCount = builder.digg_count;
        this.status = builder.status;
        this.user = builder.user;
        this.replyId = builder.reply_id;
        this.userDigged = builder.user_digged;
        this.replyComment = Internal.immutableCopyOf("replyComment", builder.reply_comment);
        this.textExtra = Internal.immutableCopyOf("textExtra", builder.text_extra);
        this.forwardId = builder.forward_id;
        this.replyCommentTotal = builder.reply_comment_total;
        this.replyToReplyId = builder.reply_to_reply_id;
        this.replyToUserName = builder.reply_to_user_name;
        this.replyToUserId = builder.reply_to_user_id;
        this.isAuthorDigged = builder.is_author_digged;
        this.level = builder.level;
        this.contentType = builder.content_type;
        this.canShare = builder.can_share;
        this.userBuried = builder.user_buried;
        this.replyToUserSecUid = builder.reply_to_user_sec_uid;
        this.replyToUsername = builder.reply_to_username;
        this.replyToUserid = builder.reply_to_userid;
    }
}
