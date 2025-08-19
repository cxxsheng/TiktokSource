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
public final class ModifyPropertyBody extends Message<ModifyPropertyBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.ModifyPropertyContent#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<ModifyPropertyContent> modify_property_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long server_message_id;
    public static final ProtoAdapter<ModifyPropertyBody> ADAPTER = new ProtoAdapter_ModifyPropertyBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;

    public static final class ProtoAdapter_ModifyPropertyBody extends ProtoAdapter<ModifyPropertyBody> {
        public ProtoAdapter_ModifyPropertyBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ModifyPropertyBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ModifyPropertyBody redact(ModifyPropertyBody modifyPropertyBody) {
            Builder builderNewBuilder = modifyPropertyBody.newBuilder();
            Internal.redactElements(builderNewBuilder.modify_property_content, ModifyPropertyContent.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ModifyPropertyBody modifyPropertyBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, modifyPropertyBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, modifyPropertyBody.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, modifyPropertyBody.conversation_short_id) + protoAdapter2.encodedSizeWithTag(4, modifyPropertyBody.server_message_id) + protoAdapter.encodedSizeWithTag(5, modifyPropertyBody.client_message_id) + ModifyPropertyContent.ADAPTER.asRepeated().encodedSizeWithTag(6, modifyPropertyBody.modify_property_content) + modifyPropertyBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ModifyPropertyBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.modify_property_content.add(ModifyPropertyContent.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ModifyPropertyBody modifyPropertyBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, modifyPropertyBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, modifyPropertyBody.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, modifyPropertyBody.conversation_short_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, modifyPropertyBody.server_message_id);
            protoAdapter.encodeWithTag(protoWriter, 5, modifyPropertyBody.client_message_id);
            ModifyPropertyContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, modifyPropertyBody.modify_property_content);
            protoWriter.writeBytes(modifyPropertyBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ModifyPropertyBody, Builder> {
        public String client_message_id;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public List<ModifyPropertyContent> modify_property_content = Internal.newMutableList();
        public Long server_message_id;

        @Override // com.squareup.wire.Message.Builder
        public ModifyPropertyBody build() {
            return new ModifyPropertyBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.server_message_id, this.client_message_id, this.modify_property_content, buildUnknownFields());
        }

        public Builder client_message_id(String str) {
            this.client_message_id = str;
            return this;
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

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder modify_property_content(List<ModifyPropertyContent> list) {
            Internal.checkElementsNotNull(list);
            this.modify_property_content = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.server_message_id = this.server_message_id;
        builder.client_message_id = this.client_message_id;
        builder.modify_property_content = Internal.copyOf("modify_property_content", this.modify_property_content);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.server_message_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.client_message_id;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            }
            int iHashCode7 = ((i5 + iHashCode6) * 37) + this.modify_property_content.hashCode();
            this.hashCode = iHashCode7;
            return iHashCode7;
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
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.client_message_id != null) {
            sb.append(", client_message_id=");
            sb.append(this.client_message_id);
        }
        if (!this.modify_property_content.isEmpty()) {
            sb.append(", modify_property_content=");
            sb.append(this.modify_property_content);
        }
        sb.replace(0, 2, "ModifyPropertyBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ModifyPropertyBody)) {
            return false;
        }
        ModifyPropertyBody modifyPropertyBody = (ModifyPropertyBody) obj;
        if (unknownFields().equals(modifyPropertyBody.unknownFields()) && Internal.equals(this.conversation_id, modifyPropertyBody.conversation_id) && Internal.equals(this.conversation_type, modifyPropertyBody.conversation_type) && Internal.equals(this.conversation_short_id, modifyPropertyBody.conversation_short_id) && Internal.equals(this.server_message_id, modifyPropertyBody.server_message_id) && Internal.equals(this.client_message_id, modifyPropertyBody.client_message_id) && this.modify_property_content.equals(modifyPropertyBody.modify_property_content)) {
            return true;
        }
        return false;
    }

    public ModifyPropertyBody(String str, Integer num, Long l, Long l2, String str2, List<ModifyPropertyContent> list) {
        this(str, num, l, l2, str2, list, ByteString.EMPTY);
    }

    public ModifyPropertyBody(String str, Integer num, Long l, Long l2, String str2, List<ModifyPropertyContent> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.server_message_id = l2;
        this.client_message_id = str2;
        this.modify_property_content = Internal.immutableCopyOf("modify_property_content", list);
    }
}
