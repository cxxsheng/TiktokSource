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
public final class StrangerInfo extends Message<StrangerInfo, Builder> {
    public static final ProtoAdapter<StrangerInfo> ADAPTER = new ProtoAdapter_StrangerInfo();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Participant> participants;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfo#ADAPTER", tag = 3)
    public final ConversationReadInfo read_info;

    public static final class Builder extends Message.Builder<StrangerInfo, Builder> {
        public ConversationReadInfo read_info;
        public List<Participant> participants = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public StrangerInfo build() {
            return new StrangerInfo(this.participants, this.ext, this.read_info, buildUnknownFields());
        }

        public Builder read_info(ConversationReadInfo conversationReadInfo) {
            this.read_info = conversationReadInfo;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder participants(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.participants = list;
            return this;
        }
    }

    public static final class ProtoAdapter_StrangerInfo extends ProtoAdapter<StrangerInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_StrangerInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, StrangerInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(StrangerInfo strangerInfo) {
            return Participant.ADAPTER.asRepeated().encodedSizeWithTag(1, strangerInfo.participants) + this.ext.encodedSizeWithTag(2, strangerInfo.ext) + ConversationReadInfo.ADAPTER.encodedSizeWithTag(3, strangerInfo.read_info) + strangerInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public StrangerInfo redact(StrangerInfo strangerInfo) {
            Builder builderNewBuilder = strangerInfo.newBuilder();
            Internal.redactElements(builderNewBuilder.participants, Participant.ADAPTER);
            ConversationReadInfo conversationReadInfo = builderNewBuilder.read_info;
            if (conversationReadInfo != null) {
                builderNewBuilder.read_info = ConversationReadInfo.ADAPTER.redact(conversationReadInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StrangerInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.read_info(ConversationReadInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.participants.add(Participant.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, StrangerInfo strangerInfo) {
            Participant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, strangerInfo.participants);
            this.ext.encodeWithTag(protoWriter, 2, strangerInfo.ext);
            ConversationReadInfo.ADAPTER.encodeWithTag(protoWriter, 3, strangerInfo.read_info);
            protoWriter.writeBytes(strangerInfo.unknownFields());
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.participants.hashCode()) * 37) + this.ext.hashCode()) * 37;
            ConversationReadInfo conversationReadInfo = this.read_info;
            if (conversationReadInfo != null) {
                iHashCode = conversationReadInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.participants = Internal.copyOf("participants", this.participants);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.read_info = this.read_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.participants.isEmpty()) {
            sb.append(", participants=");
            sb.append(this.participants);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.read_info != null) {
            sb.append(", read_info=");
            sb.append(this.read_info);
        }
        sb.replace(0, 2, "StrangerInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StrangerInfo)) {
            return false;
        }
        StrangerInfo strangerInfo = (StrangerInfo) obj;
        if (unknownFields().equals(strangerInfo.unknownFields()) && this.participants.equals(strangerInfo.participants) && this.ext.equals(strangerInfo.ext) && Internal.equals(this.read_info, strangerInfo.read_info)) {
            return true;
        }
        return false;
    }

    public StrangerInfo(List<Participant> list, Map<String, String> map, ConversationReadInfo conversationReadInfo) {
        this(list, map, conversationReadInfo, ByteString.EMPTY);
    }

    public StrangerInfo(List<Participant> list, Map<String, String> map, ConversationReadInfo conversationReadInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.participants = Internal.immutableCopyOf("participants", list);
        this.ext = Internal.immutableCopyOf("ext", map);
        this.read_info = conversationReadInfo;
    }
}
