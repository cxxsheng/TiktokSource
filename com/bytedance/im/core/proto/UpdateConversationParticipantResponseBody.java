package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateConversationParticipantResponseBody extends Message<UpdateConversationParticipantResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String extra_info;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", tag = 1)
    public final Participant participant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;
    public static final ProtoAdapter<UpdateConversationParticipantResponseBody> ADAPTER = new ProtoAdapter_UpdateConversationParticipantResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_UpdateConversationParticipantResponseBody extends ProtoAdapter<UpdateConversationParticipantResponseBody> {
        public ProtoAdapter_UpdateConversationParticipantResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateConversationParticipantResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationParticipantResponseBody redact(UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody) {
            Builder builderNewBuilder = updateConversationParticipantResponseBody.newBuilder();
            Participant participant = builderNewBuilder.participant;
            if (participant != null) {
                builderNewBuilder.participant = Participant.ADAPTER.redact(participant);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody) {
            int iEncodedSizeWithTag = Participant.ADAPTER.encodedSizeWithTag(1, updateConversationParticipantResponseBody.participant) + ProtoAdapter.INT32.encodedSizeWithTag(2, updateConversationParticipantResponseBody.status);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, updateConversationParticipantResponseBody.extra_info) + ProtoAdapter.INT64.encodedSizeWithTag(4, updateConversationParticipantResponseBody.check_code) + protoAdapter.encodedSizeWithTag(5, updateConversationParticipantResponseBody.check_message) + updateConversationParticipantResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationParticipantResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.participant(Participant.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody) {
            Participant.ADAPTER.encodeWithTag(protoWriter, 1, updateConversationParticipantResponseBody.participant);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, updateConversationParticipantResponseBody.status);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, updateConversationParticipantResponseBody.extra_info);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, updateConversationParticipantResponseBody.check_code);
            protoAdapter.encodeWithTag(protoWriter, 5, updateConversationParticipantResponseBody.check_message);
            protoWriter.writeBytes(updateConversationParticipantResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateConversationParticipantResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String extra_info;
        public Participant participant;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public UpdateConversationParticipantResponseBody build() {
            return new UpdateConversationParticipantResponseBody(this.participant, this.status, this.extra_info, this.check_code, this.check_message, buildUnknownFields());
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

        public Builder participant(Participant participant) {
            this.participant = participant;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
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
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Participant participant = this.participant;
            int iHashCode6 = 0;
            if (participant != null) {
                iHashCode = participant.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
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
                iHashCode6 = str2.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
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
        sb.replace(0, 2, "UpdateConversationParticipantResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateConversationParticipantResponseBody)) {
            return false;
        }
        UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody = (UpdateConversationParticipantResponseBody) obj;
        if (unknownFields().equals(updateConversationParticipantResponseBody.unknownFields()) && Internal.equals(this.participant, updateConversationParticipantResponseBody.participant) && Internal.equals(this.status, updateConversationParticipantResponseBody.status) && Internal.equals(this.extra_info, updateConversationParticipantResponseBody.extra_info) && Internal.equals(this.check_code, updateConversationParticipantResponseBody.check_code) && Internal.equals(this.check_message, updateConversationParticipantResponseBody.check_message)) {
            return true;
        }
        return false;
    }

    public UpdateConversationParticipantResponseBody(Participant participant, Integer num, String str, Long l, String str2) {
        this(participant, num, str, l, str2, ByteString.EMPTY);
    }

    public UpdateConversationParticipantResponseBody(Participant participant, Integer num, String str, Long l, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.participant = participant;
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
    }
}
