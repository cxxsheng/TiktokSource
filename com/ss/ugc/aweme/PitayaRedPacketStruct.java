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
public final class PitayaRedPacketStruct extends Message<PitayaRedPacketStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int status;
    public static final Parcelable.Creator<PitayaRedPacketStruct> CREATOR = new C445510HSg(PitayaRedPacketStruct.class);
    public static final ProtoAdapter<PitayaRedPacketStruct> ADAPTER = new ProtoAdapter_PitayaRedPacketStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeInt(this.status);
    }

    public static final class ProtoAdapter_PitayaRedPacketStruct extends ProtoAdapter<PitayaRedPacketStruct> {
        public ProtoAdapter_PitayaRedPacketStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PitayaRedPacketStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PitayaRedPacketStruct pitayaRedPacketStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, pitayaRedPacketStruct.id) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(pitayaRedPacketStruct.status)) + pitayaRedPacketStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PitayaRedPacketStruct decode(ProtoReader protoReader) {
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
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PitayaRedPacketStruct pitayaRedPacketStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pitayaRedPacketStruct.id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(pitayaRedPacketStruct.status));
            protoWriter.writeBytes(pitayaRedPacketStruct.unknownFields());
        }
    }

    public PitayaRedPacketStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PitayaRedPacketStruct, Builder> {
        public String id;
        public int status;

        @Override // com.squareup.wire.Message.Builder
        public PitayaRedPacketStruct build() {
            return new PitayaRedPacketStruct(this.id, Integer.valueOf(this.status), buildUnknownFields());
        }

        public Builder id(String str) {
            this.id = str;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, Integer.valueOf(this.status));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        sb.append(", status=");
        sb.append(this.status);
        sb.replace(0, 2, "PitayaRedPacketStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PitayaRedPacketStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.status = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PitayaRedPacketStruct)) {
            return false;
        }
        PitayaRedPacketStruct pitayaRedPacketStruct = (PitayaRedPacketStruct) obj;
        if (unknownFields().equals(pitayaRedPacketStruct.unknownFields()) && Internal.equals(this.id, pitayaRedPacketStruct.id) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(pitayaRedPacketStruct.status))) {
            return true;
        }
        return false;
    }

    public PitayaRedPacketStruct(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public PitayaRedPacketStruct(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.status = num.intValue();
    }
}
