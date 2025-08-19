package com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws;

import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class Request extends AndroidMessage<Request, Builder> {
    public static final ProtoAdapter<Request> ADAPTER;
    public static final Parcelable.Creator<Request> CREATOR;
    public static final CMD DEFAULT_CMD;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.chat.feature.smartassistant.model.ws.CMD#ADAPTER", tag = 1)
    public final CMD cmd;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.ManipulateAssistantMsgRequest#ADAPTER", tag = 2)
    public final ManipulateAssistantMsgRequest manipulate_assistant_msg_request;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.QuickReplyRecommendGetRequest#ADAPTER", tag = 3)
    public final QuickReplyRecommendGetRequest quick_reply_recommend_get_request;

    public static final class ProtoAdapter_Request extends ProtoAdapter<Request> {
        public ProtoAdapter_Request() {
            super(FieldEncoding.LENGTH_DELIMITED, Request.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Request request) {
            return CMD.ADAPTER.encodedSizeWithTag(1, request.cmd) + ManipulateAssistantMsgRequest.ADAPTER.encodedSizeWithTag(2, request.manipulate_assistant_msg_request) + QuickReplyRecommendGetRequest.ADAPTER.encodedSizeWithTag(3, request.quick_reply_recommend_get_request) + request.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Request redact(Request request) {
            Builder builderNewBuilder = request.newBuilder();
            ManipulateAssistantMsgRequest manipulateAssistantMsgRequest = builderNewBuilder.manipulate_assistant_msg_request;
            if (manipulateAssistantMsgRequest != null) {
                builderNewBuilder.manipulate_assistant_msg_request = ManipulateAssistantMsgRequest.ADAPTER.redact(manipulateAssistantMsgRequest);
            }
            QuickReplyRecommendGetRequest quickReplyRecommendGetRequest = builderNewBuilder.quick_reply_recommend_get_request;
            if (quickReplyRecommendGetRequest != null) {
                builderNewBuilder.quick_reply_recommend_get_request = QuickReplyRecommendGetRequest.ADAPTER.redact(quickReplyRecommendGetRequest);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Request decode(ProtoReader protoReader) {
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
                                builder.quick_reply_recommend_get_request(QuickReplyRecommendGetRequest.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.manipulate_assistant_msg_request(ManipulateAssistantMsgRequest.ADAPTER.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.cmd(CMD.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.assistenthelper.mo.ws.req25", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Request request) {
            CMD.ADAPTER.encodeWithTag(protoWriter, 1, request.cmd);
            ManipulateAssistantMsgRequest.ADAPTER.encodeWithTag(protoWriter, 2, request.manipulate_assistant_msg_request);
            QuickReplyRecommendGetRequest.ADAPTER.encodeWithTag(protoWriter, 3, request.quick_reply_recommend_get_request);
            protoWriter.writeBytes(request.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Request, Builder> {
        public CMD cmd;
        public ManipulateAssistantMsgRequest manipulate_assistant_msg_request;
        public QuickReplyRecommendGetRequest quick_reply_recommend_get_request;

        @Override // com.squareup.wire.Message.Builder
        public Request build() {
            return new Request(this.cmd, this.manipulate_assistant_msg_request, this.quick_reply_recommend_get_request, buildUnknownFields());
        }

        public Builder cmd(CMD cmd) {
            this.cmd = cmd;
            return this;
        }

        public Builder manipulate_assistant_msg_request(ManipulateAssistantMsgRequest manipulateAssistantMsgRequest) {
            this.manipulate_assistant_msg_request = manipulateAssistantMsgRequest;
            return this;
        }

        public Builder quick_reply_recommend_get_request(QuickReplyRecommendGetRequest quickReplyRecommendGetRequest) {
            this.quick_reply_recommend_get_request = quickReplyRecommendGetRequest;
            return this;
        }
    }

    static {
        ProtoAdapter_Request protoAdapter_Request = new ProtoAdapter_Request();
        ADAPTER = protoAdapter_Request;
        CREATOR = AndroidMessage.newCreator(protoAdapter_Request);
        DEFAULT_CMD = CMD.ManipulateAssistantMsg;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd = this.cmd;
        builder.manipulate_assistant_msg_request = this.manipulate_assistant_msg_request;
        builder.quick_reply_recommend_get_request = this.quick_reply_recommend_get_request;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            CMD cmd = this.cmd;
            int iHashCode4 = 0;
            if (cmd != null) {
                iHashCode = cmd.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            ManipulateAssistantMsgRequest manipulateAssistantMsgRequest = this.manipulate_assistant_msg_request;
            if (manipulateAssistantMsgRequest != null) {
                iHashCode2 = manipulateAssistantMsgRequest.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            QuickReplyRecommendGetRequest quickReplyRecommendGetRequest = this.quick_reply_recommend_get_request;
            if (quickReplyRecommendGetRequest != null) {
                iHashCode4 = quickReplyRecommendGetRequest.hashCode();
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
        if (this.cmd != null) {
            sb.append(", cmd=");
            sb.append(this.cmd);
        }
        if (this.manipulate_assistant_msg_request != null) {
            sb.append(", manipulate_assistant_msg_request=");
            sb.append(this.manipulate_assistant_msg_request);
        }
        if (this.quick_reply_recommend_get_request != null) {
            sb.append(", quick_reply_recommend_get_request=");
            sb.append(this.quick_reply_recommend_get_request);
        }
        sb.replace(0, 2, "Request{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Request)) {
            return false;
        }
        Request request = (Request) obj;
        if (unknownFields().equals(request.unknownFields()) && Internal.equals(this.cmd, request.cmd) && Internal.equals(this.manipulate_assistant_msg_request, request.manipulate_assistant_msg_request) && Internal.equals(this.quick_reply_recommend_get_request, request.quick_reply_recommend_get_request)) {
            return true;
        }
        return false;
    }

    public Request(CMD cmd, ManipulateAssistantMsgRequest manipulateAssistantMsgRequest, QuickReplyRecommendGetRequest quickReplyRecommendGetRequest) {
        this(cmd, manipulateAssistantMsgRequest, quickReplyRecommendGetRequest, ByteString.EMPTY);
    }

    public Request(CMD cmd, ManipulateAssistantMsgRequest manipulateAssistantMsgRequest, QuickReplyRecommendGetRequest quickReplyRecommendGetRequest, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd = cmd;
        this.manipulate_assistant_msg_request = manipulateAssistantMsgRequest;
        this.quick_reply_recommend_get_request = quickReplyRecommendGetRequest;
    }
}
