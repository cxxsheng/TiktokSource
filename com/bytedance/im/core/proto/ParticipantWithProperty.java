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
public final class ParticipantWithProperty extends Message<ParticipantWithProperty, Builder> {
    public static final ProtoAdapter<ParticipantWithProperty> ADAPTER = new ProtoAdapter_ParticipantWithProperty();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String biz_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String group_symbol;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;

    public static final class ProtoAdapter_ParticipantWithProperty extends ProtoAdapter<ParticipantWithProperty> {
        public ProtoAdapter_ParticipantWithProperty() {
            super(FieldEncoding.LENGTH_DELIMITED, ParticipantWithProperty.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ParticipantWithProperty redact(ParticipantWithProperty participantWithProperty) {
            Builder builderNewBuilder = participantWithProperty.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ParticipantWithProperty participantWithProperty) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, participantWithProperty.user_id);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, participantWithProperty.biz_role) + protoAdapter.encodedSizeWithTag(3, participantWithProperty.group_symbol) + participantWithProperty.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ParticipantWithProperty decode(ProtoReader protoReader) {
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
                                builder.group_symbol(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.biz_role(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ParticipantWithProperty participantWithProperty) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, participantWithProperty.user_id);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, participantWithProperty.biz_role);
            protoAdapter.encodeWithTag(protoWriter, 3, participantWithProperty.group_symbol);
            protoWriter.writeBytes(participantWithProperty.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ParticipantWithProperty, Builder> {
        public String biz_role;
        public String group_symbol;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ParticipantWithProperty build() {
            return new ParticipantWithProperty(this.user_id, this.biz_role, this.group_symbol, buildUnknownFields());
        }

        public Builder biz_role(String str) {
            this.biz_role = str;
            return this;
        }

        public Builder group_symbol(String str) {
            this.group_symbol = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.biz_role = this.biz_role;
        builder.group_symbol = this.group_symbol;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.biz_role;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.group_symbol;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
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
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.biz_role != null) {
            sb.append(", biz_role=");
            sb.append(this.biz_role);
        }
        if (this.group_symbol != null) {
            sb.append(", group_symbol=");
            sb.append(this.group_symbol);
        }
        sb.replace(0, 2, "ParticipantWithProperty{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ParticipantWithProperty)) {
            return false;
        }
        ParticipantWithProperty participantWithProperty = (ParticipantWithProperty) obj;
        if (unknownFields().equals(participantWithProperty.unknownFields()) && Internal.equals(this.user_id, participantWithProperty.user_id) && Internal.equals(this.biz_role, participantWithProperty.biz_role) && Internal.equals(this.group_symbol, participantWithProperty.group_symbol)) {
            return true;
        }
        return false;
    }

    public ParticipantWithProperty(Long l, String str, String str2) {
        this(l, str, str2, ByteString.EMPTY);
    }

    public ParticipantWithProperty(Long l, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.biz_role = str;
        this.group_symbol = str2;
    }
}
