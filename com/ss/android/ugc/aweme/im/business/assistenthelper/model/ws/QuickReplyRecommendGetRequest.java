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
public final class QuickReplyRecommendGetRequest extends AndroidMessage<QuickReplyRecommendGetRequest, Builder> {
    public static final ProtoAdapter<QuickReplyRecommendGetRequest> ADAPTER;
    public static final Parcelable.Creator<QuickReplyRecommendGetRequest> CREATOR;
    public static final Long DEFAULT_COMMERCE_ID;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long commerce_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String input;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long user_id;

    public static final class ProtoAdapter_QuickReplyRecommendGetRequest extends ProtoAdapter<QuickReplyRecommendGetRequest> {
        public ProtoAdapter_QuickReplyRecommendGetRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, QuickReplyRecommendGetRequest.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public QuickReplyRecommendGetRequest redact(QuickReplyRecommendGetRequest quickReplyRecommendGetRequest) {
            Builder builderNewBuilder = quickReplyRecommendGetRequest.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(QuickReplyRecommendGetRequest quickReplyRecommendGetRequest) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, quickReplyRecommendGetRequest.input);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, quickReplyRecommendGetRequest.user_id) + protoAdapter.encodedSizeWithTag(3, quickReplyRecommendGetRequest.commerce_id) + quickReplyRecommendGetRequest.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public QuickReplyRecommendGetRequest decode(ProtoReader protoReader) {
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
                                builder.commerce_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.input(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, QuickReplyRecommendGetRequest quickReplyRecommendGetRequest) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, quickReplyRecommendGetRequest.input);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, quickReplyRecommendGetRequest.user_id);
            protoAdapter.encodeWithTag(protoWriter, 3, quickReplyRecommendGetRequest.commerce_id);
            protoWriter.writeBytes(quickReplyRecommendGetRequest.unknownFields());
        }
    }

    static {
        ProtoAdapter_QuickReplyRecommendGetRequest protoAdapter_QuickReplyRecommendGetRequest = new ProtoAdapter_QuickReplyRecommendGetRequest();
        ADAPTER = protoAdapter_QuickReplyRecommendGetRequest;
        CREATOR = AndroidMessage.newCreator(protoAdapter_QuickReplyRecommendGetRequest);
        DEFAULT_USER_ID = 0L;
        DEFAULT_COMMERCE_ID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.input = this.input;
        builder.user_id = this.user_id;
        builder.commerce_id = this.commerce_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<QuickReplyRecommendGetRequest, Builder> {
        public Long commerce_id;
        public String input;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public QuickReplyRecommendGetRequest build() {
            String str = this.input;
            if (str != null && this.user_id != null && this.commerce_id != null) {
                return new QuickReplyRecommendGetRequest(this.input, this.user_id, this.commerce_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "input", this.user_id, "user_id", this.commerce_id, "commerce_id");
        }

        public Builder commerce_id(Long l) {
            this.commerce_id = l;
            return this;
        }

        public Builder input(String str) {
            this.input = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.input.hashCode()) * 37) + this.user_id.hashCode()) * 37) + this.commerce_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", input=");
        sb.append(this.input);
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", commerce_id=");
        sb.append(this.commerce_id);
        sb.replace(0, 2, "QuickReplyRecommendGetRequest{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QuickReplyRecommendGetRequest)) {
            return false;
        }
        QuickReplyRecommendGetRequest quickReplyRecommendGetRequest = (QuickReplyRecommendGetRequest) obj;
        if (unknownFields().equals(quickReplyRecommendGetRequest.unknownFields()) && this.input.equals(quickReplyRecommendGetRequest.input) && this.user_id.equals(quickReplyRecommendGetRequest.user_id) && this.commerce_id.equals(quickReplyRecommendGetRequest.commerce_id)) {
            return true;
        }
        return false;
    }

    public QuickReplyRecommendGetRequest(String str, Long l, Long l2) {
        this(str, l, l2, ByteString.EMPTY);
    }

    public QuickReplyRecommendGetRequest(String str, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.input = str;
        this.user_id = l;
        this.commerce_id = l2;
    }
}
