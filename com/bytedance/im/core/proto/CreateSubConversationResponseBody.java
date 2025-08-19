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
public final class CreateSubConversationResponseBody extends Message<CreateSubConversationResponseBody, Builder> {
    public static final ProtoAdapter<CreateSubConversationResponseBody> ADAPTER = new ProtoAdapter_CreateSubConversationResponseBody();
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer status;

    @WireField(adapter = "com.bytedance.im.core.proto.SubConversation#ADAPTER", tag = 1)
    public final SubConversation sub_conversation;

    public static final class ProtoAdapter_CreateSubConversationResponseBody extends ProtoAdapter<CreateSubConversationResponseBody> {
        public ProtoAdapter_CreateSubConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CreateSubConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CreateSubConversationResponseBody redact(CreateSubConversationResponseBody createSubConversationResponseBody) {
            Builder builderNewBuilder = createSubConversationResponseBody.newBuilder();
            SubConversation subConversation = builderNewBuilder.sub_conversation;
            if (subConversation != null) {
                builderNewBuilder.sub_conversation = SubConversation.ADAPTER.redact(subConversation);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CreateSubConversationResponseBody createSubConversationResponseBody) {
            int iEncodedSizeWithTag = SubConversation.ADAPTER.encodedSizeWithTag(1, createSubConversationResponseBody.sub_conversation) + ProtoAdapter.INT64.encodedSizeWithTag(2, createSubConversationResponseBody.check_code);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, createSubConversationResponseBody.check_message) + protoAdapter.encodedSizeWithTag(4, createSubConversationResponseBody.extra_info) + ProtoAdapter.INT32.encodedSizeWithTag(5, createSubConversationResponseBody.status) + createSubConversationResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreateSubConversationResponseBody decode(ProtoReader protoReader) {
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
                        builder.sub_conversation(SubConversation.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CreateSubConversationResponseBody createSubConversationResponseBody) {
            SubConversation.ADAPTER.encodeWithTag(protoWriter, 1, createSubConversationResponseBody.sub_conversation);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, createSubConversationResponseBody.check_code);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, createSubConversationResponseBody.check_message);
            protoAdapter.encodeWithTag(protoWriter, 4, createSubConversationResponseBody.extra_info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, createSubConversationResponseBody.status);
            protoWriter.writeBytes(createSubConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CreateSubConversationResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String extra_info;
        public Integer status;
        public SubConversation sub_conversation;

        @Override // com.squareup.wire.Message.Builder
        public CreateSubConversationResponseBody build() {
            return new CreateSubConversationResponseBody(this.sub_conversation, this.check_code, this.check_message, this.extra_info, this.status, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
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

        public Builder sub_conversation(SubConversation subConversation) {
            this.sub_conversation = subConversation;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sub_conversation = this.sub_conversation;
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
            SubConversation subConversation = this.sub_conversation;
            int iHashCode6 = 0;
            if (subConversation != null) {
                iHashCode = subConversation.hashCode();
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
        if (this.sub_conversation != null) {
            sb.append(", sub_conversation=");
            sb.append(this.sub_conversation);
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
        sb.replace(0, 2, "CreateSubConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateSubConversationResponseBody)) {
            return false;
        }
        CreateSubConversationResponseBody createSubConversationResponseBody = (CreateSubConversationResponseBody) obj;
        if (unknownFields().equals(createSubConversationResponseBody.unknownFields()) && Internal.equals(this.sub_conversation, createSubConversationResponseBody.sub_conversation) && Internal.equals(this.check_code, createSubConversationResponseBody.check_code) && Internal.equals(this.check_message, createSubConversationResponseBody.check_message) && Internal.equals(this.extra_info, createSubConversationResponseBody.extra_info) && Internal.equals(this.status, createSubConversationResponseBody.status)) {
            return true;
        }
        return false;
    }

    public CreateSubConversationResponseBody(SubConversation subConversation, Long l, String str, String str2, Integer num) {
        this(subConversation, l, str, str2, num, ByteString.EMPTY);
    }

    public CreateSubConversationResponseBody(SubConversation subConversation, Long l, String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sub_conversation = subConversation;
        this.check_code = l;
        this.check_message = str;
        this.extra_info = str2;
        this.status = num;
    }
}
