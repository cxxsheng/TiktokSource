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
public final class GrootInfoStruct extends Message<GrootInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("baike_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public long baikeId;

    @SerializedName("prob")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public float prob;

    @SerializedName("species_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String speciesName;
    public static final Parcelable.Creator<GrootInfoStruct> CREATOR = new C445510HSg(GrootInfoStruct.class);
    public static final ProtoAdapter<GrootInfoStruct> ADAPTER = new ProtoAdapter_GrootInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.baikeId);
        parcel.writeString(this.speciesName);
        parcel.writeFloat(this.prob);
    }

    public static final class ProtoAdapter_GrootInfoStruct extends ProtoAdapter<GrootInfoStruct> {
        public ProtoAdapter_GrootInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GrootInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GrootInfoStruct grootInfoStruct) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(grootInfoStruct.baikeId)) + ProtoAdapter.STRING.encodedSizeWithTag(2, grootInfoStruct.speciesName) + ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(grootInfoStruct.prob)) + grootInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GrootInfoStruct decode(ProtoReader protoReader) {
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
                                builder.prob(ProtoAdapter.FLOAT.decode(protoReader));
                            }
                        } else {
                            builder.species_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.baike_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GrootInfoStruct grootInfoStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(grootInfoStruct.baikeId));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, grootInfoStruct.speciesName);
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(grootInfoStruct.prob));
            protoWriter.writeBytes(grootInfoStruct.unknownFields());
        }
    }

    public GrootInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GrootInfoStruct, Builder> {
        public long baike_id;
        public float prob;
        public String species_name;

        @Override // com.squareup.wire.Message.Builder
        public GrootInfoStruct build() {
            return new GrootInfoStruct(Long.valueOf(this.baike_id), this.species_name, Float.valueOf(this.prob), buildUnknownFields());
        }

        public Builder species_name(String str) {
            this.species_name = str;
            return this;
        }

        public Builder baike_id(Long l) {
            if (l == null) {
                return this;
            }
            this.baike_id = l.longValue();
            return this;
        }

        public Builder prob(Float f) {
            if (f == null) {
                return this;
            }
            this.prob = f.floatValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.baike_id = this.baikeId;
        builder.species_name = this.speciesName;
        builder.prob = this.prob;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.baikeId), this.speciesName, Float.valueOf(this.prob));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", baike_id=");
        sb.append(this.baikeId);
        if (this.speciesName != null) {
            sb.append(", species_name=");
            sb.append(this.speciesName);
        }
        sb.append(", prob=");
        sb.append(this.prob);
        sb.replace(0, 2, "GrootInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GrootInfoStruct(Parcel parcel) {
        super(parcel);
        this.baikeId = parcel.readLong();
        this.speciesName = parcel.readString();
        this.prob = parcel.readFloat();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GrootInfoStruct)) {
            return false;
        }
        GrootInfoStruct grootInfoStruct = (GrootInfoStruct) obj;
        if (unknownFields().equals(grootInfoStruct.unknownFields()) && Internal.equals(Long.valueOf(this.baikeId), Long.valueOf(grootInfoStruct.baikeId)) && Internal.equals(this.speciesName, grootInfoStruct.speciesName) && Internal.equals(Float.valueOf(this.prob), Float.valueOf(grootInfoStruct.prob))) {
            return true;
        }
        return false;
    }

    public GrootInfoStruct(Long l, String str, Float f) {
        this(l, str, f, ByteString.EMPTY);
    }

    public GrootInfoStruct(Long l, String str, Float f, ByteString byteString) {
        super(ADAPTER, byteString);
        this.baikeId = l.longValue();
        this.speciesName = str;
        this.prob = f.floatValue();
    }
}
