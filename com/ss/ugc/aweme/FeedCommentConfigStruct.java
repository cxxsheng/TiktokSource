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

/* loaded from: classes37.dex */
public final class FeedCommentConfigStruct extends Message<FeedCommentConfigStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("author_audit_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int authorAuditStatus;

    @SerializedName("comment_bar_config")
    @WireField(adapter = "com.ss.ugc.aweme.CommentBarStruct#ADAPTER", tag = 3)
    public CommentBarStruct commentBarConfig;

    @SerializedName("comment_screenshot_item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long commentScreenshotItemId;

    @SerializedName("common_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String commonData;

    @SerializedName("common_flags")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String commonFlags;

    @SerializedName("image_challenge")
    @WireField(adapter = "com.ss.ugc.aweme.ImageChallengeStruct#ADAPTER", tag = 5)
    public ImageChallengeStruct imageChallenge;

    @SerializedName("input_config_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String inputConfigText;

    @SerializedName("show_comment_bottom_input")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean showCommentBottomInput;
    public static final Parcelable.Creator<FeedCommentConfigStruct> CREATOR = new C445510HSg(FeedCommentConfigStruct.class);
    public static final ProtoAdapter<FeedCommentConfigStruct> ADAPTER = new ProtoAdapter_FeedCommentConfigStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.inputConfigText);
        parcel.writeInt(this.authorAuditStatus);
        parcel.writeParcelable(this.commentBarConfig, i);
        parcel.writeByte(this.showCommentBottomInput ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.imageChallenge, i);
        parcel.writeLong(this.commentScreenshotItemId);
        parcel.writeString(this.commonFlags);
        parcel.writeString(this.commonData);
    }

    public static final class ProtoAdapter_FeedCommentConfigStruct extends ProtoAdapter<FeedCommentConfigStruct> {
        public ProtoAdapter_FeedCommentConfigStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCommentConfigStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCommentConfigStruct feedCommentConfigStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCommentConfigStruct.inputConfigText) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(feedCommentConfigStruct.authorAuditStatus)) + CommentBarStruct.ADAPTER.encodedSizeWithTag(3, feedCommentConfigStruct.commentBarConfig) + ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(feedCommentConfigStruct.showCommentBottomInput)) + ImageChallengeStruct.ADAPTER.encodedSizeWithTag(5, feedCommentConfigStruct.imageChallenge) + ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(feedCommentConfigStruct.commentScreenshotItemId)) + protoAdapter.encodedSizeWithTag(7, feedCommentConfigStruct.commonFlags) + protoAdapter.encodedSizeWithTag(8, feedCommentConfigStruct.commonData) + feedCommentConfigStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCommentConfigStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.input_config_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.author_audit_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.comment_bar_config(CommentBarStruct.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.show_comment_bottom_input(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.image_challenge(ImageChallengeStruct.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.comment_screenshot_item_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.common_flags(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.common_data(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedCommentConfigStruct feedCommentConfigStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCommentConfigStruct.inputConfigText);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(feedCommentConfigStruct.authorAuditStatus));
            CommentBarStruct.ADAPTER.encodeWithTag(protoWriter, 3, feedCommentConfigStruct.commentBarConfig);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(feedCommentConfigStruct.showCommentBottomInput));
            ImageChallengeStruct.ADAPTER.encodeWithTag(protoWriter, 5, feedCommentConfigStruct.imageChallenge);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(feedCommentConfigStruct.commentScreenshotItemId));
            protoAdapter.encodeWithTag(protoWriter, 7, feedCommentConfigStruct.commonFlags);
            protoAdapter.encodeWithTag(protoWriter, 8, feedCommentConfigStruct.commonData);
            protoWriter.writeBytes(feedCommentConfigStruct.unknownFields());
        }
    }

    public FeedCommentConfigStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCommentConfigStruct, Builder> {
        public int author_audit_status;
        public CommentBarStruct comment_bar_config;
        public long comment_screenshot_item_id;
        public String common_data;
        public String common_flags;
        public ImageChallengeStruct image_challenge;
        public String input_config_text;
        public boolean show_comment_bottom_input;

        @Override // com.squareup.wire.Message.Builder
        public FeedCommentConfigStruct build() {
            return new FeedCommentConfigStruct(this.input_config_text, Integer.valueOf(this.author_audit_status), this.comment_bar_config, Boolean.valueOf(this.show_comment_bottom_input), this.image_challenge, Long.valueOf(this.comment_screenshot_item_id), this.common_flags, this.common_data, buildUnknownFields());
        }

        public Builder comment_bar_config(CommentBarStruct commentBarStruct) {
            this.comment_bar_config = commentBarStruct;
            return this;
        }

        public Builder common_data(String str) {
            this.common_data = str;
            return this;
        }

        public Builder common_flags(String str) {
            this.common_flags = str;
            return this;
        }

        public Builder image_challenge(ImageChallengeStruct imageChallengeStruct) {
            this.image_challenge = imageChallengeStruct;
            return this;
        }

        public Builder input_config_text(String str) {
            this.input_config_text = str;
            return this;
        }

        public Builder author_audit_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.author_audit_status = num.intValue();
            return this;
        }

        public Builder comment_screenshot_item_id(Long l) {
            if (l == null) {
                return this;
            }
            this.comment_screenshot_item_id = l.longValue();
            return this;
        }

        public Builder show_comment_bottom_input(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_comment_bottom_input = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.input_config_text = this.inputConfigText;
        builder.author_audit_status = this.authorAuditStatus;
        builder.comment_bar_config = this.commentBarConfig;
        builder.show_comment_bottom_input = this.showCommentBottomInput;
        builder.image_challenge = this.imageChallenge;
        builder.comment_screenshot_item_id = this.commentScreenshotItemId;
        builder.common_flags = this.commonFlags;
        builder.common_data = this.commonData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.inputConfigText, Integer.valueOf(this.authorAuditStatus), this.commentBarConfig, Boolean.valueOf(this.showCommentBottomInput), this.imageChallenge, Long.valueOf(this.commentScreenshotItemId), this.commonFlags, this.commonData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.inputConfigText != null) {
            sb.append(", input_config_text=");
            sb.append(this.inputConfigText);
        }
        sb.append(", author_audit_status=");
        sb.append(this.authorAuditStatus);
        if (this.commentBarConfig != null) {
            sb.append(", comment_bar_config=");
            sb.append(this.commentBarConfig);
        }
        sb.append(", show_comment_bottom_input=");
        sb.append(this.showCommentBottomInput);
        if (this.imageChallenge != null) {
            sb.append(", image_challenge=");
            sb.append(this.imageChallenge);
        }
        sb.append(", comment_screenshot_item_id=");
        sb.append(this.commentScreenshotItemId);
        if (this.commonFlags != null) {
            sb.append(", common_flags=");
            sb.append(this.commonFlags);
        }
        if (this.commonData != null) {
            sb.append(", common_data=");
            sb.append(this.commonData);
        }
        sb.replace(0, 2, "FeedCommentConfigStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCommentConfigStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.inputConfigText = parcel.readString();
        this.authorAuditStatus = parcel.readInt();
        this.commentBarConfig = (CommentBarStruct) parcel.readParcelable(CommentBarStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showCommentBottomInput = z;
        this.imageChallenge = (ImageChallengeStruct) parcel.readParcelable(ImageChallengeStruct.class.getClassLoader());
        this.commentScreenshotItemId = parcel.readLong();
        this.commonFlags = parcel.readString();
        this.commonData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCommentConfigStruct)) {
            return false;
        }
        FeedCommentConfigStruct feedCommentConfigStruct = (FeedCommentConfigStruct) obj;
        if (unknownFields().equals(feedCommentConfigStruct.unknownFields()) && Internal.equals(this.inputConfigText, feedCommentConfigStruct.inputConfigText) && Internal.equals(Integer.valueOf(this.authorAuditStatus), Integer.valueOf(feedCommentConfigStruct.authorAuditStatus)) && Internal.equals(this.commentBarConfig, feedCommentConfigStruct.commentBarConfig) && Internal.equals(Boolean.valueOf(this.showCommentBottomInput), Boolean.valueOf(feedCommentConfigStruct.showCommentBottomInput)) && Internal.equals(this.imageChallenge, feedCommentConfigStruct.imageChallenge) && Internal.equals(Long.valueOf(this.commentScreenshotItemId), Long.valueOf(feedCommentConfigStruct.commentScreenshotItemId)) && Internal.equals(this.commonFlags, feedCommentConfigStruct.commonFlags) && Internal.equals(this.commonData, feedCommentConfigStruct.commonData)) {
            return true;
        }
        return false;
    }

    public FeedCommentConfigStruct(String str, Integer num, CommentBarStruct commentBarStruct, Boolean bool, ImageChallengeStruct imageChallengeStruct, Long l, String str2, String str3) {
        this(str, num, commentBarStruct, bool, imageChallengeStruct, l, str2, str3, ByteString.EMPTY);
    }

    public FeedCommentConfigStruct(String str, Integer num, CommentBarStruct commentBarStruct, Boolean bool, ImageChallengeStruct imageChallengeStruct, Long l, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.inputConfigText = str;
        this.authorAuditStatus = num.intValue();
        this.commentBarConfig = commentBarStruct;
        this.showCommentBottomInput = bool.booleanValue();
        this.imageChallenge = imageChallengeStruct;
        this.commentScreenshotItemId = l.longValue();
        this.commonFlags = str2;
        this.commonData = str3;
    }
}
