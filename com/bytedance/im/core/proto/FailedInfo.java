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
public final class FailedInfo extends Message<FailedInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.StatusCode#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public final StatusCode failed_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String failed_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long failed_user_id;
    public static final ProtoAdapter<FailedInfo> ADAPTER = new ProtoAdapter_FailedInfo();
    public static final Long DEFAULT_FAILED_USER_ID = 0L;
    public static final StatusCode DEFAULT_FAILED_CODE = StatusCode.OK;

    public static final class ProtoAdapter_FailedInfo extends ProtoAdapter<FailedInfo> {
        public ProtoAdapter_FailedInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FailedInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public FailedInfo redact(FailedInfo failedInfo) {
            Builder builderNewBuilder = failedInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FailedInfo failedInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, failedInfo.failed_user_id) + StatusCode.ADAPTER.encodedSizeWithTag(2, failedInfo.failed_code) + ProtoAdapter.STRING.encodedSizeWithTag(3, failedInfo.failed_reason) + failedInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FailedInfo decode(ProtoReader protoReader) {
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
                                builder.failed_reason(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.failed_code(StatusCode.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.fai", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.failed_user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FailedInfo failedInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, failedInfo.failed_user_id);
            StatusCode.ADAPTER.encodeWithTag(protoWriter, 2, failedInfo.failed_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, failedInfo.failed_reason);
            protoWriter.writeBytes(failedInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_user_id = this.failed_user_id;
        builder.failed_code = this.failed_code;
        builder.failed_reason = this.failed_reason;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<FailedInfo, Builder> {
        public StatusCode failed_code;
        public String failed_reason;
        public Long failed_user_id;

        @Override // com.squareup.wire.Message.Builder
        public FailedInfo build() {
            Long l = this.failed_user_id;
            if (l != null && this.failed_code != null && this.failed_reason != null) {
                return new FailedInfo(this.failed_user_id, this.failed_code, this.failed_reason, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "failed_user_id", this.failed_code, "failed_code", this.failed_reason, "failed_reason");
        }

        public Builder failed_code(StatusCode statusCode) {
            this.failed_code = statusCode;
            return this;
        }

        public Builder failed_reason(String str) {
            this.failed_reason = str;
            return this;
        }

        public Builder failed_user_id(Long l) {
            this.failed_user_id = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.failed_user_id.hashCode()) * 37) + this.failed_code.hashCode()) * 37) + this.failed_reason.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", failed_user_id=");
        sb.append(this.failed_user_id);
        sb.append(", failed_code=");
        sb.append(this.failed_code);
        sb.append(", failed_reason=");
        sb.append(this.failed_reason);
        sb.replace(0, 2, "FailedInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FailedInfo)) {
            return false;
        }
        FailedInfo failedInfo = (FailedInfo) obj;
        if (unknownFields().equals(failedInfo.unknownFields()) && this.failed_user_id.equals(failedInfo.failed_user_id) && this.failed_code.equals(failedInfo.failed_code) && this.failed_reason.equals(failedInfo.failed_reason)) {
            return true;
        }
        return false;
    }

    public FailedInfo(Long l, StatusCode statusCode, String str) {
        this(l, statusCode, str, ByteString.EMPTY);
    }

    public FailedInfo(Long l, StatusCode statusCode, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_user_id = l;
        this.failed_code = statusCode;
        this.failed_reason = str;
    }
}
