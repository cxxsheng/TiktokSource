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
public final class ImGroupStickerStruct extends Message<ImGroupStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("conversation_short_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long conversationShortId;

    @SerializedName("group_create_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String groupCreateType;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;
    public static final Parcelable.Creator<ImGroupStickerStruct> CREATOR = new C445510HSg(ImGroupStickerStruct.class);
    public static final ProtoAdapter<ImGroupStickerStruct> ADAPTER = new ProtoAdapter_ImGroupStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.conversationShortId);
        parcel.writeString(this.name);
        parcel.writeString(this.groupCreateType);
    }

    public static final class ProtoAdapter_ImGroupStickerStruct extends ProtoAdapter<ImGroupStickerStruct> {
        public ProtoAdapter_ImGroupStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImGroupStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImGroupStickerStruct imGroupStickerStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(imGroupStickerStruct.conversationShortId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, imGroupStickerStruct.name) + protoAdapter.encodedSizeWithTag(3, imGroupStickerStruct.groupCreateType) + imGroupStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImGroupStickerStruct decode(ProtoReader protoReader) {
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
                                builder.group_create_type(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImGroupStickerStruct imGroupStickerStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(imGroupStickerStruct.conversationShortId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, imGroupStickerStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 3, imGroupStickerStruct.groupCreateType);
            protoWriter.writeBytes(imGroupStickerStruct.unknownFields());
        }
    }

    public ImGroupStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImGroupStickerStruct, Builder> {
        public long conversation_short_id;
        public String group_create_type;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public ImGroupStickerStruct build() {
            return new ImGroupStickerStruct(Long.valueOf(this.conversation_short_id), this.name, this.group_create_type, buildUnknownFields());
        }

        public Builder group_create_type(String str) {
            this.group_create_type = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            if (l == null) {
                return this;
            }
            this.conversation_short_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversationShortId;
        builder.name = this.name;
        builder.group_create_type = this.groupCreateType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.conversationShortId), this.name, this.groupCreateType);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversationShortId);
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.groupCreateType != null) {
            sb.append(", group_create_type=");
            sb.append(this.groupCreateType);
        }
        sb.replace(0, 2, "ImGroupStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImGroupStickerStruct(Parcel parcel) {
        super(parcel);
        this.conversationShortId = parcel.readLong();
        this.name = parcel.readString();
        this.groupCreateType = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImGroupStickerStruct)) {
            return false;
        }
        ImGroupStickerStruct imGroupStickerStruct = (ImGroupStickerStruct) obj;
        if (unknownFields().equals(imGroupStickerStruct.unknownFields()) && Internal.equals(Long.valueOf(this.conversationShortId), Long.valueOf(imGroupStickerStruct.conversationShortId)) && Internal.equals(this.name, imGroupStickerStruct.name) && Internal.equals(this.groupCreateType, imGroupStickerStruct.groupCreateType)) {
            return true;
        }
        return false;
    }

    public ImGroupStickerStruct(Long l, String str, String str2) {
        this(l, str, str2, ByteString.EMPTY);
    }

    public ImGroupStickerStruct(Long l, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversationShortId = l.longValue();
        this.name = str;
        this.groupCreateType = str2;
    }
}
