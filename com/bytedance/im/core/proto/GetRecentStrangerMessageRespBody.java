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
public final class GetRecentStrangerMessageRespBody extends Message<GetRecentStrangerMessageRespBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationRecentMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ConversationRecentMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long next_stranger_version;
    public static final ProtoAdapter<GetRecentStrangerMessageRespBody> ADAPTER = new ProtoAdapter_GetRecentStrangerMessageRespBody();
    public static final Long DEFAULT_NEXT_STRANGER_VERSION = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetRecentStrangerMessageRespBody extends ProtoAdapter<GetRecentStrangerMessageRespBody> {
        public ProtoAdapter_GetRecentStrangerMessageRespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentStrangerMessageRespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentStrangerMessageRespBody redact(GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody) {
            Builder builderNewBuilder = getRecentStrangerMessageRespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, ConversationRecentMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getRecentStrangerMessageRespBody.next_stranger_version) + ConversationRecentMessage.ADAPTER.asRepeated().encodedSizeWithTag(2, getRecentStrangerMessageRespBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getRecentStrangerMessageRespBody.has_more) + getRecentStrangerMessageRespBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentStrangerMessageRespBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.messages.add(ConversationRecentMessage.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.next_stranger_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getRecentStrangerMessageRespBody.next_stranger_version);
            ConversationRecentMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, getRecentStrangerMessageRespBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getRecentStrangerMessageRespBody.has_more);
            protoWriter.writeBytes(getRecentStrangerMessageRespBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_stranger_version = this.next_stranger_version;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetRecentStrangerMessageRespBody, Builder> {
        public Boolean has_more;
        public List<ConversationRecentMessage> messages = Internal.newMutableList();
        public Long next_stranger_version;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentStrangerMessageRespBody build() {
            Long l = this.next_stranger_version;
            if (l != null && this.has_more != null) {
                return new GetRecentStrangerMessageRespBody(this.next_stranger_version, this.messages, this.has_more, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_stranger_version", this.has_more, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_stranger_version(Long l) {
            this.next_stranger_version = l;
            return this;
        }

        public Builder messages(List<ConversationRecentMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.next_stranger_version.hashCode()) * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_stranger_version=");
        sb.append(this.next_stranger_version);
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.replace(0, 2, "GetRecentStrangerMessageRespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentStrangerMessageRespBody)) {
            return false;
        }
        GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody = (GetRecentStrangerMessageRespBody) obj;
        if (unknownFields().equals(getRecentStrangerMessageRespBody.unknownFields()) && this.next_stranger_version.equals(getRecentStrangerMessageRespBody.next_stranger_version) && this.messages.equals(getRecentStrangerMessageRespBody.messages) && this.has_more.equals(getRecentStrangerMessageRespBody.has_more)) {
            return true;
        }
        return false;
    }

    public GetRecentStrangerMessageRespBody(Long l, List<ConversationRecentMessage> list, Boolean bool) {
        this(l, list, bool, ByteString.EMPTY);
    }

    public GetRecentStrangerMessageRespBody(Long l, List<ConversationRecentMessage> list, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_stranger_version = l;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
    }
}
