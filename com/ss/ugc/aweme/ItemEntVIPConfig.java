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
public final class ItemEntVIPConfig extends Message<ItemEntVIPConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean hasPaid;

    @SerializedName("vip_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int vipType;
    public static final Parcelable.Creator<ItemEntVIPConfig> CREATOR = new C445510HSg(ItemEntVIPConfig.class);
    public static final ProtoAdapter<ItemEntVIPConfig> ADAPTER = new ProtoAdapter_ItemEntVIPConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.vipType);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_ItemEntVIPConfig extends ProtoAdapter<ItemEntVIPConfig> {
        public ProtoAdapter_ItemEntVIPConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemEntVIPConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemEntVIPConfig itemEntVIPConfig) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(itemEntVIPConfig.vipType)) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(itemEntVIPConfig.hasPaid)) + itemEntVIPConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemEntVIPConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ItemEntVIPConfig itemEntVIPConfig) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(itemEntVIPConfig.vipType));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(itemEntVIPConfig.hasPaid));
            protoWriter.writeBytes(itemEntVIPConfig.unknownFields());
        }
    }

    public ItemEntVIPConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemEntVIPConfig, Builder> {
        public boolean has_paid;
        public int vip_type;

        @Override // com.squareup.wire.Message.Builder
        public ItemEntVIPConfig build() {
            return new ItemEntVIPConfig(Integer.valueOf(this.vip_type), Boolean.valueOf(this.has_paid), buildUnknownFields());
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vip_type = this.vipType;
        builder.has_paid = this.hasPaid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.vipType), Boolean.valueOf(this.hasPaid));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", vip_type=");
        sb.append(this.vipType);
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        sb.replace(0, 2, "ItemEntVIPConfig{");
        sb.append('}');
        return sb.toString();
    }

    public ItemEntVIPConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        this.vipType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasPaid = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemEntVIPConfig)) {
            return false;
        }
        ItemEntVIPConfig itemEntVIPConfig = (ItemEntVIPConfig) obj;
        if (unknownFields().equals(itemEntVIPConfig.unknownFields()) && Internal.equals(Integer.valueOf(this.vipType), Integer.valueOf(itemEntVIPConfig.vipType)) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(itemEntVIPConfig.hasPaid))) {
            return true;
        }
        return false;
    }

    public ItemEntVIPConfig(Integer num, Boolean bool) {
        this(num, bool, ByteString.EMPTY);
    }

    public ItemEntVIPConfig(Integer num, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vipType = num.intValue();
        this.hasPaid = bool.booleanValue();
    }
}
