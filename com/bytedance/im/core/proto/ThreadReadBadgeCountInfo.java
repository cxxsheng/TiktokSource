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
public final class ThreadReadBadgeCountInfo extends Message<ThreadReadBadgeCountInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer thread_important_read_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer total_thread_important_read_badge_count;
    public static final ProtoAdapter<ThreadReadBadgeCountInfo> ADAPTER = new ProtoAdapter_ThreadReadBadgeCountInfo();
    public static final Integer DEFAULT_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT = 0;
    public static final Integer DEFAULT_THREAD_IMPORTANT_READ_BADGE_COUNT = 0;

    public static final class ProtoAdapter_ThreadReadBadgeCountInfo extends ProtoAdapter<ThreadReadBadgeCountInfo> {
        public ProtoAdapter_ThreadReadBadgeCountInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ThreadReadBadgeCountInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ThreadReadBadgeCountInfo redact(ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
            Builder builderNewBuilder = threadReadBadgeCountInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, threadReadBadgeCountInfo.total_thread_important_read_badge_count) + protoAdapter.encodedSizeWithTag(2, threadReadBadgeCountInfo.thread_important_read_badge_count) + threadReadBadgeCountInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ThreadReadBadgeCountInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.thread_important_read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.total_thread_important_read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, threadReadBadgeCountInfo.total_thread_important_read_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 2, threadReadBadgeCountInfo.thread_important_read_badge_count);
            protoWriter.writeBytes(threadReadBadgeCountInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ThreadReadBadgeCountInfo, Builder> {
        public Integer thread_important_read_badge_count;
        public Integer total_thread_important_read_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public ThreadReadBadgeCountInfo build() {
            return new ThreadReadBadgeCountInfo(this.total_thread_important_read_badge_count, this.thread_important_read_badge_count, buildUnknownFields());
        }

        public Builder thread_important_read_badge_count(Integer num) {
            this.thread_important_read_badge_count = num;
            return this;
        }

        public Builder total_thread_important_read_badge_count(Integer num) {
            this.total_thread_important_read_badge_count = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.total_thread_important_read_badge_count = this.total_thread_important_read_badge_count;
        builder.thread_important_read_badge_count = this.thread_important_read_badge_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.total_thread_important_read_badge_count;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num2 = this.thread_important_read_badge_count;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.total_thread_important_read_badge_count != null) {
            sb.append(", total_thread_important_read_badge_count=");
            sb.append(this.total_thread_important_read_badge_count);
        }
        if (this.thread_important_read_badge_count != null) {
            sb.append(", thread_important_read_badge_count=");
            sb.append(this.thread_important_read_badge_count);
        }
        sb.replace(0, 2, "ThreadReadBadgeCountInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThreadReadBadgeCountInfo)) {
            return false;
        }
        ThreadReadBadgeCountInfo threadReadBadgeCountInfo = (ThreadReadBadgeCountInfo) obj;
        if (unknownFields().equals(threadReadBadgeCountInfo.unknownFields()) && Internal.equals(this.total_thread_important_read_badge_count, threadReadBadgeCountInfo.total_thread_important_read_badge_count) && Internal.equals(this.thread_important_read_badge_count, threadReadBadgeCountInfo.thread_important_read_badge_count)) {
            return true;
        }
        return false;
    }

    public ThreadReadBadgeCountInfo(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public ThreadReadBadgeCountInfo(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.total_thread_important_read_badge_count = num;
        this.thread_important_read_badge_count = num2;
    }
}
