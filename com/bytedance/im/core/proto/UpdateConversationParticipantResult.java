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
public final class UpdateConversationParticipantResult extends Message<UpdateConversationParticipantResult, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String check_message;

    @WireField(adapter = "com.bytedance.im.core.proto.StatusCode#ADAPTER", tag = 7)
    public final StatusCode code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String extra_info;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", tag = 1)
    public final Participant participant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long uid;
    public static final ProtoAdapter<UpdateConversationParticipantResult> ADAPTER = new ProtoAdapter_UpdateConversationParticipantResult();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final Long DEFAULT_UID = 0L;
    public static final StatusCode DEFAULT_CODE = StatusCode.OK;

    public static final class ProtoAdapter_UpdateConversationParticipantResult extends ProtoAdapter<UpdateConversationParticipantResult> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_UpdateConversationParticipantResult() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateConversationParticipantResult.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationParticipantResult redact(UpdateConversationParticipantResult updateConversationParticipantResult) {
            Builder builderNewBuilder = updateConversationParticipantResult.newBuilder();
            Participant participant = builderNewBuilder.participant;
            if (participant != null) {
                builderNewBuilder.participant = Participant.ADAPTER.redact(participant);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateConversationParticipantResult updateConversationParticipantResult) {
            int iEncodedSizeWithTag = Participant.ADAPTER.encodedSizeWithTag(1, updateConversationParticipantResult.participant) + ProtoAdapter.INT32.encodedSizeWithTag(2, updateConversationParticipantResult.status);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, updateConversationParticipantResult.extra_info);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, updateConversationParticipantResult.check_code) + protoAdapter.encodedSizeWithTag(5, updateConversationParticipantResult.check_message) + protoAdapter2.encodedSizeWithTag(6, updateConversationParticipantResult.uid) + StatusCode.ADAPTER.encodedSizeWithTag(7, updateConversationParticipantResult.code) + this.ext.encodedSizeWithTag(8, updateConversationParticipantResult.ext) + updateConversationParticipantResult.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationParticipantResult decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.participant(Participant.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.uid(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            try {
                                builder.code(StatusCode.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.UpdateConversationParticipantResult$ProtoAdapter_UpdateConversationParticipantResult", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 8:
                            builder.ext.putAll(this.ext.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UpdateConversationParticipantResult updateConversationParticipantResult) {
            Participant.ADAPTER.encodeWithTag(protoWriter, 1, updateConversationParticipantResult.participant);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, updateConversationParticipantResult.status);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, updateConversationParticipantResult.extra_info);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 4, updateConversationParticipantResult.check_code);
            protoAdapter.encodeWithTag(protoWriter, 5, updateConversationParticipantResult.check_message);
            protoAdapter2.encodeWithTag(protoWriter, 6, updateConversationParticipantResult.uid);
            StatusCode.ADAPTER.encodeWithTag(protoWriter, 7, updateConversationParticipantResult.code);
            this.ext.encodeWithTag(protoWriter, 8, updateConversationParticipantResult.ext);
            protoWriter.writeBytes(updateConversationParticipantResult.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateConversationParticipantResult, Builder> {
        public Long check_code;
        public String check_message;
        public StatusCode code;
        public Map<String, String> ext = Internal.newMutableMap();
        public String extra_info;
        public Participant participant;
        public Integer status;
        public Long uid;

        @Override // com.squareup.wire.Message.Builder
        public UpdateConversationParticipantResult build() {
            return new UpdateConversationParticipantResult(this.participant, this.status, this.extra_info, this.check_code, this.check_message, this.uid, this.code, this.ext, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder code(StatusCode statusCode) {
            this.code = statusCode;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder participant(Participant participant) {
            this.participant = participant;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder uid(Long l) {
            this.uid = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.participant = this.participant;
        builder.status = this.status;
        builder.extra_info = this.extra_info;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.uid = this.uid;
        builder.code = this.code;
        builder.ext = Internal.copyOf("ext", this.ext);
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
            Participant participant = this.participant;
            int iHashCode8 = 0;
            if (participant != null) {
                iHashCode = participant.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode4 = l.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.check_message;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l2 = this.uid;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            StatusCode statusCode = this.code;
            if (statusCode != null) {
                iHashCode8 = statusCode.hashCode();
            }
            int iHashCode9 = ((i7 + iHashCode8) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.participant != null) {
            sb.append(", participant=");
            sb.append(this.participant);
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
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (this.code != null) {
            sb.append(", code=");
            sb.append(this.code);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "UpdateConversationParticipantResult{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateConversationParticipantResult)) {
            return false;
        }
        UpdateConversationParticipantResult updateConversationParticipantResult = (UpdateConversationParticipantResult) obj;
        if (unknownFields().equals(updateConversationParticipantResult.unknownFields()) && Internal.equals(this.participant, updateConversationParticipantResult.participant) && Internal.equals(this.status, updateConversationParticipantResult.status) && Internal.equals(this.extra_info, updateConversationParticipantResult.extra_info) && Internal.equals(this.check_code, updateConversationParticipantResult.check_code) && Internal.equals(this.check_message, updateConversationParticipantResult.check_message) && Internal.equals(this.uid, updateConversationParticipantResult.uid) && Internal.equals(this.code, updateConversationParticipantResult.code) && this.ext.equals(updateConversationParticipantResult.ext)) {
            return true;
        }
        return false;
    }

    public UpdateConversationParticipantResult(Participant participant, Integer num, String str, Long l, String str2, Long l2, StatusCode statusCode, Map<String, String> map) {
        this(participant, num, str, l, str2, l2, statusCode, map, ByteString.EMPTY);
    }

    public UpdateConversationParticipantResult(Participant participant, Integer num, String str, Long l, String str2, Long l2, StatusCode statusCode, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.participant = participant;
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
        this.uid = l2;
        this.code = statusCode;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
