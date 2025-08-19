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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ImageCommentStruct extends Message<ImageCommentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("comment_highlight_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String commentHighlightSchema;

    @SerializedName("comment_highlight_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String commentHighlightText;

    @SerializedName("comment_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String commentId;

    @SerializedName("comment_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int commentType;

    @SerializedName("image_comment_version")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int imageCommentVersion;

    @SerializedName("item_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String itemDesc;

    @SerializedName("item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String itemId;

    @SerializedName("item_user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String itemUserId;

    @SerializedName("item_user_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String itemUserName;
    public static final Parcelable.Creator<ImageCommentStruct> CREATOR = new C445510HSg(ImageCommentStruct.class);
    public static final ProtoAdapter<ImageCommentStruct> ADAPTER = new ProtoAdapter_ImageCommentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.commentId);
        parcel.writeString(this.itemId);
        parcel.writeString(this.itemDesc);
        parcel.writeString(this.itemUserId);
        parcel.writeString(this.itemUserName);
        parcel.writeInt(this.imageCommentVersion);
        parcel.writeInt(this.commentType);
        parcel.writeString(this.commentHighlightText);
        parcel.writeString(this.commentHighlightSchema);
    }

    public static final class ProtoAdapter_ImageCommentStruct extends ProtoAdapter<ImageCommentStruct> {
        public ProtoAdapter_ImageCommentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageCommentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageCommentStruct imageCommentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, imageCommentStruct.commentId) + protoAdapter.encodedSizeWithTag(2, imageCommentStruct.itemId) + protoAdapter.encodedSizeWithTag(3, imageCommentStruct.itemDesc) + protoAdapter.encodedSizeWithTag(4, imageCommentStruct.itemUserId) + protoAdapter.encodedSizeWithTag(5, imageCommentStruct.itemUserName);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(imageCommentStruct.imageCommentVersion)) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(imageCommentStruct.commentType)) + protoAdapter.encodedSizeWithTag(8, imageCommentStruct.commentHighlightText) + protoAdapter.encodedSizeWithTag(9, imageCommentStruct.commentHighlightSchema) + imageCommentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageCommentStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.comment_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.item_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.item_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.item_user_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.item_user_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.image_comment_version(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.comment_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.comment_highlight_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.comment_highlight_schema(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ImageCommentStruct imageCommentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageCommentStruct.commentId);
            protoAdapter.encodeWithTag(protoWriter, 2, imageCommentStruct.itemId);
            protoAdapter.encodeWithTag(protoWriter, 3, imageCommentStruct.itemDesc);
            protoAdapter.encodeWithTag(protoWriter, 4, imageCommentStruct.itemUserId);
            protoAdapter.encodeWithTag(protoWriter, 5, imageCommentStruct.itemUserName);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(imageCommentStruct.imageCommentVersion));
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(imageCommentStruct.commentType));
            protoAdapter.encodeWithTag(protoWriter, 8, imageCommentStruct.commentHighlightText);
            protoAdapter.encodeWithTag(protoWriter, 9, imageCommentStruct.commentHighlightSchema);
            protoWriter.writeBytes(imageCommentStruct.unknownFields());
        }
    }

    public ImageCommentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageCommentStruct, Builder> {
        public String comment_highlight_schema;
        public String comment_highlight_text;
        public String comment_id;
        public int comment_type;
        public int image_comment_version;
        public String item_desc;
        public String item_id;
        public String item_user_id;
        public String item_user_name;

        @Override // com.squareup.wire.Message.Builder
        public ImageCommentStruct build() {
            return new ImageCommentStruct(this.comment_id, this.item_id, this.item_desc, this.item_user_id, this.item_user_name, Integer.valueOf(this.image_comment_version), Integer.valueOf(this.comment_type), this.comment_highlight_text, this.comment_highlight_schema, buildUnknownFields());
        }

        public Builder comment_highlight_schema(String str) {
            this.comment_highlight_schema = str;
            return this;
        }

        public Builder comment_highlight_text(String str) {
            this.comment_highlight_text = str;
            return this;
        }

        public Builder comment_id(String str) {
            this.comment_id = str;
            return this;
        }

        public Builder item_desc(String str) {
            this.item_desc = str;
            return this;
        }

        public Builder item_id(String str) {
            this.item_id = str;
            return this;
        }

        public Builder item_user_id(String str) {
            this.item_user_id = str;
            return this;
        }

        public Builder item_user_name(String str) {
            this.item_user_name = str;
            return this;
        }

        public Builder comment_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.comment_type = num.intValue();
            return this;
        }

        public Builder image_comment_version(Integer num) {
            if (num == null) {
                return this;
            }
            this.image_comment_version = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.comment_id = this.commentId;
        builder.item_id = this.itemId;
        builder.item_desc = this.itemDesc;
        builder.item_user_id = this.itemUserId;
        builder.item_user_name = this.itemUserName;
        builder.image_comment_version = this.imageCommentVersion;
        builder.comment_type = this.commentType;
        builder.comment_highlight_text = this.commentHighlightText;
        builder.comment_highlight_schema = this.commentHighlightSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.commentId, this.itemId, this.itemDesc, this.itemUserId, this.itemUserName, Integer.valueOf(this.imageCommentVersion), Integer.valueOf(this.commentType), this.commentHighlightText, this.commentHighlightSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.commentId != null) {
            sb.append(", comment_id=");
            sb.append(this.commentId);
        }
        if (this.itemId != null) {
            sb.append(", item_id=");
            sb.append(this.itemId);
        }
        if (this.itemDesc != null) {
            sb.append(", item_desc=");
            sb.append(this.itemDesc);
        }
        if (this.itemUserId != null) {
            sb.append(", item_user_id=");
            sb.append(this.itemUserId);
        }
        if (this.itemUserName != null) {
            sb.append(", item_user_name=");
            sb.append(this.itemUserName);
        }
        sb.append(", image_comment_version=");
        sb.append(this.imageCommentVersion);
        sb.append(", comment_type=");
        sb.append(this.commentType);
        if (this.commentHighlightText != null) {
            sb.append(", comment_highlight_text=");
            sb.append(this.commentHighlightText);
        }
        if (this.commentHighlightSchema != null) {
            sb.append(", comment_highlight_schema=");
            sb.append(this.commentHighlightSchema);
        }
        sb.replace(0, 2, "ImageCommentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImageCommentStruct(Parcel parcel) {
        super(parcel);
        this.commentId = parcel.readString();
        this.itemId = parcel.readString();
        this.itemDesc = parcel.readString();
        this.itemUserId = parcel.readString();
        this.itemUserName = parcel.readString();
        this.imageCommentVersion = parcel.readInt();
        this.commentType = parcel.readInt();
        this.commentHighlightText = parcel.readString();
        this.commentHighlightSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageCommentStruct)) {
            return false;
        }
        ImageCommentStruct imageCommentStruct = (ImageCommentStruct) obj;
        if (unknownFields().equals(imageCommentStruct.unknownFields()) && Internal.equals(this.commentId, imageCommentStruct.commentId) && Internal.equals(this.itemId, imageCommentStruct.itemId) && Internal.equals(this.itemDesc, imageCommentStruct.itemDesc) && Internal.equals(this.itemUserId, imageCommentStruct.itemUserId) && Internal.equals(this.itemUserName, imageCommentStruct.itemUserName) && Internal.equals(Integer.valueOf(this.imageCommentVersion), Integer.valueOf(imageCommentStruct.imageCommentVersion)) && Internal.equals(Integer.valueOf(this.commentType), Integer.valueOf(imageCommentStruct.commentType)) && Internal.equals(this.commentHighlightText, imageCommentStruct.commentHighlightText) && Internal.equals(this.commentHighlightSchema, imageCommentStruct.commentHighlightSchema)) {
            return true;
        }
        return false;
    }

    public ImageCommentStruct(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, String str7) {
        this(str, str2, str3, str4, str5, num, num2, str6, str7, ByteString.EMPTY);
    }

    public ImageCommentStruct(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.commentId = str;
        this.itemId = str2;
        this.itemDesc = str3;
        this.itemUserId = str4;
        this.itemUserName = str5;
        this.imageCommentVersion = num.intValue();
        this.commentType = num2.intValue();
        this.commentHighlightText = str6;
        this.commentHighlightSchema = str7;
    }
}
