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
public final class FallReasonCandidate extends Message<FallReasonCandidate, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("business_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long businessId;

    @SerializedName("priority")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long priority;

    @SerializedName("static_label")
    @WireField(adapter = "com.ss.ugc.aweme.FallStaticReason#ADAPTER", tag = 3)
    public FallStaticReason staticLabel;
    public static final Parcelable.Creator<FallReasonCandidate> CREATOR = new C445510HSg(FallReasonCandidate.class);
    public static final ProtoAdapter<FallReasonCandidate> ADAPTER = new ProtoAdapter_FallReasonCandidate();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.businessId);
        parcel.writeLong(this.priority);
        parcel.writeParcelable(this.staticLabel, i);
    }

    public static final class ProtoAdapter_FallReasonCandidate extends ProtoAdapter<FallReasonCandidate> {
        public ProtoAdapter_FallReasonCandidate() {
            super(FieldEncoding.LENGTH_DELIMITED, FallReasonCandidate.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallReasonCandidate fallReasonCandidate) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(fallReasonCandidate.businessId)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(fallReasonCandidate.priority)) + FallStaticReason.ADAPTER.encodedSizeWithTag(3, fallReasonCandidate.staticLabel) + fallReasonCandidate.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallReasonCandidate decode(ProtoReader protoReader) {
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
                                builder.static_label(FallStaticReason.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.priority(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.business_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FallReasonCandidate fallReasonCandidate) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(fallReasonCandidate.businessId));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(fallReasonCandidate.priority));
            FallStaticReason.ADAPTER.encodeWithTag(protoWriter, 3, fallReasonCandidate.staticLabel);
            protoWriter.writeBytes(fallReasonCandidate.unknownFields());
        }
    }

    public FallReasonCandidate() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FallReasonCandidate, Builder> {
        public long business_id;
        public long priority;
        public FallStaticReason static_label;

        @Override // com.squareup.wire.Message.Builder
        public FallReasonCandidate build() {
            return new FallReasonCandidate(Long.valueOf(this.business_id), Long.valueOf(this.priority), this.static_label, buildUnknownFields());
        }

        public Builder static_label(FallStaticReason fallStaticReason) {
            this.static_label = fallStaticReason;
            return this;
        }

        public Builder business_id(Long l) {
            if (l == null) {
                return this;
            }
            this.business_id = l.longValue();
            return this;
        }

        public Builder priority(Long l) {
            if (l == null) {
                return this;
            }
            this.priority = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.business_id = this.businessId;
        builder.priority = this.priority;
        builder.static_label = this.staticLabel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.businessId), Long.valueOf(this.priority), this.staticLabel);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", business_id=");
        sb.append(this.businessId);
        sb.append(", priority=");
        sb.append(this.priority);
        if (this.staticLabel != null) {
            sb.append(", static_label=");
            sb.append(this.staticLabel);
        }
        sb.replace(0, 2, "FallReasonCandidate{");
        sb.append('}');
        return sb.toString();
    }

    public FallReasonCandidate(Parcel parcel) {
        super(parcel);
        this.businessId = parcel.readLong();
        this.priority = parcel.readLong();
        this.staticLabel = (FallStaticReason) parcel.readParcelable(FallStaticReason.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallReasonCandidate)) {
            return false;
        }
        FallReasonCandidate fallReasonCandidate = (FallReasonCandidate) obj;
        if (unknownFields().equals(fallReasonCandidate.unknownFields()) && Internal.equals(Long.valueOf(this.businessId), Long.valueOf(fallReasonCandidate.businessId)) && Internal.equals(Long.valueOf(this.priority), Long.valueOf(fallReasonCandidate.priority)) && Internal.equals(this.staticLabel, fallReasonCandidate.staticLabel)) {
            return true;
        }
        return false;
    }

    public FallReasonCandidate(Long l, Long l2, FallStaticReason fallStaticReason) {
        this(l, l2, fallStaticReason, ByteString.EMPTY);
    }

    public FallReasonCandidate(Long l, Long l2, FallStaticReason fallStaticReason, ByteString byteString) {
        super(ADAPTER, byteString);
        this.businessId = l.longValue();
        this.priority = l2.longValue();
        this.staticLabel = fallStaticReason;
    }
}
