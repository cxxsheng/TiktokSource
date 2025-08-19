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
public final class ChorusStruct extends Message<ChorusStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("duration_ms")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public long durationMs;

    @SerializedName("start_ms")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public long startMs;
    public static final Parcelable.Creator<ChorusStruct> CREATOR = new C445510HSg(ChorusStruct.class);
    public static final ProtoAdapter<ChorusStruct> ADAPTER = new ProtoAdapter_ChorusStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.startMs);
        parcel.writeLong(this.durationMs);
    }

    public static final class ProtoAdapter_ChorusStruct extends ProtoAdapter<ChorusStruct> {
        public ProtoAdapter_ChorusStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ChorusStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChorusStruct chorusStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(chorusStruct.startMs)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(chorusStruct.durationMs)) + chorusStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChorusStruct decode(ProtoReader protoReader) {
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
                            builder.duration_ms(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.start_ms(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChorusStruct chorusStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(chorusStruct.startMs));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(chorusStruct.durationMs));
            protoWriter.writeBytes(chorusStruct.unknownFields());
        }
    }

    public ChorusStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChorusStruct, Builder> {
        public long duration_ms;
        public long start_ms;

        @Override // com.squareup.wire.Message.Builder
        public ChorusStruct build() {
            return new ChorusStruct(Long.valueOf(this.start_ms), Long.valueOf(this.duration_ms), buildUnknownFields());
        }

        public Builder duration_ms(Long l) {
            if (l == null) {
                return this;
            }
            this.duration_ms = l.longValue();
            return this;
        }

        public Builder start_ms(Long l) {
            if (l == null) {
                return this;
            }
            this.start_ms = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start_ms = this.startMs;
        builder.duration_ms = this.durationMs;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.startMs), Long.valueOf(this.durationMs));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", start_ms=");
        sb.append(this.startMs);
        sb.append(", duration_ms=");
        sb.append(this.durationMs);
        sb.replace(0, 2, "ChorusStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ChorusStruct(Parcel parcel) {
        super(parcel);
        this.startMs = parcel.readLong();
        this.durationMs = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChorusStruct)) {
            return false;
        }
        ChorusStruct chorusStruct = (ChorusStruct) obj;
        if (unknownFields().equals(chorusStruct.unknownFields()) && Internal.equals(Long.valueOf(this.startMs), Long.valueOf(chorusStruct.startMs)) && Internal.equals(Long.valueOf(this.durationMs), Long.valueOf(chorusStruct.durationMs))) {
            return true;
        }
        return false;
    }

    public ChorusStruct(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public ChorusStruct(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.startMs = l.longValue();
        this.durationMs = l2.longValue();
    }
}
