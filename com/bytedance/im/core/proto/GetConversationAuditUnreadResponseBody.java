package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationAuditUnreadResponseBody extends Message<GetConversationAuditUnreadResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationAuditUnreadResponseBody> ADAPTER = new ProtoAdapter_GetConversationAuditUnreadResponseBody();
    public static final Long DEFAULT_UNREAD_COUNT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationApplyInfo#ADAPTER", tag = 2)
    public final ConversationApplyInfo last_apply_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long unread_count;

    public static final class Builder extends Message.Builder<GetConversationAuditUnreadResponseBody, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public ConversationApplyInfo last_apply_info;
        public Long unread_count;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationAuditUnreadResponseBody build() {
            return new GetConversationAuditUnreadResponseBody(this.unread_count, this.last_apply_info, this.ext, buildUnknownFields());
        }

        public Builder last_apply_info(ConversationApplyInfo conversationApplyInfo) {
            this.last_apply_info = conversationApplyInfo;
            return this;
        }

        public Builder unread_count(Long l) {
            this.unread_count = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public static final class ProtoAdapter_GetConversationAuditUnreadResponseBody extends ProtoAdapter<GetConversationAuditUnreadResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetConversationAuditUnreadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationAuditUnreadResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditUnreadResponseBody redact(GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody) {
            Builder builderNewBuilder = getConversationAuditUnreadResponseBody.newBuilder();
            ConversationApplyInfo conversationApplyInfo = builderNewBuilder.last_apply_info;
            if (conversationApplyInfo != null) {
                builderNewBuilder.last_apply_info = ConversationApplyInfo.ADAPTER.redact(conversationApplyInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getConversationAuditUnreadResponseBody.unread_count) + ConversationApplyInfo.ADAPTER.encodedSizeWithTag(2, getConversationAuditUnreadResponseBody.last_apply_info) + this.ext.encodedSizeWithTag(3, getConversationAuditUnreadResponseBody.ext) + getConversationAuditUnreadResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditUnreadResponseBody decode(ProtoReader protoReader) {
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
                                builder.ext.putAll(this.ext.decode(protoReader));
                            }
                        } else {
                            builder.last_apply_info(ConversationApplyInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.unread_count(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getConversationAuditUnreadResponseBody.unread_count);
            ConversationApplyInfo.ADAPTER.encodeWithTag(protoWriter, 2, getConversationAuditUnreadResponseBody.last_apply_info);
            this.ext.encodeWithTag(protoWriter, 3, getConversationAuditUnreadResponseBody.ext);
            protoWriter.writeBytes(getConversationAuditUnreadResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.unread_count = this.unread_count;
        builder.last_apply_info = this.last_apply_info;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.unread_count;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            ConversationApplyInfo conversationApplyInfo = this.last_apply_info;
            if (conversationApplyInfo != null) {
                iHashCode3 = conversationApplyInfo.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.unread_count != null) {
            sb.append(", unread_count=");
            sb.append(this.unread_count);
        }
        if (this.last_apply_info != null) {
            sb.append(", last_apply_info=");
            sb.append(this.last_apply_info);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "GetConversationAuditUnreadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationAuditUnreadResponseBody)) {
            return false;
        }
        GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody = (GetConversationAuditUnreadResponseBody) obj;
        if (unknownFields().equals(getConversationAuditUnreadResponseBody.unknownFields()) && Internal.equals(this.unread_count, getConversationAuditUnreadResponseBody.unread_count) && Internal.equals(this.last_apply_info, getConversationAuditUnreadResponseBody.last_apply_info) && this.ext.equals(getConversationAuditUnreadResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public GetConversationAuditUnreadResponseBody(Long l, ConversationApplyInfo conversationApplyInfo, Map<String, String> map) {
        this(l, conversationApplyInfo, map, ByteString.EMPTY);
    }

    public GetConversationAuditUnreadResponseBody(Long l, ConversationApplyInfo conversationApplyInfo, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.unread_count = l;
        this.last_apply_info = conversationApplyInfo;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
