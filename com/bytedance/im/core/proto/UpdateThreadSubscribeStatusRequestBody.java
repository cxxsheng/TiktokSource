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
public final class UpdateThreadSubscribeStatusRequestBody extends Message<UpdateThreadSubscribeStatusRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadSubscribeStatus#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public final ThreadSubscribeStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String thread_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long thread_short_id;
    public static final ProtoAdapter<UpdateThreadSubscribeStatusRequestBody> ADAPTER = new ProtoAdapter_UpdateThreadSubscribeStatusRequestBody();
    public static final Long DEFAULT_THREAD_SHORT_ID = 0L;
    public static final ThreadSubscribeStatus DEFAULT_STATUS = ThreadSubscribeStatus.DEFAULT;

    public static final class ProtoAdapter_UpdateThreadSubscribeStatusRequestBody extends ProtoAdapter<UpdateThreadSubscribeStatusRequestBody> {
        public ProtoAdapter_UpdateThreadSubscribeStatusRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateThreadSubscribeStatusRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateThreadSubscribeStatusRequestBody redact(UpdateThreadSubscribeStatusRequestBody updateThreadSubscribeStatusRequestBody) {
            Builder builderNewBuilder = updateThreadSubscribeStatusRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateThreadSubscribeStatusRequestBody updateThreadSubscribeStatusRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, updateThreadSubscribeStatusRequestBody.thread_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, updateThreadSubscribeStatusRequestBody.thread_short_id) + ThreadSubscribeStatus.ADAPTER.encodedSizeWithTag(3, updateThreadSubscribeStatusRequestBody.status) + updateThreadSubscribeStatusRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateThreadSubscribeStatusRequestBody decode(ProtoReader protoReader) {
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
                                try {
                                    builder.status(ThreadSubscribeStatus.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.UpdateThreadSubscribeStatusRequestBody$ProtoAdapter_UpdateThreadSubscribeStatusRequestBody", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            builder.thread_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.thread_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateThreadSubscribeStatusRequestBody updateThreadSubscribeStatusRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, updateThreadSubscribeStatusRequestBody.thread_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, updateThreadSubscribeStatusRequestBody.thread_short_id);
            ThreadSubscribeStatus.ADAPTER.encodeWithTag(protoWriter, 3, updateThreadSubscribeStatusRequestBody.status);
            protoWriter.writeBytes(updateThreadSubscribeStatusRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thread_id = this.thread_id;
        builder.thread_short_id = this.thread_short_id;
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<UpdateThreadSubscribeStatusRequestBody, Builder> {
        public ThreadSubscribeStatus status;
        public String thread_id;
        public Long thread_short_id;

        @Override // com.squareup.wire.Message.Builder
        public UpdateThreadSubscribeStatusRequestBody build() {
            String str = this.thread_id;
            if (str != null && this.thread_short_id != null && this.status != null) {
                return new UpdateThreadSubscribeStatusRequestBody(this.thread_id, this.thread_short_id, this.status, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "thread_id", this.thread_short_id, "thread_short_id", this.status, "status");
        }

        public Builder status(ThreadSubscribeStatus threadSubscribeStatus) {
            this.status = threadSubscribeStatus;
            return this;
        }

        public Builder thread_id(String str) {
            this.thread_id = str;
            return this;
        }

        public Builder thread_short_id(Long l) {
            this.thread_short_id = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.thread_id.hashCode()) * 37) + this.thread_short_id.hashCode()) * 37) + this.status.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", thread_id=");
        sb.append(this.thread_id);
        sb.append(", thread_short_id=");
        sb.append(this.thread_short_id);
        sb.append(", status=");
        sb.append(this.status);
        sb.replace(0, 2, "UpdateThreadSubscribeStatusRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateThreadSubscribeStatusRequestBody)) {
            return false;
        }
        UpdateThreadSubscribeStatusRequestBody updateThreadSubscribeStatusRequestBody = (UpdateThreadSubscribeStatusRequestBody) obj;
        if (unknownFields().equals(updateThreadSubscribeStatusRequestBody.unknownFields()) && this.thread_id.equals(updateThreadSubscribeStatusRequestBody.thread_id) && this.thread_short_id.equals(updateThreadSubscribeStatusRequestBody.thread_short_id) && this.status.equals(updateThreadSubscribeStatusRequestBody.status)) {
            return true;
        }
        return false;
    }

    public UpdateThreadSubscribeStatusRequestBody(String str, Long l, ThreadSubscribeStatus threadSubscribeStatus) {
        this(str, l, threadSubscribeStatus, ByteString.EMPTY);
    }

    public UpdateThreadSubscribeStatusRequestBody(String str, Long l, ThreadSubscribeStatus threadSubscribeStatus, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thread_id = str;
        this.thread_short_id = l;
        this.status = threadSubscribeStatus;
    }
}
