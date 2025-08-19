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
public final class ConversationAddBotsResponseBody extends Message<ConversationAddBotsResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> failed_bots;

    @WireField(adapter = "com.bytedance.im.core.proto.SecUidPair#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<SecUidPair> sec_failed_bots;

    @WireField(adapter = "com.bytedance.im.core.proto.SecUidPair#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<SecUidPair> sec_success_bots;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> success_bots;
    public static final ProtoAdapter<ConversationAddBotsResponseBody> ADAPTER = new ProtoAdapter_ConversationAddBotsResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_ConversationAddBotsResponseBody extends ProtoAdapter<ConversationAddBotsResponseBody> {
        public ProtoAdapter_ConversationAddBotsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationAddBotsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationAddBotsResponseBody redact(ConversationAddBotsResponseBody conversationAddBotsResponseBody) {
            Builder builderNewBuilder = conversationAddBotsResponseBody.newBuilder();
            List<SecUidPair> list = builderNewBuilder.sec_success_bots;
            ProtoAdapter<SecUidPair> protoAdapter = SecUidPair.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.sec_failed_bots, protoAdapter);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationAddBotsResponseBody conversationAddBotsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, conversationAddBotsResponseBody.success_bots) + protoAdapter.asRepeated().encodedSizeWithTag(2, conversationAddBotsResponseBody.failed_bots) + ProtoAdapter.INT32.encodedSizeWithTag(3, conversationAddBotsResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, conversationAddBotsResponseBody.extra_info) + protoAdapter.encodedSizeWithTag(5, conversationAddBotsResponseBody.check_code) + protoAdapter2.encodedSizeWithTag(6, conversationAddBotsResponseBody.check_message);
            ProtoAdapter<SecUidPair> protoAdapter3 = SecUidPair.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter3.asRepeated().encodedSizeWithTag(7, conversationAddBotsResponseBody.sec_success_bots) + protoAdapter3.asRepeated().encodedSizeWithTag(8, conversationAddBotsResponseBody.sec_failed_bots) + conversationAddBotsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationAddBotsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.success_bots.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.failed_bots.add(ProtoAdapter.INT64.decode(protoReader));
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
                            builder.sec_success_bots.add(SecUidPair.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.sec_failed_bots.add(SecUidPair.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationAddBotsResponseBody conversationAddBotsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, conversationAddBotsResponseBody.success_bots);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, conversationAddBotsResponseBody.failed_bots);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, conversationAddBotsResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, conversationAddBotsResponseBody.extra_info);
            protoAdapter.encodeWithTag(protoWriter, 5, conversationAddBotsResponseBody.check_code);
            protoAdapter2.encodeWithTag(protoWriter, 6, conversationAddBotsResponseBody.check_message);
            ProtoAdapter<SecUidPair> protoAdapter3 = SecUidPair.ADAPTER;
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 7, conversationAddBotsResponseBody.sec_success_bots);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 8, conversationAddBotsResponseBody.sec_failed_bots);
            protoWriter.writeBytes(conversationAddBotsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationAddBotsResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String extra_info;
        public Integer status;
        public List<Long> success_bots = Internal.newMutableList();
        public List<Long> failed_bots = Internal.newMutableList();
        public List<SecUidPair> sec_success_bots = Internal.newMutableList();
        public List<SecUidPair> sec_failed_bots = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationAddBotsResponseBody build() {
            return new ConversationAddBotsResponseBody(this.success_bots, this.failed_bots, this.status, this.extra_info, this.check_code, this.check_message, this.sec_success_bots, this.sec_failed_bots, buildUnknownFields());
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

        public Builder sec_failed_bots(List<SecUidPair> list) {
            Internal.checkElementsNotNull(list);
            this.sec_failed_bots = list;
            return this;
        }

        public Builder sec_success_bots(List<SecUidPair> list) {
            Internal.checkElementsNotNull(list);
            this.sec_success_bots = list;
            return this;
        }

        public Builder success_bots(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.success_bots = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = ((((unknownFields().hashCode() * 37) + this.success_bots.hashCode()) * 37) + this.failed_bots.hashCode()) * 37;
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
            int iHashCode6 = ((((i4 + iHashCode5) * 37) + this.sec_success_bots.hashCode()) * 37) + this.sec_failed_bots.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.success_bots = Internal.copyOf("success_bots", this.success_bots);
        builder.failed_bots = Internal.copyOf("failed_bots", this.failed_bots);
        builder.status = this.status;
        builder.extra_info = this.extra_info;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.sec_success_bots = Internal.copyOf("sec_success_bots", this.sec_success_bots);
        builder.sec_failed_bots = Internal.copyOf("sec_failed_bots", this.sec_failed_bots);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.success_bots.isEmpty()) {
            sb.append(", success_bots=");
            sb.append(this.success_bots);
        }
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
        if (!this.sec_success_bots.isEmpty()) {
            sb.append(", sec_success_bots=");
            sb.append(this.sec_success_bots);
        }
        if (!this.sec_failed_bots.isEmpty()) {
            sb.append(", sec_failed_bots=");
            sb.append(this.sec_failed_bots);
        }
        sb.replace(0, 2, "ConversationAddBotsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationAddBotsResponseBody)) {
            return false;
        }
        ConversationAddBotsResponseBody conversationAddBotsResponseBody = (ConversationAddBotsResponseBody) obj;
        if (unknownFields().equals(conversationAddBotsResponseBody.unknownFields()) && this.success_bots.equals(conversationAddBotsResponseBody.success_bots) && this.failed_bots.equals(conversationAddBotsResponseBody.failed_bots) && Internal.equals(this.status, conversationAddBotsResponseBody.status) && Internal.equals(this.extra_info, conversationAddBotsResponseBody.extra_info) && Internal.equals(this.check_code, conversationAddBotsResponseBody.check_code) && Internal.equals(this.check_message, conversationAddBotsResponseBody.check_message) && this.sec_success_bots.equals(conversationAddBotsResponseBody.sec_success_bots) && this.sec_failed_bots.equals(conversationAddBotsResponseBody.sec_failed_bots)) {
            return true;
        }
        return false;
    }

    public ConversationAddBotsResponseBody(List<Long> list, List<Long> list2, Integer num, String str, Long l, String str2, List<SecUidPair> list3, List<SecUidPair> list4) {
        this(list, list2, num, str, l, str2, list3, list4, ByteString.EMPTY);
    }

    public ConversationAddBotsResponseBody(List<Long> list, List<Long> list2, Integer num, String str, Long l, String str2, List<SecUidPair> list3, List<SecUidPair> list4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.success_bots = Internal.immutableCopyOf("success_bots", list);
        this.failed_bots = Internal.immutableCopyOf("failed_bots", list2);
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
        this.sec_success_bots = Internal.immutableCopyOf("sec_success_bots", list3);
        this.sec_failed_bots = Internal.immutableCopyOf("sec_failed_bots", list4);
    }
}
