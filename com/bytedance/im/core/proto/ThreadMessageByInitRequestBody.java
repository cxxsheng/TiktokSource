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
public final class ThreadMessageByInitRequestBody extends Message<ThreadMessageByInitRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer msg_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer thread_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long thread_version;
    public static final ProtoAdapter<ThreadMessageByInitRequestBody> ADAPTER = new ProtoAdapter_ThreadMessageByInitRequestBody();
    public static final Long DEFAULT_THREAD_VERSION = 0L;
    public static final Integer DEFAULT_THREAD_LIMIT = 0;
    public static final Integer DEFAULT_MSG_LIMIT = 0;

    public static final class ProtoAdapter_ThreadMessageByInitRequestBody extends ProtoAdapter<ThreadMessageByInitRequestBody> {
        public ProtoAdapter_ThreadMessageByInitRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ThreadMessageByInitRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ThreadMessageByInitRequestBody redact(ThreadMessageByInitRequestBody threadMessageByInitRequestBody) {
            Builder builderNewBuilder = threadMessageByInitRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ThreadMessageByInitRequestBody threadMessageByInitRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, threadMessageByInitRequestBody.thread_version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, threadMessageByInitRequestBody.thread_limit) + protoAdapter.encodedSizeWithTag(3, threadMessageByInitRequestBody.msg_limit) + threadMessageByInitRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ThreadMessageByInitRequestBody decode(ProtoReader protoReader) {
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
                                builder.msg_limit(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.thread_limit(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.thread_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ThreadMessageByInitRequestBody threadMessageByInitRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, threadMessageByInitRequestBody.thread_version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, threadMessageByInitRequestBody.thread_limit);
            protoAdapter.encodeWithTag(protoWriter, 3, threadMessageByInitRequestBody.msg_limit);
            protoWriter.writeBytes(threadMessageByInitRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ThreadMessageByInitRequestBody, Builder> {
        public Integer msg_limit;
        public Integer thread_limit;
        public Long thread_version;

        @Override // com.squareup.wire.Message.Builder
        public ThreadMessageByInitRequestBody build() {
            return new ThreadMessageByInitRequestBody(this.thread_version, this.thread_limit, this.msg_limit, buildUnknownFields());
        }

        public Builder msg_limit(Integer num) {
            this.msg_limit = num;
            return this;
        }

        public Builder thread_limit(Integer num) {
            this.thread_limit = num;
            return this;
        }

        public Builder thread_version(Long l) {
            this.thread_version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thread_version = this.thread_version;
        builder.thread_limit = this.thread_limit;
        builder.msg_limit = this.msg_limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.thread_version;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num = this.thread_limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.msg_limit;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.thread_version != null) {
            sb.append(", thread_version=");
            sb.append(this.thread_version);
        }
        if (this.thread_limit != null) {
            sb.append(", thread_limit=");
            sb.append(this.thread_limit);
        }
        if (this.msg_limit != null) {
            sb.append(", msg_limit=");
            sb.append(this.msg_limit);
        }
        sb.replace(0, 2, "ThreadMessageByInitRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThreadMessageByInitRequestBody)) {
            return false;
        }
        ThreadMessageByInitRequestBody threadMessageByInitRequestBody = (ThreadMessageByInitRequestBody) obj;
        if (unknownFields().equals(threadMessageByInitRequestBody.unknownFields()) && Internal.equals(this.thread_version, threadMessageByInitRequestBody.thread_version) && Internal.equals(this.thread_limit, threadMessageByInitRequestBody.thread_limit) && Internal.equals(this.msg_limit, threadMessageByInitRequestBody.msg_limit)) {
            return true;
        }
        return false;
    }

    public ThreadMessageByInitRequestBody(Long l, Integer num, Integer num2) {
        this(l, num, num2, ByteString.EMPTY);
    }

    public ThreadMessageByInitRequestBody(Long l, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thread_version = l;
        this.thread_limit = num;
        this.msg_limit = num2;
    }
}
