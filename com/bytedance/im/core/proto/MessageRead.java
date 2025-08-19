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
public final class MessageRead extends Message<MessageRead, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long message_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> read_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean receiver_is_read;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> unread_uids;
    public static final ProtoAdapter<MessageRead> ADAPTER = new ProtoAdapter_MessageRead();
    public static final Long DEFAULT_MESSAGE_ID = 0L;
    public static final Boolean DEFAULT_RECEIVER_IS_READ = Boolean.FALSE;
    public static final Long DEFAULT_MESSAGE_VERSION = 0L;

    public static final class ProtoAdapter_MessageRead extends ProtoAdapter<MessageRead> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_MessageRead() {
            super(FieldEncoding.LENGTH_DELIMITED, MessageRead.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessageRead redact(MessageRead messageRead) {
            Builder builderNewBuilder = messageRead.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessageRead messageRead) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, messageRead.message_id) + ProtoAdapter.BOOL.encodedSizeWithTag(2, messageRead.receiver_is_read) + protoAdapter.asRepeated().encodedSizeWithTag(3, messageRead.read_uids) + protoAdapter.asRepeated().encodedSizeWithTag(4, messageRead.unread_uids) + protoAdapter.encodedSizeWithTag(5, messageRead.message_version) + this.ext.encodedSizeWithTag(6, messageRead.ext) + messageRead.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessageRead decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.receiver_is_read(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.read_uids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.unread_uids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.message_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.ext.putAll(this.ext.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MessageRead messageRead) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, messageRead.message_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, messageRead.receiver_is_read);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, messageRead.read_uids);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, messageRead.unread_uids);
            protoAdapter.encodeWithTag(protoWriter, 5, messageRead.message_version);
            this.ext.encodeWithTag(protoWriter, 6, messageRead.ext);
            protoWriter.writeBytes(messageRead.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessageRead, Builder> {
        public Long message_id;
        public Long message_version;
        public Boolean receiver_is_read;
        public List<Long> read_uids = Internal.newMutableList();
        public List<Long> unread_uids = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public MessageRead build() {
            Long l = this.message_id;
            if (l != null) {
                return new MessageRead(this.message_id, this.receiver_is_read, this.read_uids, this.unread_uids, this.message_version, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "message_id");
        }

        public Builder message_id(Long l) {
            this.message_id = l;
            return this;
        }

        public Builder message_version(Long l) {
            this.message_version = l;
            return this;
        }

        public Builder receiver_is_read(Boolean bool) {
            this.receiver_is_read = bool;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder read_uids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.read_uids = list;
            return this;
        }

        public Builder unread_uids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.unread_uids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_id = this.message_id;
        builder.receiver_is_read = this.receiver_is_read;
        builder.read_uids = Internal.copyOf("read_uids", this.read_uids);
        builder.unread_uids = Internal.copyOf("unread_uids", this.unread_uids);
        builder.message_version = this.message_version;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.message_id.hashCode()) * 37;
            Boolean bool = this.receiver_is_read;
            int iHashCode3 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode4 = (((((iHashCode2 + iHashCode) * 37) + this.read_uids.hashCode()) * 37) + this.unread_uids.hashCode()) * 37;
            Long l = this.message_version;
            if (l != null) {
                iHashCode3 = l.hashCode();
            }
            int iHashCode5 = ((iHashCode4 + iHashCode3) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", message_id=");
        sb.append(this.message_id);
        if (this.receiver_is_read != null) {
            sb.append(", receiver_is_read=");
            sb.append(this.receiver_is_read);
        }
        if (!this.read_uids.isEmpty()) {
            sb.append(", read_uids=");
            sb.append(this.read_uids);
        }
        if (!this.unread_uids.isEmpty()) {
            sb.append(", unread_uids=");
            sb.append(this.unread_uids);
        }
        if (this.message_version != null) {
            sb.append(", message_version=");
            sb.append(this.message_version);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "MessageRead{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageRead)) {
            return false;
        }
        MessageRead messageRead = (MessageRead) obj;
        if (unknownFields().equals(messageRead.unknownFields()) && this.message_id.equals(messageRead.message_id) && Internal.equals(this.receiver_is_read, messageRead.receiver_is_read) && this.read_uids.equals(messageRead.read_uids) && this.unread_uids.equals(messageRead.unread_uids) && Internal.equals(this.message_version, messageRead.message_version) && this.ext.equals(messageRead.ext)) {
            return true;
        }
        return false;
    }

    public MessageRead(Long l, Boolean bool, List<Long> list, List<Long> list2, Long l2, Map<String, String> map) {
        this(l, bool, list, list2, l2, map, ByteString.EMPTY);
    }

    public MessageRead(Long l, Boolean bool, List<Long> list, List<Long> list2, Long l2, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_id = l;
        this.receiver_is_read = bool;
        this.read_uids = Internal.immutableCopyOf("read_uids", list);
        this.unread_uids = Internal.immutableCopyOf("unread_uids", list2);
        this.message_version = l2;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
