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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class VideoShareInfoStruct extends Message<VideoShareInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("author_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String authorId;

    @SerializedName("author_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String authorName;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String awemeId;

    @SerializedName("comment_content")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String commentContent;

    @SerializedName("comment_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String commentId;

    @SerializedName("comment_user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String commentUserId;

    @SerializedName("comment_user_nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String commentUserNickname;

    @SerializedName("comment_user_sec_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String commentUserSecId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String extra;

    @SerializedName("image_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String imageIndex;

    @SerializedName("sec_author_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String secAuthorId;

    @SerializedName("share_from_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String shareFromKey;

    @SerializedName("share_from_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String shareFromType;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String source;
    public static final Parcelable.Creator<VideoShareInfoStruct> CREATOR = new C445510HSg(VideoShareInfoStruct.class);
    public static final ProtoAdapter<VideoShareInfoStruct> ADAPTER = new ProtoAdapter_VideoShareInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.awemeId);
        parcel.writeString(this.authorId);
        parcel.writeString(this.secAuthorId);
        parcel.writeString(this.authorName);
        parcel.writeString(this.commentUserId);
        parcel.writeString(this.commentUserSecId);
        parcel.writeString(this.commentContent);
        parcel.writeString(this.commentUserNickname);
        parcel.writeString(this.commentId);
        parcel.writeString(this.imageIndex);
        parcel.writeString(this.shareFromKey);
        parcel.writeString(this.shareFromType);
        parcel.writeString(this.extra);
        parcel.writeString(this.source);
    }

    public static final class ProtoAdapter_VideoShareInfoStruct extends ProtoAdapter<VideoShareInfoStruct> {
        public ProtoAdapter_VideoShareInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoShareInfoStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoShareInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.author_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.sec_author_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.author_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.comment_user_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.comment_user_sec_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.comment_content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.comment_user_nickname(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.comment_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.image_index(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.share_from_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.share_from_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(VideoShareInfoStruct videoShareInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, videoShareInfoStruct.awemeId) + protoAdapter.encodedSizeWithTag(2, videoShareInfoStruct.authorId) + protoAdapter.encodedSizeWithTag(3, videoShareInfoStruct.secAuthorId) + protoAdapter.encodedSizeWithTag(4, videoShareInfoStruct.authorName) + protoAdapter.encodedSizeWithTag(5, videoShareInfoStruct.commentUserId) + protoAdapter.encodedSizeWithTag(6, videoShareInfoStruct.commentUserSecId) + protoAdapter.encodedSizeWithTag(7, videoShareInfoStruct.commentContent) + protoAdapter.encodedSizeWithTag(8, videoShareInfoStruct.commentUserNickname) + protoAdapter.encodedSizeWithTag(9, videoShareInfoStruct.commentId) + protoAdapter.encodedSizeWithTag(10, videoShareInfoStruct.imageIndex) + protoAdapter.encodedSizeWithTag(11, videoShareInfoStruct.shareFromKey) + protoAdapter.encodedSizeWithTag(12, videoShareInfoStruct.shareFromType) + protoAdapter.encodedSizeWithTag(13, videoShareInfoStruct.extra) + protoAdapter.encodedSizeWithTag(14, videoShareInfoStruct.source) + videoShareInfoStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoShareInfoStruct videoShareInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, videoShareInfoStruct.awemeId);
            protoAdapter.encodeWithTag(protoWriter, 2, videoShareInfoStruct.authorId);
            protoAdapter.encodeWithTag(protoWriter, 3, videoShareInfoStruct.secAuthorId);
            protoAdapter.encodeWithTag(protoWriter, 4, videoShareInfoStruct.authorName);
            protoAdapter.encodeWithTag(protoWriter, 5, videoShareInfoStruct.commentUserId);
            protoAdapter.encodeWithTag(protoWriter, 6, videoShareInfoStruct.commentUserSecId);
            protoAdapter.encodeWithTag(protoWriter, 7, videoShareInfoStruct.commentContent);
            protoAdapter.encodeWithTag(protoWriter, 8, videoShareInfoStruct.commentUserNickname);
            protoAdapter.encodeWithTag(protoWriter, 9, videoShareInfoStruct.commentId);
            protoAdapter.encodeWithTag(protoWriter, 10, videoShareInfoStruct.imageIndex);
            protoAdapter.encodeWithTag(protoWriter, 11, videoShareInfoStruct.shareFromKey);
            protoAdapter.encodeWithTag(protoWriter, 12, videoShareInfoStruct.shareFromType);
            protoAdapter.encodeWithTag(protoWriter, 13, videoShareInfoStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 14, videoShareInfoStruct.source);
            protoWriter.writeBytes(videoShareInfoStruct.unknownFields());
        }
    }

    public VideoShareInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoShareInfoStruct, Builder> {
        public String author_id;
        public String author_name;
        public String aweme_id;
        public String comment_content;
        public String comment_id;
        public String comment_user_id;
        public String comment_user_nickname;
        public String comment_user_sec_id;
        public String extra;
        public String image_index;
        public String sec_author_id;
        public String share_from_key;
        public String share_from_type;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public VideoShareInfoStruct build() {
            return new VideoShareInfoStruct(this.aweme_id, this.author_id, this.sec_author_id, this.author_name, this.comment_user_id, this.comment_user_sec_id, this.comment_content, this.comment_user_nickname, this.comment_id, this.image_index, this.share_from_key, this.share_from_type, this.extra, this.source, buildUnknownFields());
        }

        public Builder author_id(String str) {
            this.author_id = str;
            return this;
        }

        public Builder author_name(String str) {
            this.author_name = str;
            return this;
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder comment_content(String str) {
            this.comment_content = str;
            return this;
        }

        public Builder comment_id(String str) {
            this.comment_id = str;
            return this;
        }

        public Builder comment_user_id(String str) {
            this.comment_user_id = str;
            return this;
        }

        public Builder comment_user_nickname(String str) {
            this.comment_user_nickname = str;
            return this;
        }

        public Builder comment_user_sec_id(String str) {
            this.comment_user_sec_id = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder image_index(String str) {
            this.image_index = str;
            return this;
        }

        public Builder sec_author_id(String str) {
            this.sec_author_id = str;
            return this;
        }

        public Builder share_from_key(String str) {
            this.share_from_key = str;
            return this;
        }

        public Builder share_from_type(String str) {
            this.share_from_type = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.awemeId, this.authorId, this.secAuthorId, this.authorName, this.commentUserId, this.commentUserSecId, this.commentContent, this.commentUserNickname, this.commentId, this.imageIndex, this.shareFromKey, this.shareFromType, this.extra, this.source);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.aweme_id = this.awemeId;
        builder.author_id = this.authorId;
        builder.sec_author_id = this.secAuthorId;
        builder.author_name = this.authorName;
        builder.comment_user_id = this.commentUserId;
        builder.comment_user_sec_id = this.commentUserSecId;
        builder.comment_content = this.commentContent;
        builder.comment_user_nickname = this.commentUserNickname;
        builder.comment_id = this.commentId;
        builder.image_index = this.imageIndex;
        builder.share_from_key = this.shareFromKey;
        builder.share_from_type = this.shareFromType;
        builder.extra = this.extra;
        builder.source = this.source;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        if (this.authorId != null) {
            sb.append(", author_id=");
            sb.append(this.authorId);
        }
        if (this.secAuthorId != null) {
            sb.append(", sec_author_id=");
            sb.append(this.secAuthorId);
        }
        if (this.authorName != null) {
            sb.append(", author_name=");
            sb.append(this.authorName);
        }
        if (this.commentUserId != null) {
            sb.append(", comment_user_id=");
            sb.append(this.commentUserId);
        }
        if (this.commentUserSecId != null) {
            sb.append(", comment_user_sec_id=");
            sb.append(this.commentUserSecId);
        }
        if (this.commentContent != null) {
            sb.append(", comment_content=");
            sb.append(this.commentContent);
        }
        if (this.commentUserNickname != null) {
            sb.append(", comment_user_nickname=");
            sb.append(this.commentUserNickname);
        }
        if (this.commentId != null) {
            sb.append(", comment_id=");
            sb.append(this.commentId);
        }
        if (this.imageIndex != null) {
            sb.append(", image_index=");
            sb.append(this.imageIndex);
        }
        if (this.shareFromKey != null) {
            sb.append(", share_from_key=");
            sb.append(this.shareFromKey);
        }
        if (this.shareFromType != null) {
            sb.append(", share_from_type=");
            sb.append(this.shareFromType);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        sb.replace(0, 2, "VideoShareInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VideoShareInfoStruct(Parcel parcel) {
        super(parcel);
        this.awemeId = parcel.readString();
        this.authorId = parcel.readString();
        this.secAuthorId = parcel.readString();
        this.authorName = parcel.readString();
        this.commentUserId = parcel.readString();
        this.commentUserSecId = parcel.readString();
        this.commentContent = parcel.readString();
        this.commentUserNickname = parcel.readString();
        this.commentId = parcel.readString();
        this.imageIndex = parcel.readString();
        this.shareFromKey = parcel.readString();
        this.shareFromType = parcel.readString();
        this.extra = parcel.readString();
        this.source = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoShareInfoStruct)) {
            return false;
        }
        VideoShareInfoStruct videoShareInfoStruct = (VideoShareInfoStruct) obj;
        if (unknownFields().equals(videoShareInfoStruct.unknownFields()) && Internal.equals(this.awemeId, videoShareInfoStruct.awemeId) && Internal.equals(this.authorId, videoShareInfoStruct.authorId) && Internal.equals(this.secAuthorId, videoShareInfoStruct.secAuthorId) && Internal.equals(this.authorName, videoShareInfoStruct.authorName) && Internal.equals(this.commentUserId, videoShareInfoStruct.commentUserId) && Internal.equals(this.commentUserSecId, videoShareInfoStruct.commentUserSecId) && Internal.equals(this.commentContent, videoShareInfoStruct.commentContent) && Internal.equals(this.commentUserNickname, videoShareInfoStruct.commentUserNickname) && Internal.equals(this.commentId, videoShareInfoStruct.commentId) && Internal.equals(this.imageIndex, videoShareInfoStruct.imageIndex) && Internal.equals(this.shareFromKey, videoShareInfoStruct.shareFromKey) && Internal.equals(this.shareFromType, videoShareInfoStruct.shareFromType) && Internal.equals(this.extra, videoShareInfoStruct.extra) && Internal.equals(this.source, videoShareInfoStruct.source)) {
            return true;
        }
        return false;
    }

    public VideoShareInfoStruct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, ByteString.EMPTY);
    }

    public VideoShareInfoStruct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, ByteString byteString) {
        super(ADAPTER, byteString);
        this.awemeId = str;
        this.authorId = str2;
        this.secAuthorId = str3;
        this.authorName = str4;
        this.commentUserId = str5;
        this.commentUserSecId = str6;
        this.commentContent = str7;
        this.commentUserNickname = str8;
        this.commentId = str9;
        this.imageIndex = str10;
        this.shareFromKey = str11;
        this.shareFromType = str12;
        this.extra = str13;
        this.source = str14;
    }
}
