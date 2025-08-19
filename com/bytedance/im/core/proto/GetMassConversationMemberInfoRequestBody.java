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
public final class GetMassConversationMemberInfoRequestBody extends Message<GetMassConversationMemberInfoRequestBody, Builder> {
    public static final ProtoAdapter<GetMassConversationMemberInfoRequestBody> ADAPTER = new ProtoAdapter_GetMassConversationMemberInfoRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> user_id;

    public static final class ProtoAdapter_GetMassConversationMemberInfoRequestBody extends ProtoAdapter<GetMassConversationMemberInfoRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetMassConversationMemberInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMassConversationMemberInfoRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMassConversationMemberInfoRequestBody redact(GetMassConversationMemberInfoRequestBody getMassConversationMemberInfoRequestBody) {
            Builder builderNewBuilder = getMassConversationMemberInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMassConversationMemberInfoRequestBody getMassConversationMemberInfoRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getMassConversationMemberInfoRequestBody.conversation_short_id) + protoAdapter.asRepeated().encodedSizeWithTag(2, getMassConversationMemberInfoRequestBody.user_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, getMassConversationMemberInfoRequestBody.conversation_type) + this.ext.encodedSizeWithTag(4, getMassConversationMemberInfoRequestBody.ext) + getMassConversationMemberInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMassConversationMemberInfoRequestBody decode(ProtoReader protoReader) {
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
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.user_id.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMassConversationMemberInfoRequestBody getMassConversationMemberInfoRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getMassConversationMemberInfoRequestBody.conversation_short_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, getMassConversationMemberInfoRequestBody.user_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getMassConversationMemberInfoRequestBody.conversation_type);
            this.ext.encodeWithTag(protoWriter, 4, getMassConversationMemberInfoRequestBody.ext);
            protoWriter.writeBytes(getMassConversationMemberInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMassConversationMemberInfoRequestBody, Builder> {
        public Long conversation_short_id;
        public Integer conversation_type;
        public List<Long> user_id = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public GetMassConversationMemberInfoRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null) {
                return new GetMassConversationMemberInfoRequestBody(this.conversation_short_id, this.user_id, this.conversation_type, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder user_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_id = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.user_id.hashCode()) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.user_id = Internal.copyOf("user_id", this.user_id);
        builder.conversation_type = this.conversation_type;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (!this.user_id.isEmpty()) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "GetMassConversationMemberInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMassConversationMemberInfoRequestBody)) {
            return false;
        }
        GetMassConversationMemberInfoRequestBody getMassConversationMemberInfoRequestBody = (GetMassConversationMemberInfoRequestBody) obj;
        if (unknownFields().equals(getMassConversationMemberInfoRequestBody.unknownFields()) && this.conversation_short_id.equals(getMassConversationMemberInfoRequestBody.conversation_short_id) && this.user_id.equals(getMassConversationMemberInfoRequestBody.user_id) && Internal.equals(this.conversation_type, getMassConversationMemberInfoRequestBody.conversation_type) && this.ext.equals(getMassConversationMemberInfoRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public GetMassConversationMemberInfoRequestBody(Long l, List<Long> list, Integer num, Map<String, String> map) {
        this(l, list, num, map, ByteString.EMPTY);
    }

    public GetMassConversationMemberInfoRequestBody(Long l, List<Long> list, Integer num, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.user_id = Internal.immutableCopyOf("user_id", list);
        this.conversation_type = num;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
