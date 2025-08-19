package com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PushAssistantMsgResponse extends AndroidMessage<PushAssistantMsgResponse, Builder> {
    public static final ProtoAdapter<PushAssistantMsgResponse> ADAPTER;
    public static final Parcelable.Creator<PushAssistantMsgResponse> CREATOR;
    public static final Long DEFAULT_COMMERCE_ID;
    public static final Long DEFAULT_CONVERSATION_ID;
    public static final Long DEFAULT_MESSAGE_TYPE;
    public static final Long DEFAULT_RECOMMEND_ID;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long commerce_id;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SuggestMsg> contents;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 6)
    public final Long recommend_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long user_id;

    public static final class ProtoAdapter_PushAssistantMsgResponse extends ProtoAdapter<PushAssistantMsgResponse> {
        public ProtoAdapter_PushAssistantMsgResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, PushAssistantMsgResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PushAssistantMsgResponse redact(PushAssistantMsgResponse pushAssistantMsgResponse) {
            Builder builderNewBuilder = pushAssistantMsgResponse.newBuilder();
            Internal.redactElements(builderNewBuilder.contents, SuggestMsg.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PushAssistantMsgResponse pushAssistantMsgResponse) {
            int iEncodedSizeWithTag = SuggestMsg.ADAPTER.asRepeated().encodedSizeWithTag(1, pushAssistantMsgResponse.contents);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, pushAssistantMsgResponse.user_id) + protoAdapter.encodedSizeWithTag(3, pushAssistantMsgResponse.commerce_id) + protoAdapter.encodedSizeWithTag(4, pushAssistantMsgResponse.message_type) + protoAdapter.encodedSizeWithTag(5, pushAssistantMsgResponse.conversation_id) + protoAdapter.encodedSizeWithTag(6, pushAssistantMsgResponse.recommend_id) + pushAssistantMsgResponse.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PushAssistantMsgResponse decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.contents.add(SuggestMsg.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.commerce_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.message_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.recommend_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PushAssistantMsgResponse pushAssistantMsgResponse) {
            SuggestMsg.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, pushAssistantMsgResponse.contents);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, pushAssistantMsgResponse.user_id);
            protoAdapter.encodeWithTag(protoWriter, 3, pushAssistantMsgResponse.commerce_id);
            protoAdapter.encodeWithTag(protoWriter, 4, pushAssistantMsgResponse.message_type);
            protoAdapter.encodeWithTag(protoWriter, 5, pushAssistantMsgResponse.conversation_id);
            protoAdapter.encodeWithTag(protoWriter, 6, pushAssistantMsgResponse.recommend_id);
            protoWriter.writeBytes(pushAssistantMsgResponse.unknownFields());
        }
    }

    static {
        ProtoAdapter_PushAssistantMsgResponse protoAdapter_PushAssistantMsgResponse = new ProtoAdapter_PushAssistantMsgResponse();
        ADAPTER = protoAdapter_PushAssistantMsgResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_PushAssistantMsgResponse);
        DEFAULT_USER_ID = 0L;
        DEFAULT_COMMERCE_ID = 0L;
        DEFAULT_MESSAGE_TYPE = 0L;
        DEFAULT_CONVERSATION_ID = 0L;
        DEFAULT_RECOMMEND_ID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.contents = Internal.copyOf("contents", this.contents);
        builder.user_id = this.user_id;
        builder.commerce_id = this.commerce_id;
        builder.message_type = this.message_type;
        builder.conversation_id = this.conversation_id;
        builder.recommend_id = this.recommend_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<PushAssistantMsgResponse, Builder> {
        public Long commerce_id;
        public List<SuggestMsg> contents = Internal.newMutableList();
        public Long conversation_id;
        public Long message_type;
        public Long recommend_id;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public PushAssistantMsgResponse build() {
            Long l = this.user_id;
            if (l != null && this.commerce_id != null && this.message_type != null && this.conversation_id != null && this.recommend_id != null) {
                return new PushAssistantMsgResponse(this.contents, this.user_id, this.commerce_id, this.message_type, this.conversation_id, this.recommend_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id", this.commerce_id, "commerce_id", this.message_type, PushMessageHelper.MESSAGE_TYPE, this.conversation_id, "conversation_id", this.recommend_id, "recommend_id");
        }

        public Builder commerce_id(Long l) {
            this.commerce_id = l;
            return this;
        }

        public Builder conversation_id(Long l) {
            this.conversation_id = l;
            return this;
        }

        public Builder message_type(Long l) {
            this.message_type = l;
            return this;
        }

        public Builder recommend_id(Long l) {
            this.recommend_id = l;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder contents(List<SuggestMsg> list) {
            Internal.checkElementsNotNull(list);
            this.contents = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((((unknownFields().hashCode() * 37) + this.contents.hashCode()) * 37) + this.user_id.hashCode()) * 37) + this.commerce_id.hashCode()) * 37) + this.message_type.hashCode()) * 37) + this.conversation_id.hashCode()) * 37) + this.recommend_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.contents.isEmpty()) {
            sb.append(", contents=");
            sb.append(this.contents);
        }
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", commerce_id=");
        sb.append(this.commerce_id);
        sb.append(", message_type=");
        sb.append(this.message_type);
        sb.append(", conversation_id=");
        sb.append(this.conversation_id);
        sb.append(", recommend_id=");
        sb.append(this.recommend_id);
        sb.replace(0, 2, "PushAssistantMsgResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PushAssistantMsgResponse)) {
            return false;
        }
        PushAssistantMsgResponse pushAssistantMsgResponse = (PushAssistantMsgResponse) obj;
        if (unknownFields().equals(pushAssistantMsgResponse.unknownFields()) && this.contents.equals(pushAssistantMsgResponse.contents) && this.user_id.equals(pushAssistantMsgResponse.user_id) && this.commerce_id.equals(pushAssistantMsgResponse.commerce_id) && this.message_type.equals(pushAssistantMsgResponse.message_type) && this.conversation_id.equals(pushAssistantMsgResponse.conversation_id) && this.recommend_id.equals(pushAssistantMsgResponse.recommend_id)) {
            return true;
        }
        return false;
    }

    public PushAssistantMsgResponse(List<SuggestMsg> list, Long l, Long l2, Long l3, Long l4, Long l5) {
        this(list, l, l2, l3, l4, l5, ByteString.EMPTY);
    }

    public PushAssistantMsgResponse(List<SuggestMsg> list, Long l, Long l2, Long l3, Long l4, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.contents = Internal.immutableCopyOf("contents", list);
        this.user_id = l;
        this.commerce_id = l2;
        this.message_type = l3;
        this.conversation_id = l4;
        this.recommend_id = l5;
    }
}
