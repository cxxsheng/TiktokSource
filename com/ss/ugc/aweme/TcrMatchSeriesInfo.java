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
public final class TcrMatchSeriesInfo extends Message<TcrMatchSeriesInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("tcr_match_native_series")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean tcrMatchNativeSeries;
    public static final Parcelable.Creator<TcrMatchSeriesInfo> CREATOR = new C445510HSg(TcrMatchSeriesInfo.class);
    public static final ProtoAdapter<TcrMatchSeriesInfo> ADAPTER = new ProtoAdapter_TcrMatchSeriesInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.tcrMatchNativeSeries ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_TcrMatchSeriesInfo extends ProtoAdapter<TcrMatchSeriesInfo> {
        public ProtoAdapter_TcrMatchSeriesInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, TcrMatchSeriesInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TcrMatchSeriesInfo tcrMatchSeriesInfo) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(tcrMatchSeriesInfo.tcrMatchNativeSeries)) + tcrMatchSeriesInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TcrMatchSeriesInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.tcr_match_native_series(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TcrMatchSeriesInfo tcrMatchSeriesInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(tcrMatchSeriesInfo.tcrMatchNativeSeries));
            protoWriter.writeBytes(tcrMatchSeriesInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<TcrMatchSeriesInfo, Builder> {
        public boolean tcr_match_native_series;

        @Override // com.squareup.wire.Message.Builder
        public TcrMatchSeriesInfo build() {
            return new TcrMatchSeriesInfo(Boolean.valueOf(this.tcr_match_native_series), buildUnknownFields());
        }

        public Builder tcr_match_native_series(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.tcr_match_native_series = bool.booleanValue();
            return this;
        }
    }

    public TcrMatchSeriesInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.tcrMatchNativeSeries));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tcr_match_native_series = this.tcrMatchNativeSeries;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tcr_match_native_series=");
        sb.append(this.tcrMatchNativeSeries);
        sb.replace(0, 2, "TcrMatchSeriesInfo{");
        sb.append('}');
        return sb.toString();
    }

    public TcrMatchSeriesInfo(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public TcrMatchSeriesInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.tcrMatchNativeSeries = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TcrMatchSeriesInfo)) {
            return false;
        }
        TcrMatchSeriesInfo tcrMatchSeriesInfo = (TcrMatchSeriesInfo) obj;
        if (unknownFields().equals(tcrMatchSeriesInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.tcrMatchNativeSeries), Boolean.valueOf(tcrMatchSeriesInfo.tcrMatchNativeSeries))) {
            return true;
        }
        return false;
    }

    public TcrMatchSeriesInfo(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tcrMatchNativeSeries = bool.booleanValue();
    }
}
