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
public final class CheckInBlockListRequestBody extends Message<CheckInBlockListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean block_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String conv_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", tag = 3)
    public final ConversationType conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer customed_conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_to_check;
    public static final ProtoAdapter<CheckInBlockListRequestBody> ADAPTER = new ProtoAdapter_CheckInBlockListRequestBody();
    public static final Long DEFAULT_USER_TO_CHECK = 0L;
    public static final Boolean DEFAULT_BLOCK_TYPE = Boolean.FALSE;
    public static final ConversationType DEFAULT_CONV_TYPE = ConversationType.ONE_TO_ONE_CHAT;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CUSTOMED_CONV_TYPE = 0;

    public static final class ProtoAdapter_CheckInBlockListRequestBody extends ProtoAdapter<CheckInBlockListRequestBody> {
        public ProtoAdapter_CheckInBlockListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckInBlockListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CheckInBlockListRequestBody redact(CheckInBlockListRequestBody checkInBlockListRequestBody) {
            Builder builderNewBuilder = checkInBlockListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CheckInBlockListRequestBody checkInBlockListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, checkInBlockListRequestBody.user_to_check) + ProtoAdapter.BOOL.encodedSizeWithTag(2, checkInBlockListRequestBody.block_type) + ConversationType.ADAPTER.encodedSizeWithTag(3, checkInBlockListRequestBody.conv_type) + protoAdapter.encodedSizeWithTag(4, checkInBlockListRequestBody.conv_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(5, checkInBlockListRequestBody.conv_id) + ProtoAdapter.INT32.encodedSizeWithTag(6, checkInBlockListRequestBody.customed_conv_type) + checkInBlockListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CheckInBlockListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.user_to_check(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.block_type(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            try {
                                builder.conv_type(ConversationType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.che22", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 4:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.conv_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.customed_conv_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CheckInBlockListRequestBody checkInBlockListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, checkInBlockListRequestBody.user_to_check);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, checkInBlockListRequestBody.block_type);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 3, checkInBlockListRequestBody.conv_type);
            protoAdapter.encodeWithTag(protoWriter, 4, checkInBlockListRequestBody.conv_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, checkInBlockListRequestBody.conv_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, checkInBlockListRequestBody.customed_conv_type);
            protoWriter.writeBytes(checkInBlockListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CheckInBlockListRequestBody, Builder> {
        public Boolean block_type;
        public String conv_id;
        public Long conv_short_id;
        public ConversationType conv_type;
        public Integer customed_conv_type;
        public Long user_to_check;

        @Override // com.squareup.wire.Message.Builder
        public CheckInBlockListRequestBody build() {
            return new CheckInBlockListRequestBody(this.user_to_check, this.block_type, this.conv_type, this.conv_short_id, this.conv_id, this.customed_conv_type, buildUnknownFields());
        }

        public Builder block_type(Boolean bool) {
            this.block_type = bool;
            return this;
        }

        public Builder conv_id(String str) {
            this.conv_id = str;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conv_type(ConversationType conversationType) {
            this.conv_type = conversationType;
            return this;
        }

        public Builder customed_conv_type(Integer num) {
            this.customed_conv_type = num;
            return this;
        }

        public Builder user_to_check(Long l) {
            this.user_to_check = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_to_check = this.user_to_check;
        builder.block_type = this.block_type;
        builder.conv_type = this.conv_type;
        builder.conv_short_id = this.conv_short_id;
        builder.conv_id = this.conv_id;
        builder.customed_conv_type = this.customed_conv_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Long l = this.user_to_check;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Boolean bool = this.block_type;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            ConversationType conversationType = this.conv_type;
            if (conversationType != null) {
                iHashCode3 = conversationType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.conv_short_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str = this.conv_id;
            if (str != null) {
                iHashCode5 = str.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num = this.customed_conv_type;
            if (num != null) {
                iHashCode7 = num.hashCode();
            }
            int i7 = i6 + iHashCode7;
            this.hashCode = i7;
            return i7;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.user_to_check != null) {
            sb.append(", user_to_check=");
            sb.append(this.user_to_check);
        }
        if (this.block_type != null) {
            sb.append(", block_type=");
            sb.append(this.block_type);
        }
        if (this.conv_type != null) {
            sb.append(", conv_type=");
            sb.append(this.conv_type);
        }
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conv_id != null) {
            sb.append(", conv_id=");
            sb.append(this.conv_id);
        }
        if (this.customed_conv_type != null) {
            sb.append(", customed_conv_type=");
            sb.append(this.customed_conv_type);
        }
        sb.replace(0, 2, "CheckInBlockListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckInBlockListRequestBody)) {
            return false;
        }
        CheckInBlockListRequestBody checkInBlockListRequestBody = (CheckInBlockListRequestBody) obj;
        if (unknownFields().equals(checkInBlockListRequestBody.unknownFields()) && Internal.equals(this.user_to_check, checkInBlockListRequestBody.user_to_check) && Internal.equals(this.block_type, checkInBlockListRequestBody.block_type) && Internal.equals(this.conv_type, checkInBlockListRequestBody.conv_type) && Internal.equals(this.conv_short_id, checkInBlockListRequestBody.conv_short_id) && Internal.equals(this.conv_id, checkInBlockListRequestBody.conv_id) && Internal.equals(this.customed_conv_type, checkInBlockListRequestBody.customed_conv_type)) {
            return true;
        }
        return false;
    }

    public CheckInBlockListRequestBody(Long l, Boolean bool, ConversationType conversationType, Long l2, String str, Integer num) {
        this(l, bool, conversationType, l2, str, num, ByteString.EMPTY);
    }

    public CheckInBlockListRequestBody(Long l, Boolean bool, ConversationType conversationType, Long l2, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_to_check = l;
        this.block_type = bool;
        this.conv_type = conversationType;
        this.conv_short_id = l2;
        this.conv_id = str;
        this.customed_conv_type = num;
    }
}
