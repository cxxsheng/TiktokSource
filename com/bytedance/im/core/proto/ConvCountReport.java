package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConvCountReport extends Message<ConvCountReport, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", tag = 3)
    public final ConversationType conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer customed_conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long unread_count;
    public static final ProtoAdapter<ConvCountReport> ADAPTER = new ProtoAdapter_ConvCountReport();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Long DEFAULT_UNREAD_COUNT = 0L;
    public static final ConversationType DEFAULT_CONVERSATION_TYPE = ConversationType.ONE_TO_ONE_CHAT;
    public static final Integer DEFAULT_CUSTOMED_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_ConvCountReport extends ProtoAdapter<ConvCountReport> {
        public ProtoAdapter_ConvCountReport() {
            super(FieldEncoding.LENGTH_DELIMITED, ConvCountReport.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConvCountReport redact(ConvCountReport convCountReport) {
            Builder builderNewBuilder = convCountReport.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConvCountReport convCountReport) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, convCountReport.conv_short_id) + protoAdapter.encodedSizeWithTag(2, convCountReport.unread_count) + ConversationType.ADAPTER.encodedSizeWithTag(3, convCountReport.conversation_type) + ProtoAdapter.INT32.encodedSizeWithTag(4, convCountReport.customed_conversation_type) + convCountReport.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConvCountReport decode(ProtoReader protoReader) {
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
                                    builder.customed_conversation_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                try {
                                    builder.conversation_type(ConversationType.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.con95", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            builder.unread_count(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConvCountReport convCountReport) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, convCountReport.conv_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, convCountReport.unread_count);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 3, convCountReport.conversation_type);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, convCountReport.customed_conversation_type);
            protoWriter.writeBytes(convCountReport.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConvCountReport, Builder> {
        public Long conv_short_id;
        public ConversationType conversation_type;
        public Integer customed_conversation_type;
        public Long unread_count;

        @Override // com.squareup.wire.Message.Builder
        public ConvCountReport build() {
            return new ConvCountReport(this.conv_short_id, this.unread_count, this.conversation_type, this.customed_conversation_type, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_type(ConversationType conversationType) {
            this.conversation_type = conversationType;
            return this;
        }

        public Builder customed_conversation_type(Integer num) {
            this.customed_conversation_type = num;
            return this;
        }

        public Builder unread_count(Long l) {
            this.unread_count = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.unread_count = this.unread_count;
        builder.conversation_type = this.conversation_type;
        builder.customed_conversation_type = this.customed_conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Long l = this.conv_short_id;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l2 = this.unread_count;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            ConversationType conversationType = this.conversation_type;
            if (conversationType != null) {
                iHashCode3 = conversationType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num = this.customed_conversation_type;
            if (num != null) {
                iHashCode5 = num.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.unread_count != null) {
            sb.append(", unread_count=");
            sb.append(this.unread_count);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.customed_conversation_type != null) {
            sb.append(", customed_conversation_type=");
            sb.append(this.customed_conversation_type);
        }
        sb.replace(0, 2, "ConvCountReport{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConvCountReport)) {
            return false;
        }
        ConvCountReport convCountReport = (ConvCountReport) obj;
        if (unknownFields().equals(convCountReport.unknownFields()) && Internal.equals(this.conv_short_id, convCountReport.conv_short_id) && Internal.equals(this.unread_count, convCountReport.unread_count) && Internal.equals(this.conversation_type, convCountReport.conversation_type) && Internal.equals(this.customed_conversation_type, convCountReport.customed_conversation_type)) {
            return true;
        }
        return false;
    }

    public ConvCountReport(Long l, Long l2, ConversationType conversationType, Integer num) {
        this(l, l2, conversationType, num, ByteString.EMPTY);
    }

    public ConvCountReport(Long l, Long l2, ConversationType conversationType, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.unread_count = l2;
        this.conversation_type = conversationType;
        this.customed_conversation_type = num;
    }
}
