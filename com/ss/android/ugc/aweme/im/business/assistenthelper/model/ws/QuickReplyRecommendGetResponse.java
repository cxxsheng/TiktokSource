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
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class QuickReplyRecommendGetResponse extends AndroidMessage<QuickReplyRecommendGetResponse, Builder> {
    public static final ProtoAdapter<QuickReplyRecommendGetResponse> ADAPTER;
    public static final Parcelable.Creator<QuickReplyRecommendGetResponse> CREATOR;
    public static final Integer DEFAULT_STATUS_CODE;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RecommendQuickReply> reply_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long user_id;

    public static final class ProtoAdapter_QuickReplyRecommendGetResponse extends ProtoAdapter<QuickReplyRecommendGetResponse> {
        public ProtoAdapter_QuickReplyRecommendGetResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, QuickReplyRecommendGetResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public QuickReplyRecommendGetResponse redact(QuickReplyRecommendGetResponse quickReplyRecommendGetResponse) {
            Builder builderNewBuilder = quickReplyRecommendGetResponse.newBuilder();
            Internal.redactElements(builderNewBuilder.reply_list, RecommendQuickReply.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(QuickReplyRecommendGetResponse quickReplyRecommendGetResponse) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, quickReplyRecommendGetResponse.status_code) + ProtoAdapter.STRING.encodedSizeWithTag(2, quickReplyRecommendGetResponse.status_msg) + RecommendQuickReply.ADAPTER.asRepeated().encodedSizeWithTag(3, quickReplyRecommendGetResponse.reply_list) + ProtoAdapter.INT64.encodedSizeWithTag(4, quickReplyRecommendGetResponse.user_id) + quickReplyRecommendGetResponse.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public QuickReplyRecommendGetResponse decode(ProtoReader protoReader) {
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
                                    builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.reply_list.add(RecommendQuickReply.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.status_msg(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.status_code(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, QuickReplyRecommendGetResponse quickReplyRecommendGetResponse) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, quickReplyRecommendGetResponse.status_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, quickReplyRecommendGetResponse.status_msg);
            RecommendQuickReply.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, quickReplyRecommendGetResponse.reply_list);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, quickReplyRecommendGetResponse.user_id);
            protoWriter.writeBytes(quickReplyRecommendGetResponse.unknownFields());
        }
    }

    static {
        ProtoAdapter_QuickReplyRecommendGetResponse protoAdapter_QuickReplyRecommendGetResponse = new ProtoAdapter_QuickReplyRecommendGetResponse();
        ADAPTER = protoAdapter_QuickReplyRecommendGetResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_QuickReplyRecommendGetResponse);
        DEFAULT_STATUS_CODE = 0;
        DEFAULT_USER_ID = 0L;
    }

    public static final class Builder extends Message.Builder<QuickReplyRecommendGetResponse, Builder> {
        public List<RecommendQuickReply> reply_list = Internal.newMutableList();
        public Integer status_code;
        public String status_msg;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public QuickReplyRecommendGetResponse build() {
            Integer num = this.status_code;
            if (num != null && this.user_id != null) {
                return new QuickReplyRecommendGetResponse(this.status_code, this.status_msg, this.reply_list, this.user_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "status_code", this.user_id, "user_id");
        }

        public Builder status_code(Integer num) {
            this.status_code = num;
            return this;
        }

        public Builder status_msg(String str) {
            this.status_msg = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder reply_list(List<RecommendQuickReply> list) {
            Internal.checkElementsNotNull(list);
            this.reply_list = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.status_code.hashCode()) * 37;
            String str = this.status_msg;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((iHashCode2 + iHashCode) * 37) + this.reply_list.hashCode()) * 37) + this.user_id.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status_code = this.status_code;
        builder.status_msg = this.status_msg;
        builder.reply_list = Internal.copyOf("reply_list", this.reply_list);
        builder.user_id = this.user_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status_code=");
        sb.append(this.status_code);
        if (this.status_msg != null) {
            sb.append(", status_msg=");
            sb.append(this.status_msg);
        }
        if (!this.reply_list.isEmpty()) {
            sb.append(", reply_list=");
            sb.append(this.reply_list);
        }
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.replace(0, 2, "QuickReplyRecommendGetResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QuickReplyRecommendGetResponse)) {
            return false;
        }
        QuickReplyRecommendGetResponse quickReplyRecommendGetResponse = (QuickReplyRecommendGetResponse) obj;
        if (unknownFields().equals(quickReplyRecommendGetResponse.unknownFields()) && this.status_code.equals(quickReplyRecommendGetResponse.status_code) && Internal.equals(this.status_msg, quickReplyRecommendGetResponse.status_msg) && this.reply_list.equals(quickReplyRecommendGetResponse.reply_list) && this.user_id.equals(quickReplyRecommendGetResponse.user_id)) {
            return true;
        }
        return false;
    }

    public QuickReplyRecommendGetResponse(Integer num, String str, List<RecommendQuickReply> list, Long l) {
        this(num, str, list, l, ByteString.EMPTY);
    }

    public QuickReplyRecommendGetResponse(Integer num, String str, List<RecommendQuickReply> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = num;
        this.status_msg = str;
        this.reply_list = Internal.immutableCopyOf("reply_list", list);
        this.user_id = l;
    }
}
