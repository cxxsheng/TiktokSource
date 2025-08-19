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
public final class GetConversationParticipantsReadIndexRequestParam extends Message<GetConversationParticipantsReadIndexRequestParam, Builder> {
    public static final ProtoAdapter<GetConversationParticipantsReadIndexRequestParam> ADAPTER = new ProtoAdapter_GetConversationParticipantsReadIndexRequestParam();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> user_ids;

    public static final class ProtoAdapter_GetConversationParticipantsReadIndexRequestParam extends ProtoAdapter<GetConversationParticipantsReadIndexRequestParam> {
        public ProtoAdapter_GetConversationParticipantsReadIndexRequestParam() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationParticipantsReadIndexRequestParam.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationParticipantsReadIndexRequestParam redact(GetConversationParticipantsReadIndexRequestParam getConversationParticipantsReadIndexRequestParam) {
            Builder builderNewBuilder = getConversationParticipantsReadIndexRequestParam.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationParticipantsReadIndexRequestParam getConversationParticipantsReadIndexRequestParam) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getConversationParticipantsReadIndexRequestParam.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getConversationParticipantsReadIndexRequestParam.conversation_short_id) + protoAdapter.asRepeated().encodedSizeWithTag(4, getConversationParticipantsReadIndexRequestParam.user_ids) + getConversationParticipantsReadIndexRequestParam.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationParticipantsReadIndexRequestParam decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 4) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.user_ids.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetConversationParticipantsReadIndexRequestParam getConversationParticipantsReadIndexRequestParam) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getConversationParticipantsReadIndexRequestParam.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getConversationParticipantsReadIndexRequestParam.conversation_short_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, getConversationParticipantsReadIndexRequestParam.user_ids);
            protoWriter.writeBytes(getConversationParticipantsReadIndexRequestParam.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationParticipantsReadIndexRequestParam, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public List<Long> user_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationParticipantsReadIndexRequestParam build() {
            return new GetConversationParticipantsReadIndexRequestParam(this.conversation_id, this.conversation_short_id, this.user_ids, buildUnknownFields());
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_ids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.user_ids = Internal.copyOf("user_ids", this.user_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.user_ids.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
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
        if (!this.user_ids.isEmpty()) {
            sb.append(", user_ids=");
            sb.append(this.user_ids);
        }
        sb.replace(0, 2, "GetConversationParticipantsReadIndexRequestParam{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationParticipantsReadIndexRequestParam)) {
            return false;
        }
        GetConversationParticipantsReadIndexRequestParam getConversationParticipantsReadIndexRequestParam = (GetConversationParticipantsReadIndexRequestParam) obj;
        if (unknownFields().equals(getConversationParticipantsReadIndexRequestParam.unknownFields()) && Internal.equals(this.conversation_id, getConversationParticipantsReadIndexRequestParam.conversation_id) && Internal.equals(this.conversation_short_id, getConversationParticipantsReadIndexRequestParam.conversation_short_id) && this.user_ids.equals(getConversationParticipantsReadIndexRequestParam.user_ids)) {
            return true;
        }
        return false;
    }

    public GetConversationParticipantsReadIndexRequestParam(String str, Long l, List<Long> list) {
        this(str, l, list, ByteString.EMPTY);
    }

    public GetConversationParticipantsReadIndexRequestParam(String str, Long l, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.user_ids = Internal.immutableCopyOf("user_ids", list);
    }
}
