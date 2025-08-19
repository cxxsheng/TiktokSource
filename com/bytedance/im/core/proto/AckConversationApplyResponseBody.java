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
public final class AckConversationApplyResponseBody extends Message<AckConversationApplyResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationApplyInfo#ADAPTER", tag = 1)
    public final ConversationApplyInfo apply_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;
    public static final ProtoAdapter<AckConversationApplyResponseBody> ADAPTER = new ProtoAdapter_AckConversationApplyResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_AckConversationApplyResponseBody extends ProtoAdapter<AckConversationApplyResponseBody> {
        public ProtoAdapter_AckConversationApplyResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, AckConversationApplyResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AckConversationApplyResponseBody redact(AckConversationApplyResponseBody ackConversationApplyResponseBody) {
            Builder builderNewBuilder = ackConversationApplyResponseBody.newBuilder();
            ConversationApplyInfo conversationApplyInfo = builderNewBuilder.apply_info;
            if (conversationApplyInfo != null) {
                builderNewBuilder.apply_info = ConversationApplyInfo.ADAPTER.redact(conversationApplyInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AckConversationApplyResponseBody ackConversationApplyResponseBody) {
            return ConversationApplyInfo.ADAPTER.encodedSizeWithTag(1, ackConversationApplyResponseBody.apply_info) + ProtoAdapter.INT32.encodedSizeWithTag(2, ackConversationApplyResponseBody.status) + ProtoAdapter.INT64.encodedSizeWithTag(3, ackConversationApplyResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(4, ackConversationApplyResponseBody.check_message) + ackConversationApplyResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AckConversationApplyResponseBody decode(ProtoReader protoReader) {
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
                                    builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.apply_info(ConversationApplyInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AckConversationApplyResponseBody ackConversationApplyResponseBody) {
            ConversationApplyInfo.ADAPTER.encodeWithTag(protoWriter, 1, ackConversationApplyResponseBody.apply_info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, ackConversationApplyResponseBody.status);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, ackConversationApplyResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ackConversationApplyResponseBody.check_message);
            protoWriter.writeBytes(ackConversationApplyResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AckConversationApplyResponseBody, Builder> {
        public ConversationApplyInfo apply_info;
        public Long check_code;
        public String check_message;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public AckConversationApplyResponseBody build() {
            return new AckConversationApplyResponseBody(this.apply_info, this.status, this.check_code, this.check_message, buildUnknownFields());
        }

        public Builder apply_info(ConversationApplyInfo conversationApplyInfo) {
            this.apply_info = conversationApplyInfo;
            return this;
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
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
        builder.apply_info = this.apply_info;
        builder.status = this.status;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            ConversationApplyInfo conversationApplyInfo = this.apply_info;
            int iHashCode5 = 0;
            if (conversationApplyInfo != null) {
                iHashCode = conversationApplyInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode5 = str.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.apply_info != null) {
            sb.append(", apply_info=");
            sb.append(this.apply_info);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        sb.replace(0, 2, "AckConversationApplyResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AckConversationApplyResponseBody)) {
            return false;
        }
        AckConversationApplyResponseBody ackConversationApplyResponseBody = (AckConversationApplyResponseBody) obj;
        if (unknownFields().equals(ackConversationApplyResponseBody.unknownFields()) && Internal.equals(this.apply_info, ackConversationApplyResponseBody.apply_info) && Internal.equals(this.status, ackConversationApplyResponseBody.status) && Internal.equals(this.check_code, ackConversationApplyResponseBody.check_code) && Internal.equals(this.check_message, ackConversationApplyResponseBody.check_message)) {
            return true;
        }
        return false;
    }

    public AckConversationApplyResponseBody(ConversationApplyInfo conversationApplyInfo, Integer num, Long l, String str) {
        this(conversationApplyInfo, num, l, str, ByteString.EMPTY);
    }

    public AckConversationApplyResponseBody(ConversationApplyInfo conversationApplyInfo, Integer num, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.apply_info = conversationApplyInfo;
        this.status = num;
        this.check_code = l;
        this.check_message = str;
    }
}
