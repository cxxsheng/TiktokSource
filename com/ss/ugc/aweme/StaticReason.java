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
public final class StaticReason extends Message<StaticReason, Builder> {
    public static final ProtoAdapter<StaticReason> ADAPTER = new ProtoAdapter_StaticReason();
    public static final long serialVersionUID = 0;

    @SerializedName("containers")
    @WireField(adapter = "com.ss.ugc.aweme.ReasonContainer#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<ReasonContainer> containers;

    public static final class ProtoAdapter_StaticReason extends ProtoAdapter<StaticReason> {
        public ProtoAdapter_StaticReason() {
            super(FieldEncoding.LENGTH_DELIMITED, StaticReason.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(StaticReason staticReason) {
            return ReasonContainer.ADAPTER.asRepeated().encodedSizeWithTag(1, staticReason.containers) + staticReason.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StaticReason decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.containers.add(ReasonContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, StaticReason staticReason) {
            ReasonContainer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, staticReason.containers);
            protoWriter.writeBytes(staticReason.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<StaticReason, Builder> {
        public List<ReasonContainer> containers = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public StaticReason build() {
            return new StaticReason(this.containers, buildUnknownFields());
        }

        public Builder containers(List<ReasonContainer> list) {
            Internal.checkElementsNotNull(list);
            this.containers = list;
            return this;
        }
    }

    public StaticReason() {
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
        List<ReasonContainer> list = this.containers;
        if (list != null && !list.isEmpty()) {
            sb.append(", containers=");
            sb.append(this.containers);
        }
        sb.replace(0, 2, "StaticReason{");
        sb.append('}');
        return sb.toString();
    }

    public StaticReason(List<ReasonContainer> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticReason)) {
            return false;
        }
        StaticReason staticReason = (StaticReason) obj;
        if (unknownFields().equals(staticReason.unknownFields()) && Internal.equals(this.containers, staticReason.containers)) {
            return true;
        }
        return false;
    }

    public StaticReason(List<ReasonContainer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.containers = Internal.immutableCopyOf("containers", list);
    }
}
