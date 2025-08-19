package com.bytedance.im.core.proto;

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
public final class GetSubConversationRequestBody extends Message<GetSubConversationRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> biz_roles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean include_participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sub_con_short_id;
    public static final ProtoAdapter<GetSubConversationRequestBody> ADAPTER = new ProtoAdapter_GetSubConversationRequestBody();
    public static final Long DEFAULT_CON_SHORT_ID = 0L;
    public static final Long DEFAULT_SUB_CON_SHORT_ID = 0L;
    public static final Boolean DEFAULT_INCLUDE_PARTICIPANTS = Boolean.FALSE;

    public static final class ProtoAdapter_GetSubConversationRequestBody extends ProtoAdapter<GetSubConversationRequestBody> {
        public ProtoAdapter_GetSubConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetSubConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationRequestBody redact(GetSubConversationRequestBody getSubConversationRequestBody) {
            Builder builderNewBuilder = getSubConversationRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetSubConversationRequestBody getSubConversationRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getSubConversationRequestBody.con_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, getSubConversationRequestBody.con_id) + protoAdapter.encodedSizeWithTag(3, getSubConversationRequestBody.sub_con_short_id) + ProtoAdapter.BOOL.encodedSizeWithTag(4, getSubConversationRequestBody.include_participants) + protoAdapter2.asRepeated().encodedSizeWithTag(5, getSubConversationRequestBody.biz_roles) + getSubConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationRequestBody decode(ProtoReader protoReader) {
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
                                        builder.biz_roles.add(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.include_participants(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.sub_con_short_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.con_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.con_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetSubConversationRequestBody getSubConversationRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getSubConversationRequestBody.con_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, getSubConversationRequestBody.con_id);
            protoAdapter.encodeWithTag(protoWriter, 3, getSubConversationRequestBody.sub_con_short_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, getSubConversationRequestBody.include_participants);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 5, getSubConversationRequestBody.biz_roles);
            protoWriter.writeBytes(getSubConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetSubConversationRequestBody, Builder> {
        public List<String> biz_roles = Internal.newMutableList();
        public String con_id;
        public Long con_short_id;
        public Boolean include_participants;
        public Long sub_con_short_id;

        @Override // com.squareup.wire.Message.Builder
        public GetSubConversationRequestBody build() {
            return new GetSubConversationRequestBody(this.con_short_id, this.con_id, this.sub_con_short_id, this.include_participants, this.biz_roles, buildUnknownFields());
        }

        public Builder con_id(String str) {
            this.con_id = str;
            return this;
        }

        public Builder con_short_id(Long l) {
            this.con_short_id = l;
            return this;
        }

        public Builder include_participants(Boolean bool) {
            this.include_participants = bool;
            return this;
        }

        public Builder sub_con_short_id(Long l) {
            this.sub_con_short_id = l;
            return this;
        }

        public Builder biz_roles(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.biz_roles = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.con_short_id = this.con_short_id;
        builder.con_id = this.con_id;
        builder.sub_con_short_id = this.sub_con_short_id;
        builder.include_participants = this.include_participants;
        builder.biz_roles = Internal.copyOf("biz_roles", this.biz_roles);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Long l = this.con_short_id;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            String str = this.con_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.sub_con_short_id;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Boolean bool = this.include_participants;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.biz_roles.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.con_short_id != null) {
            sb.append(", con_short_id=");
            sb.append(this.con_short_id);
        }
        if (this.con_id != null) {
            sb.append(", con_id=");
            sb.append(this.con_id);
        }
        if (this.sub_con_short_id != null) {
            sb.append(", sub_con_short_id=");
            sb.append(this.sub_con_short_id);
        }
        if (this.include_participants != null) {
            sb.append(", include_participants=");
            sb.append(this.include_participants);
        }
        if (!this.biz_roles.isEmpty()) {
            sb.append(", biz_roles=");
            sb.append(this.biz_roles);
        }
        sb.replace(0, 2, "GetSubConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetSubConversationRequestBody)) {
            return false;
        }
        GetSubConversationRequestBody getSubConversationRequestBody = (GetSubConversationRequestBody) obj;
        if (unknownFields().equals(getSubConversationRequestBody.unknownFields()) && Internal.equals(this.con_short_id, getSubConversationRequestBody.con_short_id) && Internal.equals(this.con_id, getSubConversationRequestBody.con_id) && Internal.equals(this.sub_con_short_id, getSubConversationRequestBody.sub_con_short_id) && Internal.equals(this.include_participants, getSubConversationRequestBody.include_participants) && this.biz_roles.equals(getSubConversationRequestBody.biz_roles)) {
            return true;
        }
        return false;
    }

    public GetSubConversationRequestBody(Long l, String str, Long l2, Boolean bool, List<String> list) {
        this(l, str, l2, bool, list, ByteString.EMPTY);
    }

    public GetSubConversationRequestBody(Long l, String str, Long l2, Boolean bool, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.con_short_id = l;
        this.con_id = str;
        this.sub_con_short_id = l2;
        this.include_participants = bool;
        this.biz_roles = Internal.immutableCopyOf("biz_roles", list);
    }
}
