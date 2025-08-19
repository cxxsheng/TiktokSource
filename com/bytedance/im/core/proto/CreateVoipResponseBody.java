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
public final class CreateVoipResponseBody extends Message<CreateVoipResponseBody, Builder> {
    public static final ProtoAdapter<CreateVoipResponseBody> ADAPTER = new ProtoAdapter_CreateVoipResponseBody();
    public static final VoipStatusCode DEFAULT_STATUS_CODE = VoipStatusCode.SUCCESS;
    public static final VoipMode DEFAULT_VOIP_MODE = VoipMode.VOIP_MODE_DOUBLE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipInfo#ADAPTER", tag = 1)
    public final VoipInfo info;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipStatusCode#ADAPTER", tag = 2)
    public final VoipStatusCode status_code;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipMode#ADAPTER", tag = 3)
    public final VoipMode voip_mode;

    public static final class ProtoAdapter_CreateVoipResponseBody extends ProtoAdapter<CreateVoipResponseBody> {
        public ProtoAdapter_CreateVoipResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CreateVoipResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CreateVoipResponseBody redact(CreateVoipResponseBody createVoipResponseBody) {
            Builder builderNewBuilder = createVoipResponseBody.newBuilder();
            VoipInfo voipInfo = builderNewBuilder.info;
            if (voipInfo != null) {
                builderNewBuilder.info = VoipInfo.ADAPTER.redact(voipInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CreateVoipResponseBody createVoipResponseBody) {
            return VoipInfo.ADAPTER.encodedSizeWithTag(1, createVoipResponseBody.info) + VoipStatusCode.ADAPTER.encodedSizeWithTag(2, createVoipResponseBody.status_code) + VoipMode.ADAPTER.encodedSizeWithTag(3, createVoipResponseBody.voip_mode) + createVoipResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreateVoipResponseBody decode(ProtoReader protoReader) {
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
                                    builder.voip_mode(VoipMode.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.cre23", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            try {
                                builder.status_code(VoipStatusCode.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.cre23", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                            }
                        }
                    } else {
                        builder.info(VoipInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CreateVoipResponseBody createVoipResponseBody) {
            VoipInfo.ADAPTER.encodeWithTag(protoWriter, 1, createVoipResponseBody.info);
            VoipStatusCode.ADAPTER.encodeWithTag(protoWriter, 2, createVoipResponseBody.status_code);
            VoipMode.ADAPTER.encodeWithTag(protoWriter, 3, createVoipResponseBody.voip_mode);
            protoWriter.writeBytes(createVoipResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CreateVoipResponseBody, Builder> {
        public VoipInfo info;
        public VoipStatusCode status_code;
        public VoipMode voip_mode;

        @Override // com.squareup.wire.Message.Builder
        public CreateVoipResponseBody build() {
            return new CreateVoipResponseBody(this.info, this.status_code, this.voip_mode, buildUnknownFields());
        }

        public Builder info(VoipInfo voipInfo) {
            this.info = voipInfo;
            return this;
        }

        public Builder status_code(VoipStatusCode voipStatusCode) {
            this.status_code = voipStatusCode;
            return this;
        }

        public Builder voip_mode(VoipMode voipMode) {
            this.voip_mode = voipMode;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.info = this.info;
        builder.status_code = this.status_code;
        builder.voip_mode = this.voip_mode;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            VoipInfo voipInfo = this.info;
            int iHashCode4 = 0;
            if (voipInfo != null) {
                iHashCode = voipInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            VoipStatusCode voipStatusCode = this.status_code;
            if (voipStatusCode != null) {
                iHashCode2 = voipStatusCode.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            VoipMode voipMode = this.voip_mode;
            if (voipMode != null) {
                iHashCode4 = voipMode.hashCode();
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
        if (this.info != null) {
            sb.append(", info=");
            sb.append(this.info);
        }
        if (this.status_code != null) {
            sb.append(", status_code=");
            sb.append(this.status_code);
        }
        if (this.voip_mode != null) {
            sb.append(", voip_mode=");
            sb.append(this.voip_mode);
        }
        sb.replace(0, 2, "CreateVoipResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateVoipResponseBody)) {
            return false;
        }
        CreateVoipResponseBody createVoipResponseBody = (CreateVoipResponseBody) obj;
        if (unknownFields().equals(createVoipResponseBody.unknownFields()) && Internal.equals(this.info, createVoipResponseBody.info) && Internal.equals(this.status_code, createVoipResponseBody.status_code) && Internal.equals(this.voip_mode, createVoipResponseBody.voip_mode)) {
            return true;
        }
        return false;
    }

    public CreateVoipResponseBody(VoipInfo voipInfo, VoipStatusCode voipStatusCode, VoipMode voipMode) {
        this(voipInfo, voipStatusCode, voipMode, ByteString.EMPTY);
    }

    public CreateVoipResponseBody(VoipInfo voipInfo, VoipStatusCode voipStatusCode, VoipMode voipMode, ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = voipInfo;
        this.status_code = voipStatusCode;
        this.voip_mode = voipMode;
    }
}
