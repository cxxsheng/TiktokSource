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
public final class MultiAckConversationApplyResponseBody extends Message<MultiAckConversationApplyResponseBody, Builder> {
    public static final ProtoAdapter<MultiAckConversationApplyResponseBody> ADAPTER = new ProtoAdapter_MultiAckConversationApplyResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AckApplyEntryResp#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<AckApplyEntryResp> apply_resp_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String status_msg;

    public static final class ProtoAdapter_MultiAckConversationApplyResponseBody extends ProtoAdapter<MultiAckConversationApplyResponseBody> {
        public ProtoAdapter_MultiAckConversationApplyResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MultiAckConversationApplyResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MultiAckConversationApplyResponseBody redact(MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody) {
            Builder builderNewBuilder = multiAckConversationApplyResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.apply_resp_list, AckApplyEntryResp.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody) {
            return AckApplyEntryResp.ADAPTER.asRepeated().encodedSizeWithTag(1, multiAckConversationApplyResponseBody.apply_resp_list) + ProtoAdapter.INT32.encodedSizeWithTag(2, multiAckConversationApplyResponseBody.status) + ProtoAdapter.STRING.encodedSizeWithTag(3, multiAckConversationApplyResponseBody.status_msg) + multiAckConversationApplyResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MultiAckConversationApplyResponseBody decode(ProtoReader protoReader) {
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
                                builder.status_msg(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.apply_resp_list.add(AckApplyEntryResp.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody) {
            AckApplyEntryResp.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, multiAckConversationApplyResponseBody.apply_resp_list);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, multiAckConversationApplyResponseBody.status);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, multiAckConversationApplyResponseBody.status_msg);
            protoWriter.writeBytes(multiAckConversationApplyResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MultiAckConversationApplyResponseBody, Builder> {
        public List<AckApplyEntryResp> apply_resp_list = Internal.newMutableList();
        public Integer status;
        public String status_msg;

        @Override // com.squareup.wire.Message.Builder
        public MultiAckConversationApplyResponseBody build() {
            return new MultiAckConversationApplyResponseBody(this.apply_resp_list, this.status, this.status_msg, buildUnknownFields());
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder status_msg(String str) {
            this.status_msg = str;
            return this;
        }

        public Builder apply_resp_list(List<AckApplyEntryResp> list) {
            Internal.checkElementsNotNull(list);
            this.apply_resp_list = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.apply_resp_list = Internal.copyOf("apply_resp_list", this.apply_resp_list);
        builder.status = this.status;
        builder.status_msg = this.status_msg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.apply_resp_list.hashCode()) * 37;
            Integer num = this.status;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.status_msg;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.apply_resp_list.isEmpty()) {
            sb.append(", apply_resp_list=");
            sb.append(this.apply_resp_list);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.status_msg != null) {
            sb.append(", status_msg=");
            sb.append(this.status_msg);
        }
        sb.replace(0, 2, "MultiAckConversationApplyResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiAckConversationApplyResponseBody)) {
            return false;
        }
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody = (MultiAckConversationApplyResponseBody) obj;
        if (unknownFields().equals(multiAckConversationApplyResponseBody.unknownFields()) && this.apply_resp_list.equals(multiAckConversationApplyResponseBody.apply_resp_list) && Internal.equals(this.status, multiAckConversationApplyResponseBody.status) && Internal.equals(this.status_msg, multiAckConversationApplyResponseBody.status_msg)) {
            return true;
        }
        return false;
    }

    public MultiAckConversationApplyResponseBody(List<AckApplyEntryResp> list, Integer num, String str) {
        this(list, num, str, ByteString.EMPTY);
    }

    public MultiAckConversationApplyResponseBody(List<AckApplyEntryResp> list, Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.apply_resp_list = Internal.immutableCopyOf("apply_resp_list", list);
        this.status = num;
        this.status_msg = str;
    }
}
