package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetUserMessageWithOpenConvsRequestBody extends Message<GetUserMessageWithOpenConvsRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long consult_version;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentConvAndMsgRequestBody#ADAPTER", tag = 18)
    public final GetRecentConvAndMsgRequestBody get_recent_conv_and_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final Long notify_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_BRAKE)
    public final Integer open_conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_GAS)
    public final Boolean open_conv_reverse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long open_conv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long read_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long stranger_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long version;
    public static final ProtoAdapter<GetUserMessageWithOpenConvsRequestBody> ADAPTER = new ProtoAdapter_GetUserMessageWithOpenConvsRequestBody();
    public static final Long DEFAULT_VERSION = 0L;
    public static final Long DEFAULT_CMD_INDEX = 0L;
    public static final Long DEFAULT_STRANGER_VERSION = 0L;
    public static final Long DEFAULT_READ_VERSION = 0L;
    public static final Long DEFAULT_CONSULT_VERSION = 0L;
    public static final Long DEFAULT_NOTIFY_VERSION = 0L;
    public static final Long DEFAULT_OPEN_CONV_VERSION = 0L;
    public static final Boolean DEFAULT_OPEN_CONV_REVERSE = Boolean.FALSE;
    public static final Integer DEFAULT_OPEN_CONV_LIMIT = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);

    public static final class ProtoAdapter_GetUserMessageWithOpenConvsRequestBody extends ProtoAdapter<GetUserMessageWithOpenConvsRequestBody> {
        public ProtoAdapter_GetUserMessageWithOpenConvsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserMessageWithOpenConvsRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageWithOpenConvsRequestBody redact(GetUserMessageWithOpenConvsRequestBody getUserMessageWithOpenConvsRequestBody) {
            Builder builderNewBuilder = getUserMessageWithOpenConvsRequestBody.newBuilder();
            GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody = builderNewBuilder.get_recent_conv_and_msg;
            if (getRecentConvAndMsgRequestBody != null) {
                builderNewBuilder.get_recent_conv_and_msg = GetRecentConvAndMsgRequestBody.ADAPTER.redact(getRecentConvAndMsgRequestBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserMessageWithOpenConvsRequestBody getUserMessageWithOpenConvsRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getUserMessageWithOpenConvsRequestBody.version) + protoAdapter.encodedSizeWithTag(2, getUserMessageWithOpenConvsRequestBody.cmd_index) + protoAdapter.encodedSizeWithTag(3, getUserMessageWithOpenConvsRequestBody.stranger_version) + protoAdapter.encodedSizeWithTag(4, getUserMessageWithOpenConvsRequestBody.read_version) + ProtoAdapter.STRING.encodedSizeWithTag(5, getUserMessageWithOpenConvsRequestBody.source) + protoAdapter.encodedSizeWithTag(6, getUserMessageWithOpenConvsRequestBody.consult_version) + protoAdapter.encodedSizeWithTag(17, getUserMessageWithOpenConvsRequestBody.notify_version) + GetRecentConvAndMsgRequestBody.ADAPTER.encodedSizeWithTag(18, getUserMessageWithOpenConvsRequestBody.get_recent_conv_and_msg) + protoAdapter.encodedSizeWithTag(21, getUserMessageWithOpenConvsRequestBody.open_conv_version) + ProtoAdapter.BOOL.encodedSizeWithTag(22, getUserMessageWithOpenConvsRequestBody.open_conv_reverse) + ProtoAdapter.INT32.encodedSizeWithTag(23, getUserMessageWithOpenConvsRequestBody.open_conv_limit) + getUserMessageWithOpenConvsRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageWithOpenConvsRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 17) {
                        if (iNextTag != 18) {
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
                                        case 21:
                                            builder.open_conv_version(ProtoAdapter.INT64.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GAS /* 22 */:
                                            builder.open_conv_reverse(ProtoAdapter.BOOL.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                            builder.open_conv_limit(ProtoAdapter.INT32.decode(protoReader));
                                            break;
                                        default:
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            break;
                                    }
                            }
                        } else {
                            builder.get_recent_conv_and_msg(GetRecentConvAndMsgRequestBody.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.notify_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetUserMessageWithOpenConvsRequestBody getUserMessageWithOpenConvsRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getUserMessageWithOpenConvsRequestBody.version);
            protoAdapter.encodeWithTag(protoWriter, 2, getUserMessageWithOpenConvsRequestBody.cmd_index);
            protoAdapter.encodeWithTag(protoWriter, 3, getUserMessageWithOpenConvsRequestBody.stranger_version);
            protoAdapter.encodeWithTag(protoWriter, 4, getUserMessageWithOpenConvsRequestBody.read_version);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, getUserMessageWithOpenConvsRequestBody.source);
            protoAdapter.encodeWithTag(protoWriter, 6, getUserMessageWithOpenConvsRequestBody.consult_version);
            protoAdapter.encodeWithTag(protoWriter, 17, getUserMessageWithOpenConvsRequestBody.notify_version);
            GetRecentConvAndMsgRequestBody.ADAPTER.encodeWithTag(protoWriter, 18, getUserMessageWithOpenConvsRequestBody.get_recent_conv_and_msg);
            protoAdapter.encodeWithTag(protoWriter, 21, getUserMessageWithOpenConvsRequestBody.open_conv_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 22, getUserMessageWithOpenConvsRequestBody.open_conv_reverse);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 23, getUserMessageWithOpenConvsRequestBody.open_conv_limit);
            protoWriter.writeBytes(getUserMessageWithOpenConvsRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserMessageWithOpenConvsRequestBody, Builder> {
        public Long cmd_index;
        public Long consult_version;
        public GetRecentConvAndMsgRequestBody get_recent_conv_and_msg;
        public Long notify_version;
        public Integer open_conv_limit;
        public Boolean open_conv_reverse;
        public Long open_conv_version;
        public Long read_version;
        public String source;
        public Long stranger_version;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public GetUserMessageWithOpenConvsRequestBody build() {
            return new GetUserMessageWithOpenConvsRequestBody(this.version, this.cmd_index, this.stranger_version, this.read_version, this.source, this.consult_version, this.notify_version, this.get_recent_conv_and_msg, this.open_conv_version, this.open_conv_reverse, this.open_conv_limit, buildUnknownFields());
        }

        public Builder cmd_index(Long l) {
            this.cmd_index = l;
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

        public Builder notify_version(Long l) {
            this.notify_version = l;
            return this;
        }

        public Builder open_conv_limit(Integer num) {
            this.open_conv_limit = num;
            return this;
        }

        public Builder open_conv_reverse(Boolean bool) {
            this.open_conv_reverse = bool;
            return this;
        }

        public Builder open_conv_version(Long l) {
            this.open_conv_version = l;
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
        builder.open_conv_version = this.open_conv_version;
        builder.open_conv_reverse = this.open_conv_reverse;
        builder.open_conv_limit = this.open_conv_limit;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode11 = unknownFields().hashCode() * 37;
            Long l = this.version;
            int iHashCode12 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode11 + iHashCode) * 37;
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
            Long l7 = this.open_conv_version;
            if (l7 != null) {
                iHashCode9 = l7.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Boolean bool = this.open_conv_reverse;
            if (bool != null) {
                iHashCode10 = bool.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            Integer num = this.open_conv_limit;
            if (num != null) {
                iHashCode12 = num.hashCode();
            }
            int i12 = i11 + iHashCode12;
            this.hashCode = i12;
            return i12;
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
        if (this.open_conv_version != null) {
            sb.append(", open_conv_version=");
            sb.append(this.open_conv_version);
        }
        if (this.open_conv_reverse != null) {
            sb.append(", open_conv_reverse=");
            sb.append(this.open_conv_reverse);
        }
        if (this.open_conv_limit != null) {
            sb.append(", open_conv_limit=");
            sb.append(this.open_conv_limit);
        }
        sb.replace(0, 2, "GetUserMessageWithOpenConvsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserMessageWithOpenConvsRequestBody)) {
            return false;
        }
        GetUserMessageWithOpenConvsRequestBody getUserMessageWithOpenConvsRequestBody = (GetUserMessageWithOpenConvsRequestBody) obj;
        if (unknownFields().equals(getUserMessageWithOpenConvsRequestBody.unknownFields()) && Internal.equals(this.version, getUserMessageWithOpenConvsRequestBody.version) && Internal.equals(this.cmd_index, getUserMessageWithOpenConvsRequestBody.cmd_index) && Internal.equals(this.stranger_version, getUserMessageWithOpenConvsRequestBody.stranger_version) && Internal.equals(this.read_version, getUserMessageWithOpenConvsRequestBody.read_version) && Internal.equals(this.source, getUserMessageWithOpenConvsRequestBody.source) && Internal.equals(this.consult_version, getUserMessageWithOpenConvsRequestBody.consult_version) && Internal.equals(this.notify_version, getUserMessageWithOpenConvsRequestBody.notify_version) && Internal.equals(this.get_recent_conv_and_msg, getUserMessageWithOpenConvsRequestBody.get_recent_conv_and_msg) && Internal.equals(this.open_conv_version, getUserMessageWithOpenConvsRequestBody.open_conv_version) && Internal.equals(this.open_conv_reverse, getUserMessageWithOpenConvsRequestBody.open_conv_reverse) && Internal.equals(this.open_conv_limit, getUserMessageWithOpenConvsRequestBody.open_conv_limit)) {
            return true;
        }
        return false;
    }

    public GetUserMessageWithOpenConvsRequestBody(Long l, Long l2, Long l3, Long l4, String str, Long l5, Long l6, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody, Long l7, Boolean bool, Integer num) {
        this(l, l2, l3, l4, str, l5, l6, getRecentConvAndMsgRequestBody, l7, bool, num, ByteString.EMPTY);
    }

    public GetUserMessageWithOpenConvsRequestBody(Long l, Long l2, Long l3, Long l4, String str, Long l5, Long l6, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody, Long l7, Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = l;
        this.cmd_index = l2;
        this.stranger_version = l3;
        this.read_version = l4;
        this.source = str;
        this.consult_version = l5;
        this.notify_version = l6;
        this.get_recent_conv_and_msg = getRecentConvAndMsgRequestBody;
        this.open_conv_version = l7;
        this.open_conv_reverse = bool;
        this.open_conv_limit = num;
    }
}
