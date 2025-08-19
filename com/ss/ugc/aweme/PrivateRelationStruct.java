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
public final class PrivateRelationStruct extends Message<PrivateRelationStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("relation_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int relationType;

    @SerializedName("relation_value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int relationValue;
    public static final Parcelable.Creator<PrivateRelationStruct> CREATOR = new C445510HSg(PrivateRelationStruct.class);
    public static final ProtoAdapter<PrivateRelationStruct> ADAPTER = new ProtoAdapter_PrivateRelationStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.relationType);
        parcel.writeInt(this.relationValue);
    }

    public static final class ProtoAdapter_PrivateRelationStruct extends ProtoAdapter<PrivateRelationStruct> {
        public ProtoAdapter_PrivateRelationStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PrivateRelationStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PrivateRelationStruct privateRelationStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(privateRelationStruct.relationType)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(privateRelationStruct.relationValue)) + privateRelationStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PrivateRelationStruct decode(ProtoReader protoReader) {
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
                            builder.relation_value(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.relation_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PrivateRelationStruct privateRelationStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(privateRelationStruct.relationType));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(privateRelationStruct.relationValue));
            protoWriter.writeBytes(privateRelationStruct.unknownFields());
        }
    }

    public PrivateRelationStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PrivateRelationStruct, Builder> {
        public int relation_type;
        public int relation_value;

        @Override // com.squareup.wire.Message.Builder
        public PrivateRelationStruct build() {
            return new PrivateRelationStruct(Integer.valueOf(this.relation_type), Integer.valueOf(this.relation_value), buildUnknownFields());
        }

        public Builder relation_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.relation_type = num.intValue();
            return this;
        }

        public Builder relation_value(Integer num) {
            if (num == null) {
                return this;
            }
            this.relation_value = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.relation_type = this.relationType;
        builder.relation_value = this.relationValue;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.relationType), Integer.valueOf(this.relationValue));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", relation_type=");
        sb.append(this.relationType);
        sb.append(", relation_value=");
        sb.append(this.relationValue);
        sb.replace(0, 2, "PrivateRelationStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PrivateRelationStruct(Parcel parcel) {
        super(parcel);
        this.relationType = parcel.readInt();
        this.relationValue = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivateRelationStruct)) {
            return false;
        }
        PrivateRelationStruct privateRelationStruct = (PrivateRelationStruct) obj;
        if (unknownFields().equals(privateRelationStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.relationType), Integer.valueOf(privateRelationStruct.relationType)) && Internal.equals(Integer.valueOf(this.relationValue), Integer.valueOf(privateRelationStruct.relationValue))) {
            return true;
        }
        return false;
    }

    public PrivateRelationStruct(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public PrivateRelationStruct(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relationType = num.intValue();
        this.relationValue = num2.intValue();
    }
}
