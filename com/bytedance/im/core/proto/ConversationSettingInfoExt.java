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
public final class ConversationSettingInfoExt extends Message<ConversationSettingInfoExt, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean ext_full;

    @WireField(adapter = "com.bytedance.im.core.proto.ExtVersion#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ExtVersion> ext_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long user_id;
    public static final ProtoAdapter<ConversationSettingInfoExt> ADAPTER = new ProtoAdapter_ConversationSettingInfoExt();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Boolean DEFAULT_EXT_FULL = Boolean.FALSE;

    public static final class ProtoAdapter_ConversationSettingInfoExt extends ProtoAdapter<ConversationSettingInfoExt> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ConversationSettingInfoExt() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationSettingInfoExt.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationSettingInfoExt redact(ConversationSettingInfoExt conversationSettingInfoExt) {
            Builder builderNewBuilder = conversationSettingInfoExt.newBuilder();
            Internal.redactElements(builderNewBuilder.ext_version, ExtVersion.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationSettingInfoExt conversationSettingInfoExt) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationSettingInfoExt.conversation_short_id) + protoAdapter.encodedSizeWithTag(2, conversationSettingInfoExt.user_id) + this.ext.encodedSizeWithTag(3, conversationSettingInfoExt.ext) + ExtVersion.ADAPTER.asRepeated().encodedSizeWithTag(4, conversationSettingInfoExt.ext_version) + ProtoAdapter.BOOL.encodedSizeWithTag(5, conversationSettingInfoExt.ext_full) + conversationSettingInfoExt.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationSettingInfoExt decode(ProtoReader protoReader) {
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
                                        builder.ext_full(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.ext_version.add(ExtVersion.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.ext.putAll(this.ext.decode(protoReader));
                            }
                        } else {
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationSettingInfoExt conversationSettingInfoExt) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationSettingInfoExt.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationSettingInfoExt.user_id);
            this.ext.encodeWithTag(protoWriter, 3, conversationSettingInfoExt.ext);
            ExtVersion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, conversationSettingInfoExt.ext_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, conversationSettingInfoExt.ext_full);
            protoWriter.writeBytes(conversationSettingInfoExt.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationSettingInfoExt, Builder> {
        public Long conversation_short_id;
        public Boolean ext_full;
        public Long user_id;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<ExtVersion> ext_version = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationSettingInfoExt build() {
            return new ConversationSettingInfoExt(this.conversation_short_id, this.user_id, this.ext, this.ext_version, this.ext_full, buildUnknownFields());
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder ext_full(Boolean bool) {
            this.ext_full = bool;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.user_id = this.user_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.ext_version = Internal.copyOf("ext_version", this.ext_version);
        builder.ext_full = this.ext_full;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.conversation_short_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.user_id;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode5 = (((((i2 + iHashCode2) * 37) + this.ext.hashCode()) * 37) + this.ext_version.hashCode()) * 37;
            Boolean bool = this.ext_full;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            }
            int i3 = iHashCode5 + iHashCode4;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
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
        sb.replace(0, 2, "ConversationSettingInfoExt{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationSettingInfoExt)) {
            return false;
        }
        ConversationSettingInfoExt conversationSettingInfoExt = (ConversationSettingInfoExt) obj;
        if (unknownFields().equals(conversationSettingInfoExt.unknownFields()) && Internal.equals(this.conversation_short_id, conversationSettingInfoExt.conversation_short_id) && Internal.equals(this.user_id, conversationSettingInfoExt.user_id) && this.ext.equals(conversationSettingInfoExt.ext) && this.ext_version.equals(conversationSettingInfoExt.ext_version) && Internal.equals(this.ext_full, conversationSettingInfoExt.ext_full)) {
            return true;
        }
        return false;
    }

    public ConversationSettingInfoExt(Long l, Long l2, Map<String, String> map, List<ExtVersion> list, Boolean bool) {
        this(l, l2, map, list, bool, ByteString.EMPTY);
    }

    public ConversationSettingInfoExt(Long l, Long l2, Map<String, String> map, List<ExtVersion> list, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.user_id = l2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.ext_version = Internal.immutableCopyOf("ext_version", list);
        this.ext_full = bool;
    }
}
