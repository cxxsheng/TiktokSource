package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BatchUnmarkMessageResponseBody extends Message<BatchUnmarkMessageResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long server_message_id;

    @WireField(adapter = "com.bytedance.im.core.proto.StatusCode#ADAPTER", tag = 4)
    public final StatusCode status;
    public static final ProtoAdapter<BatchUnmarkMessageResponseBody> ADAPTER = new ProtoAdapter_BatchUnmarkMessageResponseBody();
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final StatusCode DEFAULT_STATUS = StatusCode.OK;

    public static final class ProtoAdapter_BatchUnmarkMessageResponseBody extends ProtoAdapter<BatchUnmarkMessageResponseBody> {
        public ProtoAdapter_BatchUnmarkMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUnmarkMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUnmarkMessageResponseBody redact(BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody) {
            Builder builderNewBuilder = batchUnmarkMessageResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, batchUnmarkMessageResponseBody.server_message_id) + protoAdapter.encodedSizeWithTag(2, batchUnmarkMessageResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(3, batchUnmarkMessageResponseBody.check_message) + StatusCode.ADAPTER.encodedSizeWithTag(4, batchUnmarkMessageResponseBody.status) + batchUnmarkMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUnmarkMessageResponseBody decode(ProtoReader protoReader) {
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
                                    try {
                                        builder.status(StatusCode.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.bat9", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    }
                                }
                            } else {
                                builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, batchUnmarkMessageResponseBody.server_message_id);
            protoAdapter.encodeWithTag(protoWriter, 2, batchUnmarkMessageResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, batchUnmarkMessageResponseBody.check_message);
            StatusCode.ADAPTER.encodeWithTag(protoWriter, 4, batchUnmarkMessageResponseBody.status);
            protoWriter.writeBytes(batchUnmarkMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUnmarkMessageResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public Long server_message_id;
        public StatusCode status;

        @Override // com.squareup.wire.Message.Builder
        public BatchUnmarkMessageResponseBody build() {
            return new BatchUnmarkMessageResponseBody(this.server_message_id, this.check_code, this.check_message, this.status, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder status(StatusCode statusCode) {
            this.status = statusCode;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.server_message_id = this.server_message_id;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.status = this.status;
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
            Long l = this.server_message_id;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l2 = this.check_code;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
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
            StatusCode statusCode = this.status;
            if (statusCode != null) {
                iHashCode5 = statusCode.hashCode();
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
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        sb.replace(0, 2, "BatchUnmarkMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUnmarkMessageResponseBody)) {
            return false;
        }
        BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody = (BatchUnmarkMessageResponseBody) obj;
        if (unknownFields().equals(batchUnmarkMessageResponseBody.unknownFields()) && Internal.equals(this.server_message_id, batchUnmarkMessageResponseBody.server_message_id) && Internal.equals(this.check_code, batchUnmarkMessageResponseBody.check_code) && Internal.equals(this.check_message, batchUnmarkMessageResponseBody.check_message) && Internal.equals(this.status, batchUnmarkMessageResponseBody.status)) {
            return true;
        }
        return false;
    }

    public BatchUnmarkMessageResponseBody(Long l, Long l2, String str, StatusCode statusCode) {
        this(l, l2, str, statusCode, ByteString.EMPTY);
    }

    public BatchUnmarkMessageResponseBody(Long l, Long l2, String str, StatusCode statusCode, ByteString byteString) {
        super(ADAPTER, byteString);
        this.server_message_id = l;
        this.check_code = l2;
        this.check_message = str;
        this.status = statusCode;
    }
}
