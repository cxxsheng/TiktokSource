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
public final class XiGuaBaseInfo extends Message<XiGuaBaseInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long itemId;

    @SerializedName("star_altar_order_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long starAltarOrderId;

    @SerializedName("star_altar_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int starAltarType;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int status;
    public static final Parcelable.Creator<XiGuaBaseInfo> CREATOR = new C445510HSg(XiGuaBaseInfo.class);
    public static final ProtoAdapter<XiGuaBaseInfo> ADAPTER = new ProtoAdapter_XiGuaBaseInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.status);
        parcel.writeLong(this.starAltarOrderId);
        parcel.writeInt(this.starAltarType);
        parcel.writeLong(this.itemId);
    }

    public static final class ProtoAdapter_XiGuaBaseInfo extends ProtoAdapter<XiGuaBaseInfo> {
        public ProtoAdapter_XiGuaBaseInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, XiGuaBaseInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(XiGuaBaseInfo xiGuaBaseInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(xiGuaBaseInfo.status));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(xiGuaBaseInfo.starAltarOrderId)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(xiGuaBaseInfo.starAltarType)) + protoAdapter2.encodedSizeWithTag(4, Long.valueOf(xiGuaBaseInfo.itemId)) + xiGuaBaseInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public XiGuaBaseInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.item_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.star_altar_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.star_altar_order_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, XiGuaBaseInfo xiGuaBaseInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(xiGuaBaseInfo.status));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(xiGuaBaseInfo.starAltarOrderId));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(xiGuaBaseInfo.starAltarType));
            protoAdapter2.encodeWithTag(protoWriter, 4, Long.valueOf(xiGuaBaseInfo.itemId));
            protoWriter.writeBytes(xiGuaBaseInfo.unknownFields());
        }
    }

    public XiGuaBaseInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.star_altar_order_id = this.starAltarOrderId;
        builder.star_altar_type = this.starAltarType;
        builder.item_id = this.itemId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<XiGuaBaseInfo, Builder> {
        public long item_id;
        public long star_altar_order_id;
        public int star_altar_type;
        public int status;

        @Override // com.squareup.wire.Message.Builder
        public XiGuaBaseInfo build() {
            return new XiGuaBaseInfo(Integer.valueOf(this.status), Long.valueOf(this.star_altar_order_id), Integer.valueOf(this.star_altar_type), Long.valueOf(this.item_id), buildUnknownFields());
        }

        public Builder item_id(Long l) {
            if (l == null) {
                return this;
            }
            this.item_id = l.longValue();
            return this;
        }

        public Builder star_altar_order_id(Long l) {
            if (l == null) {
                return this;
            }
            this.star_altar_order_id = l.longValue();
            return this;
        }

        public Builder star_altar_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.star_altar_type = num.intValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.status), Long.valueOf(this.starAltarOrderId), Integer.valueOf(this.starAltarType), Long.valueOf(this.itemId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", star_altar_order_id=");
        sb.append(this.starAltarOrderId);
        sb.append(", star_altar_type=");
        sb.append(this.starAltarType);
        sb.append(", item_id=");
        sb.append(this.itemId);
        sb.replace(0, 2, "XiGuaBaseInfo{");
        sb.append('}');
        return sb.toString();
    }

    public XiGuaBaseInfo(Parcel parcel) {
        super(parcel);
        this.status = parcel.readInt();
        this.starAltarOrderId = parcel.readLong();
        this.starAltarType = parcel.readInt();
        this.itemId = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof XiGuaBaseInfo)) {
            return false;
        }
        XiGuaBaseInfo xiGuaBaseInfo = (XiGuaBaseInfo) obj;
        if (unknownFields().equals(xiGuaBaseInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(xiGuaBaseInfo.status)) && Internal.equals(Long.valueOf(this.starAltarOrderId), Long.valueOf(xiGuaBaseInfo.starAltarOrderId)) && Internal.equals(Integer.valueOf(this.starAltarType), Integer.valueOf(xiGuaBaseInfo.starAltarType)) && Internal.equals(Long.valueOf(this.itemId), Long.valueOf(xiGuaBaseInfo.itemId))) {
            return true;
        }
        return false;
    }

    public XiGuaBaseInfo(Integer num, Long l, Integer num2, Long l2) {
        this(num, l, num2, l2, ByteString.EMPTY);
    }

    public XiGuaBaseInfo(Integer num, Long l, Integer num2, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num.intValue();
        this.starAltarOrderId = l.longValue();
        this.starAltarType = num2.intValue();
        this.itemId = l2.longValue();
    }
}
