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
public final class PoiDcardInsertCondition extends Message<PoiDcardInsertCondition, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("strategy_if_beyond_feeds_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String strategyIfBeyondFeedsSize;
    public static final Parcelable.Creator<PoiDcardInsertCondition> CREATOR = new C445510HSg(PoiDcardInsertCondition.class);
    public static final ProtoAdapter<PoiDcardInsertCondition> ADAPTER = new ProtoAdapter_PoiDcardInsertCondition();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.strategyIfBeyondFeedsSize);
    }

    public static final class ProtoAdapter_PoiDcardInsertCondition extends ProtoAdapter<PoiDcardInsertCondition> {
        public ProtoAdapter_PoiDcardInsertCondition() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDcardInsertCondition.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDcardInsertCondition poiDcardInsertCondition) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, poiDcardInsertCondition.strategyIfBeyondFeedsSize) + poiDcardInsertCondition.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDcardInsertCondition decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.strategy_if_beyond_feeds_size(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PoiDcardInsertCondition poiDcardInsertCondition) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, poiDcardInsertCondition.strategyIfBeyondFeedsSize);
            protoWriter.writeBytes(poiDcardInsertCondition.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PoiDcardInsertCondition, Builder> {
        public String strategy_if_beyond_feeds_size;

        @Override // com.squareup.wire.Message.Builder
        public PoiDcardInsertCondition build() {
            return new PoiDcardInsertCondition(this.strategy_if_beyond_feeds_size, buildUnknownFields());
        }

        public Builder strategy_if_beyond_feeds_size(String str) {
            this.strategy_if_beyond_feeds_size = str;
            return this;
        }
    }

    public PoiDcardInsertCondition() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.strategyIfBeyondFeedsSize);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.strategy_if_beyond_feeds_size = this.strategyIfBeyondFeedsSize;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.strategyIfBeyondFeedsSize != null) {
            sb.append(", strategy_if_beyond_feeds_size=");
            sb.append(this.strategyIfBeyondFeedsSize);
        }
        sb.replace(0, 2, "PoiDcardInsertCondition{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDcardInsertCondition(String str) {
        this(str, ByteString.EMPTY);
    }

    public PoiDcardInsertCondition(Parcel parcel) {
        super(parcel);
        this.strategyIfBeyondFeedsSize = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDcardInsertCondition)) {
            return false;
        }
        PoiDcardInsertCondition poiDcardInsertCondition = (PoiDcardInsertCondition) obj;
        if (unknownFields().equals(poiDcardInsertCondition.unknownFields()) && Internal.equals(this.strategyIfBeyondFeedsSize, poiDcardInsertCondition.strategyIfBeyondFeedsSize)) {
            return true;
        }
        return false;
    }

    public PoiDcardInsertCondition(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.strategyIfBeyondFeedsSize = str;
    }
}
