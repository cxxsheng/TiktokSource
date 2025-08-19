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
public final class BroadcastUserCounterRequestBody extends Message<BroadcastUserCounterRequestBody, Builder> {
    public static final ProtoAdapter<BroadcastUserCounterRequestBody> ADAPTER = new ProtoAdapter_BroadcastUserCounterRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationRequest#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationRequest> conversations;

    public static final class ProtoAdapter_BroadcastUserCounterRequestBody extends ProtoAdapter<BroadcastUserCounterRequestBody> {
        public ProtoAdapter_BroadcastUserCounterRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastUserCounterRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastUserCounterRequestBody broadcastUserCounterRequestBody) {
            return ConversationRequest.ADAPTER.asRepeated().encodedSizeWithTag(1, broadcastUserCounterRequestBody.conversations) + broadcastUserCounterRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastUserCounterRequestBody redact(BroadcastUserCounterRequestBody broadcastUserCounterRequestBody) {
            Builder builderNewBuilder = broadcastUserCounterRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversations, ConversationRequest.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastUserCounterRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversations.add(ConversationRequest.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BroadcastUserCounterRequestBody broadcastUserCounterRequestBody) {
            ConversationRequest.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, broadcastUserCounterRequestBody.conversations);
            protoWriter.writeBytes(broadcastUserCounterRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastUserCounterRequestBody, Builder> {
        public List<ConversationRequest> conversations = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BroadcastUserCounterRequestBody build() {
            return new BroadcastUserCounterRequestBody(this.conversations, buildUnknownFields());
        }

        public Builder conversations(List<ConversationRequest> list) {
            Internal.checkElementsNotNull(list);
            this.conversations = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversations.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversations = Internal.copyOf("conversations", this.conversations);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversations.isEmpty()) {
            sb.append(", conversations=");
            sb.append(this.conversations);
        }
        sb.replace(0, 2, "BroadcastUserCounterRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BroadcastUserCounterRequestBody(List<ConversationRequest> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastUserCounterRequestBody)) {
            return false;
        }
        BroadcastUserCounterRequestBody broadcastUserCounterRequestBody = (BroadcastUserCounterRequestBody) obj;
        if (unknownFields().equals(broadcastUserCounterRequestBody.unknownFields()) && this.conversations.equals(broadcastUserCounterRequestBody.conversations)) {
            return true;
        }
        return false;
    }

    public BroadcastUserCounterRequestBody(List<ConversationRequest> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = Internal.immutableCopyOf("conversations", list);
    }
}
