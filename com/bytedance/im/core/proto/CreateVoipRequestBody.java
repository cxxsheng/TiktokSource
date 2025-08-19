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
public final class CreateVoipRequestBody extends Message<CreateVoipRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String idempotent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String ref_channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long srv_msg_id;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipType#ADAPTER", tag = 2)
    public final VoipType v_type;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipMode#ADAPTER", tag = 6)
    public final VoipMode voip_mode;
    public static final ProtoAdapter<CreateVoipRequestBody> ADAPTER = new ProtoAdapter_CreateVoipRequestBody();
    public static final VoipType DEFAULT_V_TYPE = VoipType.VOIP_TYPE_NOT_USED;
    public static final Long DEFAULT_CON_SHORT_ID = 0L;
    public static final Long DEFAULT_SRV_MSG_ID = 0L;
    public static final VoipMode DEFAULT_VOIP_MODE = VoipMode.VOIP_MODE_DOUBLE;

    public static final class ProtoAdapter_CreateVoipRequestBody extends ProtoAdapter<CreateVoipRequestBody> {
        public ProtoAdapter_CreateVoipRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CreateVoipRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CreateVoipRequestBody redact(CreateVoipRequestBody createVoipRequestBody) {
            Builder builderNewBuilder = createVoipRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CreateVoipRequestBody createVoipRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, createVoipRequestBody.idempotent_id) + VoipType.ADAPTER.encodedSizeWithTag(2, createVoipRequestBody.v_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, createVoipRequestBody.con_short_id) + protoAdapter2.encodedSizeWithTag(4, createVoipRequestBody.srv_msg_id) + protoAdapter.encodedSizeWithTag(5, createVoipRequestBody.ref_channel_id) + VoipMode.ADAPTER.encodedSizeWithTag(6, createVoipRequestBody.voip_mode) + createVoipRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreateVoipRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.idempotent_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            try {
                                builder.v_type(VoipType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.cre26", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 3:
                            builder.con_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.srv_msg_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.ref_channel_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            try {
                                builder.voip_mode(VoipMode.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.cre26", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                break;
                            }
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CreateVoipRequestBody createVoipRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, createVoipRequestBody.idempotent_id);
            VoipType.ADAPTER.encodeWithTag(protoWriter, 2, createVoipRequestBody.v_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, createVoipRequestBody.con_short_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, createVoipRequestBody.srv_msg_id);
            protoAdapter.encodeWithTag(protoWriter, 5, createVoipRequestBody.ref_channel_id);
            VoipMode.ADAPTER.encodeWithTag(protoWriter, 6, createVoipRequestBody.voip_mode);
            protoWriter.writeBytes(createVoipRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CreateVoipRequestBody, Builder> {
        public Long con_short_id;
        public String idempotent_id;
        public String ref_channel_id;
        public Long srv_msg_id;
        public VoipType v_type;
        public VoipMode voip_mode;

        @Override // com.squareup.wire.Message.Builder
        public CreateVoipRequestBody build() {
            return new CreateVoipRequestBody(this.idempotent_id, this.v_type, this.con_short_id, this.srv_msg_id, this.ref_channel_id, this.voip_mode, buildUnknownFields());
        }

        public Builder con_short_id(Long l) {
            this.con_short_id = l;
            return this;
        }

        public Builder idempotent_id(String str) {
            this.idempotent_id = str;
            return this;
        }

        public Builder ref_channel_id(String str) {
            this.ref_channel_id = str;
            return this;
        }

        public Builder srv_msg_id(Long l) {
            this.srv_msg_id = l;
            return this;
        }

        public Builder v_type(VoipType voipType) {
            this.v_type = voipType;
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
        builder.idempotent_id = this.idempotent_id;
        builder.v_type = this.v_type;
        builder.con_short_id = this.con_short_id;
        builder.srv_msg_id = this.srv_msg_id;
        builder.ref_channel_id = this.ref_channel_id;
        builder.voip_mode = this.voip_mode;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            String str = this.idempotent_id;
            int iHashCode7 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            VoipType voipType = this.v_type;
            if (voipType != null) {
                iHashCode2 = voipType.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.con_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.srv_msg_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.ref_channel_id;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            VoipMode voipMode = this.voip_mode;
            if (voipMode != null) {
                iHashCode7 = voipMode.hashCode();
            }
            int i7 = i6 + iHashCode7;
            this.hashCode = i7;
            return i7;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.idempotent_id != null) {
            sb.append(", idempotent_id=");
            sb.append(this.idempotent_id);
        }
        if (this.v_type != null) {
            sb.append(", v_type=");
            sb.append(this.v_type);
        }
        if (this.con_short_id != null) {
            sb.append(", con_short_id=");
            sb.append(this.con_short_id);
        }
        if (this.srv_msg_id != null) {
            sb.append(", srv_msg_id=");
            sb.append(this.srv_msg_id);
        }
        if (this.ref_channel_id != null) {
            sb.append(", ref_channel_id=");
            sb.append(this.ref_channel_id);
        }
        if (this.voip_mode != null) {
            sb.append(", voip_mode=");
            sb.append(this.voip_mode);
        }
        sb.replace(0, 2, "CreateVoipRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateVoipRequestBody)) {
            return false;
        }
        CreateVoipRequestBody createVoipRequestBody = (CreateVoipRequestBody) obj;
        if (unknownFields().equals(createVoipRequestBody.unknownFields()) && Internal.equals(this.idempotent_id, createVoipRequestBody.idempotent_id) && Internal.equals(this.v_type, createVoipRequestBody.v_type) && Internal.equals(this.con_short_id, createVoipRequestBody.con_short_id) && Internal.equals(this.srv_msg_id, createVoipRequestBody.srv_msg_id) && Internal.equals(this.ref_channel_id, createVoipRequestBody.ref_channel_id) && Internal.equals(this.voip_mode, createVoipRequestBody.voip_mode)) {
            return true;
        }
        return false;
    }

    public CreateVoipRequestBody(String str, VoipType voipType, Long l, Long l2, String str2, VoipMode voipMode) {
        this(str, voipType, l, l2, str2, voipMode, ByteString.EMPTY);
    }

    public CreateVoipRequestBody(String str, VoipType voipType, Long l, Long l2, String str2, VoipMode voipMode, ByteString byteString) {
        super(ADAPTER, byteString);
        this.idempotent_id = str;
        this.v_type = voipType;
        this.con_short_id = l;
        this.srv_msg_id = l2;
        this.ref_channel_id = str2;
        this.voip_mode = voipMode;
    }
}
