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
public final class RecommendReasonInteractData extends Message<RecommendReasonInteractData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("click_display_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int clickDisplayType;
    public static final Parcelable.Creator<RecommendReasonInteractData> CREATOR = new C445510HSg(RecommendReasonInteractData.class);
    public static final ProtoAdapter<RecommendReasonInteractData> ADAPTER = new ProtoAdapter_RecommendReasonInteractData();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.clickDisplayType);
    }

    public static final class ProtoAdapter_RecommendReasonInteractData extends ProtoAdapter<RecommendReasonInteractData> {
        public ProtoAdapter_RecommendReasonInteractData() {
            super(FieldEncoding.LENGTH_DELIMITED, RecommendReasonInteractData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecommendReasonInteractData recommendReasonInteractData) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(recommendReasonInteractData.clickDisplayType)) + recommendReasonInteractData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecommendReasonInteractData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.click_display_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RecommendReasonInteractData recommendReasonInteractData) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(recommendReasonInteractData.clickDisplayType));
            protoWriter.writeBytes(recommendReasonInteractData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RecommendReasonInteractData, Builder> {
        public int click_display_type;

        @Override // com.squareup.wire.Message.Builder
        public RecommendReasonInteractData build() {
            return new RecommendReasonInteractData(Integer.valueOf(this.click_display_type), buildUnknownFields());
        }

        public Builder click_display_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.click_display_type = num.intValue();
            return this;
        }
    }

    public RecommendReasonInteractData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.clickDisplayType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.click_display_type = this.clickDisplayType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", click_display_type=");
        sb.append(this.clickDisplayType);
        sb.replace(0, 2, "RecommendReasonInteractData{");
        sb.append('}');
        return sb.toString();
    }

    public RecommendReasonInteractData(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public RecommendReasonInteractData(Parcel parcel) {
        super(parcel);
        this.clickDisplayType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecommendReasonInteractData)) {
            return false;
        }
        RecommendReasonInteractData recommendReasonInteractData = (RecommendReasonInteractData) obj;
        if (unknownFields().equals(recommendReasonInteractData.unknownFields()) && Internal.equals(Integer.valueOf(this.clickDisplayType), Integer.valueOf(recommendReasonInteractData.clickDisplayType))) {
            return true;
        }
        return false;
    }

    public RecommendReasonInteractData(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.clickDisplayType = num.intValue();
    }
}
