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
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateVoipResponseBody extends Message<UpdateVoipResponseBody, Builder> {
    public static final ProtoAdapter<UpdateVoipResponseBody> ADAPTER = new ProtoAdapter_UpdateVoipResponseBody();
    public static final VoipStatusCode DEFAULT_STATUS_CODE = VoipStatusCode.SUCCESS;
    public static final VoipMode DEFAULT_VOIP_MODE = VoipMode.VOIP_MODE_DOUBLE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> callees;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipInfo#ADAPTER", tag = 1)
    public final VoipInfo info;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipStatusCode#ADAPTER", tag = 2)
    public final VoipStatusCode status_code;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipMode#ADAPTER", tag = 3)
    public final VoipMode voip_mode;

    public static final class ProtoAdapter_UpdateVoipResponseBody extends ProtoAdapter<UpdateVoipResponseBody> {
        public ProtoAdapter_UpdateVoipResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateVoipResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateVoipResponseBody redact(UpdateVoipResponseBody updateVoipResponseBody) {
            Builder builderNewBuilder = updateVoipResponseBody.newBuilder();
            VoipInfo voipInfo = builderNewBuilder.info;
            if (voipInfo != null) {
                builderNewBuilder.info = VoipInfo.ADAPTER.redact(voipInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateVoipResponseBody updateVoipResponseBody) {
            return VoipInfo.ADAPTER.encodedSizeWithTag(1, updateVoipResponseBody.info) + VoipStatusCode.ADAPTER.encodedSizeWithTag(2, updateVoipResponseBody.status_code) + VoipMode.ADAPTER.encodedSizeWithTag(3, updateVoipResponseBody.voip_mode) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(4, updateVoipResponseBody.callees) + updateVoipResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateVoipResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.callees.add(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                try {
                                    builder.voip_mode(VoipMode.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.upd4", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            try {
                                builder.status_code(VoipStatusCode.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.upd4", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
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
        public void encode(ProtoWriter protoWriter, UpdateVoipResponseBody updateVoipResponseBody) {
            VoipInfo.ADAPTER.encodeWithTag(protoWriter, 1, updateVoipResponseBody.info);
            VoipStatusCode.ADAPTER.encodeWithTag(protoWriter, 2, updateVoipResponseBody.status_code);
            VoipMode.ADAPTER.encodeWithTag(protoWriter, 3, updateVoipResponseBody.voip_mode);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 4, updateVoipResponseBody.callees);
            protoWriter.writeBytes(updateVoipResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateVoipResponseBody, Builder> {
        public List<Long> callees = Internal.newMutableList();
        public VoipInfo info;
        public VoipStatusCode status_code;
        public VoipMode voip_mode;

        @Override // com.squareup.wire.Message.Builder
        public UpdateVoipResponseBody build() {
            return new UpdateVoipResponseBody(this.info, this.status_code, this.voip_mode, this.callees, buildUnknownFields());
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

        public Builder callees(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.callees = list;
            return this;
        }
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
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.callees.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.info = this.info;
        builder.status_code = this.status_code;
        builder.voip_mode = this.voip_mode;
        builder.callees = Internal.copyOf("callees", this.callees);
        builder.addUnknownFields(unknownFields());
        return builder;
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
        if (!this.callees.isEmpty()) {
            sb.append(", callees=");
            sb.append(this.callees);
        }
        sb.replace(0, 2, "UpdateVoipResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateVoipResponseBody)) {
            return false;
        }
        UpdateVoipResponseBody updateVoipResponseBody = (UpdateVoipResponseBody) obj;
        if (unknownFields().equals(updateVoipResponseBody.unknownFields()) && Internal.equals(this.info, updateVoipResponseBody.info) && Internal.equals(this.status_code, updateVoipResponseBody.status_code) && Internal.equals(this.voip_mode, updateVoipResponseBody.voip_mode) && this.callees.equals(updateVoipResponseBody.callees)) {
            return true;
        }
        return false;
    }

    public UpdateVoipResponseBody(VoipInfo voipInfo, VoipStatusCode voipStatusCode, VoipMode voipMode, List<Long> list) {
        this(voipInfo, voipStatusCode, voipMode, list, ByteString.EMPTY);
    }

    public UpdateVoipResponseBody(VoipInfo voipInfo, VoipStatusCode voipStatusCode, VoipMode voipMode, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = voipInfo;
        this.status_code = voipStatusCode;
        this.voip_mode = voipMode;
        this.callees = Internal.immutableCopyOf("callees", list);
    }
}
