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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AckConversationApplyRequestBody extends Message<AckConversationApplyRequestBody, Builder> {
    public static final ProtoAdapter<AckConversationApplyRequestBody> ADAPTER = new ProtoAdapter_AckConversationApplyRequestBody();
    public static final Long DEFAULT_APPLY_ID = 0L;
    public static final ApplyStatusCode DEFAULT_APPLY_STATUS = ApplyStatusCode.APPLYING;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long apply_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ApplyStatusCode#ADAPTER", tag = 2)
    public final ApplyStatusCode apply_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> bizExt;

    public static final class Builder extends Message.Builder<AckConversationApplyRequestBody, Builder> {
        public Long apply_id;
        public ApplyStatusCode apply_status;
        public Map<String, String> bizExt = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public AckConversationApplyRequestBody build() {
            return new AckConversationApplyRequestBody(this.apply_id, this.apply_status, this.bizExt, buildUnknownFields());
        }

        public Builder apply_id(Long l) {
            this.apply_id = l;
            return this;
        }

        public Builder apply_status(ApplyStatusCode applyStatusCode) {
            this.apply_status = applyStatusCode;
            return this;
        }

        public Builder bizExt(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.bizExt = map;
            return this;
        }
    }

    public static final class ProtoAdapter_AckConversationApplyRequestBody extends ProtoAdapter<AckConversationApplyRequestBody> {
        public final ProtoAdapter<Map<String, String>> bizExt;

        public ProtoAdapter_AckConversationApplyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, AckConversationApplyRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.bizExt = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AckConversationApplyRequestBody redact(AckConversationApplyRequestBody ackConversationApplyRequestBody) {
            Builder builderNewBuilder = ackConversationApplyRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AckConversationApplyRequestBody ackConversationApplyRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, ackConversationApplyRequestBody.apply_id) + ApplyStatusCode.ADAPTER.encodedSizeWithTag(2, ackConversationApplyRequestBody.apply_status) + this.bizExt.encodedSizeWithTag(3, ackConversationApplyRequestBody.bizExt) + ackConversationApplyRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AckConversationApplyRequestBody decode(ProtoReader protoReader) {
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
                                builder.bizExt.putAll(this.bizExt.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.apply_status(ApplyStatusCode.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.ack1", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.apply_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AckConversationApplyRequestBody ackConversationApplyRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, ackConversationApplyRequestBody.apply_id);
            ApplyStatusCode.ADAPTER.encodeWithTag(protoWriter, 2, ackConversationApplyRequestBody.apply_status);
            this.bizExt.encodeWithTag(protoWriter, 3, ackConversationApplyRequestBody.bizExt);
            protoWriter.writeBytes(ackConversationApplyRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.apply_id = this.apply_id;
        builder.apply_status = this.apply_status;
        builder.bizExt = Internal.copyOf("bizExt", this.bizExt);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.apply_id;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            ApplyStatusCode applyStatusCode = this.apply_status;
            if (applyStatusCode != null) {
                iHashCode3 = applyStatusCode.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.bizExt.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.apply_id != null) {
            sb.append(", apply_id=");
            sb.append(this.apply_id);
        }
        if (this.apply_status != null) {
            sb.append(", apply_status=");
            sb.append(this.apply_status);
        }
        if (!this.bizExt.isEmpty()) {
            sb.append(", bizExt=");
            sb.append(this.bizExt);
        }
        sb.replace(0, 2, "AckConversationApplyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AckConversationApplyRequestBody)) {
            return false;
        }
        AckConversationApplyRequestBody ackConversationApplyRequestBody = (AckConversationApplyRequestBody) obj;
        if (unknownFields().equals(ackConversationApplyRequestBody.unknownFields()) && Internal.equals(this.apply_id, ackConversationApplyRequestBody.apply_id) && Internal.equals(this.apply_status, ackConversationApplyRequestBody.apply_status) && this.bizExt.equals(ackConversationApplyRequestBody.bizExt)) {
            return true;
        }
        return false;
    }

    public AckConversationApplyRequestBody(Long l, ApplyStatusCode applyStatusCode, Map<String, String> map) {
        this(l, applyStatusCode, map, ByteString.EMPTY);
    }

    public AckConversationApplyRequestBody(Long l, ApplyStatusCode applyStatusCode, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.apply_id = l;
        this.apply_status = applyStatusCode;
        this.bizExt = Internal.immutableCopyOf("bizExt", map);
    }
}
