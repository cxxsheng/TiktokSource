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
public final class ConversationCoreInfoExt extends Message<ConversationCoreInfoExt, Builder> {
    public static final ProtoAdapter<ConversationCoreInfoExt> ADAPTER = new ProtoAdapter_ConversationCoreInfoExt();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Boolean DEFAULT_EXT_FULL = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ext_full;

    @WireField(adapter = "com.bytedance.im.core.proto.ExtVersion#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ExtVersion> ext_version;

    public static final class ProtoAdapter_ConversationCoreInfoExt extends ProtoAdapter<ConversationCoreInfoExt> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ConversationCoreInfoExt() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationCoreInfoExt.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreInfoExt redact(ConversationCoreInfoExt conversationCoreInfoExt) {
            Builder builderNewBuilder = conversationCoreInfoExt.newBuilder();
            Internal.redactElements(builderNewBuilder.ext_version, ExtVersion.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationCoreInfoExt conversationCoreInfoExt) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, conversationCoreInfoExt.conversation_short_id) + this.ext.encodedSizeWithTag(2, conversationCoreInfoExt.ext) + ExtVersion.ADAPTER.asRepeated().encodedSizeWithTag(3, conversationCoreInfoExt.ext_version) + ProtoAdapter.BOOL.encodedSizeWithTag(4, conversationCoreInfoExt.ext_full) + conversationCoreInfoExt.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreInfoExt decode(ProtoReader protoReader) {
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
                                    builder.ext_full(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.ext_version.add(ExtVersion.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationCoreInfoExt conversationCoreInfoExt) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, conversationCoreInfoExt.conversation_short_id);
            this.ext.encodeWithTag(protoWriter, 2, conversationCoreInfoExt.ext);
            ExtVersion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, conversationCoreInfoExt.ext_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, conversationCoreInfoExt.ext_full);
            protoWriter.writeBytes(conversationCoreInfoExt.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationCoreInfoExt, Builder> {
        public Long conversation_short_id;
        public Boolean ext_full;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<ExtVersion> ext_version = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationCoreInfoExt build() {
            return new ConversationCoreInfoExt(this.conversation_short_id, this.ext, this.ext_version, this.ext_full, buildUnknownFields());
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder ext_full(Boolean bool) {
            this.ext_full = bool;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder ext_version(List<ExtVersion> list) {
            Internal.checkElementsNotNull(list);
            this.ext_version = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.conversation_short_id;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode4 = (((((iHashCode2 + iHashCode) * 37) + this.ext.hashCode()) * 37) + this.ext_version.hashCode()) * 37;
            Boolean bool = this.ext_full;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int i2 = iHashCode4 + iHashCode3;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.ext_version = Internal.copyOf("ext_version", this.ext_version);
        builder.ext_full = this.ext_full;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (!this.ext_version.isEmpty()) {
            sb.append(", ext_version=");
            sb.append(this.ext_version);
        }
        if (this.ext_full != null) {
            sb.append(", ext_full=");
            sb.append(this.ext_full);
        }
        sb.replace(0, 2, "ConversationCoreInfoExt{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationCoreInfoExt)) {
            return false;
        }
        ConversationCoreInfoExt conversationCoreInfoExt = (ConversationCoreInfoExt) obj;
        if (unknownFields().equals(conversationCoreInfoExt.unknownFields()) && Internal.equals(this.conversation_short_id, conversationCoreInfoExt.conversation_short_id) && this.ext.equals(conversationCoreInfoExt.ext) && this.ext_version.equals(conversationCoreInfoExt.ext_version) && Internal.equals(this.ext_full, conversationCoreInfoExt.ext_full)) {
            return true;
        }
        return false;
    }

    public ConversationCoreInfoExt(Long l, Map<String, String> map, List<ExtVersion> list, Boolean bool) {
        this(l, map, list, bool, ByteString.EMPTY);
    }

    public ConversationCoreInfoExt(Long l, Map<String, String> map, List<ExtVersion> list, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.ext_version = Internal.immutableCopyOf("ext_version", list);
        this.ext_full = bool;
    }
}
