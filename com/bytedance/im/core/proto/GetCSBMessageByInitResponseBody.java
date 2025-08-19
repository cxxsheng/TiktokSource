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
public final class GetCSBMessageByInitResponseBody extends Message<GetCSBMessageByInitResponseBody, Builder> {
    public static final ProtoAdapter<GetCSBMessageByInitResponseBody> ADAPTER = new ProtoAdapter_GetCSBMessageByInitResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_INIT_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationRecentMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<CSBConversationRecentMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long next_init_version;

    public static final class ProtoAdapter_GetCSBMessageByInitResponseBody extends ProtoAdapter<GetCSBMessageByInitResponseBody> {
        public ProtoAdapter_GetCSBMessageByInitResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBMessageByInitResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBMessageByInitResponseBody redact(GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody) {
            Builder builderNewBuilder = getCSBMessageByInitResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, CSBConversationRecentMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody) {
            return CSBConversationRecentMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, getCSBMessageByInitResponseBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getCSBMessageByInitResponseBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, getCSBMessageByInitResponseBody.next_init_version) + getCSBMessageByInitResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBMessageByInitResponseBody decode(ProtoReader protoReader) {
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
                                builder.next_init_version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(CSBConversationRecentMessage.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody) {
            CSBConversationRecentMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getCSBMessageByInitResponseBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getCSBMessageByInitResponseBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, getCSBMessageByInitResponseBody.next_init_version);
            protoWriter.writeBytes(getCSBMessageByInitResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.next_init_version = this.next_init_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetCSBMessageByInitResponseBody, Builder> {
        public Boolean has_more;
        public List<CSBConversationRecentMessage> messages = Internal.newMutableList();
        public Long next_init_version;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBMessageByInitResponseBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.next_init_version != null) {
                return new GetCSBMessageByInitResponseBody(this.messages, this.has_more, this.next_init_version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more", this.next_init_version, "next_init_version");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_init_version(Long l) {
            this.next_init_version = l;
            return this;
        }

        public Builder messages(List<CSBConversationRecentMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.next_init_version.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", next_init_version=");
        sb.append(this.next_init_version);
        sb.replace(0, 2, "GetCSBMessageByInitResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBMessageByInitResponseBody)) {
            return false;
        }
        GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody = (GetCSBMessageByInitResponseBody) obj;
        if (unknownFields().equals(getCSBMessageByInitResponseBody.unknownFields()) && this.messages.equals(getCSBMessageByInitResponseBody.messages) && this.has_more.equals(getCSBMessageByInitResponseBody.has_more) && this.next_init_version.equals(getCSBMessageByInitResponseBody.next_init_version)) {
            return true;
        }
        return false;
    }

    public GetCSBMessageByInitResponseBody(List<CSBConversationRecentMessage> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public GetCSBMessageByInitResponseBody(List<CSBConversationRecentMessage> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.next_init_version = l;
    }
}
