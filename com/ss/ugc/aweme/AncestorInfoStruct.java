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
public final class AncestorInfoStruct extends Message<AncestorInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("gid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long gid;

    @SerializedName("product_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int productId;

    @SerializedName("uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long uid;
    public static final Parcelable.Creator<AncestorInfoStruct> CREATOR = new C445510HSg(AncestorInfoStruct.class);
    public static final ProtoAdapter<AncestorInfoStruct> ADAPTER = new ProtoAdapter_AncestorInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.productId);
        parcel.writeLong(this.gid);
        parcel.writeLong(this.uid);
    }

    public static final class ProtoAdapter_AncestorInfoStruct extends ProtoAdapter<AncestorInfoStruct> {
        public ProtoAdapter_AncestorInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AncestorInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AncestorInfoStruct ancestorInfoStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(ancestorInfoStruct.productId));
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(ancestorInfoStruct.gid)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(ancestorInfoStruct.uid)) + ancestorInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AncestorInfoStruct decode(ProtoReader protoReader) {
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
                                builder.uid(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.gid(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.product_id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AncestorInfoStruct ancestorInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(ancestorInfoStruct.productId));
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(ancestorInfoStruct.gid));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(ancestorInfoStruct.uid));
            protoWriter.writeBytes(ancestorInfoStruct.unknownFields());
        }
    }

    public AncestorInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AncestorInfoStruct, Builder> {
        public long gid;
        public int product_id;
        public long uid;

        @Override // com.squareup.wire.Message.Builder
        public AncestorInfoStruct build() {
            return new AncestorInfoStruct(Integer.valueOf(this.product_id), Long.valueOf(this.gid), Long.valueOf(this.uid), buildUnknownFields());
        }

        public Builder gid(Long l) {
            if (l == null) {
                return this;
            }
            this.gid = l.longValue();
            return this;
        }

        public Builder product_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.product_id = num.intValue();
            return this;
        }

        public Builder uid(Long l) {
            if (l == null) {
                return this;
            }
            this.uid = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product_id = this.productId;
        builder.gid = this.gid;
        builder.uid = this.uid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.productId), Long.valueOf(this.gid), Long.valueOf(this.uid));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", product_id=");
        sb.append(this.productId);
        sb.append(", gid=");
        sb.append(this.gid);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.replace(0, 2, "AncestorInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AncestorInfoStruct(Parcel parcel) {
        super(parcel);
        this.productId = parcel.readInt();
        this.gid = parcel.readLong();
        this.uid = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AncestorInfoStruct)) {
            return false;
        }
        AncestorInfoStruct ancestorInfoStruct = (AncestorInfoStruct) obj;
        if (unknownFields().equals(ancestorInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.productId), Integer.valueOf(ancestorInfoStruct.productId)) && Internal.equals(Long.valueOf(this.gid), Long.valueOf(ancestorInfoStruct.gid)) && Internal.equals(Long.valueOf(this.uid), Long.valueOf(ancestorInfoStruct.uid))) {
            return true;
        }
        return false;
    }

    public AncestorInfoStruct(Integer num, Long l, Long l2) {
        this(num, l, l2, ByteString.EMPTY);
    }

    public AncestorInfoStruct(Integer num, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.productId = num.intValue();
        this.gid = l.longValue();
        this.uid = l2.longValue();
    }
}
