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
public final class UpdateVoipRequestBody extends Message<UpdateVoipRequestBody, Builder> {
    public static final ProtoAdapter<UpdateVoipRequestBody> ADAPTER = new ProtoAdapter_UpdateVoipRequestBody();
    public static final VoipStatus DEFAULT_STATUS = VoipStatus.IDLE;
    public static final VoipType DEFAULT_V_TYPE = VoipType.VOIP_TYPE_NOT_USED;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String channel_id;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipStatus#ADAPTER", tag = 2)
    public final VoipStatus status;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipType#ADAPTER", tag = 3)
    public final VoipType v_type;

    public static final class ProtoAdapter_UpdateVoipRequestBody extends ProtoAdapter<UpdateVoipRequestBody> {
        public ProtoAdapter_UpdateVoipRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateVoipRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateVoipRequestBody redact(UpdateVoipRequestBody updateVoipRequestBody) {
            Builder builderNewBuilder = updateVoipRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateVoipRequestBody updateVoipRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, updateVoipRequestBody.channel_id) + VoipStatus.ADAPTER.encodedSizeWithTag(2, updateVoipRequestBody.status) + VoipType.ADAPTER.encodedSizeWithTag(3, updateVoipRequestBody.v_type) + updateVoipRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateVoipRequestBody decode(ProtoReader protoReader) {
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
                                    builder.v_type(VoipType.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.upd6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            try {
                                builder.status(VoipStatus.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.upd6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                            }
                        }
                    } else {
                        builder.channel_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateVoipRequestBody updateVoipRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, updateVoipRequestBody.channel_id);
            VoipStatus.ADAPTER.encodeWithTag(protoWriter, 2, updateVoipRequestBody.status);
            VoipType.ADAPTER.encodeWithTag(protoWriter, 3, updateVoipRequestBody.v_type);
            protoWriter.writeBytes(updateVoipRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateVoipRequestBody, Builder> {
        public String channel_id;
        public VoipStatus status;
        public VoipType v_type;

        @Override // com.squareup.wire.Message.Builder
        public UpdateVoipRequestBody build() {
            return new UpdateVoipRequestBody(this.channel_id, this.status, this.v_type, buildUnknownFields());
        }

        public Builder channel_id(String str) {
            this.channel_id = str;
            return this;
        }

        public Builder status(VoipStatus voipStatus) {
            this.status = voipStatus;
            return this;
        }

        public Builder v_type(VoipType voipType) {
            this.v_type = voipType;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channel_id = this.channel_id;
        builder.status = this.status;
        builder.v_type = this.v_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            String str = this.channel_id;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            VoipStatus voipStatus = this.status;
            if (voipStatus != null) {
                iHashCode2 = voipStatus.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            VoipType voipType = this.v_type;
            if (voipType != null) {
                iHashCode4 = voipType.hashCode();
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
        if (this.channel_id != null) {
            sb.append(", channel_id=");
            sb.append(this.channel_id);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.v_type != null) {
            sb.append(", v_type=");
            sb.append(this.v_type);
        }
        sb.replace(0, 2, "UpdateVoipRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateVoipRequestBody)) {
            return false;
        }
        UpdateVoipRequestBody updateVoipRequestBody = (UpdateVoipRequestBody) obj;
        if (unknownFields().equals(updateVoipRequestBody.unknownFields()) && Internal.equals(this.channel_id, updateVoipRequestBody.channel_id) && Internal.equals(this.status, updateVoipRequestBody.status) && Internal.equals(this.v_type, updateVoipRequestBody.v_type)) {
            return true;
        }
        return false;
    }

    public UpdateVoipRequestBody(String str, VoipStatus voipStatus, VoipType voipType) {
        this(str, voipStatus, voipType, ByteString.EMPTY);
    }

    public UpdateVoipRequestBody(String str, VoipStatus voipStatus, VoipType voipType, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channel_id = str;
        this.status = voipStatus;
        this.v_type = voipType;
    }
}
