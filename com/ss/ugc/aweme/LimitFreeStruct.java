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
public final class LimitFreeStruct extends Message<LimitFreeStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long endTime;

    @SerializedName("in_free")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean inFree;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long startTime;
    public static final Parcelable.Creator<LimitFreeStruct> CREATOR = new C445510HSg(LimitFreeStruct.class);
    public static final ProtoAdapter<LimitFreeStruct> ADAPTER = new ProtoAdapter_LimitFreeStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.inFree ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
    }

    public static final class ProtoAdapter_LimitFreeStruct extends ProtoAdapter<LimitFreeStruct> {
        public ProtoAdapter_LimitFreeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LimitFreeStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LimitFreeStruct limitFreeStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(limitFreeStruct.inFree));
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(limitFreeStruct.startTime)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(limitFreeStruct.endTime)) + limitFreeStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LimitFreeStruct decode(ProtoReader protoReader) {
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
                                builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.in_free(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LimitFreeStruct limitFreeStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(limitFreeStruct.inFree));
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(limitFreeStruct.startTime));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(limitFreeStruct.endTime));
            protoWriter.writeBytes(limitFreeStruct.unknownFields());
        }
    }

    public LimitFreeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LimitFreeStruct, Builder> {
        public long end_time;
        public boolean in_free;
        public long start_time;

        @Override // com.squareup.wire.Message.Builder
        public LimitFreeStruct build() {
            return new LimitFreeStruct(Boolean.valueOf(this.in_free), Long.valueOf(this.start_time), Long.valueOf(this.end_time), buildUnknownFields());
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder in_free(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.in_free = bool.booleanValue();
            return this;
        }

        public Builder start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.in_free = this.inFree;
        builder.start_time = this.startTime;
        builder.end_time = this.endTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.inFree), Long.valueOf(this.startTime), Long.valueOf(this.endTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", in_free=");
        sb.append(this.inFree);
        sb.append(", start_time=");
        sb.append(this.startTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        sb.replace(0, 2, "LimitFreeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LimitFreeStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.inFree = z;
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LimitFreeStruct)) {
            return false;
        }
        LimitFreeStruct limitFreeStruct = (LimitFreeStruct) obj;
        if (unknownFields().equals(limitFreeStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.inFree), Boolean.valueOf(limitFreeStruct.inFree)) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(limitFreeStruct.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(limitFreeStruct.endTime))) {
            return true;
        }
        return false;
    }

    public LimitFreeStruct(Boolean bool, Long l, Long l2) {
        this(bool, l, l2, ByteString.EMPTY);
    }

    public LimitFreeStruct(Boolean bool, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.inFree = bool.booleanValue();
        this.startTime = l.longValue();
        this.endTime = l2.longValue();
    }
}
