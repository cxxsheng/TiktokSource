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
public final class MarkNewChatRequestBody extends Message<MarkNewChatRequestBody, Builder> {
    public static final ProtoAdapter<MarkNewChatRequestBody> ADAPTER = new ProtoAdapter_MarkNewChatRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    public static final class ProtoAdapter_MarkNewChatRequestBody extends ProtoAdapter<MarkNewChatRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_MarkNewChatRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkNewChatRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkNewChatRequestBody redact(MarkNewChatRequestBody markNewChatRequestBody) {
            Builder builderNewBuilder = markNewChatRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkNewChatRequestBody markNewChatRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, markNewChatRequestBody.conversation_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, markNewChatRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, markNewChatRequestBody.conversation_type) + this.ext.encodedSizeWithTag(4, markNewChatRequestBody.ext) + markNewChatRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkNewChatRequestBody decode(ProtoReader protoReader) {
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
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MarkNewChatRequestBody markNewChatRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, markNewChatRequestBody.conversation_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, markNewChatRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, markNewChatRequestBody.conversation_type);
            this.ext.encodeWithTag(protoWriter, 4, markNewChatRequestBody.ext);
            protoWriter.writeBytes(markNewChatRequestBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.conversation_id.hashCode()) * 37) + this.conversation_type.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MarkNewChatRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public MarkNewChatRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.conversation_id != null && this.conversation_type != null) {
                return new MarkNewChatRequestBody(this.conversation_short_id, this.conversation_id, this.conversation_type, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.conversation_id, "conversation_id", this.conversation_type, "conversation_type");
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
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
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", conversation_id=");
        sb.append(this.conversation_id);
        sb.append(", conversation_type=");
        sb.append(this.conversation_type);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "MarkNewChatRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkNewChatRequestBody)) {
            return false;
        }
        MarkNewChatRequestBody markNewChatRequestBody = (MarkNewChatRequestBody) obj;
        if (unknownFields().equals(markNewChatRequestBody.unknownFields()) && this.conversation_short_id.equals(markNewChatRequestBody.conversation_short_id) && this.conversation_id.equals(markNewChatRequestBody.conversation_id) && this.conversation_type.equals(markNewChatRequestBody.conversation_type) && this.ext.equals(markNewChatRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public MarkNewChatRequestBody(Long l, String str, Integer num, Map<String, String> map) {
        this(l, str, num, map, ByteString.EMPTY);
    }

    public MarkNewChatRequestBody(Long l, String str, Integer num, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.conversation_id = str;
        this.conversation_type = num;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
