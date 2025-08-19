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
public final class BroadcastSendMessageResponseBody extends Message<BroadcastSendMessageResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String filtered_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;
    public static final ProtoAdapter<BroadcastSendMessageResponseBody> ADAPTER = new ProtoAdapter_BroadcastSendMessageResponseBody();
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_BroadcastSendMessageResponseBody extends ProtoAdapter<BroadcastSendMessageResponseBody> {
        public ProtoAdapter_BroadcastSendMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastSendMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastSendMessageResponseBody redact(BroadcastSendMessageResponseBody broadcastSendMessageResponseBody) {
            Builder builderNewBuilder = broadcastSendMessageResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastSendMessageResponseBody broadcastSendMessageResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, broadcastSendMessageResponseBody.server_message_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, broadcastSendMessageResponseBody.extra_info) + ProtoAdapter.INT32.encodedSizeWithTag(3, broadcastSendMessageResponseBody.status) + protoAdapter2.encodedSizeWithTag(4, broadcastSendMessageResponseBody.client_message_id) + protoAdapter.encodedSizeWithTag(5, broadcastSendMessageResponseBody.check_code) + protoAdapter2.encodedSizeWithTag(6, broadcastSendMessageResponseBody.check_message) + protoAdapter2.encodedSizeWithTag(7, broadcastSendMessageResponseBody.filtered_content) + broadcastSendMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastSendMessageResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.filtered_content(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BroadcastSendMessageResponseBody broadcastSendMessageResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, broadcastSendMessageResponseBody.server_message_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, broadcastSendMessageResponseBody.extra_info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, broadcastSendMessageResponseBody.status);
            protoAdapter2.encodeWithTag(protoWriter, 4, broadcastSendMessageResponseBody.client_message_id);
            protoAdapter.encodeWithTag(protoWriter, 5, broadcastSendMessageResponseBody.check_code);
            protoAdapter2.encodeWithTag(protoWriter, 6, broadcastSendMessageResponseBody.check_message);
            protoAdapter2.encodeWithTag(protoWriter, 7, broadcastSendMessageResponseBody.filtered_content);
            protoWriter.writeBytes(broadcastSendMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastSendMessageResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String client_message_id;
        public String extra_info;
        public String filtered_content;
        public Long server_message_id;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public BroadcastSendMessageResponseBody build() {
            return new BroadcastSendMessageResponseBody(this.server_message_id, this.extra_info, this.status, this.client_message_id, this.check_code, this.check_message, this.filtered_content, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder client_message_id(String str) {
            this.client_message_id = str;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder filtered_content(String str) {
            this.filtered_content = str;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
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
        builder.server_message_id = this.server_message_id;
        builder.extra_info = this.extra_info;
        builder.status = this.status;
        builder.client_message_id = this.client_message_id;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.filtered_content = this.filtered_content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            Long l = this.server_message_id;
            int iHashCode8 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.client_message_id;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.check_code;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str3 = this.check_message;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str4 = this.filtered_content;
            if (str4 != null) {
                iHashCode8 = str4.hashCode();
            }
            int i8 = i7 + iHashCode8;
            this.hashCode = i8;
            return i8;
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
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.client_message_id != null) {
            sb.append(", client_message_id=");
            sb.append(this.client_message_id);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (this.filtered_content != null) {
            sb.append(", filtered_content=");
            sb.append(this.filtered_content);
        }
        sb.replace(0, 2, "BroadcastSendMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastSendMessageResponseBody)) {
            return false;
        }
        BroadcastSendMessageResponseBody broadcastSendMessageResponseBody = (BroadcastSendMessageResponseBody) obj;
        if (unknownFields().equals(broadcastSendMessageResponseBody.unknownFields()) && Internal.equals(this.server_message_id, broadcastSendMessageResponseBody.server_message_id) && Internal.equals(this.extra_info, broadcastSendMessageResponseBody.extra_info) && Internal.equals(this.status, broadcastSendMessageResponseBody.status) && Internal.equals(this.client_message_id, broadcastSendMessageResponseBody.client_message_id) && Internal.equals(this.check_code, broadcastSendMessageResponseBody.check_code) && Internal.equals(this.check_message, broadcastSendMessageResponseBody.check_message) && Internal.equals(this.filtered_content, broadcastSendMessageResponseBody.filtered_content)) {
            return true;
        }
        return false;
    }

    public BroadcastSendMessageResponseBody(Long l, String str, Integer num, String str2, Long l2, String str3, String str4) {
        this(l, str, num, str2, l2, str3, str4, ByteString.EMPTY);
    }

    public BroadcastSendMessageResponseBody(Long l, String str, Integer num, String str2, Long l2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.server_message_id = l;
        this.extra_info = str;
        this.status = num;
        this.client_message_id = str2;
        this.check_code = l2;
        this.check_message = str3;
        this.filtered_content = str4;
    }
}
