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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReplyToCommentStruct extends Message<ReplyToCommentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("author_info_list")
    @WireField(adapter = "com.ss.ugc.aweme.ReplyAuthorInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public List<ReplyAuthorInfo> authorInfoList;

    @SerializedName("aweme_cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 6)
    public UrlModel awemeCover;

    @SerializedName("aweme_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String awemeDesc;

    @SerializedName("comment_author_avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 5)
    public UrlModel commentAuthorAvatar;

    @SerializedName("comment_author_nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String commentAuthorNickname;

    @SerializedName("comment_deleted")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean commentDeleted;

    @SerializedName("comment_sticker")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel commentSticker;

    @SerializedName("comment_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String commentText;

    @SerializedName("native_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int nativeType;

    @SerializedName("total_reply")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long totalReply;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<ReplyToCommentStruct> CREATOR = new C445510HSg(ReplyToCommentStruct.class);
    public static final ProtoAdapter<ReplyToCommentStruct> ADAPTER = new ProtoAdapter_ReplyToCommentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.commentText);
        parcel.writeParcelable(this.commentSticker, i);
        parcel.writeString(this.commentAuthorNickname);
        parcel.writeParcelable(this.commentAuthorAvatar, i);
        parcel.writeParcelable(this.awemeCover, i);
        parcel.writeString(this.awemeDesc);
        parcel.writeByte(this.commentDeleted ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.nativeType);
        parcel.writeTypedList(this.authorInfoList);
        parcel.writeLong(this.totalReply);
    }

    public static final class ProtoAdapter_ReplyToCommentStruct extends ProtoAdapter<ReplyToCommentStruct> {
        public ProtoAdapter_ReplyToCommentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ReplyToCommentStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReplyToCommentStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.comment_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.comment_sticker(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.comment_author_nickname(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.comment_author_avatar(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.aweme_cover(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.aweme_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.comment_deleted(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.native_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.author_info_list.add(ReplyAuthorInfo.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.total_reply(ProtoAdapter.INT64.decode(protoReader));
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
        public int encodedSize(ReplyToCommentStruct replyToCommentStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(replyToCommentStruct.type));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, replyToCommentStruct.commentText);
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, replyToCommentStruct.commentSticker) + protoAdapter2.encodedSizeWithTag(4, replyToCommentStruct.commentAuthorNickname) + protoAdapter3.encodedSizeWithTag(5, replyToCommentStruct.commentAuthorAvatar) + protoAdapter3.encodedSizeWithTag(6, replyToCommentStruct.awemeCover) + protoAdapter2.encodedSizeWithTag(7, replyToCommentStruct.awemeDesc) + ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(replyToCommentStruct.commentDeleted)) + protoAdapter.encodedSizeWithTag(9, Integer.valueOf(replyToCommentStruct.nativeType)) + ReplyAuthorInfo.ADAPTER.asRepeated().encodedSizeWithTag(10, replyToCommentStruct.authorInfoList) + ProtoAdapter.INT64.encodedSizeWithTag(11, Long.valueOf(replyToCommentStruct.totalReply)) + replyToCommentStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReplyToCommentStruct replyToCommentStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(replyToCommentStruct.type));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, replyToCommentStruct.commentText);
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 3, replyToCommentStruct.commentSticker);
            protoAdapter2.encodeWithTag(protoWriter, 4, replyToCommentStruct.commentAuthorNickname);
            protoAdapter3.encodeWithTag(protoWriter, 5, replyToCommentStruct.commentAuthorAvatar);
            protoAdapter3.encodeWithTag(protoWriter, 6, replyToCommentStruct.awemeCover);
            protoAdapter2.encodeWithTag(protoWriter, 7, replyToCommentStruct.awemeDesc);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(replyToCommentStruct.commentDeleted));
            protoAdapter.encodeWithTag(protoWriter, 9, Integer.valueOf(replyToCommentStruct.nativeType));
            ReplyAuthorInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, replyToCommentStruct.authorInfoList);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 11, Long.valueOf(replyToCommentStruct.totalReply));
            protoWriter.writeBytes(replyToCommentStruct.unknownFields());
        }
    }

    public ReplyToCommentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ReplyToCommentStruct, Builder> {
        public List<ReplyAuthorInfo> author_info_list = Internal.newMutableList();
        public UrlModel aweme_cover;
        public String aweme_desc;
        public UrlModel comment_author_avatar;
        public String comment_author_nickname;
        public boolean comment_deleted;
        public UrlModel comment_sticker;
        public String comment_text;
        public int native_type;
        public long total_reply;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public ReplyToCommentStruct build() {
            return new ReplyToCommentStruct(Integer.valueOf(this.type), this.comment_text, this.comment_sticker, this.comment_author_nickname, this.comment_author_avatar, this.aweme_cover, this.aweme_desc, Boolean.valueOf(this.comment_deleted), Integer.valueOf(this.native_type), this.author_info_list, Long.valueOf(this.total_reply), buildUnknownFields());
        }

        public Builder aweme_cover(UrlModel urlModel) {
            this.aweme_cover = urlModel;
            return this;
        }

        public Builder aweme_desc(String str) {
            this.aweme_desc = str;
            return this;
        }

        public Builder comment_author_avatar(UrlModel urlModel) {
            this.comment_author_avatar = urlModel;
            return this;
        }

        public Builder comment_author_nickname(String str) {
            this.comment_author_nickname = str;
            return this;
        }

        public Builder comment_sticker(UrlModel urlModel) {
            this.comment_sticker = urlModel;
            return this;
        }

        public Builder comment_text(String str) {
            this.comment_text = str;
            return this;
        }

        public Builder author_info_list(List<ReplyAuthorInfo> list) {
            Internal.checkElementsNotNull(list);
            this.author_info_list = list;
            return this;
        }

        public Builder comment_deleted(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.comment_deleted = bool.booleanValue();
            return this;
        }

        public Builder native_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.native_type = num.intValue();
            return this;
        }

        public Builder total_reply(Long l) {
            if (l == null) {
                return this;
            }
            this.total_reply = l.longValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.comment_text = this.commentText;
        builder.comment_sticker = this.commentSticker;
        builder.comment_author_nickname = this.commentAuthorNickname;
        builder.comment_author_avatar = this.commentAuthorAvatar;
        builder.aweme_cover = this.awemeCover;
        builder.aweme_desc = this.awemeDesc;
        builder.comment_deleted = this.commentDeleted;
        builder.native_type = this.nativeType;
        builder.author_info_list = Internal.copyOf("authorInfoList", this.authorInfoList);
        builder.total_reply = this.totalReply;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.commentText, this.commentSticker, this.commentAuthorNickname, this.commentAuthorAvatar, this.awemeCover, this.awemeDesc, Boolean.valueOf(this.commentDeleted), Integer.valueOf(this.nativeType), this.authorInfoList, Long.valueOf(this.totalReply));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.commentText != null) {
            sb.append(", comment_text=");
            sb.append(this.commentText);
        }
        if (this.commentSticker != null) {
            sb.append(", comment_sticker=");
            sb.append(this.commentSticker);
        }
        if (this.commentAuthorNickname != null) {
            sb.append(", comment_author_nickname=");
            sb.append(this.commentAuthorNickname);
        }
        if (this.commentAuthorAvatar != null) {
            sb.append(", comment_author_avatar=");
            sb.append(this.commentAuthorAvatar);
        }
        if (this.awemeCover != null) {
            sb.append(", aweme_cover=");
            sb.append(this.awemeCover);
        }
        if (this.awemeDesc != null) {
            sb.append(", aweme_desc=");
            sb.append(this.awemeDesc);
        }
        sb.append(", comment_deleted=");
        sb.append(this.commentDeleted);
        sb.append(", native_type=");
        sb.append(this.nativeType);
        List<ReplyAuthorInfo> list = this.authorInfoList;
        if (list != null && !list.isEmpty()) {
            sb.append(", author_info_list=");
            sb.append(this.authorInfoList);
        }
        sb.append(", total_reply=");
        sb.append(this.totalReply);
        sb.replace(0, 2, "ReplyToCommentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ReplyToCommentStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.type = parcel.readInt();
        this.commentText = parcel.readString();
        this.commentSticker = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.commentAuthorNickname = parcel.readString();
        this.commentAuthorAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.awemeCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.awemeDesc = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.commentDeleted = z;
        this.nativeType = parcel.readInt();
        this.authorInfoList = parcel.createTypedArrayList(ReplyAuthorInfo.CREATOR);
        this.totalReply = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReplyToCommentStruct)) {
            return false;
        }
        ReplyToCommentStruct replyToCommentStruct = (ReplyToCommentStruct) obj;
        if (unknownFields().equals(replyToCommentStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(replyToCommentStruct.type)) && Internal.equals(this.commentText, replyToCommentStruct.commentText) && Internal.equals(this.commentSticker, replyToCommentStruct.commentSticker) && Internal.equals(this.commentAuthorNickname, replyToCommentStruct.commentAuthorNickname) && Internal.equals(this.commentAuthorAvatar, replyToCommentStruct.commentAuthorAvatar) && Internal.equals(this.awemeCover, replyToCommentStruct.awemeCover) && Internal.equals(this.awemeDesc, replyToCommentStruct.awemeDesc) && Internal.equals(Boolean.valueOf(this.commentDeleted), Boolean.valueOf(replyToCommentStruct.commentDeleted)) && Internal.equals(Integer.valueOf(this.nativeType), Integer.valueOf(replyToCommentStruct.nativeType)) && Internal.equals(this.authorInfoList, replyToCommentStruct.authorInfoList) && Internal.equals(Long.valueOf(this.totalReply), Long.valueOf(replyToCommentStruct.totalReply))) {
            return true;
        }
        return false;
    }

    public ReplyToCommentStruct(Integer num, String str, UrlModel urlModel, String str2, UrlModel urlModel2, UrlModel urlModel3, String str3, Boolean bool, Integer num2, List<ReplyAuthorInfo> list, Long l) {
        this(num, str, urlModel, str2, urlModel2, urlModel3, str3, bool, num2, list, l, ByteString.EMPTY);
    }

    public ReplyToCommentStruct(Integer num, String str, UrlModel urlModel, String str2, UrlModel urlModel2, UrlModel urlModel3, String str3, Boolean bool, Integer num2, List<ReplyAuthorInfo> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.commentText = str;
        this.commentSticker = urlModel;
        this.commentAuthorNickname = str2;
        this.commentAuthorAvatar = urlModel2;
        this.awemeCover = urlModel3;
        this.awemeDesc = str3;
        this.commentDeleted = bool.booleanValue();
        this.nativeType = num2.intValue();
        this.authorInfoList = Internal.immutableCopyOf("authorInfoList", list);
        this.totalReply = l.longValue();
    }
}
