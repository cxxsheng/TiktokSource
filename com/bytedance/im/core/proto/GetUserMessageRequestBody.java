package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetUserMessageRequestBody extends Message<GetUserMessageRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_GAS)
    public final Long cmd_message_chain_v2_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long consult_version;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentConvAndMsgRequestBody#ADAPTER", tag = 18)
    public final GetRecentConvAndMsgRequestBody get_recent_conv_and_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean need_recent_conv_read_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final Long notify_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long read_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long stranger_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long thread_read_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 19)
    public final Long thread_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long version;
    public static final ProtoAdapter<GetUserMessageRequestBody> ADAPTER = new ProtoAdapter_GetUserMessageRequestBody();
    public static final Long DEFAULT_VERSION = 0L;
    public static final Long DEFAULT_CMD_INDEX = 0L;
    public static final Long DEFAULT_STRANGER_VERSION = 0L;
    public static final Long DEFAULT_READ_VERSION = 0L;
    public static final Long DEFAULT_CONSULT_VERSION = 0L;
    public static final Long DEFAULT_NOTIFY_VERSION = 0L;
    public static final Long DEFAULT_THREAD_VERSION = 0L;
    public static final Long DEFAULT_THREAD_READ_VERSION = 0L;
    public static final Boolean DEFAULT_NEED_RECENT_CONV_READ_INFO = Boolean.FALSE;
    public static final Long DEFAULT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;

    public static final class ProtoAdapter_GetUserMessageRequestBody extends ProtoAdapter<GetUserMessageRequestBody> {
        public ProtoAdapter_GetUserMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageRequestBody redact(GetUserMessageRequestBody getUserMessageRequestBody) {
            Builder builderNewBuilder = getUserMessageRequestBody.newBuilder();
            GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody = builderNewBuilder.get_recent_conv_and_msg;
            if (getRecentConvAndMsgRequestBody != null) {
                builderNewBuilder.get_recent_conv_and_msg = GetRecentConvAndMsgRequestBody.ADAPTER.redact(getRecentConvAndMsgRequestBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserMessageRequestBody getUserMessageRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getUserMessageRequestBody.version) + protoAdapter.encodedSizeWithTag(2, getUserMessageRequestBody.cmd_index) + protoAdapter.encodedSizeWithTag(3, getUserMessageRequestBody.stranger_version) + protoAdapter.encodedSizeWithTag(4, getUserMessageRequestBody.read_version) + ProtoAdapter.STRING.encodedSizeWithTag(5, getUserMessageRequestBody.source) + protoAdapter.encodedSizeWithTag(6, getUserMessageRequestBody.consult_version) + protoAdapter.encodedSizeWithTag(17, getUserMessageRequestBody.notify_version) + GetRecentConvAndMsgRequestBody.ADAPTER.encodedSizeWithTag(18, getUserMessageRequestBody.get_recent_conv_and_msg) + protoAdapter.encodedSizeWithTag(19, getUserMessageRequestBody.thread_version) + protoAdapter.encodedSizeWithTag(20, getUserMessageRequestBody.thread_read_version) + ProtoAdapter.BOOL.encodedSizeWithTag(21, getUserMessageRequestBody.need_recent_conv_read_info) + protoAdapter.encodedSizeWithTag(22, getUserMessageRequestBody.cmd_message_chain_v2_index) + getUserMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.cmd_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.stranger_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.read_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.consult_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        default:
                            switch (iNextTag) {
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    builder.notify_version(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 18:
                                    builder.get_recent_conv_and_msg(GetRecentConvAndMsgRequestBody.ADAPTER.decode(protoReader));
                                    break;
                                case 19:
                                    builder.thread_version(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 20:
                                    builder.thread_read_version(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 21:
                                    builder.need_recent_conv_read_info(ProtoAdapter.BOOL.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                    builder.cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetUserMessageRequestBody getUserMessageRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getUserMessageRequestBody.version);
            protoAdapter.encodeWithTag(protoWriter, 2, getUserMessageRequestBody.cmd_index);
            protoAdapter.encodeWithTag(protoWriter, 3, getUserMessageRequestBody.stranger_version);
            protoAdapter.encodeWithTag(protoWriter, 4, getUserMessageRequestBody.read_version);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, getUserMessageRequestBody.source);
            protoAdapter.encodeWithTag(protoWriter, 6, getUserMessageRequestBody.consult_version);
            protoAdapter.encodeWithTag(protoWriter, 17, getUserMessageRequestBody.notify_version);
            GetRecentConvAndMsgRequestBody.ADAPTER.encodeWithTag(protoWriter, 18, getUserMessageRequestBody.get_recent_conv_and_msg);
            protoAdapter.encodeWithTag(protoWriter, 19, getUserMessageRequestBody.thread_version);
            protoAdapter.encodeWithTag(protoWriter, 20, getUserMessageRequestBody.thread_read_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 21, getUserMessageRequestBody.need_recent_conv_read_info);
            protoAdapter.encodeWithTag(protoWriter, 22, getUserMessageRequestBody.cmd_message_chain_v2_index);
            protoWriter.writeBytes(getUserMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserMessageRequestBody, Builder> {
        public Long cmd_index;
        public Long cmd_message_chain_v2_index;
        public Long consult_version;
        public GetRecentConvAndMsgRequestBody get_recent_conv_and_msg;
        public Boolean need_recent_conv_read_info;
        public Long notify_version;
        public Long read_version;
        public String source;
        public Long stranger_version;
        public Long thread_read_version;
        public Long thread_version;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public GetUserMessageRequestBody build() {
            return new GetUserMessageRequestBody(this.version, this.cmd_index, this.stranger_version, this.read_version, this.source, this.consult_version, this.notify_version, this.get_recent_conv_and_msg, this.thread_version, this.thread_read_version, this.need_recent_conv_read_info, this.cmd_message_chain_v2_index, buildUnknownFields());
        }

        public Builder cmd_index(Long l) {
            this.cmd_index = l;
            return this;
        }

        public Builder cmd_message_chain_v2_index(Long l) {
            this.cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder consult_version(Long l) {
            this.consult_version = l;
            return this;
        }

        public Builder get_recent_conv_and_msg(GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody) {
            this.get_recent_conv_and_msg = getRecentConvAndMsgRequestBody;
            return this;
        }

        public Builder need_recent_conv_read_info(Boolean bool) {
            this.need_recent_conv_read_info = bool;
            return this;
        }

        public Builder notify_version(Long l) {
            this.notify_version = l;
            return this;
        }

        public Builder read_version(Long l) {
            this.read_version = l;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder stranger_version(Long l) {
            this.stranger_version = l;
            return this;
        }

        public Builder thread_read_version(Long l) {
            this.thread_read_version = l;
            return this;
        }

        public Builder thread_version(Long l) {
            this.thread_version = l;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.cmd_index = this.cmd_index;
        builder.stranger_version = this.stranger_version;
        builder.read_version = this.read_version;
        builder.source = this.source;
        builder.consult_version = this.consult_version;
        builder.notify_version = this.notify_version;
        builder.get_recent_conv_and_msg = this.get_recent_conv_and_msg;
        builder.thread_version = this.thread_version;
        builder.thread_read_version = this.thread_read_version;
        builder.need_recent_conv_read_info = this.need_recent_conv_read_info;
        builder.cmd_message_chain_v2_index = this.cmd_message_chain_v2_index;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode12 = unknownFields().hashCode() * 37;
            Long l = this.version;
            int iHashCode13 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode12 + iHashCode) * 37;
            Long l2 = this.cmd_index;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l3 = this.stranger_version;
            if (l3 != null) {
                iHashCode3 = l3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l4 = this.read_version;
            if (l4 != null) {
                iHashCode4 = l4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str = this.source;
            if (str != null) {
                iHashCode5 = str.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l5 = this.consult_version;
            if (l5 != null) {
                iHashCode6 = l5.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l6 = this.notify_version;
            if (l6 != null) {
                iHashCode7 = l6.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody = this.get_recent_conv_and_msg;
            if (getRecentConvAndMsgRequestBody != null) {
                iHashCode8 = getRecentConvAndMsgRequestBody.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Long l7 = this.thread_version;
            if (l7 != null) {
                iHashCode9 = l7.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Long l8 = this.thread_read_version;
            if (l8 != null) {
                iHashCode10 = l8.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            Boolean bool = this.need_recent_conv_read_info;
            if (bool != null) {
                iHashCode11 = bool.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i12 = (i11 + iHashCode11) * 37;
            Long l9 = this.cmd_message_chain_v2_index;
            if (l9 != null) {
                iHashCode13 = l9.hashCode();
            }
            int i13 = i12 + iHashCode13;
            this.hashCode = i13;
            return i13;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.cmd_index != null) {
            sb.append(", cmd_index=");
            sb.append(this.cmd_index);
        }
        if (this.stranger_version != null) {
            sb.append(", stranger_version=");
            sb.append(this.stranger_version);
        }
        if (this.read_version != null) {
            sb.append(", read_version=");
            sb.append(this.read_version);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.consult_version != null) {
            sb.append(", consult_version=");
            sb.append(this.consult_version);
        }
        if (this.notify_version != null) {
            sb.append(", notify_version=");
            sb.append(this.notify_version);
        }
        if (this.get_recent_conv_and_msg != null) {
            sb.append(", get_recent_conv_and_msg=");
            sb.append(this.get_recent_conv_and_msg);
        }
        if (this.thread_version != null) {
            sb.append(", thread_version=");
            sb.append(this.thread_version);
        }
        if (this.thread_read_version != null) {
            sb.append(", thread_read_version=");
            sb.append(this.thread_read_version);
        }
        if (this.need_recent_conv_read_info != null) {
            sb.append(", need_recent_conv_read_info=");
            sb.append(this.need_recent_conv_read_info);
        }
        if (this.cmd_message_chain_v2_index != null) {
            sb.append(", cmd_message_chain_v2_index=");
            sb.append(this.cmd_message_chain_v2_index);
        }
        sb.replace(0, 2, "GetUserMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserMessageRequestBody)) {
            return false;
        }
        GetUserMessageRequestBody getUserMessageRequestBody = (GetUserMessageRequestBody) obj;
        if (unknownFields().equals(getUserMessageRequestBody.unknownFields()) && Internal.equals(this.version, getUserMessageRequestBody.version) && Internal.equals(this.cmd_index, getUserMessageRequestBody.cmd_index) && Internal.equals(this.stranger_version, getUserMessageRequestBody.stranger_version) && Internal.equals(this.read_version, getUserMessageRequestBody.read_version) && Internal.equals(this.source, getUserMessageRequestBody.source) && Internal.equals(this.consult_version, getUserMessageRequestBody.consult_version) && Internal.equals(this.notify_version, getUserMessageRequestBody.notify_version) && Internal.equals(this.get_recent_conv_and_msg, getUserMessageRequestBody.get_recent_conv_and_msg) && Internal.equals(this.thread_version, getUserMessageRequestBody.thread_version) && Internal.equals(this.thread_read_version, getUserMessageRequestBody.thread_read_version) && Internal.equals(this.need_recent_conv_read_info, getUserMessageRequestBody.need_recent_conv_read_info) && Internal.equals(this.cmd_message_chain_v2_index, getUserMessageRequestBody.cmd_message_chain_v2_index)) {
            return true;
        }
        return false;
    }

    public GetUserMessageRequestBody(Long l, Long l2, Long l3, Long l4, String str, Long l5, Long l6, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody, Long l7, Long l8, Boolean bool, Long l9) {
        this(l, l2, l3, l4, str, l5, l6, getRecentConvAndMsgRequestBody, l7, l8, bool, l9, ByteString.EMPTY);
    }

    public GetUserMessageRequestBody(Long l, Long l2, Long l3, Long l4, String str, Long l5, Long l6, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody, Long l7, Long l8, Boolean bool, Long l9, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = l;
        this.cmd_index = l2;
        this.stranger_version = l3;
        this.read_version = l4;
        this.source = str;
        this.consult_version = l5;
        this.notify_version = l6;
        this.get_recent_conv_and_msg = getRecentConvAndMsgRequestBody;
        this.thread_version = l7;
        this.thread_read_version = l8;
        this.need_recent_conv_read_info = bool;
        this.cmd_message_chain_v2_index = l9;
    }
}
