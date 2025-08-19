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
public final class DistributeCircleStruct extends Message<DistributeCircleStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("campus_block_interaction")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean campusBlockInteraction;

    @SerializedName("distribute_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int distributeType;

    @SerializedName("is_campus")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean isCampus;
    public static final Parcelable.Creator<DistributeCircleStruct> CREATOR = new C445510HSg(DistributeCircleStruct.class);
    public static final ProtoAdapter<DistributeCircleStruct> ADAPTER = new ProtoAdapter_DistributeCircleStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.distributeType);
        parcel.writeByte(this.campusBlockInteraction ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCampus ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_DistributeCircleStruct extends ProtoAdapter<DistributeCircleStruct> {
        public ProtoAdapter_DistributeCircleStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DistributeCircleStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DistributeCircleStruct distributeCircleStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(distributeCircleStruct.distributeType));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(distributeCircleStruct.campusBlockInteraction)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(distributeCircleStruct.isCampus)) + distributeCircleStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DistributeCircleStruct decode(ProtoReader protoReader) {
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
                                builder.is_campus(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.campus_block_interaction(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.distribute_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DistributeCircleStruct distributeCircleStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(distributeCircleStruct.distributeType));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(distributeCircleStruct.campusBlockInteraction));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(distributeCircleStruct.isCampus));
            protoWriter.writeBytes(distributeCircleStruct.unknownFields());
        }
    }

    public DistributeCircleStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DistributeCircleStruct, Builder> {
        public boolean campus_block_interaction;
        public int distribute_type;
        public boolean is_campus;

        @Override // com.squareup.wire.Message.Builder
        public DistributeCircleStruct build() {
            return new DistributeCircleStruct(Integer.valueOf(this.distribute_type), Boolean.valueOf(this.campus_block_interaction), Boolean.valueOf(this.is_campus), buildUnknownFields());
        }

        public Builder campus_block_interaction(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.campus_block_interaction = bool.booleanValue();
            return this;
        }

        public Builder distribute_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.distribute_type = num.intValue();
            return this;
        }

        public Builder is_campus(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_campus = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.distribute_type = this.distributeType;
        builder.campus_block_interaction = this.campusBlockInteraction;
        builder.is_campus = this.isCampus;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.distributeType), Boolean.valueOf(this.campusBlockInteraction), Boolean.valueOf(this.isCampus));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", distribute_type=");
        sb.append(this.distributeType);
        sb.append(", campus_block_interaction=");
        sb.append(this.campusBlockInteraction);
        sb.append(", is_campus=");
        sb.append(this.isCampus);
        sb.replace(0, 2, "DistributeCircleStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DistributeCircleStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.distributeType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.campusBlockInteraction = z;
        this.isCampus = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DistributeCircleStruct)) {
            return false;
        }
        DistributeCircleStruct distributeCircleStruct = (DistributeCircleStruct) obj;
        if (unknownFields().equals(distributeCircleStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.distributeType), Integer.valueOf(distributeCircleStruct.distributeType)) && Internal.equals(Boolean.valueOf(this.campusBlockInteraction), Boolean.valueOf(distributeCircleStruct.campusBlockInteraction)) && Internal.equals(Boolean.valueOf(this.isCampus), Boolean.valueOf(distributeCircleStruct.isCampus))) {
            return true;
        }
        return false;
    }

    public DistributeCircleStruct(Integer num, Boolean bool, Boolean bool2) {
        this(num, bool, bool2, ByteString.EMPTY);
    }

    public DistributeCircleStruct(Integer num, Boolean bool, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.distributeType = num.intValue();
        this.campusBlockInteraction = bool.booleanValue();
        this.isCampus = bool2.booleanValue();
    }
}
