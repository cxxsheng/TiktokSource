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
public final class ThreadProperty extends Message<ThreadProperty, Builder> {
    public static final ProtoAdapter<ThreadProperty> ADAPTER = new ProtoAdapter_ThreadProperty();
    public static final ThreadSubscribeStatus DEFAULT_THREAD_SUBSCRIBE_STATUS = ThreadSubscribeStatus.DEFAULT;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadSubscribeStatus#ADAPTER", tag = 1)
    public final ThreadSubscribeStatus thread_subscribe_status;

    public static final class ProtoAdapter_ThreadProperty extends ProtoAdapter<ThreadProperty> {
        public ProtoAdapter_ThreadProperty() {
            super(FieldEncoding.LENGTH_DELIMITED, ThreadProperty.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ThreadProperty redact(ThreadProperty threadProperty) {
            Builder builderNewBuilder = threadProperty.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ThreadProperty threadProperty) {
            return ThreadSubscribeStatus.ADAPTER.encodedSizeWithTag(1, threadProperty.thread_subscribe_status) + threadProperty.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ThreadProperty decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        try {
                            builder.thread_subscribe_status(ThreadSubscribeStatus.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.ThreadProperty$ProtoAdapter_ThreadProperty", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ThreadProperty threadProperty) {
            ThreadSubscribeStatus.ADAPTER.encodeWithTag(protoWriter, 1, threadProperty.thread_subscribe_status);
            protoWriter.writeBytes(threadProperty.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ThreadProperty, Builder> {
        public ThreadSubscribeStatus thread_subscribe_status;

        @Override // com.squareup.wire.Message.Builder
        public ThreadProperty build() {
            return new ThreadProperty(this.thread_subscribe_status, buildUnknownFields());
        }

        public Builder thread_subscribe_status(ThreadSubscribeStatus threadSubscribeStatus) {
            this.thread_subscribe_status = threadSubscribeStatus;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            ThreadSubscribeStatus threadSubscribeStatus = this.thread_subscribe_status;
            if (threadSubscribeStatus != null) {
                iHashCode = threadSubscribeStatus.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thread_subscribe_status = this.thread_subscribe_status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.thread_subscribe_status != null) {
            sb.append(", thread_subscribe_status=");
            sb.append(this.thread_subscribe_status);
        }
        sb.replace(0, 2, "ThreadProperty{");
        sb.append('}');
        return sb.toString();
    }

    public ThreadProperty(ThreadSubscribeStatus threadSubscribeStatus) {
        this(threadSubscribeStatus, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThreadProperty)) {
            return false;
        }
        ThreadProperty threadProperty = (ThreadProperty) obj;
        if (unknownFields().equals(threadProperty.unknownFields()) && Internal.equals(this.thread_subscribe_status, threadProperty.thread_subscribe_status)) {
            return true;
        }
        return false;
    }

    public ThreadProperty(ThreadSubscribeStatus threadSubscribeStatus, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thread_subscribe_status = threadSubscribeStatus;
    }
}
