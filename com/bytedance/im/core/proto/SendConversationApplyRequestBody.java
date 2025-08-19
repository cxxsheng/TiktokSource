package com.bytedance.im.core.proto;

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
public final class SendConversationApplyRequestBody extends Message<SendConversationApplyRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String apply_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> bizExt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long invite_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> invited_user_ids;
    public static final ProtoAdapter<SendConversationApplyRequestBody> ADAPTER = new ProtoAdapter_SendConversationApplyRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_INVITE_USER_ID = 0L;

    public static final class Builder extends Message.Builder<SendConversationApplyRequestBody, Builder> {
        public String apply_reason;
        public Long conv_short_id;
        public Integer conversation_type;
        public Long invite_user_id;
        public Map<String, String> bizExt = Internal.newMutableMap();
        public List<Long> invited_user_ids = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public SendConversationApplyRequestBody build() {
            return new SendConversationApplyRequestBody(this.conv_short_id, this.conversation_type, this.bizExt, this.invite_user_id, this.invited_user_ids, this.apply_reason, this.ext, buildUnknownFields());
        }

        public Builder apply_reason(String str) {
            this.apply_reason = str;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder invite_user_id(Long l) {
            this.invite_user_id = l;
            return this;
        }

        public Builder bizExt(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.bizExt = map;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder invited_user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.invited_user_ids = list;
            return this;
        }
    }

    public static final class ProtoAdapter_SendConversationApplyRequestBody extends ProtoAdapter<SendConversationApplyRequestBody> {
        public final ProtoAdapter<Map<String, String>> bizExt;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_SendConversationApplyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendConversationApplyRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.bizExt = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendConversationApplyRequestBody redact(SendConversationApplyRequestBody sendConversationApplyRequestBody) {
            Builder builderNewBuilder = sendConversationApplyRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendConversationApplyRequestBody sendConversationApplyRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, sendConversationApplyRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, sendConversationApplyRequestBody.conversation_type) + this.bizExt.encodedSizeWithTag(3, sendConversationApplyRequestBody.bizExt) + protoAdapter.encodedSizeWithTag(4, sendConversationApplyRequestBody.invite_user_id) + protoAdapter.asRepeated().encodedSizeWithTag(5, sendConversationApplyRequestBody.invited_user_ids) + ProtoAdapter.STRING.encodedSizeWithTag(6, sendConversationApplyRequestBody.apply_reason) + this.ext.encodedSizeWithTag(7, sendConversationApplyRequestBody.ext) + sendConversationApplyRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendConversationApplyRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.bizExt.putAll(this.bizExt.decode(protoReader));
                            break;
                        case 4:
                            builder.invite_user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.invited_user_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.apply_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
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
        public void encode(ProtoWriter protoWriter, SendConversationApplyRequestBody sendConversationApplyRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, sendConversationApplyRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, sendConversationApplyRequestBody.conversation_type);
            this.bizExt.encodeWithTag(protoWriter, 3, sendConversationApplyRequestBody.bizExt);
            protoAdapter.encodeWithTag(protoWriter, 4, sendConversationApplyRequestBody.invite_user_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, sendConversationApplyRequestBody.invited_user_ids);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, sendConversationApplyRequestBody.apply_reason);
            this.ext.encodeWithTag(protoWriter, 7, sendConversationApplyRequestBody.ext);
            protoWriter.writeBytes(sendConversationApplyRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.bizExt = Internal.copyOf("bizExt", this.bizExt);
        builder.invite_user_id = this.invite_user_id;
        builder.invited_user_ids = Internal.copyOf("invited_user_ids", this.invited_user_ids);
        builder.apply_reason = this.apply_reason;
        builder.ext = Internal.copyOf("ext", this.ext);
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
            Long l = this.conv_short_id;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode6 = (((i2 + iHashCode2) * 37) + this.bizExt.hashCode()) * 37;
            Long l2 = this.invite_user_id;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int iHashCode7 = (((iHashCode6 + iHashCode3) * 37) + this.invited_user_ids.hashCode()) * 37;
            String str = this.apply_reason;
            if (str != null) {
                iHashCode5 = str.hashCode();
            }
            int iHashCode8 = ((iHashCode7 + iHashCode5) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode8;
            return iHashCode8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (!this.bizExt.isEmpty()) {
            sb.append(", bizExt=");
            sb.append(this.bizExt);
        }
        if (this.invite_user_id != null) {
            sb.append(", invite_user_id=");
            sb.append(this.invite_user_id);
        }
        if (!this.invited_user_ids.isEmpty()) {
            sb.append(", invited_user_ids=");
            sb.append(this.invited_user_ids);
        }
        if (this.apply_reason != null) {
            sb.append(", apply_reason=");
            sb.append(this.apply_reason);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "SendConversationApplyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendConversationApplyRequestBody)) {
            return false;
        }
        SendConversationApplyRequestBody sendConversationApplyRequestBody = (SendConversationApplyRequestBody) obj;
        if (unknownFields().equals(sendConversationApplyRequestBody.unknownFields()) && Internal.equals(this.conv_short_id, sendConversationApplyRequestBody.conv_short_id) && Internal.equals(this.conversation_type, sendConversationApplyRequestBody.conversation_type) && this.bizExt.equals(sendConversationApplyRequestBody.bizExt) && Internal.equals(this.invite_user_id, sendConversationApplyRequestBody.invite_user_id) && this.invited_user_ids.equals(sendConversationApplyRequestBody.invited_user_ids) && Internal.equals(this.apply_reason, sendConversationApplyRequestBody.apply_reason) && this.ext.equals(sendConversationApplyRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public SendConversationApplyRequestBody(Long l, Integer num, Map<String, String> map, Long l2, List<Long> list, String str, Map<String, String> map2) {
        this(l, num, map, l2, list, str, map2, ByteString.EMPTY);
    }

    public SendConversationApplyRequestBody(Long l, Integer num, Map<String, String> map, Long l2, List<Long> list, String str, Map<String, String> map2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.conversation_type = num;
        this.bizExt = Internal.immutableCopyOf("bizExt", map);
        this.invite_user_id = l2;
        this.invited_user_ids = Internal.immutableCopyOf("invited_user_ids", list);
        this.apply_reason = str;
        this.ext = Internal.immutableCopyOf("ext", map2);
    }
}
