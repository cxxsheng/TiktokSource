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
public final class GetMessagesByIdListRequestBody extends Message<GetMessagesByIdListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> server_message_id_list;
    public static final ProtoAdapter<GetMessagesByIdListRequestBody> ADAPTER = new ProtoAdapter_GetMessagesByIdListRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;

    public static final class ProtoAdapter_GetMessagesByIdListRequestBody extends ProtoAdapter<GetMessagesByIdListRequestBody> {
        public ProtoAdapter_GetMessagesByIdListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessagesByIdListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByIdListRequestBody redact(GetMessagesByIdListRequestBody getMessagesByIdListRequestBody) {
            Builder builderNewBuilder = getMessagesByIdListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessagesByIdListRequestBody getMessagesByIdListRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getMessagesByIdListRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, getMessagesByIdListRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, getMessagesByIdListRequestBody.conversation_short_id) + protoAdapter.asRepeated().encodedSizeWithTag(4, getMessagesByIdListRequestBody.server_message_id_list) + getMessagesByIdListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByIdListRequestBody decode(ProtoReader protoReader) {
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
                                    builder.server_message_id_list.add(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetMessagesByIdListRequestBody getMessagesByIdListRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getMessagesByIdListRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getMessagesByIdListRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, getMessagesByIdListRequestBody.conversation_short_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, getMessagesByIdListRequestBody.server_message_id_list);
            protoWriter.writeBytes(getMessagesByIdListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessagesByIdListRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public List<Long> server_message_id_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMessagesByIdListRequestBody build() {
            return new GetMessagesByIdListRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.server_message_id_list, buildUnknownFields());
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

        public Builder server_message_id_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.server_message_id_list = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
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
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode4 = l.hashCode();
            }
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.server_message_id_list.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.server_message_id_list = Internal.copyOf("server_message_id_list", this.server_message_id_list);
        builder.addUnknownFields(unknownFields());
        return builder;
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
        if (!this.server_message_id_list.isEmpty()) {
            sb.append(", server_message_id_list=");
            sb.append(this.server_message_id_list);
        }
        sb.replace(0, 2, "GetMessagesByIdListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessagesByIdListRequestBody)) {
            return false;
        }
        GetMessagesByIdListRequestBody getMessagesByIdListRequestBody = (GetMessagesByIdListRequestBody) obj;
        if (unknownFields().equals(getMessagesByIdListRequestBody.unknownFields()) && Internal.equals(this.conversation_id, getMessagesByIdListRequestBody.conversation_id) && Internal.equals(this.conversation_type, getMessagesByIdListRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, getMessagesByIdListRequestBody.conversation_short_id) && this.server_message_id_list.equals(getMessagesByIdListRequestBody.server_message_id_list)) {
            return true;
        }
        return false;
    }

    public GetMessagesByIdListRequestBody(String str, Integer num, Long l, List<Long> list) {
        this(str, num, l, list, ByteString.EMPTY);
    }

    public GetMessagesByIdListRequestBody(String str, Integer num, Long l, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.server_message_id_list = Internal.immutableCopyOf("server_message_id_list", list);
    }
}
