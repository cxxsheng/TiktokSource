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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ManipulateAssistantMsgRequest extends AndroidMessage<ManipulateAssistantMsgRequest, Builder> {
    public static final ProtoAdapter<ManipulateAssistantMsgRequest> ADAPTER;
    public static final Parcelable.Creator<ManipulateAssistantMsgRequest> CREATOR;
    public static final Long DEFAULT_COMMERCE_ID;
    public static final Long DEFAULT_RECOMMEND_ID;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long commerce_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String message_type;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final SuggestMsg msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long recommend_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long user_id;

    public static final class ProtoAdapter_ManipulateAssistantMsgRequest extends ProtoAdapter<ManipulateAssistantMsgRequest> {
        public ProtoAdapter_ManipulateAssistantMsgRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, ManipulateAssistantMsgRequest.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ManipulateAssistantMsgRequest redact(ManipulateAssistantMsgRequest manipulateAssistantMsgRequest) {
            Builder builderNewBuilder = manipulateAssistantMsgRequest.newBuilder();
            builderNewBuilder.msg = SuggestMsg.ADAPTER.redact(builderNewBuilder.msg);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ManipulateAssistantMsgRequest manipulateAssistantMsgRequest) {
            int iEncodedSizeWithTag = SuggestMsg.ADAPTER.encodedSizeWithTag(1, manipulateAssistantMsgRequest.msg) + ProtoAdapter.STRING.encodedSizeWithTag(2, manipulateAssistantMsgRequest.message_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, manipulateAssistantMsgRequest.user_id) + protoAdapter.encodedSizeWithTag(4, manipulateAssistantMsgRequest.commerce_id) + protoAdapter.encodedSizeWithTag(5, manipulateAssistantMsgRequest.recommend_id) + manipulateAssistantMsgRequest.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ManipulateAssistantMsgRequest decode(ProtoReader protoReader) {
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
                                        builder.recommend_id(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.commerce_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.message_type(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.msg(SuggestMsg.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ManipulateAssistantMsgRequest manipulateAssistantMsgRequest) {
            SuggestMsg.ADAPTER.encodeWithTag(protoWriter, 1, manipulateAssistantMsgRequest.msg);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, manipulateAssistantMsgRequest.message_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, manipulateAssistantMsgRequest.user_id);
            protoAdapter.encodeWithTag(protoWriter, 4, manipulateAssistantMsgRequest.commerce_id);
            protoAdapter.encodeWithTag(protoWriter, 5, manipulateAssistantMsgRequest.recommend_id);
            protoWriter.writeBytes(manipulateAssistantMsgRequest.unknownFields());
        }
    }

    static {
        ProtoAdapter_ManipulateAssistantMsgRequest protoAdapter_ManipulateAssistantMsgRequest = new ProtoAdapter_ManipulateAssistantMsgRequest();
        ADAPTER = protoAdapter_ManipulateAssistantMsgRequest;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ManipulateAssistantMsgRequest);
        DEFAULT_USER_ID = 0L;
        DEFAULT_COMMERCE_ID = 0L;
        DEFAULT_RECOMMEND_ID = 0L;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((unknownFields().hashCode() * 37) + this.msg.hashCode()) * 37) + this.message_type.hashCode()) * 37) + this.user_id.hashCode()) * 37) + this.commerce_id.hashCode()) * 37) + this.recommend_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.msg = this.msg;
        builder.message_type = this.message_type;
        builder.user_id = this.user_id;
        builder.commerce_id = this.commerce_id;
        builder.recommend_id = this.recommend_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ManipulateAssistantMsgRequest, Builder> {
        public Long commerce_id;
        public String message_type;
        public SuggestMsg msg;
        public Long recommend_id;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ManipulateAssistantMsgRequest build() {
            SuggestMsg suggestMsg = this.msg;
            if (suggestMsg != null && this.message_type != null && this.user_id != null && this.commerce_id != null && this.recommend_id != null) {
                return new ManipulateAssistantMsgRequest(this.msg, this.message_type, this.user_id, this.commerce_id, this.recommend_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(suggestMsg, "msg", this.message_type, PushMessageHelper.MESSAGE_TYPE, this.user_id, "user_id", this.commerce_id, "commerce_id", this.recommend_id, "recommend_id");
        }

        public Builder commerce_id(Long l) {
            this.commerce_id = l;
            return this;
        }

        public Builder message_type(String str) {
            this.message_type = str;
            return this;
        }

        public Builder msg(SuggestMsg suggestMsg) {
            this.msg = suggestMsg;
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
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", message_type=");
        sb.append(this.message_type);
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", commerce_id=");
        sb.append(this.commerce_id);
        sb.append(", recommend_id=");
        sb.append(this.recommend_id);
        sb.replace(0, 2, "ManipulateAssistantMsgRequest{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ManipulateAssistantMsgRequest)) {
            return false;
        }
        ManipulateAssistantMsgRequest manipulateAssistantMsgRequest = (ManipulateAssistantMsgRequest) obj;
        if (unknownFields().equals(manipulateAssistantMsgRequest.unknownFields()) && this.msg.equals(manipulateAssistantMsgRequest.msg) && this.message_type.equals(manipulateAssistantMsgRequest.message_type) && this.user_id.equals(manipulateAssistantMsgRequest.user_id) && this.commerce_id.equals(manipulateAssistantMsgRequest.commerce_id) && this.recommend_id.equals(manipulateAssistantMsgRequest.recommend_id)) {
            return true;
        }
        return false;
    }

    public ManipulateAssistantMsgRequest(SuggestMsg suggestMsg, String str, Long l, Long l2, Long l3) {
        this(suggestMsg, str, l, l2, l3, ByteString.EMPTY);
    }

    public ManipulateAssistantMsgRequest(SuggestMsg suggestMsg, String str, Long l, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.msg = suggestMsg;
        this.message_type = str;
        this.user_id = l;
        this.commerce_id = l2;
        this.recommend_id = l3;
    }
}
