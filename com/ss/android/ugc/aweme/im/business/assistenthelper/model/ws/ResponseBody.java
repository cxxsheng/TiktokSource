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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ResponseBody extends AndroidMessage<ResponseBody, Builder> {
    public static final ProtoAdapter<ResponseBody> ADAPTER;
    public static final Parcelable.Creator<ResponseBody> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.ManipulateAssistantMsgResponse#ADAPTER", tag = 1)
    public final ManipulateAssistantMsgResponse manipulate_assistant_msg_response;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.PushAssistantMsgResponse#ADAPTER", tag = 3)
    public final PushAssistantMsgResponse push_assistant_msg_response;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.QuickReplyRecommendGetResponse#ADAPTER", tag = 2)
    public final QuickReplyRecommendGetResponse quick_reply_recommend_get_response;

    public static final class ProtoAdapter_ResponseBody extends ProtoAdapter<ResponseBody> {
        public ProtoAdapter_ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ResponseBody responseBody) {
            return ManipulateAssistantMsgResponse.ADAPTER.encodedSizeWithTag(1, responseBody.manipulate_assistant_msg_response) + QuickReplyRecommendGetResponse.ADAPTER.encodedSizeWithTag(2, responseBody.quick_reply_recommend_get_response) + PushAssistantMsgResponse.ADAPTER.encodedSizeWithTag(3, responseBody.push_assistant_msg_response) + responseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ResponseBody redact(ResponseBody responseBody) {
            Builder builderNewBuilder = responseBody.newBuilder();
            ManipulateAssistantMsgResponse manipulateAssistantMsgResponse = builderNewBuilder.manipulate_assistant_msg_response;
            if (manipulateAssistantMsgResponse != null) {
                builderNewBuilder.manipulate_assistant_msg_response = ManipulateAssistantMsgResponse.ADAPTER.redact(manipulateAssistantMsgResponse);
            }
            QuickReplyRecommendGetResponse quickReplyRecommendGetResponse = builderNewBuilder.quick_reply_recommend_get_response;
            if (quickReplyRecommendGetResponse != null) {
                builderNewBuilder.quick_reply_recommend_get_response = QuickReplyRecommendGetResponse.ADAPTER.redact(quickReplyRecommendGetResponse);
            }
            PushAssistantMsgResponse pushAssistantMsgResponse = builderNewBuilder.push_assistant_msg_response;
            if (pushAssistantMsgResponse != null) {
                builderNewBuilder.push_assistant_msg_response = PushAssistantMsgResponse.ADAPTER.redact(pushAssistantMsgResponse);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ResponseBody decode(ProtoReader protoReader) {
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
                                builder.push_assistant_msg_response(PushAssistantMsgResponse.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.quick_reply_recommend_get_response(QuickReplyRecommendGetResponse.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.manipulate_assistant_msg_response(ManipulateAssistantMsgResponse.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ResponseBody responseBody) {
            ManipulateAssistantMsgResponse.ADAPTER.encodeWithTag(protoWriter, 1, responseBody.manipulate_assistant_msg_response);
            QuickReplyRecommendGetResponse.ADAPTER.encodeWithTag(protoWriter, 2, responseBody.quick_reply_recommend_get_response);
            PushAssistantMsgResponse.ADAPTER.encodeWithTag(protoWriter, 3, responseBody.push_assistant_msg_response);
            protoWriter.writeBytes(responseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ResponseBody, Builder> {
        public ManipulateAssistantMsgResponse manipulate_assistant_msg_response;
        public PushAssistantMsgResponse push_assistant_msg_response;
        public QuickReplyRecommendGetResponse quick_reply_recommend_get_response;

        @Override // com.squareup.wire.Message.Builder
        public ResponseBody build() {
            return new ResponseBody(this.manipulate_assistant_msg_response, this.quick_reply_recommend_get_response, this.push_assistant_msg_response, buildUnknownFields());
        }

        public Builder manipulate_assistant_msg_response(ManipulateAssistantMsgResponse manipulateAssistantMsgResponse) {
            this.manipulate_assistant_msg_response = manipulateAssistantMsgResponse;
            return this;
        }

        public Builder push_assistant_msg_response(PushAssistantMsgResponse pushAssistantMsgResponse) {
            this.push_assistant_msg_response = pushAssistantMsgResponse;
            return this;
        }

        public Builder quick_reply_recommend_get_response(QuickReplyRecommendGetResponse quickReplyRecommendGetResponse) {
            this.quick_reply_recommend_get_response = quickReplyRecommendGetResponse;
            return this;
        }
    }

    static {
        ProtoAdapter_ResponseBody protoAdapter_ResponseBody = new ProtoAdapter_ResponseBody();
        ADAPTER = protoAdapter_ResponseBody;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ResponseBody);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.manipulate_assistant_msg_response = this.manipulate_assistant_msg_response;
        builder.quick_reply_recommend_get_response = this.quick_reply_recommend_get_response;
        builder.push_assistant_msg_response = this.push_assistant_msg_response;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            ManipulateAssistantMsgResponse manipulateAssistantMsgResponse = this.manipulate_assistant_msg_response;
            int iHashCode4 = 0;
            if (manipulateAssistantMsgResponse != null) {
                iHashCode = manipulateAssistantMsgResponse.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            QuickReplyRecommendGetResponse quickReplyRecommendGetResponse = this.quick_reply_recommend_get_response;
            if (quickReplyRecommendGetResponse != null) {
                iHashCode2 = quickReplyRecommendGetResponse.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            PushAssistantMsgResponse pushAssistantMsgResponse = this.push_assistant_msg_response;
            if (pushAssistantMsgResponse != null) {
                iHashCode4 = pushAssistantMsgResponse.hashCode();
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
        if (this.manipulate_assistant_msg_response != null) {
            sb.append(", manipulate_assistant_msg_response=");
            sb.append(this.manipulate_assistant_msg_response);
        }
        if (this.quick_reply_recommend_get_response != null) {
            sb.append(", quick_reply_recommend_get_response=");
            sb.append(this.quick_reply_recommend_get_response);
        }
        if (this.push_assistant_msg_response != null) {
            sb.append(", push_assistant_msg_response=");
            sb.append(this.push_assistant_msg_response);
        }
        sb.replace(0, 2, "ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ResponseBody)) {
            return false;
        }
        ResponseBody responseBody = (ResponseBody) obj;
        if (unknownFields().equals(responseBody.unknownFields()) && Internal.equals(this.manipulate_assistant_msg_response, responseBody.manipulate_assistant_msg_response) && Internal.equals(this.quick_reply_recommend_get_response, responseBody.quick_reply_recommend_get_response) && Internal.equals(this.push_assistant_msg_response, responseBody.push_assistant_msg_response)) {
            return true;
        }
        return false;
    }

    public ResponseBody(ManipulateAssistantMsgResponse manipulateAssistantMsgResponse, QuickReplyRecommendGetResponse quickReplyRecommendGetResponse, PushAssistantMsgResponse pushAssistantMsgResponse) {
        this(manipulateAssistantMsgResponse, quickReplyRecommendGetResponse, pushAssistantMsgResponse, ByteString.EMPTY);
    }

    public ResponseBody(ManipulateAssistantMsgResponse manipulateAssistantMsgResponse, QuickReplyRecommendGetResponse quickReplyRecommendGetResponse, PushAssistantMsgResponse pushAssistantMsgResponse, ByteString byteString) {
        super(ADAPTER, byteString);
        this.manipulate_assistant_msg_response = manipulateAssistantMsgResponse;
        this.quick_reply_recommend_get_response = quickReplyRecommendGetResponse;
        this.push_assistant_msg_response = pushAssistantMsgResponse;
    }
}
