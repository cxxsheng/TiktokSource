package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationAuditListResponseBody extends Message<GetConversationAuditListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationApplyInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationApplyInfo> apply_info_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;
    public static final ProtoAdapter<GetConversationAuditListResponseBody> ADAPTER = new ProtoAdapter_GetConversationAuditListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetConversationAuditListResponseBody extends ProtoAdapter<GetConversationAuditListResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetConversationAuditListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationAuditListResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditListResponseBody redact(GetConversationAuditListResponseBody getConversationAuditListResponseBody) {
            Builder builderNewBuilder = getConversationAuditListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.apply_info_list, ConversationApplyInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationAuditListResponseBody getConversationAuditListResponseBody) {
            return ConversationApplyInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationAuditListResponseBody.apply_info_list) + ProtoAdapter.INT64.encodedSizeWithTag(2, getConversationAuditListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getConversationAuditListResponseBody.has_more) + this.ext.encodedSizeWithTag(4, getConversationAuditListResponseBody.ext) + getConversationAuditListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.ext.putAll(this.ext.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.apply_info_list.add(ConversationApplyInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationAuditListResponseBody getConversationAuditListResponseBody) {
            ConversationApplyInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationAuditListResponseBody.apply_info_list);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, getConversationAuditListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getConversationAuditListResponseBody.has_more);
            this.ext.encodeWithTag(protoWriter, 4, getConversationAuditListResponseBody.ext);
            protoWriter.writeBytes(getConversationAuditListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationAuditListResponseBody, Builder> {
        public List<ConversationApplyInfo> apply_info_list = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();
        public Boolean has_more;
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationAuditListResponseBody build() {
            return new GetConversationAuditListResponseBody(this.apply_info_list, this.next_cursor, this.has_more, this.ext, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder apply_info_list(List<ConversationApplyInfo> list) {
            Internal.checkElementsNotNull(list);
            this.apply_info_list = list;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.apply_info_list.hashCode()) * 37;
            Long l = this.next_cursor;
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
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.apply_info_list = Internal.copyOf("apply_info_list", this.apply_info_list);
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.apply_info_list.isEmpty()) {
            sb.append(", apply_info_list=");
            sb.append(this.apply_info_list);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "GetConversationAuditListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationAuditListResponseBody)) {
            return false;
        }
        GetConversationAuditListResponseBody getConversationAuditListResponseBody = (GetConversationAuditListResponseBody) obj;
        if (unknownFields().equals(getConversationAuditListResponseBody.unknownFields()) && this.apply_info_list.equals(getConversationAuditListResponseBody.apply_info_list) && Internal.equals(this.next_cursor, getConversationAuditListResponseBody.next_cursor) && Internal.equals(this.has_more, getConversationAuditListResponseBody.has_more) && this.ext.equals(getConversationAuditListResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public GetConversationAuditListResponseBody(List<ConversationApplyInfo> list, Long l, Boolean bool, Map<String, String> map) {
        this(list, l, bool, map, ByteString.EMPTY);
    }

    public GetConversationAuditListResponseBody(List<ConversationApplyInfo> list, Long l, Boolean bool, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.apply_info_list = Internal.immutableCopyOf("apply_info_list", list);
        this.next_cursor = l;
        this.has_more = bool;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
