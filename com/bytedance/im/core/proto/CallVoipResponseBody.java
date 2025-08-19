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
public final class CallVoipResponseBody extends Message<CallVoipResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> callee_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extra_info;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipInfo#ADAPTER", tag = 1)
    public final VoipInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ref_channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipMode#ADAPTER", tag = 8)
    public final VoipMode voip_mode;
    public static final ProtoAdapter<CallVoipResponseBody> ADAPTER = new ProtoAdapter_CallVoipResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final VoipMode DEFAULT_VOIP_MODE = VoipMode.VOIP_MODE_DOUBLE;

    public static final class ProtoAdapter_CallVoipResponseBody extends ProtoAdapter<CallVoipResponseBody> {
        public ProtoAdapter_CallVoipResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CallVoipResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CallVoipResponseBody redact(CallVoipResponseBody callVoipResponseBody) {
            Builder builderNewBuilder = callVoipResponseBody.newBuilder();
            VoipInfo voipInfo = builderNewBuilder.info;
            if (voipInfo != null) {
                builderNewBuilder.info = VoipInfo.ADAPTER.redact(voipInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CallVoipResponseBody callVoipResponseBody) {
            int iEncodedSizeWithTag = VoipInfo.ADAPTER.encodedSizeWithTag(1, callVoipResponseBody.info);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(2, callVoipResponseBody.callee_ids) + ProtoAdapter.INT32.encodedSizeWithTag(3, callVoipResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, callVoipResponseBody.extra_info) + protoAdapter.encodedSizeWithTag(5, callVoipResponseBody.check_code) + protoAdapter2.encodedSizeWithTag(6, callVoipResponseBody.check_message) + protoAdapter2.encodedSizeWithTag(7, callVoipResponseBody.ref_channel_id) + VoipMode.ADAPTER.encodedSizeWithTag(8, callVoipResponseBody.voip_mode) + callVoipResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CallVoipResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.info(VoipInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.callee_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.ref_channel_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            try {
                                builder.voip_mode(VoipMode.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.cal17", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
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
        public void encode(ProtoWriter protoWriter, CallVoipResponseBody callVoipResponseBody) {
            VoipInfo.ADAPTER.encodeWithTag(protoWriter, 1, callVoipResponseBody.info);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, callVoipResponseBody.callee_ids);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, callVoipResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, callVoipResponseBody.extra_info);
            protoAdapter.encodeWithTag(protoWriter, 5, callVoipResponseBody.check_code);
            protoAdapter2.encodeWithTag(protoWriter, 6, callVoipResponseBody.check_message);
            protoAdapter2.encodeWithTag(protoWriter, 7, callVoipResponseBody.ref_channel_id);
            VoipMode.ADAPTER.encodeWithTag(protoWriter, 8, callVoipResponseBody.voip_mode);
            protoWriter.writeBytes(callVoipResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CallVoipResponseBody, Builder> {
        public List<Long> callee_ids = Internal.newMutableList();
        public Long check_code;
        public String check_message;
        public String extra_info;
        public VoipInfo info;
        public String ref_channel_id;
        public Integer status;
        public VoipMode voip_mode;

        @Override // com.squareup.wire.Message.Builder
        public CallVoipResponseBody build() {
            return new CallVoipResponseBody(this.info, this.callee_ids, this.status, this.extra_info, this.check_code, this.check_message, this.ref_channel_id, this.voip_mode, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder info(VoipInfo voipInfo) {
            this.info = voipInfo;
            return this;
        }

        public Builder ref_channel_id(String str) {
            this.ref_channel_id = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder voip_mode(VoipMode voipMode) {
            this.voip_mode = voipMode;
            return this;
        }

        public Builder callee_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.callee_ids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.info = this.info;
        builder.callee_ids = Internal.copyOf("callee_ids", this.callee_ids);
        builder.status = this.status;
        builder.extra_info = this.extra_info;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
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
        int iHashCode6;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            VoipInfo voipInfo = this.info;
            int iHashCode8 = 0;
            if (voipInfo != null) {
                iHashCode = voipInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode9 = (((iHashCode7 + iHashCode) * 37) + this.callee_ids.hashCode()) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode9 + iHashCode2) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode4 = l.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            String str2 = this.check_message;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str3 = this.ref_channel_id;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            VoipMode voipMode = this.voip_mode;
            if (voipMode != null) {
                iHashCode8 = voipMode.hashCode();
            }
            int i7 = i6 + iHashCode8;
            this.hashCode = i7;
            return i7;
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
        if (!this.callee_ids.isEmpty()) {
            sb.append(", callee_ids=");
            sb.append(this.callee_ids);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (this.ref_channel_id != null) {
            sb.append(", ref_channel_id=");
            sb.append(this.ref_channel_id);
        }
        if (this.voip_mode != null) {
            sb.append(", voip_mode=");
            sb.append(this.voip_mode);
        }
        sb.replace(0, 2, "CallVoipResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CallVoipResponseBody)) {
            return false;
        }
        CallVoipResponseBody callVoipResponseBody = (CallVoipResponseBody) obj;
        if (unknownFields().equals(callVoipResponseBody.unknownFields()) && Internal.equals(this.info, callVoipResponseBody.info) && this.callee_ids.equals(callVoipResponseBody.callee_ids) && Internal.equals(this.status, callVoipResponseBody.status) && Internal.equals(this.extra_info, callVoipResponseBody.extra_info) && Internal.equals(this.check_code, callVoipResponseBody.check_code) && Internal.equals(this.check_message, callVoipResponseBody.check_message) && Internal.equals(this.ref_channel_id, callVoipResponseBody.ref_channel_id) && Internal.equals(this.voip_mode, callVoipResponseBody.voip_mode)) {
            return true;
        }
        return false;
    }

    public CallVoipResponseBody(VoipInfo voipInfo, List<Long> list, Integer num, String str, Long l, String str2, String str3, VoipMode voipMode) {
        this(voipInfo, list, num, str, l, str2, str3, voipMode, ByteString.EMPTY);
    }

    public CallVoipResponseBody(VoipInfo voipInfo, List<Long> list, Integer num, String str, Long l, String str2, String str3, VoipMode voipMode, ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = voipInfo;
        this.callee_ids = Internal.immutableCopyOf("callee_ids", list);
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
        this.ref_channel_id = str3;
        this.voip_mode = voipMode;
    }
}
