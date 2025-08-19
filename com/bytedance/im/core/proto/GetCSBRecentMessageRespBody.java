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
public final class GetCSBRecentMessageRespBody extends Message<GetCSBRecentMessageRespBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer csb_biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationRecentMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<CSBConversationRecentMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long next_csb_conversation_version;
    public static final ProtoAdapter<GetCSBRecentMessageRespBody> ADAPTER = new ProtoAdapter_GetCSBRecentMessageRespBody();
    public static final Long DEFAULT_NEXT_CSB_CONVERSATION_VERSION = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;

    public static final class ProtoAdapter_GetCSBRecentMessageRespBody extends ProtoAdapter<GetCSBRecentMessageRespBody> {
        public ProtoAdapter_GetCSBRecentMessageRespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBRecentMessageRespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBRecentMessageRespBody redact(GetCSBRecentMessageRespBody getCSBRecentMessageRespBody) {
            Builder builderNewBuilder = getCSBRecentMessageRespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, CSBConversationRecentMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBRecentMessageRespBody getCSBRecentMessageRespBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getCSBRecentMessageRespBody.next_csb_conversation_version) + CSBConversationRecentMessage.ADAPTER.asRepeated().encodedSizeWithTag(2, getCSBRecentMessageRespBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getCSBRecentMessageRespBody.has_more) + ProtoAdapter.INT32.encodedSizeWithTag(4, getCSBRecentMessageRespBody.csb_biz_id) + getCSBRecentMessageRespBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBRecentMessageRespBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.csb_biz_id(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.messages.add(CSBConversationRecentMessage.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.next_csb_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCSBRecentMessageRespBody getCSBRecentMessageRespBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getCSBRecentMessageRespBody.next_csb_conversation_version);
            CSBConversationRecentMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, getCSBRecentMessageRespBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getCSBRecentMessageRespBody.has_more);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, getCSBRecentMessageRespBody.csb_biz_id);
            protoWriter.writeBytes(getCSBRecentMessageRespBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBRecentMessageRespBody, Builder> {
        public Integer csb_biz_id;
        public Boolean has_more;
        public List<CSBConversationRecentMessage> messages = Internal.newMutableList();
        public Long next_csb_conversation_version;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBRecentMessageRespBody build() {
            Long l = this.next_csb_conversation_version;
            if (l != null && this.has_more != null) {
                return new GetCSBRecentMessageRespBody(this.next_csb_conversation_version, this.messages, this.has_more, this.csb_biz_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_csb_conversation_version", this.has_more, "has_more");
        }

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_csb_conversation_version(Long l) {
            this.next_csb_conversation_version = l;
            return this;
        }

        public Builder messages(List<CSBConversationRecentMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((unknownFields().hashCode() * 37) + this.next_csb_conversation_version.hashCode()) * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37;
            Integer num = this.csb_biz_id;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_csb_conversation_version = this.next_csb_conversation_version;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.csb_biz_id = this.csb_biz_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_csb_conversation_version=");
        sb.append(this.next_csb_conversation_version);
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
        sb.replace(0, 2, "GetCSBRecentMessageRespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBRecentMessageRespBody)) {
            return false;
        }
        GetCSBRecentMessageRespBody getCSBRecentMessageRespBody = (GetCSBRecentMessageRespBody) obj;
        if (unknownFields().equals(getCSBRecentMessageRespBody.unknownFields()) && this.next_csb_conversation_version.equals(getCSBRecentMessageRespBody.next_csb_conversation_version) && this.messages.equals(getCSBRecentMessageRespBody.messages) && this.has_more.equals(getCSBRecentMessageRespBody.has_more) && Internal.equals(this.csb_biz_id, getCSBRecentMessageRespBody.csb_biz_id)) {
            return true;
        }
        return false;
    }

    public GetCSBRecentMessageRespBody(Long l, List<CSBConversationRecentMessage> list, Boolean bool, Integer num) {
        this(l, list, bool, num, ByteString.EMPTY);
    }

    public GetCSBRecentMessageRespBody(Long l, List<CSBConversationRecentMessage> list, Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_csb_conversation_version = l;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.csb_biz_id = num;
    }
}
