package com.ss.ugc.aweme;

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
public final class ReasonContainer extends Message<ReasonContainer, Builder> {
    public static final ProtoAdapter<ReasonContainer> ADAPTER = new ProtoAdapter_ReasonContainer();
    public static final long serialVersionUID = 0;

    @SerializedName("elements")
    @WireField(adapter = "com.ss.ugc.aweme.ReasonElement#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<ReasonElement> elements;

    public static final class ProtoAdapter_ReasonContainer extends ProtoAdapter<ReasonContainer> {
        public ProtoAdapter_ReasonContainer() {
            super(FieldEncoding.LENGTH_DELIMITED, ReasonContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReasonContainer reasonContainer) {
            return ReasonElement.ADAPTER.asRepeated().encodedSizeWithTag(1, reasonContainer.elements) + reasonContainer.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReasonContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.elements.add(ReasonElement.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReasonContainer reasonContainer) {
            ReasonElement.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, reasonContainer.elements);
            protoWriter.writeBytes(reasonContainer.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReasonContainer, Builder> {
        public List<ReasonElement> elements = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ReasonContainer build() {
            return new ReasonContainer(this.elements, buildUnknownFields());
        }

        public Builder elements(List<ReasonElement> list) {
            Internal.checkElementsNotNull(list);
            this.elements = list;
            return this;
        }
    }

    public ReasonContainer() {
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
        List<ReasonElement> list = this.elements;
        if (list != null && !list.isEmpty()) {
            sb.append(", elements=");
            sb.append(this.elements);
        }
        sb.replace(0, 2, "ReasonContainer{");
        sb.append('}');
        return sb.toString();
    }

    public ReasonContainer(List<ReasonElement> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReasonContainer)) {
            return false;
        }
        ReasonContainer reasonContainer = (ReasonContainer) obj;
        if (unknownFields().equals(reasonContainer.unknownFields()) && Internal.equals(this.elements, reasonContainer.elements)) {
            return true;
        }
        return false;
    }

    public ReasonContainer(List<ReasonElement> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.elements = Internal.immutableCopyOf("elements", list);
    }
}
