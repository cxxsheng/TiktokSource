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
public final class VoipInfo extends Message<VoipInfo, Builder> {
    public static final String DEFAULT_TOKEN = "";
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long caller_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long created_time_ms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String device_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long srv_msg_id;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipStatus#ADAPTER", tag = 5)
    public final VoipStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long updated_time_ms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipType#ADAPTER", tag = 10)
    public final VoipType v_type;
    public static final ProtoAdapter<VoipInfo> ADAPTER = new ProtoAdapter_VoipInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final VoipStatus DEFAULT_STATUS = VoipStatus.IDLE;
    public static final Long DEFAULT_CALLER_ID = 0L;
    public static final Long DEFAULT_CREATED_TIME_MS = 0L;
    public static final Long DEFAULT_UPDATED_TIME_MS = 0L;
    public static final Long DEFAULT_CON_SHORT_ID = 0L;
    public static final VoipType DEFAULT_V_TYPE = VoipType.VOIP_TYPE_NOT_USED;
    public static final Long DEFAULT_SRV_MSG_ID = 0L;

    public static final class ProtoAdapter_VoipInfo extends ProtoAdapter<VoipInfo> {
        public ProtoAdapter_VoipInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, VoipInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public VoipInfo redact(VoipInfo voipInfo) {
            Builder builderNewBuilder = voipInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VoipInfo voipInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, voipInfo.user_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, voipInfo.device_id) + protoAdapter2.encodedSizeWithTag(3, voipInfo.channel_id) + protoAdapter2.encodedSizeWithTag(4, voipInfo.token) + VoipStatus.ADAPTER.encodedSizeWithTag(5, voipInfo.status) + protoAdapter.encodedSizeWithTag(6, voipInfo.caller_id) + protoAdapter.encodedSizeWithTag(7, voipInfo.created_time_ms) + protoAdapter.encodedSizeWithTag(8, voipInfo.updated_time_ms) + protoAdapter.encodedSizeWithTag(9, voipInfo.con_short_id) + VoipType.ADAPTER.encodedSizeWithTag(10, voipInfo.v_type) + protoAdapter.encodedSizeWithTag(11, voipInfo.srv_msg_id) + voipInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VoipInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.device_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.channel_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.token(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            try {
                                builder.status(VoipStatus.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.voi6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 6:
                            builder.caller_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.created_time_ms(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.updated_time_ms(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.con_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            try {
                                builder.v_type(VoipType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.voi6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                break;
                            }
                        case 11:
                            builder.srv_msg_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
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
        public void encode(ProtoWriter protoWriter, VoipInfo voipInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, voipInfo.user_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, voipInfo.device_id);
            protoAdapter2.encodeWithTag(protoWriter, 3, voipInfo.channel_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, voipInfo.token);
            VoipStatus.ADAPTER.encodeWithTag(protoWriter, 5, voipInfo.status);
            protoAdapter.encodeWithTag(protoWriter, 6, voipInfo.caller_id);
            protoAdapter.encodeWithTag(protoWriter, 7, voipInfo.created_time_ms);
            protoAdapter.encodeWithTag(protoWriter, 8, voipInfo.updated_time_ms);
            protoAdapter.encodeWithTag(protoWriter, 9, voipInfo.con_short_id);
            VoipType.ADAPTER.encodeWithTag(protoWriter, 10, voipInfo.v_type);
            protoAdapter.encodeWithTag(protoWriter, 11, voipInfo.srv_msg_id);
            protoWriter.writeBytes(voipInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<VoipInfo, Builder> {
        public Long caller_id;
        public String channel_id;
        public Long con_short_id;
        public Long created_time_ms;
        public String device_id;
        public Long srv_msg_id;
        public VoipStatus status;
        public String token;
        public Long updated_time_ms;
        public Long user_id;
        public VoipType v_type;

        @Override // com.squareup.wire.Message.Builder
        public VoipInfo build() {
            return new VoipInfo(this.user_id, this.device_id, this.channel_id, this.token, this.status, this.caller_id, this.created_time_ms, this.updated_time_ms, this.con_short_id, this.v_type, this.srv_msg_id, buildUnknownFields());
        }

        public Builder caller_id(Long l) {
            this.caller_id = l;
            return this;
        }

        public Builder channel_id(String str) {
            this.channel_id = str;
            return this;
        }

        public Builder con_short_id(Long l) {
            this.con_short_id = l;
            return this;
        }

        public Builder created_time_ms(Long l) {
            this.created_time_ms = l;
            return this;
        }

        public Builder device_id(String str) {
            this.device_id = str;
            return this;
        }

        public Builder srv_msg_id(Long l) {
            this.srv_msg_id = l;
            return this;
        }

        public Builder status(VoipStatus voipStatus) {
            this.status = voipStatus;
            return this;
        }

        public Builder token(String str) {
            this.token = str;
            return this;
        }

        public Builder updated_time_ms(Long l) {
            this.updated_time_ms = l;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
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
        builder.user_id = this.user_id;
        builder.device_id = this.device_id;
        builder.channel_id = this.channel_id;
        builder.token = this.token;
        builder.status = this.status;
        builder.caller_id = this.caller_id;
        builder.created_time_ms = this.created_time_ms;
        builder.updated_time_ms = this.updated_time_ms;
        builder.con_short_id = this.con_short_id;
        builder.v_type = this.v_type;
        builder.srv_msg_id = this.srv_msg_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode11 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode12 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode11 + iHashCode) * 37;
            String str = this.device_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.channel_id;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str3 = this.token;
            if (str3 != null) {
                iHashCode4 = str3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            VoipStatus voipStatus = this.status;
            if (voipStatus != null) {
                iHashCode5 = voipStatus.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l2 = this.caller_id;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l3 = this.created_time_ms;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l4 = this.updated_time_ms;
            if (l4 != null) {
                iHashCode8 = l4.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Long l5 = this.con_short_id;
            if (l5 != null) {
                iHashCode9 = l5.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            VoipType voipType = this.v_type;
            if (voipType != null) {
                iHashCode10 = voipType.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            Long l6 = this.srv_msg_id;
            if (l6 != null) {
                iHashCode12 = l6.hashCode();
            }
            int i12 = i11 + iHashCode12;
            this.hashCode = i12;
            return i12;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.device_id != null) {
            sb.append(", device_id=");
            sb.append(this.device_id);
        }
        if (this.channel_id != null) {
            sb.append(", channel_id=");
            sb.append(this.channel_id);
        }
        if (this.token != null) {
            sb.append(", token=");
            sb.append(this.token);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.caller_id != null) {
            sb.append(", caller_id=");
            sb.append(this.caller_id);
        }
        if (this.created_time_ms != null) {
            sb.append(", created_time_ms=");
            sb.append(this.created_time_ms);
        }
        if (this.updated_time_ms != null) {
            sb.append(", updated_time_ms=");
            sb.append(this.updated_time_ms);
        }
        if (this.con_short_id != null) {
            sb.append(", con_short_id=");
            sb.append(this.con_short_id);
        }
        if (this.v_type != null) {
            sb.append(", v_type=");
            sb.append(this.v_type);
        }
        if (this.srv_msg_id != null) {
            sb.append(", srv_msg_id=");
            sb.append(this.srv_msg_id);
        }
        sb.replace(0, 2, "VoipInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VoipInfo)) {
            return false;
        }
        VoipInfo voipInfo = (VoipInfo) obj;
        if (unknownFields().equals(voipInfo.unknownFields()) && Internal.equals(this.user_id, voipInfo.user_id) && Internal.equals(this.device_id, voipInfo.device_id) && Internal.equals(this.channel_id, voipInfo.channel_id) && Internal.equals(this.token, voipInfo.token) && Internal.equals(this.status, voipInfo.status) && Internal.equals(this.caller_id, voipInfo.caller_id) && Internal.equals(this.created_time_ms, voipInfo.created_time_ms) && Internal.equals(this.updated_time_ms, voipInfo.updated_time_ms) && Internal.equals(this.con_short_id, voipInfo.con_short_id) && Internal.equals(this.v_type, voipInfo.v_type) && Internal.equals(this.srv_msg_id, voipInfo.srv_msg_id)) {
            return true;
        }
        return false;
    }

    public VoipInfo(Long l, String str, String str2, String str3, VoipStatus voipStatus, Long l2, Long l3, Long l4, Long l5, VoipType voipType, Long l6) {
        this(l, str, str2, str3, voipStatus, l2, l3, l4, l5, voipType, l6, ByteString.EMPTY);
    }

    public VoipInfo(Long l, String str, String str2, String str3, VoipStatus voipStatus, Long l2, Long l3, Long l4, Long l5, VoipType voipType, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.device_id = str;
        this.channel_id = str2;
        this.token = str3;
        this.status = voipStatus;
        this.caller_id = l2;
        this.created_time_ms = l3;
        this.updated_time_ms = l4;
        this.con_short_id = l5;
        this.v_type = voipType;
        this.srv_msg_id = l6;
    }
}
