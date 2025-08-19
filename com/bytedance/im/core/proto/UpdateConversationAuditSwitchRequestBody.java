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
public final class UpdateConversationAuditSwitchRequestBody extends Message<UpdateConversationAuditSwitchRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean switch_status;
    public static final ProtoAdapter<UpdateConversationAuditSwitchRequestBody> ADAPTER = new ProtoAdapter_UpdateConversationAuditSwitchRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Boolean DEFAULT_SWITCH_STATUS = Boolean.FALSE;

    public static final class ProtoAdapter_UpdateConversationAuditSwitchRequestBody extends ProtoAdapter<UpdateConversationAuditSwitchRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_UpdateConversationAuditSwitchRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateConversationAuditSwitchRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationAuditSwitchRequestBody redact(UpdateConversationAuditSwitchRequestBody updateConversationAuditSwitchRequestBody) {
            Builder builderNewBuilder = updateConversationAuditSwitchRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateConversationAuditSwitchRequestBody updateConversationAuditSwitchRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, updateConversationAuditSwitchRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, updateConversationAuditSwitchRequestBody.conversation_type) + ProtoAdapter.BOOL.encodedSizeWithTag(3, updateConversationAuditSwitchRequestBody.switch_status) + this.ext.encodedSizeWithTag(4, updateConversationAuditSwitchRequestBody.ext) + updateConversationAuditSwitchRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationAuditSwitchRequestBody decode(ProtoReader protoReader) {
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
                                builder.switch_status(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateConversationAuditSwitchRequestBody updateConversationAuditSwitchRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, updateConversationAuditSwitchRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, updateConversationAuditSwitchRequestBody.conversation_type);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, updateConversationAuditSwitchRequestBody.switch_status);
            this.ext.encodeWithTag(protoWriter, 4, updateConversationAuditSwitchRequestBody.ext);
            protoWriter.writeBytes(updateConversationAuditSwitchRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateConversationAuditSwitchRequestBody, Builder> {
        public Long conv_short_id;
        public Integer conversation_type;
        public Map<String, String> ext = Internal.newMutableMap();
        public Boolean switch_status;

        @Override // com.squareup.wire.Message.Builder
        public UpdateConversationAuditSwitchRequestBody build() {
            return new UpdateConversationAuditSwitchRequestBody(this.conv_short_id, this.conversation_type, this.switch_status, this.ext, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder switch_status(Boolean bool) {
            this.switch_status = bool;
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
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.conv_short_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.switch_status;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            }
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.switch_status = this.switch_status;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.switch_status != null) {
            sb.append(", switch_status=");
            sb.append(this.switch_status);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "UpdateConversationAuditSwitchRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateConversationAuditSwitchRequestBody)) {
            return false;
        }
        UpdateConversationAuditSwitchRequestBody updateConversationAuditSwitchRequestBody = (UpdateConversationAuditSwitchRequestBody) obj;
        if (unknownFields().equals(updateConversationAuditSwitchRequestBody.unknownFields()) && Internal.equals(this.conv_short_id, updateConversationAuditSwitchRequestBody.conv_short_id) && Internal.equals(this.conversation_type, updateConversationAuditSwitchRequestBody.conversation_type) && Internal.equals(this.switch_status, updateConversationAuditSwitchRequestBody.switch_status) && this.ext.equals(updateConversationAuditSwitchRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public UpdateConversationAuditSwitchRequestBody(Long l, Integer num, Boolean bool, Map<String, String> map) {
        this(l, num, bool, map, ByteString.EMPTY);
    }

    public UpdateConversationAuditSwitchRequestBody(Long l, Integer num, Boolean bool, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.conversation_type = num;
        this.switch_status = bool;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
