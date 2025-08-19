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
public final class CreateConversationV2ResponseBody extends Message<CreateConversationV2ResponseBody, Builder> {
    public static final ProtoAdapter<CreateConversationV2ResponseBody> ADAPTER = new ProtoAdapter_CreateConversationV2ResponseBody();
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String check_message;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", tag = 1)
    public final ConversationInfoV2 conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer status;

    public static final class ProtoAdapter_CreateConversationV2ResponseBody extends ProtoAdapter<CreateConversationV2ResponseBody> {
        public ProtoAdapter_CreateConversationV2ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CreateConversationV2ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CreateConversationV2ResponseBody redact(CreateConversationV2ResponseBody createConversationV2ResponseBody) {
            Builder builderNewBuilder = createConversationV2ResponseBody.newBuilder();
            ConversationInfoV2 conversationInfoV2 = builderNewBuilder.conversation;
            if (conversationInfoV2 != null) {
                builderNewBuilder.conversation = ConversationInfoV2.ADAPTER.redact(conversationInfoV2);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CreateConversationV2ResponseBody createConversationV2ResponseBody) {
            int iEncodedSizeWithTag = ConversationInfoV2.ADAPTER.encodedSizeWithTag(1, createConversationV2ResponseBody.conversation) + ProtoAdapter.INT64.encodedSizeWithTag(2, createConversationV2ResponseBody.check_code);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, createConversationV2ResponseBody.check_message) + protoAdapter.encodedSizeWithTag(4, createConversationV2ResponseBody.extra_info) + ProtoAdapter.INT32.encodedSizeWithTag(5, createConversationV2ResponseBody.status) + createConversationV2ResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreateConversationV2ResponseBody decode(ProtoReader protoReader) {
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
                                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation(ConversationInfoV2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CreateConversationV2ResponseBody createConversationV2ResponseBody) {
            ConversationInfoV2.ADAPTER.encodeWithTag(protoWriter, 1, createConversationV2ResponseBody.conversation);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, createConversationV2ResponseBody.check_code);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, createConversationV2ResponseBody.check_message);
            protoAdapter.encodeWithTag(protoWriter, 4, createConversationV2ResponseBody.extra_info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, createConversationV2ResponseBody.status);
            protoWriter.writeBytes(createConversationV2ResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CreateConversationV2ResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public ConversationInfoV2 conversation;
        public String extra_info;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public CreateConversationV2ResponseBody build() {
            return new CreateConversationV2ResponseBody(this.conversation, this.check_code, this.check_message, this.extra_info, this.status, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder conversation(ConversationInfoV2 conversationInfoV2) {
            this.conversation = conversationInfoV2;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation = this.conversation;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.extra_info = this.extra_info;
        builder.status = this.status;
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
            ConversationInfoV2 conversationInfoV2 = this.conversation;
            int iHashCode6 = 0;
            if (conversationInfoV2 != null) {
                iHashCode = conversationInfoV2.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.extra_info;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode6 = num.hashCode();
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
        if (this.conversation != null) {
            sb.append(", conversation=");
            sb.append(this.conversation);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        sb.replace(0, 2, "CreateConversationV2ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateConversationV2ResponseBody)) {
            return false;
        }
        CreateConversationV2ResponseBody createConversationV2ResponseBody = (CreateConversationV2ResponseBody) obj;
        if (unknownFields().equals(createConversationV2ResponseBody.unknownFields()) && Internal.equals(this.conversation, createConversationV2ResponseBody.conversation) && Internal.equals(this.check_code, createConversationV2ResponseBody.check_code) && Internal.equals(this.check_message, createConversationV2ResponseBody.check_message) && Internal.equals(this.extra_info, createConversationV2ResponseBody.extra_info) && Internal.equals(this.status, createConversationV2ResponseBody.status)) {
            return true;
        }
        return false;
    }

    public CreateConversationV2ResponseBody(ConversationInfoV2 conversationInfoV2, Long l, String str, String str2, Integer num) {
        this(conversationInfoV2, l, str, str2, num, ByteString.EMPTY);
    }

    public CreateConversationV2ResponseBody(ConversationInfoV2 conversationInfoV2, Long l, String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation = conversationInfoV2;
        this.check_code = l;
        this.check_message = str;
        this.extra_info = str2;
        this.status = num;
    }
}
