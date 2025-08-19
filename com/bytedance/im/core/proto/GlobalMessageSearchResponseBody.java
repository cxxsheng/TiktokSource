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
public final class GlobalMessageSearchResponseBody extends Message<GlobalMessageSearchResponseBody, Builder> {
    public static final ProtoAdapter<GlobalMessageSearchResponseBody> ADAPTER = new ProtoAdapter_GlobalMessageSearchResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationCoreInfo> conv_result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MessageBody> message_result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public final String scroll_id;

    public static final class ProtoAdapter_GlobalMessageSearchResponseBody extends ProtoAdapter<GlobalMessageSearchResponseBody> {
        public ProtoAdapter_GlobalMessageSearchResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GlobalMessageSearchResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GlobalMessageSearchResponseBody redact(GlobalMessageSearchResponseBody globalMessageSearchResponseBody) {
            Builder builderNewBuilder = globalMessageSearchResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conv_result, ConversationCoreInfo.ADAPTER);
            Internal.redactElements(builderNewBuilder.message_result, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GlobalMessageSearchResponseBody globalMessageSearchResponseBody) {
            return ConversationCoreInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, globalMessageSearchResponseBody.conv_result) + MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(2, globalMessageSearchResponseBody.message_result) + ProtoAdapter.BOOL.encodedSizeWithTag(3, globalMessageSearchResponseBody.has_more) + ProtoAdapter.STRING.encodedSizeWithTag(4, globalMessageSearchResponseBody.scroll_id) + globalMessageSearchResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GlobalMessageSearchResponseBody decode(ProtoReader protoReader) {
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
                                    builder.scroll_id(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.message_result.add(MessageBody.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.conv_result.add(ConversationCoreInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GlobalMessageSearchResponseBody globalMessageSearchResponseBody) {
            ConversationCoreInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, globalMessageSearchResponseBody.conv_result);
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, globalMessageSearchResponseBody.message_result);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, globalMessageSearchResponseBody.has_more);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, globalMessageSearchResponseBody.scroll_id);
            protoWriter.writeBytes(globalMessageSearchResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GlobalMessageSearchResponseBody, Builder> {
        public Boolean has_more;
        public String scroll_id;
        public List<ConversationCoreInfo> conv_result = Internal.newMutableList();
        public List<MessageBody> message_result = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GlobalMessageSearchResponseBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.scroll_id != null) {
                return new GlobalMessageSearchResponseBody(this.conv_result, this.message_result, this.has_more, this.scroll_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more", this.scroll_id, "scroll_id");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder scroll_id(String str) {
            this.scroll_id = str;
            return this;
        }

        public Builder conv_result(List<ConversationCoreInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conv_result = list;
            return this;
        }

        public Builder message_result(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.message_result = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.conv_result.hashCode()) * 37) + this.message_result.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.scroll_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_result = Internal.copyOf("conv_result", this.conv_result);
        builder.message_result = Internal.copyOf("message_result", this.message_result);
        builder.has_more = this.has_more;
        builder.scroll_id = this.scroll_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conv_result.isEmpty()) {
            sb.append(", conv_result=");
            sb.append(this.conv_result);
        }
        if (!this.message_result.isEmpty()) {
            sb.append(", message_result=");
            sb.append(this.message_result);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", scroll_id=");
        sb.append(this.scroll_id);
        sb.replace(0, 2, "GlobalMessageSearchResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GlobalMessageSearchResponseBody)) {
            return false;
        }
        GlobalMessageSearchResponseBody globalMessageSearchResponseBody = (GlobalMessageSearchResponseBody) obj;
        if (unknownFields().equals(globalMessageSearchResponseBody.unknownFields()) && this.conv_result.equals(globalMessageSearchResponseBody.conv_result) && this.message_result.equals(globalMessageSearchResponseBody.message_result) && this.has_more.equals(globalMessageSearchResponseBody.has_more) && this.scroll_id.equals(globalMessageSearchResponseBody.scroll_id)) {
            return true;
        }
        return false;
    }

    public GlobalMessageSearchResponseBody(List<ConversationCoreInfo> list, List<MessageBody> list2, Boolean bool, String str) {
        this(list, list2, bool, str, ByteString.EMPTY);
    }

    public GlobalMessageSearchResponseBody(List<ConversationCoreInfo> list, List<MessageBody> list2, Boolean bool, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_result = Internal.immutableCopyOf("conv_result", list);
        this.message_result = Internal.immutableCopyOf("message_result", list2);
        this.has_more = bool;
        this.scroll_id = str;
    }
}
