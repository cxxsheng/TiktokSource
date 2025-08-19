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
public final class DissolveConversationRequestBody extends Message<DissolveConversationRequestBody, Builder> {
    public static final ProtoAdapter<DissolveConversationRequestBody> ADAPTER = new ProtoAdapter_DissolveConversationRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String dissolve_history_invisible;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    public static final class ProtoAdapter_DissolveConversationRequestBody extends ProtoAdapter<DissolveConversationRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_DissolveConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, DissolveConversationRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DissolveConversationRequestBody redact(DissolveConversationRequestBody dissolveConversationRequestBody) {
            Builder builderNewBuilder = dissolveConversationRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DissolveConversationRequestBody dissolveConversationRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, dissolveConversationRequestBody.conversation_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, dissolveConversationRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, dissolveConversationRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(4, dissolveConversationRequestBody.dissolve_history_invisible) + this.ext.encodedSizeWithTag(5, dissolveConversationRequestBody.ext) + dissolveConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DissolveConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.ext.putAll(this.ext.decode(protoReader));
                                    }
                                } else {
                                    builder.dissolve_history_invisible(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DissolveConversationRequestBody dissolveConversationRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, dissolveConversationRequestBody.conversation_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, dissolveConversationRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, dissolveConversationRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, dissolveConversationRequestBody.dissolve_history_invisible);
            this.ext.encodeWithTag(protoWriter, 5, dissolveConversationRequestBody.ext);
            protoWriter.writeBytes(dissolveConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DissolveConversationRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public String dissolve_history_invisible;
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public DissolveConversationRequestBody build() {
            return new DissolveConversationRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.dissolve_history_invisible, this.ext, buildUnknownFields());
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

        public Builder dissolve_history_invisible(String str) {
            this.dissolve_history_invisible = str;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.dissolve_history_invisible = this.dissolve_history_invisible;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.dissolve_history_invisible;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.dissolve_history_invisible != null) {
            sb.append(", dissolve_history_invisible=");
            sb.append(this.dissolve_history_invisible);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "DissolveConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DissolveConversationRequestBody)) {
            return false;
        }
        DissolveConversationRequestBody dissolveConversationRequestBody = (DissolveConversationRequestBody) obj;
        if (unknownFields().equals(dissolveConversationRequestBody.unknownFields()) && Internal.equals(this.conversation_id, dissolveConversationRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, dissolveConversationRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, dissolveConversationRequestBody.conversation_type) && Internal.equals(this.dissolve_history_invisible, dissolveConversationRequestBody.dissolve_history_invisible) && this.ext.equals(dissolveConversationRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public DissolveConversationRequestBody(String str, Long l, Integer num, String str2, Map<String, String> map) {
        this(str, l, num, str2, map, ByteString.EMPTY);
    }

    public DissolveConversationRequestBody(String str, Long l, Integer num, String str2, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.dissolve_history_invisible = str2;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
