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
public final class SeriesRightsInfo extends Message<SeriesRightsInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hasPaid;
    public static final Parcelable.Creator<SeriesRightsInfo> CREATOR = new C445510HSg(SeriesRightsInfo.class);
    public static final ProtoAdapter<SeriesRightsInfo> ADAPTER = new ProtoAdapter_SeriesRightsInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_SeriesRightsInfo extends ProtoAdapter<SeriesRightsInfo> {
        public ProtoAdapter_SeriesRightsInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesRightsInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesRightsInfo seriesRightsInfo) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(seriesRightsInfo.hasPaid)) + seriesRightsInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesRightsInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.has_paid(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesRightsInfo seriesRightsInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(seriesRightsInfo.hasPaid));
            protoWriter.writeBytes(seriesRightsInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesRightsInfo, Builder> {
        public boolean has_paid;

        @Override // com.squareup.wire.Message.Builder
        public SeriesRightsInfo build() {
            return new SeriesRightsInfo(Boolean.valueOf(this.has_paid), buildUnknownFields());
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
            return this;
        }
    }

    public SeriesRightsInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hasPaid));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_paid = this.hasPaid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        sb.replace(0, 2, "SeriesRightsInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesRightsInfo(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public SeriesRightsInfo(Parcel parcel) {
        boolean z;
        super(parcel);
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
        if (!(obj instanceof SeriesRightsInfo)) {
            return false;
        }
        SeriesRightsInfo seriesRightsInfo = (SeriesRightsInfo) obj;
        if (unknownFields().equals(seriesRightsInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(seriesRightsInfo.hasPaid))) {
            return true;
        }
        return false;
    }

    public SeriesRightsInfo(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hasPaid = bool.booleanValue();
    }
}
