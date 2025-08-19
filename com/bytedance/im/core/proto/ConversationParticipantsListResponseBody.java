package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationParticipantsListResponseBody extends Message<ConversationParticipantsListResponseBody, Builder> {
    public static final ProtoAdapter<ConversationParticipantsListResponseBody> ADAPTER = new ProtoAdapter_ConversationParticipantsListResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantsPage#ADAPTER", tag = 1)
    public final ParticipantsPage participants_page;

    public static final class ProtoAdapter_ConversationParticipantsListResponseBody extends ProtoAdapter<ConversationParticipantsListResponseBody> {
        public ProtoAdapter_ConversationParticipantsListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationParticipantsListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationParticipantsListResponseBody conversationParticipantsListResponseBody) {
            return ParticipantsPage.ADAPTER.encodedSizeWithTag(1, conversationParticipantsListResponseBody.participants_page) + conversationParticipantsListResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationParticipantsListResponseBody redact(ConversationParticipantsListResponseBody conversationParticipantsListResponseBody) {
            Builder builderNewBuilder = conversationParticipantsListResponseBody.newBuilder();
            ParticipantsPage participantsPage = builderNewBuilder.participants_page;
            if (participantsPage != null) {
                builderNewBuilder.participants_page = ParticipantsPage.ADAPTER.redact(participantsPage);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationParticipantsListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.participants_page(ParticipantsPage.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationParticipantsListResponseBody conversationParticipantsListResponseBody) {
            ParticipantsPage.ADAPTER.encodeWithTag(protoWriter, 1, conversationParticipantsListResponseBody.participants_page);
            protoWriter.writeBytes(conversationParticipantsListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationParticipantsListResponseBody, Builder> {
        public ParticipantsPage participants_page;

        @Override // com.squareup.wire.Message.Builder
        public ConversationParticipantsListResponseBody build() {
            return new ConversationParticipantsListResponseBody(this.participants_page, buildUnknownFields());
        }

        public Builder participants_page(ParticipantsPage participantsPage) {
            this.participants_page = participantsPage;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            ParticipantsPage participantsPage = this.participants_page;
            if (participantsPage != null) {
                iHashCode = participantsPage.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.participants_page = this.participants_page;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.participants_page != null) {
            sb.append(", participants_page=");
            sb.append(this.participants_page);
        }
        sb.replace(0, 2, "ConversationParticipantsListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ConversationParticipantsListResponseBody(ParticipantsPage participantsPage) {
        this(participantsPage, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationParticipantsListResponseBody)) {
            return false;
        }
        ConversationParticipantsListResponseBody conversationParticipantsListResponseBody = (ConversationParticipantsListResponseBody) obj;
        if (unknownFields().equals(conversationParticipantsListResponseBody.unknownFields()) && Internal.equals(this.participants_page, conversationParticipantsListResponseBody.participants_page)) {
            return true;
        }
        return false;
    }

    public ConversationParticipantsListResponseBody(ParticipantsPage participantsPage, ByteString byteString) {
        super(ADAPTER, byteString);
        this.participants_page = participantsPage;
    }
}
