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
public final class MassConversationMessageWithoutCommandResponseBody extends Message<MassConversationMessageWithoutCommandResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_index_in_conversation_v2;
    public static final ProtoAdapter<MassConversationMessageWithoutCommandResponseBody> ADAPTER = new ProtoAdapter_MassConversationMessageWithoutCommandResponseBody();
    public static final Long DEFAULT_NEXT_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_MassConversationMessageWithoutCommandResponseBody extends ProtoAdapter<MassConversationMessageWithoutCommandResponseBody> {
        public ProtoAdapter_MassConversationMessageWithoutCommandResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MassConversationMessageWithoutCommandResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MassConversationMessageWithoutCommandResponseBody redact(MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody) {
            Builder builderNewBuilder = massConversationMessageWithoutCommandResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.infos, MessageInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody) {
            return MessageInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, massConversationMessageWithoutCommandResponseBody.infos) + ProtoAdapter.INT64.encodedSizeWithTag(2, massConversationMessageWithoutCommandResponseBody.next_index_in_conversation_v2) + ProtoAdapter.BOOL.encodedSizeWithTag(3, massConversationMessageWithoutCommandResponseBody.has_more) + massConversationMessageWithoutCommandResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MassConversationMessageWithoutCommandResponseBody decode(ProtoReader protoReader) {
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
                            builder.next_index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.infos.add(MessageInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody) {
            MessageInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, massConversationMessageWithoutCommandResponseBody.infos);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, massConversationMessageWithoutCommandResponseBody.next_index_in_conversation_v2);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, massConversationMessageWithoutCommandResponseBody.has_more);
            protoWriter.writeBytes(massConversationMessageWithoutCommandResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MassConversationMessageWithoutCommandResponseBody, Builder> {
        public Boolean has_more;
        public List<MessageInfo> infos = Internal.newMutableList();
        public Long next_index_in_conversation_v2;

        @Override // com.squareup.wire.Message.Builder
        public MassConversationMessageWithoutCommandResponseBody build() {
            return new MassConversationMessageWithoutCommandResponseBody(this.infos, this.next_index_in_conversation_v2, this.has_more, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_index_in_conversation_v2(Long l) {
            this.next_index_in_conversation_v2 = l;
            return this;
        }

        public Builder infos(List<MessageInfo> list) {
            Internal.checkElementsNotNull(list);
            this.infos = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.infos = Internal.copyOf("infos", this.infos);
        builder.next_index_in_conversation_v2 = this.next_index_in_conversation_v2;
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.infos.hashCode()) * 37;
            Long l = this.next_index_in_conversation_v2;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.infos.isEmpty()) {
            sb.append(", infos=");
            sb.append(this.infos);
        }
        if (this.next_index_in_conversation_v2 != null) {
            sb.append(", next_index_in_conversation_v2=");
            sb.append(this.next_index_in_conversation_v2);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        sb.replace(0, 2, "MassConversationMessageWithoutCommandResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MassConversationMessageWithoutCommandResponseBody)) {
            return false;
        }
        MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody = (MassConversationMessageWithoutCommandResponseBody) obj;
        if (unknownFields().equals(massConversationMessageWithoutCommandResponseBody.unknownFields()) && this.infos.equals(massConversationMessageWithoutCommandResponseBody.infos) && Internal.equals(this.next_index_in_conversation_v2, massConversationMessageWithoutCommandResponseBody.next_index_in_conversation_v2) && Internal.equals(this.has_more, massConversationMessageWithoutCommandResponseBody.has_more)) {
            return true;
        }
        return false;
    }

    public MassConversationMessageWithoutCommandResponseBody(List<MessageInfo> list, Long l, Boolean bool) {
        this(list, l, bool, ByteString.EMPTY);
    }

    public MassConversationMessageWithoutCommandResponseBody(List<MessageInfo> list, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.infos = Internal.immutableCopyOf("infos", list);
        this.next_index_in_conversation_v2 = l;
        this.has_more = bool;
    }
}
