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
public final class MarkMessageSuccessInfo extends Message<MarkMessageSuccessInfo, Builder> {
    public static final ProtoAdapter<MarkMessageSuccessInfo> ADAPTER = new ProtoAdapter_MarkMessageSuccessInfo();
    public static final Long DEFAULT_MESSAGE_ID = 0L;
    public static final Long DEFAULT_MESSAGE_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long message_version;

    public static final class ProtoAdapter_MarkMessageSuccessInfo extends ProtoAdapter<MarkMessageSuccessInfo> {
        public ProtoAdapter_MarkMessageSuccessInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMessageSuccessInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageSuccessInfo redact(MarkMessageSuccessInfo markMessageSuccessInfo) {
            Builder builderNewBuilder = markMessageSuccessInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMessageSuccessInfo markMessageSuccessInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, markMessageSuccessInfo.message_id) + protoAdapter.encodedSizeWithTag(2, markMessageSuccessInfo.message_version) + markMessageSuccessInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageSuccessInfo decode(ProtoReader protoReader) {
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
                            builder.message_version(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.message_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkMessageSuccessInfo markMessageSuccessInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, markMessageSuccessInfo.message_id);
            protoAdapter.encodeWithTag(protoWriter, 2, markMessageSuccessInfo.message_version);
            protoWriter.writeBytes(markMessageSuccessInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_id = this.message_id;
        builder.message_version = this.message_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MarkMessageSuccessInfo, Builder> {
        public Long message_id;
        public Long message_version;

        @Override // com.squareup.wire.Message.Builder
        public MarkMessageSuccessInfo build() {
            Long l = this.message_id;
            if (l != null && this.message_version != null) {
                return new MarkMessageSuccessInfo(this.message_id, this.message_version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "message_id", this.message_version, "message_version");
        }

        public Builder message_id(Long l) {
            this.message_id = l;
            return this;
        }

        public Builder message_version(Long l) {
            this.message_version = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.message_id.hashCode()) * 37) + this.message_version.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", message_id=");
        sb.append(this.message_id);
        sb.append(", message_version=");
        sb.append(this.message_version);
        sb.replace(0, 2, "MarkMessageSuccessInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMessageSuccessInfo)) {
            return false;
        }
        MarkMessageSuccessInfo markMessageSuccessInfo = (MarkMessageSuccessInfo) obj;
        if (unknownFields().equals(markMessageSuccessInfo.unknownFields()) && this.message_id.equals(markMessageSuccessInfo.message_id) && this.message_version.equals(markMessageSuccessInfo.message_version)) {
            return true;
        }
        return false;
    }

    public MarkMessageSuccessInfo(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public MarkMessageSuccessInfo(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_id = l;
        this.message_version = l2;
    }
}
