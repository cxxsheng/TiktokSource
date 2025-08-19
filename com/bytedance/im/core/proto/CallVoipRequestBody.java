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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CallVoipRequestBody extends Message<CallVoipRequestBody, Builder> {
    public static final ProtoAdapter<CallVoipRequestBody> ADAPTER = new ProtoAdapter_CallVoipRequestBody();
    public static final VoipType DEFAULT_V_TYPE = VoipType.VOIP_TYPE_NOT_USED;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> callee_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> ref_channel_users;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipType#ADAPTER", tag = 3)
    public final VoipType v_type;

    public static final class ProtoAdapter_CallVoipRequestBody extends ProtoAdapter<CallVoipRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CallVoipRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CallVoipRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CallVoipRequestBody redact(CallVoipRequestBody callVoipRequestBody) {
            Builder builderNewBuilder = callVoipRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CallVoipRequestBody callVoipRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, callVoipRequestBody.callee_ids);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, callVoipRequestBody.channel_id) + VoipType.ADAPTER.encodedSizeWithTag(3, callVoipRequestBody.v_type) + this.ext.encodedSizeWithTag(4, callVoipRequestBody.ext) + protoAdapter.asRepeated().encodedSizeWithTag(5, callVoipRequestBody.ref_channel_users) + protoAdapter2.encodedSizeWithTag(6, callVoipRequestBody.con_id) + callVoipRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CallVoipRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.callee_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.channel_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            try {
                                builder.v_type(VoipType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.cal21", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 4:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 5:
                            builder.ref_channel_users.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.con_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CallVoipRequestBody callVoipRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, callVoipRequestBody.callee_ids);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, callVoipRequestBody.channel_id);
            VoipType.ADAPTER.encodeWithTag(protoWriter, 3, callVoipRequestBody.v_type);
            this.ext.encodeWithTag(protoWriter, 4, callVoipRequestBody.ext);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, callVoipRequestBody.ref_channel_users);
            protoAdapter2.encodeWithTag(protoWriter, 6, callVoipRequestBody.con_id);
            protoWriter.writeBytes(callVoipRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CallVoipRequestBody, Builder> {
        public String channel_id;
        public String con_id;
        public VoipType v_type;
        public List<Long> callee_ids = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();
        public List<Long> ref_channel_users = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CallVoipRequestBody build() {
            return new CallVoipRequestBody(this.callee_ids, this.channel_id, this.v_type, this.ext, this.ref_channel_users, this.con_id, buildUnknownFields());
        }

        public Builder channel_id(String str) {
            this.channel_id = str;
            return this;
        }

        public Builder con_id(String str) {
            this.con_id = str;
            return this;
        }

        public Builder v_type(VoipType voipType) {
            this.v_type = voipType;
            return this;
        }

        public Builder callee_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.callee_ids = list;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder ref_channel_users(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.ref_channel_users = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.callee_ids = Internal.copyOf("callee_ids", this.callee_ids);
        builder.channel_id = this.channel_id;
        builder.v_type = this.v_type;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.ref_channel_users = Internal.copyOf("ref_channel_users", this.ref_channel_users);
        builder.con_id = this.con_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((unknownFields().hashCode() * 37) + this.callee_ids.hashCode()) * 37;
            String str = this.channel_id;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            VoipType voipType = this.v_type;
            if (voipType != null) {
                iHashCode2 = voipType.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode5 = (((((i2 + iHashCode2) * 37) + this.ext.hashCode()) * 37) + this.ref_channel_users.hashCode()) * 37;
            String str2 = this.con_id;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            }
            int i3 = iHashCode5 + iHashCode4;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.callee_ids.isEmpty()) {
            sb.append(", callee_ids=");
            sb.append(this.callee_ids);
        }
        if (this.channel_id != null) {
            sb.append(", channel_id=");
            sb.append(this.channel_id);
        }
        if (this.v_type != null) {
            sb.append(", v_type=");
            sb.append(this.v_type);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (!this.ref_channel_users.isEmpty()) {
            sb.append(", ref_channel_users=");
            sb.append(this.ref_channel_users);
        }
        if (this.con_id != null) {
            sb.append(", con_id=");
            sb.append(this.con_id);
        }
        sb.replace(0, 2, "CallVoipRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CallVoipRequestBody)) {
            return false;
        }
        CallVoipRequestBody callVoipRequestBody = (CallVoipRequestBody) obj;
        if (unknownFields().equals(callVoipRequestBody.unknownFields()) && this.callee_ids.equals(callVoipRequestBody.callee_ids) && Internal.equals(this.channel_id, callVoipRequestBody.channel_id) && Internal.equals(this.v_type, callVoipRequestBody.v_type) && this.ext.equals(callVoipRequestBody.ext) && this.ref_channel_users.equals(callVoipRequestBody.ref_channel_users) && Internal.equals(this.con_id, callVoipRequestBody.con_id)) {
            return true;
        }
        return false;
    }

    public CallVoipRequestBody(List<Long> list, String str, VoipType voipType, Map<String, String> map, List<Long> list2, String str2) {
        this(list, str, voipType, map, list2, str2, ByteString.EMPTY);
    }

    public CallVoipRequestBody(List<Long> list, String str, VoipType voipType, Map<String, String> map, List<Long> list2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.callee_ids = Internal.immutableCopyOf("callee_ids", list);
        this.channel_id = str;
        this.v_type = voipType;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.ref_channel_users = Internal.immutableCopyOf("ref_channel_users", list2);
        this.con_id = str2;
    }
}
