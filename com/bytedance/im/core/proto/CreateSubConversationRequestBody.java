package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CreateSubConversationRequestBody extends Message<CreateSubConversationRequestBody, Builder> {
    public static final ProtoAdapter<CreateSubConversationRequestBody> ADAPTER = new ProtoAdapter_CreateSubConversationRequestBody();
    public static final Long DEFAULT_CON_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String biz_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> extra;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantWithProperty#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ParticipantWithProperty> participants_obj;

    public static final class ProtoAdapter_CreateSubConversationRequestBody extends ProtoAdapter<CreateSubConversationRequestBody> {
        public final ProtoAdapter<Map<String, String>> extra;

        public ProtoAdapter_CreateSubConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CreateSubConversationRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.extra = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CreateSubConversationRequestBody redact(CreateSubConversationRequestBody createSubConversationRequestBody) {
            Builder builderNewBuilder = createSubConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.participants_obj, ParticipantWithProperty.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CreateSubConversationRequestBody createSubConversationRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, createSubConversationRequestBody.con_short_id);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, createSubConversationRequestBody.con_id) + protoAdapter.encodedSizeWithTag(3, createSubConversationRequestBody.biz_status) + this.extra.encodedSizeWithTag(4, createSubConversationRequestBody.extra) + ParticipantWithProperty.ADAPTER.asRepeated().encodedSizeWithTag(11, createSubConversationRequestBody.participants_obj) + createSubConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreateSubConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 11) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.participants_obj.add(ParticipantWithProperty.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.extra.putAll(this.extra.decode(protoReader));
                                }
                            } else {
                                builder.biz_status(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CreateSubConversationRequestBody createSubConversationRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, createSubConversationRequestBody.con_short_id);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, createSubConversationRequestBody.con_id);
            protoAdapter.encodeWithTag(protoWriter, 3, createSubConversationRequestBody.biz_status);
            this.extra.encodeWithTag(protoWriter, 4, createSubConversationRequestBody.extra);
            ParticipantWithProperty.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, createSubConversationRequestBody.participants_obj);
            protoWriter.writeBytes(createSubConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CreateSubConversationRequestBody, Builder> {
        public String biz_status;
        public String con_id;
        public Long con_short_id;
        public Map<String, String> extra = Internal.newMutableMap();
        public List<ParticipantWithProperty> participants_obj = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CreateSubConversationRequestBody build() {
            return new CreateSubConversationRequestBody(this.con_short_id, this.con_id, this.biz_status, this.extra, this.participants_obj, buildUnknownFields());
        }

        public Builder biz_status(String str) {
            this.biz_status = str;
            return this;
        }

        public Builder con_id(String str) {
            this.con_id = str;
            return this;
        }

        public Builder con_short_id(Long l) {
            this.con_short_id = l;
            return this;
        }

        public Builder extra(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.extra = map;
            return this;
        }

        public Builder participants_obj(List<ParticipantWithProperty> list) {
            Internal.checkElementsNotNull(list);
            this.participants_obj = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.con_short_id = this.con_short_id;
        builder.con_id = this.con_id;
        builder.biz_status = this.biz_status;
        builder.extra = Internal.copyOf(MiPushMessage.KEY_EXTRA, this.extra);
        builder.participants_obj = Internal.copyOf("participants_obj", this.participants_obj);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.con_short_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.con_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.biz_status;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            }
            int iHashCode5 = ((((i3 + iHashCode4) * 37) + this.extra.hashCode()) * 37) + this.participants_obj.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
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
        if (this.biz_status != null) {
            sb.append(", biz_status=");
            sb.append(this.biz_status);
        }
        if (!this.extra.isEmpty()) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (!this.participants_obj.isEmpty()) {
            sb.append(", participants_obj=");
            sb.append(this.participants_obj);
        }
        sb.replace(0, 2, "CreateSubConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateSubConversationRequestBody)) {
            return false;
        }
        CreateSubConversationRequestBody createSubConversationRequestBody = (CreateSubConversationRequestBody) obj;
        if (unknownFields().equals(createSubConversationRequestBody.unknownFields()) && Internal.equals(this.con_short_id, createSubConversationRequestBody.con_short_id) && Internal.equals(this.con_id, createSubConversationRequestBody.con_id) && Internal.equals(this.biz_status, createSubConversationRequestBody.biz_status) && this.extra.equals(createSubConversationRequestBody.extra) && this.participants_obj.equals(createSubConversationRequestBody.participants_obj)) {
            return true;
        }
        return false;
    }

    public CreateSubConversationRequestBody(Long l, String str, String str2, Map<String, String> map, List<ParticipantWithProperty> list) {
        this(l, str, str2, map, list, ByteString.EMPTY);
    }

    public CreateSubConversationRequestBody(Long l, String str, String str2, Map<String, String> map, List<ParticipantWithProperty> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.con_short_id = l;
        this.con_id = str;
        this.biz_status = str2;
        this.extra = Internal.immutableCopyOf(MiPushMessage.KEY_EXTRA, map);
        this.participants_obj = Internal.immutableCopyOf("participants_obj", list);
    }
}
