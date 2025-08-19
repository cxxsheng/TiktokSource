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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class QaCommentStruct extends Message<QaCommentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("comment_deleted")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public boolean commentDeleted;

    @SerializedName("comment_sticker")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel commentSticker;

    @SerializedName("comment_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String commentText;
    public static final Parcelable.Creator<QaCommentStruct> CREATOR = new C445510HSg(QaCommentStruct.class);
    public static final ProtoAdapter<QaCommentStruct> ADAPTER = new ProtoAdapter_QaCommentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.commentText);
        parcel.writeByte(this.commentDeleted ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.commentSticker, i);
    }

    public static final class ProtoAdapter_QaCommentStruct extends ProtoAdapter<QaCommentStruct> {
        public ProtoAdapter_QaCommentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, QaCommentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(QaCommentStruct qaCommentStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, qaCommentStruct.commentText) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(qaCommentStruct.commentDeleted)) + UrlModel.ADAPTER.encodedSizeWithTag(3, qaCommentStruct.commentSticker) + qaCommentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public QaCommentStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.comment_sticker(UrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.comment_deleted(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.comment_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, QaCommentStruct qaCommentStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, qaCommentStruct.commentText);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(qaCommentStruct.commentDeleted));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, qaCommentStruct.commentSticker);
            protoWriter.writeBytes(qaCommentStruct.unknownFields());
        }
    }

    public QaCommentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<QaCommentStruct, Builder> {
        public boolean comment_deleted;
        public UrlModel comment_sticker;
        public String comment_text;

        @Override // com.squareup.wire.Message.Builder
        public QaCommentStruct build() {
            return new QaCommentStruct(this.comment_text, Boolean.valueOf(this.comment_deleted), this.comment_sticker, buildUnknownFields());
        }

        public Builder comment_sticker(UrlModel urlModel) {
            this.comment_sticker = urlModel;
            return this;
        }

        public Builder comment_text(String str) {
            this.comment_text = str;
            return this;
        }

        public Builder comment_deleted(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.comment_deleted = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.comment_text = this.commentText;
        builder.comment_deleted = this.commentDeleted;
        builder.comment_sticker = this.commentSticker;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.commentText, Boolean.valueOf(this.commentDeleted), this.commentSticker);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.commentText != null) {
            sb.append(", comment_text=");
            sb.append(this.commentText);
        }
        sb.append(", comment_deleted=");
        sb.append(this.commentDeleted);
        if (this.commentSticker != null) {
            sb.append(", comment_sticker=");
            sb.append(this.commentSticker);
        }
        sb.replace(0, 2, "QaCommentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public QaCommentStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.commentText = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.commentDeleted = z;
        this.commentSticker = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QaCommentStruct)) {
            return false;
        }
        QaCommentStruct qaCommentStruct = (QaCommentStruct) obj;
        if (unknownFields().equals(qaCommentStruct.unknownFields()) && Internal.equals(this.commentText, qaCommentStruct.commentText) && Internal.equals(Boolean.valueOf(this.commentDeleted), Boolean.valueOf(qaCommentStruct.commentDeleted)) && Internal.equals(this.commentSticker, qaCommentStruct.commentSticker)) {
            return true;
        }
        return false;
    }

    public QaCommentStruct(String str, Boolean bool, UrlModel urlModel) {
        this(str, bool, urlModel, ByteString.EMPTY);
    }

    public QaCommentStruct(String str, Boolean bool, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.commentText = str;
        this.commentDeleted = bool.booleanValue();
        this.commentSticker = urlModel;
    }
}
