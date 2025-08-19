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

/* loaded from: classes37.dex */
public final class LifeCardTagInteractionStickerStruct extends Message<LifeCardTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String extra;

    @SerializedName("prefix_icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int prefixIcon;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;
    public static final Parcelable.Creator<LifeCardTagInteractionStickerStruct> CREATOR = new C445510HSg(LifeCardTagInteractionStickerStruct.class);
    public static final ProtoAdapter<LifeCardTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_LifeCardTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.extra);
        parcel.writeString(this.schema);
        parcel.writeInt(this.prefixIcon);
    }

    public static final class ProtoAdapter_LifeCardTagInteractionStickerStruct extends ProtoAdapter<LifeCardTagInteractionStickerStruct> {
        public ProtoAdapter_LifeCardTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeCardTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lifeCardTagInteractionStickerStruct.extra) + protoAdapter.encodedSizeWithTag(2, lifeCardTagInteractionStickerStruct.schema) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(lifeCardTagInteractionStickerStruct.prefixIcon)) + lifeCardTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeCardTagInteractionStickerStruct decode(ProtoReader protoReader) {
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
                                builder.prefix_icon(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lifeCardTagInteractionStickerStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 2, lifeCardTagInteractionStickerStruct.schema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(lifeCardTagInteractionStickerStruct.prefixIcon));
            protoWriter.writeBytes(lifeCardTagInteractionStickerStruct.unknownFields());
        }
    }

    public LifeCardTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LifeCardTagInteractionStickerStruct, Builder> {
        public String extra;
        public int prefix_icon;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public LifeCardTagInteractionStickerStruct build() {
            return new LifeCardTagInteractionStickerStruct(this.extra, this.schema, Integer.valueOf(this.prefix_icon), buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder prefix_icon(Integer num) {
            if (num == null) {
                return this;
            }
            this.prefix_icon = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.extra = this.extra;
        builder.schema = this.schema;
        builder.prefix_icon = this.prefixIcon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.extra, this.schema, Integer.valueOf(this.prefixIcon));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", prefix_icon=");
        sb.append(this.prefixIcon);
        sb.replace(0, 2, "LifeCardTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LifeCardTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.extra = parcel.readString();
        this.schema = parcel.readString();
        this.prefixIcon = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeCardTagInteractionStickerStruct)) {
            return false;
        }
        LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct = (LifeCardTagInteractionStickerStruct) obj;
        if (unknownFields().equals(lifeCardTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.extra, lifeCardTagInteractionStickerStruct.extra) && Internal.equals(this.schema, lifeCardTagInteractionStickerStruct.schema) && Internal.equals(Integer.valueOf(this.prefixIcon), Integer.valueOf(lifeCardTagInteractionStickerStruct.prefixIcon))) {
            return true;
        }
        return false;
    }

    public LifeCardTagInteractionStickerStruct(String str, String str2, Integer num) {
        this(str, str2, num, ByteString.EMPTY);
    }

    public LifeCardTagInteractionStickerStruct(String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.extra = str;
        this.schema = str2;
        this.prefixIcon = num.intValue();
    }
}
