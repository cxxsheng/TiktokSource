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
public final class CSBModifyMsgInfoExtEvent extends Message<CSBModifyMsgInfoExtEvent, Builder> {
    public static final ProtoAdapter<CSBModifyMsgInfoExtEvent> ADAPTER = new ProtoAdapter_CSBModifyMsgInfoExtEvent();
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long server_message_id;

    public static final class Builder extends Message.Builder<CSBModifyMsgInfoExtEvent, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Long server_message_id;

        @Override // com.squareup.wire.Message.Builder
        public CSBModifyMsgInfoExtEvent build() {
            return new CSBModifyMsgInfoExtEvent(this.server_message_id, this.ext, buildUnknownFields());
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public static final class ProtoAdapter_CSBModifyMsgInfoExtEvent extends ProtoAdapter<CSBModifyMsgInfoExtEvent> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CSBModifyMsgInfoExtEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBModifyMsgInfoExtEvent.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBModifyMsgInfoExtEvent redact(CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent) {
            Builder builderNewBuilder = cSBModifyMsgInfoExtEvent.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, cSBModifyMsgInfoExtEvent.server_message_id) + this.ext.encodedSizeWithTag(2, cSBModifyMsgInfoExtEvent.ext) + cSBModifyMsgInfoExtEvent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBModifyMsgInfoExtEvent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, cSBModifyMsgInfoExtEvent.server_message_id);
            this.ext.encodeWithTag(protoWriter, 2, cSBModifyMsgInfoExtEvent.ext);
            protoWriter.writeBytes(cSBModifyMsgInfoExtEvent.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.server_message_id = this.server_message_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.server_message_id;
            if (l != null) {
                iHashCode = l.hashCode();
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
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "CSBModifyMsgInfoExtEvent{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBModifyMsgInfoExtEvent)) {
            return false;
        }
        CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent = (CSBModifyMsgInfoExtEvent) obj;
        if (unknownFields().equals(cSBModifyMsgInfoExtEvent.unknownFields()) && Internal.equals(this.server_message_id, cSBModifyMsgInfoExtEvent.server_message_id) && this.ext.equals(cSBModifyMsgInfoExtEvent.ext)) {
            return true;
        }
        return false;
    }

    public CSBModifyMsgInfoExtEvent(Long l, Map<String, String> map) {
        this(l, map, ByteString.EMPTY);
    }

    public CSBModifyMsgInfoExtEvent(Long l, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.server_message_id = l;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
