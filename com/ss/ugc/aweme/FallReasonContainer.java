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
public final class FallReasonContainer extends Message<FallReasonContainer, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("elements")
    @WireField(adapter = "com.ss.ugc.aweme.FallReasonElement#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<FallReasonElement> elements;
    public static final Parcelable.Creator<FallReasonContainer> CREATOR = new C445510HSg(FallReasonContainer.class);
    public static final ProtoAdapter<FallReasonContainer> ADAPTER = new ProtoAdapter_FallReasonContainer();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.elements);
    }

    public static final class ProtoAdapter_FallReasonContainer extends ProtoAdapter<FallReasonContainer> {
        public ProtoAdapter_FallReasonContainer() {
            super(FieldEncoding.LENGTH_DELIMITED, FallReasonContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallReasonContainer fallReasonContainer) {
            return FallReasonElement.ADAPTER.asRepeated().encodedSizeWithTag(1, fallReasonContainer.elements) + fallReasonContainer.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallReasonContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.elements.add(FallReasonElement.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FallReasonContainer fallReasonContainer) {
            FallReasonElement.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, fallReasonContainer.elements);
            protoWriter.writeBytes(fallReasonContainer.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FallReasonContainer, Builder> {
        public List<FallReasonElement> elements = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FallReasonContainer build() {
            return new FallReasonContainer(this.elements, buildUnknownFields());
        }

        public Builder elements(List<FallReasonElement> list) {
            Internal.checkElementsNotNull(list);
            this.elements = list;
            return this;
        }
    }

    public FallReasonContainer() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.elements);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.elements = Internal.copyOf("elements", this.elements);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<FallReasonElement> list = this.elements;
        if (list != null && !list.isEmpty()) {
            sb.append(", elements=");
            sb.append(this.elements);
        }
        sb.replace(0, 2, "FallReasonContainer{");
        sb.append('}');
        return sb.toString();
    }

    public FallReasonContainer(List<FallReasonElement> list) {
        this(list, ByteString.EMPTY);
    }

    public FallReasonContainer(Parcel parcel) {
        super(parcel);
        this.elements = parcel.createTypedArrayList(FallReasonElement.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallReasonContainer)) {
            return false;
        }
        FallReasonContainer fallReasonContainer = (FallReasonContainer) obj;
        if (unknownFields().equals(fallReasonContainer.unknownFields()) && Internal.equals(this.elements, fallReasonContainer.elements)) {
            return true;
        }
        return false;
    }

    public FallReasonContainer(List<FallReasonElement> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.elements = Internal.immutableCopyOf("elements", list);
    }
}
