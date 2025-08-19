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
public final class ConversationRemoveBotsResponseBody extends Message<ConversationRemoveBotsResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> failed_bots;

    @WireField(adapter = "com.bytedance.im.core.proto.SecUidPair#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<SecUidPair> failed_sec_bots;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;
    public static final ProtoAdapter<ConversationRemoveBotsResponseBody> ADAPTER = new ProtoAdapter_ConversationRemoveBotsResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_ConversationRemoveBotsResponseBody extends ProtoAdapter<ConversationRemoveBotsResponseBody> {
        public ProtoAdapter_ConversationRemoveBotsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationRemoveBotsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationRemoveBotsResponseBody redact(ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody) {
            Builder builderNewBuilder = conversationRemoveBotsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.failed_sec_bots, SecUidPair.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, conversationRemoveBotsResponseBody.failed_bots) + ProtoAdapter.INT32.encodedSizeWithTag(2, conversationRemoveBotsResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, conversationRemoveBotsResponseBody.extra_info) + protoAdapter.encodedSizeWithTag(4, conversationRemoveBotsResponseBody.check_code) + protoAdapter2.encodedSizeWithTag(5, conversationRemoveBotsResponseBody.check_message) + SecUidPair.ADAPTER.asRepeated().encodedSizeWithTag(6, conversationRemoveBotsResponseBody.failed_sec_bots) + conversationRemoveBotsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationRemoveBotsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.failed_bots.add(ProtoAdapter.INT64.decode(protoReader));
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
                            builder.failed_sec_bots.add(SecUidPair.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, conversationRemoveBotsResponseBody.failed_bots);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, conversationRemoveBotsResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, conversationRemoveBotsResponseBody.extra_info);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationRemoveBotsResponseBody.check_code);
            protoAdapter2.encodeWithTag(protoWriter, 5, conversationRemoveBotsResponseBody.check_message);
            SecUidPair.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, conversationRemoveBotsResponseBody.failed_sec_bots);
            protoWriter.writeBytes(conversationRemoveBotsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationRemoveBotsResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String extra_info;
        public List<Long> failed_bots = Internal.newMutableList();
        public List<SecUidPair> failed_sec_bots = Internal.newMutableList();
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public ConversationRemoveBotsResponseBody build() {
            return new ConversationRemoveBotsResponseBody(this.failed_bots, this.status, this.extra_info, this.check_code, this.check_message, this.failed_sec_bots, buildUnknownFields());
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

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder failed_bots(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_bots = list;
            return this;
        }

        public Builder failed_sec_bots(List<SecUidPair> list) {
            Internal.checkElementsNotNull(list);
            this.failed_sec_bots = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_bots = Internal.copyOf("failed_bots", this.failed_bots);
        builder.status = this.status;
        builder.extra_info = this.extra_info;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.failed_sec_bots = Internal.copyOf("failed_sec_bots", this.failed_sec_bots);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = ((unknownFields().hashCode() * 37) + this.failed_bots.hashCode()) * 37;
            Integer num = this.status;
            int iHashCode5 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.check_message;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.failed_sec_bots.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_bots.isEmpty()) {
            sb.append(", failed_bots=");
            sb.append(this.failed_bots);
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
        if (!this.failed_sec_bots.isEmpty()) {
            sb.append(", failed_sec_bots=");
            sb.append(this.failed_sec_bots);
        }
        sb.replace(0, 2, "ConversationRemoveBotsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationRemoveBotsResponseBody)) {
            return false;
        }
        ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody = (ConversationRemoveBotsResponseBody) obj;
        if (unknownFields().equals(conversationRemoveBotsResponseBody.unknownFields()) && this.failed_bots.equals(conversationRemoveBotsResponseBody.failed_bots) && Internal.equals(this.status, conversationRemoveBotsResponseBody.status) && Internal.equals(this.extra_info, conversationRemoveBotsResponseBody.extra_info) && Internal.equals(this.check_code, conversationRemoveBotsResponseBody.check_code) && Internal.equals(this.check_message, conversationRemoveBotsResponseBody.check_message) && this.failed_sec_bots.equals(conversationRemoveBotsResponseBody.failed_sec_bots)) {
            return true;
        }
        return false;
    }

    public ConversationRemoveBotsResponseBody(List<Long> list, Integer num, String str, Long l, String str2, List<SecUidPair> list2) {
        this(list, num, str, l, str2, list2, ByteString.EMPTY);
    }

    public ConversationRemoveBotsResponseBody(List<Long> list, Integer num, String str, Long l, String str2, List<SecUidPair> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_bots = Internal.immutableCopyOf("failed_bots", list);
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
        this.failed_sec_bots = Internal.immutableCopyOf("failed_sec_bots", list2);
    }
}
