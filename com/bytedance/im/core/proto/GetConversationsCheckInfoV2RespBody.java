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
public final class GetConversationsCheckInfoV2RespBody extends Message<GetConversationsCheckInfoV2RespBody, Builder> {
    public static final ProtoAdapter<GetConversationsCheckInfoV2RespBody> ADAPTER = new ProtoAdapter_GetConversationsCheckInfoV2RespBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCheckInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationCheckInfo> conversation_checkinfo_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long next_version;

    public static final class ProtoAdapter_GetConversationsCheckInfoV2RespBody extends ProtoAdapter<GetConversationsCheckInfoV2RespBody> {
        public ProtoAdapter_GetConversationsCheckInfoV2RespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationsCheckInfoV2RespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoV2RespBody redact(GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody) {
            Builder builderNewBuilder = getConversationsCheckInfoV2RespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversation_checkinfo_list, ConversationCheckInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody) {
            return ConversationCheckInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationsCheckInfoV2RespBody.conversation_checkinfo_list) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getConversationsCheckInfoV2RespBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, getConversationsCheckInfoV2RespBody.next_version) + getConversationsCheckInfoV2RespBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoV2RespBody decode(ProtoReader protoReader) {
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
                                builder.next_version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.conversation_checkinfo_list.add(ConversationCheckInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody) {
            ConversationCheckInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationsCheckInfoV2RespBody.conversation_checkinfo_list);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getConversationsCheckInfoV2RespBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, getConversationsCheckInfoV2RespBody.next_version);
            protoWriter.writeBytes(getConversationsCheckInfoV2RespBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_checkinfo_list = Internal.copyOf("conversation_checkinfo_list", this.conversation_checkinfo_list);
        builder.has_more = this.has_more;
        builder.next_version = this.next_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetConversationsCheckInfoV2RespBody, Builder> {
        public List<ConversationCheckInfo> conversation_checkinfo_list = Internal.newMutableList();
        public Boolean has_more;
        public Long next_version;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationsCheckInfoV2RespBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.next_version != null) {
                return new GetConversationsCheckInfoV2RespBody(this.conversation_checkinfo_list, this.has_more, this.next_version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more", this.next_version, "next_version");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_version(Long l) {
            this.next_version = l;
            return this;
        }

        public Builder conversation_checkinfo_list(List<ConversationCheckInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_checkinfo_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.conversation_checkinfo_list.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.next_version.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_checkinfo_list.isEmpty()) {
            sb.append(", conversation_checkinfo_list=");
            sb.append(this.conversation_checkinfo_list);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", next_version=");
        sb.append(this.next_version);
        sb.replace(0, 2, "GetConversationsCheckInfoV2RespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationsCheckInfoV2RespBody)) {
            return false;
        }
        GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody = (GetConversationsCheckInfoV2RespBody) obj;
        if (unknownFields().equals(getConversationsCheckInfoV2RespBody.unknownFields()) && this.conversation_checkinfo_list.equals(getConversationsCheckInfoV2RespBody.conversation_checkinfo_list) && this.has_more.equals(getConversationsCheckInfoV2RespBody.has_more) && this.next_version.equals(getConversationsCheckInfoV2RespBody.next_version)) {
            return true;
        }
        return false;
    }

    public GetConversationsCheckInfoV2RespBody(List<ConversationCheckInfo> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public GetConversationsCheckInfoV2RespBody(List<ConversationCheckInfo> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_checkinfo_list = Internal.immutableCopyOf("conversation_checkinfo_list", list);
        this.has_more = bool;
        this.next_version = l;
    }
}
