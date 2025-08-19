package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class DiffParticipantsInfo extends Message<DiffParticipantsInfo, Builder> {
    public static final ProtoAdapter<DiffParticipantsInfo> ADAPTER = new ProtoAdapter_DiffParticipantsInfo();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Participant> removed_participants;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Participant> updated_participants;

    public static final class ProtoAdapter_DiffParticipantsInfo extends ProtoAdapter<DiffParticipantsInfo> {
        public ProtoAdapter_DiffParticipantsInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DiffParticipantsInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DiffParticipantsInfo redact(DiffParticipantsInfo diffParticipantsInfo) {
            Builder builderNewBuilder = diffParticipantsInfo.newBuilder();
            List<Participant> list = builderNewBuilder.updated_participants;
            ProtoAdapter<Participant> protoAdapter = Participant.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.removed_participants, protoAdapter);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DiffParticipantsInfo diffParticipantsInfo) {
            ProtoAdapter<Participant> protoAdapter = Participant.ADAPTER;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, diffParticipantsInfo.updated_participants) + protoAdapter.asRepeated().encodedSizeWithTag(2, diffParticipantsInfo.removed_participants) + diffParticipantsInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DiffParticipantsInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.removed_participants.add(Participant.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.updated_participants.add(Participant.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DiffParticipantsInfo diffParticipantsInfo) {
            ProtoAdapter<Participant> protoAdapter = Participant.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, diffParticipantsInfo.updated_participants);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, diffParticipantsInfo.removed_participants);
            protoWriter.writeBytes(diffParticipantsInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DiffParticipantsInfo, Builder> {
        public List<Participant> updated_participants = Internal.newMutableList();
        public List<Participant> removed_participants = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public DiffParticipantsInfo build() {
            return new DiffParticipantsInfo(this.updated_participants, this.removed_participants, buildUnknownFields());
        }

        public Builder removed_participants(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.removed_participants = list;
            return this;
        }

        public Builder updated_participants(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.updated_participants = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.updated_participants.hashCode()) * 37) + this.removed_participants.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.updated_participants = Internal.copyOf("updated_participants", this.updated_participants);
        builder.removed_participants = Internal.copyOf("removed_participants", this.removed_participants);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.updated_participants.isEmpty()) {
            sb.append(", updated_participants=");
            sb.append(this.updated_participants);
        }
        if (!this.removed_participants.isEmpty()) {
            sb.append(", removed_participants=");
            sb.append(this.removed_participants);
        }
        sb.replace(0, 2, "DiffParticipantsInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiffParticipantsInfo)) {
            return false;
        }
        DiffParticipantsInfo diffParticipantsInfo = (DiffParticipantsInfo) obj;
        if (unknownFields().equals(diffParticipantsInfo.unknownFields()) && this.updated_participants.equals(diffParticipantsInfo.updated_participants) && this.removed_participants.equals(diffParticipantsInfo.removed_participants)) {
            return true;
        }
        return false;
    }

    public DiffParticipantsInfo(List<Participant> list, List<Participant> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public DiffParticipantsInfo(List<Participant> list, List<Participant> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.updated_participants = Internal.immutableCopyOf("updated_participants", list);
        this.removed_participants = Internal.immutableCopyOf("removed_participants", list2);
    }
}
