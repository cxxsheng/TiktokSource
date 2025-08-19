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
public final class ThreadBadgeCountInfo extends Message<ThreadBadgeCountInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer thread_important_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer thread_total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer total_thread_important_badge_count;
    public static final ProtoAdapter<ThreadBadgeCountInfo> ADAPTER = new ProtoAdapter_ThreadBadgeCountInfo();
    public static final Integer DEFAULT_TOTAL_THREAD_IMPORTANT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_THREAD_IMPORTANT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_THREAD_TOTAL_COUNT = 0;

    public static final class ProtoAdapter_ThreadBadgeCountInfo extends ProtoAdapter<ThreadBadgeCountInfo> {
        public ProtoAdapter_ThreadBadgeCountInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ThreadBadgeCountInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ThreadBadgeCountInfo redact(ThreadBadgeCountInfo threadBadgeCountInfo) {
            Builder builderNewBuilder = threadBadgeCountInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ThreadBadgeCountInfo threadBadgeCountInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, threadBadgeCountInfo.total_thread_important_badge_count) + protoAdapter.encodedSizeWithTag(2, threadBadgeCountInfo.thread_important_badge_count) + protoAdapter.encodedSizeWithTag(3, threadBadgeCountInfo.thread_total_count) + threadBadgeCountInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ThreadBadgeCountInfo decode(ProtoReader protoReader) {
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
                                builder.thread_total_count(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.thread_important_badge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.total_thread_important_badge_count(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ThreadBadgeCountInfo threadBadgeCountInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, threadBadgeCountInfo.total_thread_important_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 2, threadBadgeCountInfo.thread_important_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 3, threadBadgeCountInfo.thread_total_count);
            protoWriter.writeBytes(threadBadgeCountInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ThreadBadgeCountInfo, Builder> {
        public Integer thread_important_badge_count;
        public Integer thread_total_count;
        public Integer total_thread_important_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public ThreadBadgeCountInfo build() {
            return new ThreadBadgeCountInfo(this.total_thread_important_badge_count, this.thread_important_badge_count, this.thread_total_count, buildUnknownFields());
        }

        public Builder thread_important_badge_count(Integer num) {
            this.thread_important_badge_count = num;
            return this;
        }

        public Builder thread_total_count(Integer num) {
            this.thread_total_count = num;
            return this;
        }

        public Builder total_thread_important_badge_count(Integer num) {
            this.total_thread_important_badge_count = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.total_thread_important_badge_count = this.total_thread_important_badge_count;
        builder.thread_important_badge_count = this.thread_important_badge_count;
        builder.thread_total_count = this.thread_total_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Integer num = this.total_thread_important_badge_count;
            int iHashCode4 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num2 = this.thread_important_badge_count;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num3 = this.thread_total_count;
            if (num3 != null) {
                iHashCode4 = num3.hashCode();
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
        if (this.total_thread_important_badge_count != null) {
            sb.append(", total_thread_important_badge_count=");
            sb.append(this.total_thread_important_badge_count);
        }
        if (this.thread_important_badge_count != null) {
            sb.append(", thread_important_badge_count=");
            sb.append(this.thread_important_badge_count);
        }
        if (this.thread_total_count != null) {
            sb.append(", thread_total_count=");
            sb.append(this.thread_total_count);
        }
        sb.replace(0, 2, "ThreadBadgeCountInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThreadBadgeCountInfo)) {
            return false;
        }
        ThreadBadgeCountInfo threadBadgeCountInfo = (ThreadBadgeCountInfo) obj;
        if (unknownFields().equals(threadBadgeCountInfo.unknownFields()) && Internal.equals(this.total_thread_important_badge_count, threadBadgeCountInfo.total_thread_important_badge_count) && Internal.equals(this.thread_important_badge_count, threadBadgeCountInfo.thread_important_badge_count) && Internal.equals(this.thread_total_count, threadBadgeCountInfo.thread_total_count)) {
            return true;
        }
        return false;
    }

    public ThreadBadgeCountInfo(Integer num, Integer num2, Integer num3) {
        this(num, num2, num3, ByteString.EMPTY);
    }

    public ThreadBadgeCountInfo(Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.total_thread_important_badge_count = num;
        this.thread_important_badge_count = num2;
        this.thread_total_count = num3;
    }
}
