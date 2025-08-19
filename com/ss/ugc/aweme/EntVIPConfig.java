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
public final class EntVIPConfig extends Message<EntVIPConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("buy_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String buySchema;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean hasPaid;

    @SerializedName("library_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String librarySchema;

    @SerializedName("product_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long productId;

    @SerializedName("vip_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int vipType;
    public static final Parcelable.Creator<EntVIPConfig> CREATOR = new C445510HSg(EntVIPConfig.class);
    public static final ProtoAdapter<EntVIPConfig> ADAPTER = new ProtoAdapter_EntVIPConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.vipType);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.productId);
        parcel.writeString(this.buySchema);
        parcel.writeString(this.librarySchema);
    }

    public static final class ProtoAdapter_EntVIPConfig extends ProtoAdapter<EntVIPConfig> {
        public ProtoAdapter_EntVIPConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, EntVIPConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntVIPConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.library_schema(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.buy_schema(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.product_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_paid(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.vip_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntVIPConfig entVIPConfig) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(entVIPConfig.vipType)) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(entVIPConfig.hasPaid)) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(entVIPConfig.productId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, entVIPConfig.buySchema) + protoAdapter.encodedSizeWithTag(5, entVIPConfig.librarySchema) + entVIPConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntVIPConfig entVIPConfig) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(entVIPConfig.vipType));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(entVIPConfig.hasPaid));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(entVIPConfig.productId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 4, entVIPConfig.buySchema);
            protoAdapter.encodeWithTag(protoWriter, 5, entVIPConfig.librarySchema);
            protoWriter.writeBytes(entVIPConfig.unknownFields());
        }
    }

    public EntVIPConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntVIPConfig, Builder> {
        public String buy_schema;
        public boolean has_paid;
        public String library_schema;
        public long product_id;
        public int vip_type;

        @Override // com.squareup.wire.Message.Builder
        public EntVIPConfig build() {
            return new EntVIPConfig(Integer.valueOf(this.vip_type), Boolean.valueOf(this.has_paid), Long.valueOf(this.product_id), this.buy_schema, this.library_schema, buildUnknownFields());
        }

        public Builder buy_schema(String str) {
            this.buy_schema = str;
            return this;
        }

        public Builder library_schema(String str) {
            this.library_schema = str;
            return this;
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
            return this;
        }

        public Builder product_id(Long l) {
            if (l == null) {
                return this;
            }
            this.product_id = l.longValue();
            return this;
        }

        public Builder vip_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.vip_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.vipType), Boolean.valueOf(this.hasPaid), Long.valueOf(this.productId), this.buySchema, this.librarySchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vip_type = this.vipType;
        builder.has_paid = this.hasPaid;
        builder.product_id = this.productId;
        builder.buy_schema = this.buySchema;
        builder.library_schema = this.librarySchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", vip_type=");
        sb.append(this.vipType);
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        sb.append(", product_id=");
        sb.append(this.productId);
        if (this.buySchema != null) {
            sb.append(", buy_schema=");
            sb.append(this.buySchema);
        }
        if (this.librarySchema != null) {
            sb.append(", library_schema=");
            sb.append(this.librarySchema);
        }
        sb.replace(0, 2, "EntVIPConfig{");
        sb.append('}');
        return sb.toString();
    }

    public EntVIPConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        this.vipType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasPaid = z;
        this.productId = parcel.readLong();
        this.buySchema = parcel.readString();
        this.librarySchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntVIPConfig)) {
            return false;
        }
        EntVIPConfig entVIPConfig = (EntVIPConfig) obj;
        if (unknownFields().equals(entVIPConfig.unknownFields()) && Internal.equals(Integer.valueOf(this.vipType), Integer.valueOf(entVIPConfig.vipType)) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(entVIPConfig.hasPaid)) && Internal.equals(Long.valueOf(this.productId), Long.valueOf(entVIPConfig.productId)) && Internal.equals(this.buySchema, entVIPConfig.buySchema) && Internal.equals(this.librarySchema, entVIPConfig.librarySchema)) {
            return true;
        }
        return false;
    }

    public EntVIPConfig(Integer num, Boolean bool, Long l, String str, String str2) {
        this(num, bool, l, str, str2, ByteString.EMPTY);
    }

    public EntVIPConfig(Integer num, Boolean bool, Long l, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vipType = num.intValue();
        this.hasPaid = bool.booleanValue();
        this.productId = l.longValue();
        this.buySchema = str;
        this.librarySchema = str2;
    }
}
