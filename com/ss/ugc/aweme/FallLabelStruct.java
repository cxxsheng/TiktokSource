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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FallLabelStruct extends Message<FallLabelStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("candidates")
    @WireField(adapter = "com.ss.ugc.aweme.FallReasonCandidate#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<FallReasonCandidate> candidates;
    public static final Parcelable.Creator<FallLabelStruct> CREATOR = new C445510HSg(FallLabelStruct.class);
    public static final ProtoAdapter<FallLabelStruct> ADAPTER = new ProtoAdapter_FallLabelStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.candidates);
    }

    public static final class ProtoAdapter_FallLabelStruct extends ProtoAdapter<FallLabelStruct> {
        public ProtoAdapter_FallLabelStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FallLabelStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallLabelStruct fallLabelStruct) {
            return FallReasonCandidate.ADAPTER.asRepeated().encodedSizeWithTag(1, fallLabelStruct.candidates) + fallLabelStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallLabelStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.candidates.add(FallReasonCandidate.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FallLabelStruct fallLabelStruct) {
            FallReasonCandidate.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, fallLabelStruct.candidates);
            protoWriter.writeBytes(fallLabelStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FallLabelStruct, Builder> {
        public List<FallReasonCandidate> candidates = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FallLabelStruct build() {
            return new FallLabelStruct(this.candidates, buildUnknownFields());
        }

        public Builder candidates(List<FallReasonCandidate> list) {
            Internal.checkElementsNotNull(list);
            this.candidates = list;
            return this;
        }
    }

    public FallLabelStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.candidates);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.candidates = Internal.copyOf("candidates", this.candidates);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<FallReasonCandidate> list = this.candidates;
        if (list != null && !list.isEmpty()) {
            sb.append(", candidates=");
            sb.append(this.candidates);
        }
        sb.replace(0, 2, "FallLabelStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FallLabelStruct(List<FallReasonCandidate> list) {
        this(list, ByteString.EMPTY);
    }

    public FallLabelStruct(Parcel parcel) {
        super(parcel);
        this.candidates = parcel.createTypedArrayList(FallReasonCandidate.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallLabelStruct)) {
            return false;
        }
        FallLabelStruct fallLabelStruct = (FallLabelStruct) obj;
        if (unknownFields().equals(fallLabelStruct.unknownFields()) && Internal.equals(this.candidates, fallLabelStruct.candidates)) {
            return true;
        }
        return false;
    }

    public FallLabelStruct(List<FallReasonCandidate> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.candidates = Internal.immutableCopyOf("candidates", list);
    }
}
