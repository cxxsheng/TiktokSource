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
public final class GetConversationParticipantsMinIndexV3ResponseBody extends Message<GetConversationParticipantsMinIndexV3ResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationParticipantsMinIndexV3ResponseBody> ADAPTER = new ProtoAdapter_GetConversationParticipantsMinIndexV3ResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantMinIndex#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ParticipantMinIndex> indexes;

    public static final class ProtoAdapter_GetConversationParticipantsMinIndexV3ResponseBody extends ProtoAdapter<GetConversationParticipantsMinIndexV3ResponseBody> {
        public ProtoAdapter_GetConversationParticipantsMinIndexV3ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationParticipantsMinIndexV3ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody) {
            return ParticipantMinIndex.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationParticipantsMinIndexV3ResponseBody.indexes) + getConversationParticipantsMinIndexV3ResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationParticipantsMinIndexV3ResponseBody redact(GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody) {
            Builder builderNewBuilder = getConversationParticipantsMinIndexV3ResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.indexes, ParticipantMinIndex.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationParticipantsMinIndexV3ResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.indexes.add(ParticipantMinIndex.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody) {
            ParticipantMinIndex.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationParticipantsMinIndexV3ResponseBody.indexes);
            protoWriter.writeBytes(getConversationParticipantsMinIndexV3ResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationParticipantsMinIndexV3ResponseBody, Builder> {
        public List<ParticipantMinIndex> indexes = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationParticipantsMinIndexV3ResponseBody build() {
            return new GetConversationParticipantsMinIndexV3ResponseBody(this.indexes, buildUnknownFields());
        }

        public Builder indexes(List<ParticipantMinIndex> list) {
            Internal.checkElementsNotNull(list);
            this.indexes = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.indexes.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.indexes = Internal.copyOf("indexes", this.indexes);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.indexes.isEmpty()) {
            sb.append(", indexes=");
            sb.append(this.indexes);
        }
        sb.replace(0, 2, "GetConversationParticipantsMinIndexV3ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationParticipantsMinIndexV3ResponseBody(List<ParticipantMinIndex> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationParticipantsMinIndexV3ResponseBody)) {
            return false;
        }
        GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody = (GetConversationParticipantsMinIndexV3ResponseBody) obj;
        if (unknownFields().equals(getConversationParticipantsMinIndexV3ResponseBody.unknownFields()) && this.indexes.equals(getConversationParticipantsMinIndexV3ResponseBody.indexes)) {
            return true;
        }
        return false;
    }

    public GetConversationParticipantsMinIndexV3ResponseBody(List<ParticipantMinIndex> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.indexes = Internal.immutableCopyOf("indexes", list);
    }
}
