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
public final class IMShareRecordStruct extends Message<IMShareRecordStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("attach_client_message_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String attachClientMessageId;

    @SerializedName("attach_msg_content")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String attachMsgContent;

    @SerializedName("attach_msg_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long attachMsgId;

    @SerializedName("client_message_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String clientMessageId;

    @SerializedName("conv_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String convId;

    @SerializedName("conv_short_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long convShortId;

    @SerializedName("from_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long fromUid;

    @SerializedName("message_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long messageId;

    @SerializedName("share_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String shareId;
    public static final Parcelable.Creator<IMShareRecordStruct> CREATOR = new C445510HSg(IMShareRecordStruct.class);
    public static final ProtoAdapter<IMShareRecordStruct> ADAPTER = new ProtoAdapter_IMShareRecordStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.fromUid);
        parcel.writeLong(this.messageId);
        parcel.writeLong(this.convShortId);
        parcel.writeString(this.clientMessageId);
        parcel.writeString(this.convId);
        parcel.writeLong(this.attachMsgId);
        parcel.writeString(this.attachMsgContent);
        parcel.writeString(this.attachClientMessageId);
        parcel.writeString(this.shareId);
    }

    public static final class ProtoAdapter_IMShareRecordStruct extends ProtoAdapter<IMShareRecordStruct> {
        public ProtoAdapter_IMShareRecordStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, IMShareRecordStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IMShareRecordStruct iMShareRecordStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(iMShareRecordStruct.fromUid)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(iMShareRecordStruct.messageId)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(iMShareRecordStruct.convShortId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, iMShareRecordStruct.clientMessageId) + protoAdapter2.encodedSizeWithTag(5, iMShareRecordStruct.convId) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(iMShareRecordStruct.attachMsgId)) + protoAdapter2.encodedSizeWithTag(7, iMShareRecordStruct.attachMsgContent) + protoAdapter2.encodedSizeWithTag(8, iMShareRecordStruct.attachClientMessageId) + protoAdapter2.encodedSizeWithTag(9, iMShareRecordStruct.shareId) + iMShareRecordStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IMShareRecordStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.from_uid(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.conv_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.attach_msg_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.attach_msg_content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.attach_client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.share_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, IMShareRecordStruct iMShareRecordStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(iMShareRecordStruct.fromUid));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(iMShareRecordStruct.messageId));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(iMShareRecordStruct.convShortId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, iMShareRecordStruct.clientMessageId);
            protoAdapter2.encodeWithTag(protoWriter, 5, iMShareRecordStruct.convId);
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(iMShareRecordStruct.attachMsgId));
            protoAdapter2.encodeWithTag(protoWriter, 7, iMShareRecordStruct.attachMsgContent);
            protoAdapter2.encodeWithTag(protoWriter, 8, iMShareRecordStruct.attachClientMessageId);
            protoAdapter2.encodeWithTag(protoWriter, 9, iMShareRecordStruct.shareId);
            protoWriter.writeBytes(iMShareRecordStruct.unknownFields());
        }
    }

    public IMShareRecordStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<IMShareRecordStruct, Builder> {
        public String attach_client_message_id;
        public String attach_msg_content;
        public long attach_msg_id;
        public String client_message_id;
        public String conv_id;
        public long conv_short_id;
        public long from_uid;
        public long message_id;
        public String share_id;

        @Override // com.squareup.wire.Message.Builder
        public IMShareRecordStruct build() {
            return new IMShareRecordStruct(Long.valueOf(this.from_uid), Long.valueOf(this.message_id), Long.valueOf(this.conv_short_id), this.client_message_id, this.conv_id, Long.valueOf(this.attach_msg_id), this.attach_msg_content, this.attach_client_message_id, this.share_id, buildUnknownFields());
        }

        public Builder attach_client_message_id(String str) {
            this.attach_client_message_id = str;
            return this;
        }

        public Builder attach_msg_content(String str) {
            this.attach_msg_content = str;
            return this;
        }

        public Builder client_message_id(String str) {
            this.client_message_id = str;
            return this;
        }

        public Builder conv_id(String str) {
            this.conv_id = str;
            return this;
        }

        public Builder share_id(String str) {
            this.share_id = str;
            return this;
        }

        public Builder attach_msg_id(Long l) {
            if (l == null) {
                return this;
            }
            this.attach_msg_id = l.longValue();
            return this;
        }

        public Builder conv_short_id(Long l) {
            if (l == null) {
                return this;
            }
            this.conv_short_id = l.longValue();
            return this;
        }

        public Builder from_uid(Long l) {
            if (l == null) {
                return this;
            }
            this.from_uid = l.longValue();
            return this;
        }

        public Builder message_id(Long l) {
            if (l == null) {
                return this;
            }
            this.message_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.from_uid = this.fromUid;
        builder.message_id = this.messageId;
        builder.conv_short_id = this.convShortId;
        builder.client_message_id = this.clientMessageId;
        builder.conv_id = this.convId;
        builder.attach_msg_id = this.attachMsgId;
        builder.attach_msg_content = this.attachMsgContent;
        builder.attach_client_message_id = this.attachClientMessageId;
        builder.share_id = this.shareId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.fromUid), Long.valueOf(this.messageId), Long.valueOf(this.convShortId), this.clientMessageId, this.convId, Long.valueOf(this.attachMsgId), this.attachMsgContent, this.attachClientMessageId, this.shareId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", from_uid=");
        sb.append(this.fromUid);
        sb.append(", message_id=");
        sb.append(this.messageId);
        sb.append(", conv_short_id=");
        sb.append(this.convShortId);
        if (this.clientMessageId != null) {
            sb.append(", client_message_id=");
            sb.append(this.clientMessageId);
        }
        if (this.convId != null) {
            sb.append(", conv_id=");
            sb.append(this.convId);
        }
        sb.append(", attach_msg_id=");
        sb.append(this.attachMsgId);
        if (this.attachMsgContent != null) {
            sb.append(", attach_msg_content=");
            sb.append(this.attachMsgContent);
        }
        if (this.attachClientMessageId != null) {
            sb.append(", attach_client_message_id=");
            sb.append(this.attachClientMessageId);
        }
        if (this.shareId != null) {
            sb.append(", share_id=");
            sb.append(this.shareId);
        }
        sb.replace(0, 2, "IMShareRecordStruct{");
        sb.append('}');
        return sb.toString();
    }

    public IMShareRecordStruct(Parcel parcel) {
        super(parcel);
        this.fromUid = parcel.readLong();
        this.messageId = parcel.readLong();
        this.convShortId = parcel.readLong();
        this.clientMessageId = parcel.readString();
        this.convId = parcel.readString();
        this.attachMsgId = parcel.readLong();
        this.attachMsgContent = parcel.readString();
        this.attachClientMessageId = parcel.readString();
        this.shareId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IMShareRecordStruct)) {
            return false;
        }
        IMShareRecordStruct iMShareRecordStruct = (IMShareRecordStruct) obj;
        if (unknownFields().equals(iMShareRecordStruct.unknownFields()) && Internal.equals(Long.valueOf(this.fromUid), Long.valueOf(iMShareRecordStruct.fromUid)) && Internal.equals(Long.valueOf(this.messageId), Long.valueOf(iMShareRecordStruct.messageId)) && Internal.equals(Long.valueOf(this.convShortId), Long.valueOf(iMShareRecordStruct.convShortId)) && Internal.equals(this.clientMessageId, iMShareRecordStruct.clientMessageId) && Internal.equals(this.convId, iMShareRecordStruct.convId) && Internal.equals(Long.valueOf(this.attachMsgId), Long.valueOf(iMShareRecordStruct.attachMsgId)) && Internal.equals(this.attachMsgContent, iMShareRecordStruct.attachMsgContent) && Internal.equals(this.attachClientMessageId, iMShareRecordStruct.attachClientMessageId) && Internal.equals(this.shareId, iMShareRecordStruct.shareId)) {
            return true;
        }
        return false;
    }

    public IMShareRecordStruct(Long l, Long l2, Long l3, String str, String str2, Long l4, String str3, String str4, String str5) {
        this(l, l2, l3, str, str2, l4, str3, str4, str5, ByteString.EMPTY);
    }

    public IMShareRecordStruct(Long l, Long l2, Long l3, String str, String str2, Long l4, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.fromUid = l.longValue();
        this.messageId = l2.longValue();
        this.convShortId = l3.longValue();
        this.clientMessageId = str;
        this.convId = str2;
        this.attachMsgId = l4.longValue();
        this.attachMsgContent = str3;
        this.attachClientMessageId = str4;
        this.shareId = str5;
    }
}
