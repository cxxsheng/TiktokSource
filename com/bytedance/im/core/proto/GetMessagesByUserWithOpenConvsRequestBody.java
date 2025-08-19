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
public final class GetMessagesByUserWithOpenConvsRequestBody extends Message<GetMessagesByUserWithOpenConvsRequestBody, Builder> {
    public static final Integer DEFAULT_OPEN_CONV_LIMIT;
    public static final Boolean DEFAULT_OPEN_CONV_REVERSE;
    public static final Long DEFAULT_OPEN_CONV_VERSION;
    public static final Boolean DEFAULT_REVERSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_BRAKE)
    public final Integer open_conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_GAS)
    public final Boolean open_conv_reverse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long open_conv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean reverse;
    public static final ProtoAdapter<GetMessagesByUserWithOpenConvsRequestBody> ADAPTER = new ProtoAdapter_GetMessagesByUserWithOpenConvsRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 50;
    public static final Long DEFAULT_INTERVAL = 0L;
    public static final Integer DEFAULT_NEW_USER = 0;

    public static final class ProtoAdapter_GetMessagesByUserWithOpenConvsRequestBody extends ProtoAdapter<GetMessagesByUserWithOpenConvsRequestBody> {
        public ProtoAdapter_GetMessagesByUserWithOpenConvsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessagesByUserWithOpenConvsRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByUserWithOpenConvsRequestBody redact(GetMessagesByUserWithOpenConvsRequestBody getMessagesByUserWithOpenConvsRequestBody) {
            Builder builderNewBuilder = getMessagesByUserWithOpenConvsRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessagesByUserWithOpenConvsRequestBody getMessagesByUserWithOpenConvsRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getMessagesByUserWithOpenConvsRequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, getMessagesByUserWithOpenConvsRequestBody.limit) + protoAdapter.encodedSizeWithTag(3, getMessagesByUserWithOpenConvsRequestBody.interval) + protoAdapter2.encodedSizeWithTag(4, getMessagesByUserWithOpenConvsRequestBody.new_user);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, getMessagesByUserWithOpenConvsRequestBody.reverse) + protoAdapter.encodedSizeWithTag(21, getMessagesByUserWithOpenConvsRequestBody.open_conv_version) + protoAdapter3.encodedSizeWithTag(22, getMessagesByUserWithOpenConvsRequestBody.open_conv_reverse) + protoAdapter2.encodedSizeWithTag(23, getMessagesByUserWithOpenConvsRequestBody.open_conv_limit) + getMessagesByUserWithOpenConvsRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByUserWithOpenConvsRequestBody decode(ProtoReader protoReader) {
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
                                    } else {
                                        builder.reverse(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.new_user(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.interval(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.limit(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessagesByUserWithOpenConvsRequestBody getMessagesByUserWithOpenConvsRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getMessagesByUserWithOpenConvsRequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, getMessagesByUserWithOpenConvsRequestBody.limit);
            protoAdapter.encodeWithTag(protoWriter, 3, getMessagesByUserWithOpenConvsRequestBody.interval);
            protoAdapter2.encodeWithTag(protoWriter, 4, getMessagesByUserWithOpenConvsRequestBody.new_user);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 5, getMessagesByUserWithOpenConvsRequestBody.reverse);
            protoAdapter.encodeWithTag(protoWriter, 21, getMessagesByUserWithOpenConvsRequestBody.open_conv_version);
            protoAdapter3.encodeWithTag(protoWriter, 22, getMessagesByUserWithOpenConvsRequestBody.open_conv_reverse);
            protoAdapter2.encodeWithTag(protoWriter, 23, getMessagesByUserWithOpenConvsRequestBody.open_conv_limit);
            protoWriter.writeBytes(getMessagesByUserWithOpenConvsRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessagesByUserWithOpenConvsRequestBody, Builder> {
        public Long cursor;
        public Long interval;
        public Integer limit;
        public Integer new_user;
        public Integer open_conv_limit;
        public Boolean open_conv_reverse;
        public Long open_conv_version;
        public Boolean reverse;

        @Override // com.squareup.wire.Message.Builder
        public GetMessagesByUserWithOpenConvsRequestBody build() {
            return new GetMessagesByUserWithOpenConvsRequestBody(this.cursor, this.limit, this.interval, this.new_user, this.reverse, this.open_conv_version, this.open_conv_reverse, this.open_conv_limit, buildUnknownFields());
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder interval(Long l) {
            this.interval = l;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }

        public Builder new_user(Integer num) {
            this.new_user = num;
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

        public Builder reverse(Boolean bool) {
            this.reverse = bool;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_REVERSE = bool;
        DEFAULT_OPEN_CONV_VERSION = 0L;
        DEFAULT_OPEN_CONV_REVERSE = bool;
        DEFAULT_OPEN_CONV_LIMIT = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.interval = this.interval;
        builder.new_user = this.new_user;
        builder.reverse = this.reverse;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode8 = unknownFields().hashCode() * 37;
            Long l = this.cursor;
            int iHashCode9 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.interval;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num2 = this.new_user;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Boolean bool = this.reverse;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l3 = this.open_conv_version;
            if (l3 != null) {
                iHashCode6 = l3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Boolean bool2 = this.open_conv_reverse;
            if (bool2 != null) {
                iHashCode7 = bool2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num3 = this.open_conv_limit;
            if (num3 != null) {
                iHashCode9 = num3.hashCode();
            }
            int i9 = i8 + iHashCode9;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.interval != null) {
            sb.append(", interval=");
            sb.append(this.interval);
        }
        if (this.new_user != null) {
            sb.append(", new_user=");
            sb.append(this.new_user);
        }
        if (this.reverse != null) {
            sb.append(", reverse=");
            sb.append(this.reverse);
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
        sb.replace(0, 2, "GetMessagesByUserWithOpenConvsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessagesByUserWithOpenConvsRequestBody)) {
            return false;
        }
        GetMessagesByUserWithOpenConvsRequestBody getMessagesByUserWithOpenConvsRequestBody = (GetMessagesByUserWithOpenConvsRequestBody) obj;
        if (unknownFields().equals(getMessagesByUserWithOpenConvsRequestBody.unknownFields()) && Internal.equals(this.cursor, getMessagesByUserWithOpenConvsRequestBody.cursor) && Internal.equals(this.limit, getMessagesByUserWithOpenConvsRequestBody.limit) && Internal.equals(this.interval, getMessagesByUserWithOpenConvsRequestBody.interval) && Internal.equals(this.new_user, getMessagesByUserWithOpenConvsRequestBody.new_user) && Internal.equals(this.reverse, getMessagesByUserWithOpenConvsRequestBody.reverse) && Internal.equals(this.open_conv_version, getMessagesByUserWithOpenConvsRequestBody.open_conv_version) && Internal.equals(this.open_conv_reverse, getMessagesByUserWithOpenConvsRequestBody.open_conv_reverse) && Internal.equals(this.open_conv_limit, getMessagesByUserWithOpenConvsRequestBody.open_conv_limit)) {
            return true;
        }
        return false;
    }

    public GetMessagesByUserWithOpenConvsRequestBody(Long l, Integer num, Long l2, Integer num2, Boolean bool, Long l3, Boolean bool2, Integer num3) {
        this(l, num, l2, num2, bool, l3, bool2, num3, ByteString.EMPTY);
    }

    public GetMessagesByUserWithOpenConvsRequestBody(Long l, Integer num, Long l2, Integer num2, Boolean bool, Long l3, Boolean bool2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = num;
        this.interval = l2;
        this.new_user = num2;
        this.reverse = bool;
        this.open_conv_version = l3;
        this.open_conv_reverse = bool2;
        this.open_conv_limit = num3;
    }
}
