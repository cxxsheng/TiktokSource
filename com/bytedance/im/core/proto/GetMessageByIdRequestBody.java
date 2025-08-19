package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetMessageByIdRequestBody extends Message<GetMessageByIdRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean only_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long server_message_id;
    public static final ProtoAdapter<GetMessageByIdRequestBody> ADAPTER = new ProtoAdapter_GetMessageByIdRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Boolean DEFAULT_ONLY_STATUS = Boolean.FALSE;

    public static final class ProtoAdapter_GetMessageByIdRequestBody extends ProtoAdapter<GetMessageByIdRequestBody> {
        public ProtoAdapter_GetMessageByIdRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessageByIdRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageByIdRequestBody redact(GetMessageByIdRequestBody getMessageByIdRequestBody) {
            Builder builderNewBuilder = getMessageByIdRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessageByIdRequestBody getMessageByIdRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getMessageByIdRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, getMessageByIdRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, getMessageByIdRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, getMessageByIdRequestBody.server_message_id) + ProtoAdapter.BOOL.encodedSizeWithTag(5, getMessageByIdRequestBody.only_status) + getMessageByIdRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageByIdRequestBody decode(ProtoReader protoReader) {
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
                                        builder.only_status(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetMessageByIdRequestBody getMessageByIdRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getMessageByIdRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getMessageByIdRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, getMessageByIdRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, getMessageByIdRequestBody.server_message_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, getMessageByIdRequestBody.only_status);
            protoWriter.writeBytes(getMessageByIdRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessageByIdRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean only_status;
        public Long server_message_id;

        @Override // com.squareup.wire.Message.Builder
        public GetMessageByIdRequestBody build() {
            return new GetMessageByIdRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.server_message_id, this.only_status, buildUnknownFields());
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

        public Builder only_status(Boolean bool) {
            this.only_status = bool;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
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
        builder.only_status = this.only_status;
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
            Boolean bool = this.only_status;
            if (bool != null) {
                iHashCode6 = bool.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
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
        if (this.only_status != null) {
            sb.append(", only_status=");
            sb.append(this.only_status);
        }
        sb.replace(0, 2, "GetMessageByIdRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessageByIdRequestBody)) {
            return false;
        }
        GetMessageByIdRequestBody getMessageByIdRequestBody = (GetMessageByIdRequestBody) obj;
        if (unknownFields().equals(getMessageByIdRequestBody.unknownFields()) && Internal.equals(this.conversation_id, getMessageByIdRequestBody.conversation_id) && Internal.equals(this.conversation_type, getMessageByIdRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, getMessageByIdRequestBody.conversation_short_id) && Internal.equals(this.server_message_id, getMessageByIdRequestBody.server_message_id) && Internal.equals(this.only_status, getMessageByIdRequestBody.only_status)) {
            return true;
        }
        return false;
    }

    public GetMessageByIdRequestBody(String str, Integer num, Long l, Long l2, Boolean bool) {
        this(str, num, l, l2, bool, ByteString.EMPTY);
    }

    public GetMessageByIdRequestBody(String str, Integer num, Long l, Long l2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.server_message_id = l2;
        this.only_status = bool;
    }
}
