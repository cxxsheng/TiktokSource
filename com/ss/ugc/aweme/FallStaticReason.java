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
public final class FallStaticReason extends Message<FallStaticReason, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("containers")
    @WireField(adapter = "com.ss.ugc.aweme.FallReasonContainer#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<FallReasonContainer> containers;
    public static final Parcelable.Creator<FallStaticReason> CREATOR = new C445510HSg(FallStaticReason.class);
    public static final ProtoAdapter<FallStaticReason> ADAPTER = new ProtoAdapter_FallStaticReason();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.containers);
    }

    public static final class ProtoAdapter_FallStaticReason extends ProtoAdapter<FallStaticReason> {
        public ProtoAdapter_FallStaticReason() {
            super(FieldEncoding.LENGTH_DELIMITED, FallStaticReason.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallStaticReason fallStaticReason) {
            return FallReasonContainer.ADAPTER.asRepeated().encodedSizeWithTag(1, fallStaticReason.containers) + fallStaticReason.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallStaticReason decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.containers.add(FallReasonContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FallStaticReason fallStaticReason) {
            FallReasonContainer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, fallStaticReason.containers);
            protoWriter.writeBytes(fallStaticReason.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FallStaticReason, Builder> {
        public List<FallReasonContainer> containers = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FallStaticReason build() {
            return new FallStaticReason(this.containers, buildUnknownFields());
        }

        public Builder containers(List<FallReasonContainer> list) {
            Internal.checkElementsNotNull(list);
            this.containers = list;
            return this;
        }
    }

    public FallStaticReason() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.containers);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.containers = Internal.copyOf("containers", this.containers);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<FallReasonContainer> list = this.containers;
        if (list != null && !list.isEmpty()) {
            sb.append(", containers=");
            sb.append(this.containers);
        }
        sb.replace(0, 2, "FallStaticReason{");
        sb.append('}');
        return sb.toString();
    }

    public FallStaticReason(List<FallReasonContainer> list) {
        this(list, ByteString.EMPTY);
    }

    public FallStaticReason(Parcel parcel) {
        super(parcel);
        this.containers = parcel.createTypedArrayList(FallReasonContainer.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallStaticReason)) {
            return false;
        }
        FallStaticReason fallStaticReason = (FallStaticReason) obj;
        if (unknownFields().equals(fallStaticReason.unknownFields()) && Internal.equals(this.containers, fallStaticReason.containers)) {
            return true;
        }
        return false;
    }

    public FallStaticReason(List<FallReasonContainer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.containers = Internal.immutableCopyOf("containers", list);
    }
}
