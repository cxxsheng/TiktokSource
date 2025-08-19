package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AckApplyEntryResp extends Message<AckApplyEntryResp, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long apply_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationApplyInfo#ADAPTER", tag = 2)
    public final ConversationApplyInfo apply_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;
    public static final ProtoAdapter<AckApplyEntryResp> ADAPTER = new ProtoAdapter_AckApplyEntryResp();
    public static final Long DEFAULT_APPLY_ID = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_AckApplyEntryResp extends ProtoAdapter<AckApplyEntryResp> {
        public ProtoAdapter_AckApplyEntryResp() {
            super(FieldEncoding.LENGTH_DELIMITED, AckApplyEntryResp.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AckApplyEntryResp redact(AckApplyEntryResp ackApplyEntryResp) {
            Builder builderNewBuilder = ackApplyEntryResp.newBuilder();
            ConversationApplyInfo conversationApplyInfo = builderNewBuilder.apply_info;
            if (conversationApplyInfo != null) {
                builderNewBuilder.apply_info = ConversationApplyInfo.ADAPTER.redact(conversationApplyInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AckApplyEntryResp ackApplyEntryResp) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, ackApplyEntryResp.apply_id) + ConversationApplyInfo.ADAPTER.encodedSizeWithTag(2, ackApplyEntryResp.apply_info) + ProtoAdapter.INT32.encodedSizeWithTag(3, ackApplyEntryResp.status) + protoAdapter.encodedSizeWithTag(4, ackApplyEntryResp.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(5, ackApplyEntryResp.check_message) + ackApplyEntryResp.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AckApplyEntryResp decode(ProtoReader protoReader) {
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
                                        builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.apply_info(ConversationApplyInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.apply_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AckApplyEntryResp ackApplyEntryResp) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, ackApplyEntryResp.apply_id);
            ConversationApplyInfo.ADAPTER.encodeWithTag(protoWriter, 2, ackApplyEntryResp.apply_info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, ackApplyEntryResp.status);
            protoAdapter.encodeWithTag(protoWriter, 4, ackApplyEntryResp.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, ackApplyEntryResp.check_message);
            protoWriter.writeBytes(ackApplyEntryResp.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AckApplyEntryResp, Builder> {
        public Long apply_id;
        public ConversationApplyInfo apply_info;
        public Long check_code;
        public String check_message;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public AckApplyEntryResp build() {
            return new AckApplyEntryResp(this.apply_id, this.apply_info, this.status, this.check_code, this.check_message, buildUnknownFields());
        }

        public Builder apply_id(Long l) {
            this.apply_id = l;
            return this;
        }

        public Builder apply_info(ConversationApplyInfo conversationApplyInfo) {
            this.apply_info = conversationApplyInfo;
            return this;
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.apply_id = this.apply_id;
        builder.apply_info = this.apply_info;
        builder.status = this.status;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Long l = this.apply_id;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            ConversationApplyInfo conversationApplyInfo = this.apply_info;
            if (conversationApplyInfo != null) {
                iHashCode2 = conversationApplyInfo.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.check_code;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode6 = str.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.apply_id != null) {
            sb.append(", apply_id=");
            sb.append(this.apply_id);
        }
        if (this.apply_info != null) {
            sb.append(", apply_info=");
            sb.append(this.apply_info);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        sb.replace(0, 2, "AckApplyEntryResp{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AckApplyEntryResp)) {
            return false;
        }
        AckApplyEntryResp ackApplyEntryResp = (AckApplyEntryResp) obj;
        if (unknownFields().equals(ackApplyEntryResp.unknownFields()) && Internal.equals(this.apply_id, ackApplyEntryResp.apply_id) && Internal.equals(this.apply_info, ackApplyEntryResp.apply_info) && Internal.equals(this.status, ackApplyEntryResp.status) && Internal.equals(this.check_code, ackApplyEntryResp.check_code) && Internal.equals(this.check_message, ackApplyEntryResp.check_message)) {
            return true;
        }
        return false;
    }

    public AckApplyEntryResp(Long l, ConversationApplyInfo conversationApplyInfo, Integer num, Long l2, String str) {
        this(l, conversationApplyInfo, num, l2, str, ByteString.EMPTY);
    }

    public AckApplyEntryResp(Long l, ConversationApplyInfo conversationApplyInfo, Integer num, Long l2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.apply_id = l;
        this.apply_info = conversationApplyInfo;
        this.status = num;
        this.check_code = l2;
        this.check_message = str;
    }
}
