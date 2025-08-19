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
public final class UpdateThreadSubscribeStatusResponseBody extends Message<UpdateThreadSubscribeStatusResponseBody, Builder> {
    public static final ProtoAdapter<UpdateThreadSubscribeStatusResponseBody> ADAPTER = new ProtoAdapter_UpdateThreadSubscribeStatusResponseBody();
    public static final ThreadSubscribeStatus DEFAULT_STATUS = ThreadSubscribeStatus.DEFAULT;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadSubscribeStatus#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final ThreadSubscribeStatus status;

    public static final class ProtoAdapter_UpdateThreadSubscribeStatusResponseBody extends ProtoAdapter<UpdateThreadSubscribeStatusResponseBody> {
        public ProtoAdapter_UpdateThreadSubscribeStatusResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateThreadSubscribeStatusResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateThreadSubscribeStatusResponseBody redact(UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody) {
            Builder builderNewBuilder = updateThreadSubscribeStatusResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody) {
            return ThreadSubscribeStatus.ADAPTER.encodedSizeWithTag(1, updateThreadSubscribeStatusResponseBody.status) + updateThreadSubscribeStatusResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateThreadSubscribeStatusResponseBody decode(ProtoReader protoReader) {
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
                            builder.status(ThreadSubscribeStatus.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.UpdateThreadSubscribeStatusResponseBody$ProtoAdapter_UpdateThreadSubscribeStatusResponseBody", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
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
        public void encode(ProtoWriter protoWriter, UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody) {
            ThreadSubscribeStatus.ADAPTER.encodeWithTag(protoWriter, 1, updateThreadSubscribeStatusResponseBody.status);
            protoWriter.writeBytes(updateThreadSubscribeStatusResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateThreadSubscribeStatusResponseBody, Builder> {
        public ThreadSubscribeStatus status;

        @Override // com.squareup.wire.Message.Builder
        public UpdateThreadSubscribeStatusResponseBody build() {
            ThreadSubscribeStatus threadSubscribeStatus = this.status;
            if (threadSubscribeStatus != null) {
                return new UpdateThreadSubscribeStatusResponseBody(this.status, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(threadSubscribeStatus, "status");
        }

        public Builder status(ThreadSubscribeStatus threadSubscribeStatus) {
            this.status = threadSubscribeStatus;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.status.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status=");
        sb.append(this.status);
        sb.replace(0, 2, "UpdateThreadSubscribeStatusResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public UpdateThreadSubscribeStatusResponseBody(ThreadSubscribeStatus threadSubscribeStatus) {
        this(threadSubscribeStatus, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateThreadSubscribeStatusResponseBody)) {
            return false;
        }
        UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody = (UpdateThreadSubscribeStatusResponseBody) obj;
        if (unknownFields().equals(updateThreadSubscribeStatusResponseBody.unknownFields()) && this.status.equals(updateThreadSubscribeStatusResponseBody.status)) {
            return true;
        }
        return false;
    }

    public UpdateThreadSubscribeStatusResponseBody(ThreadSubscribeStatus threadSubscribeStatus, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = threadSubscribeStatus;
    }
}
