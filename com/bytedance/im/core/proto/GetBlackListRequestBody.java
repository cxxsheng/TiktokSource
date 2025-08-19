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
public final class GetBlackListRequestBody extends Message<GetBlackListRequestBody, Builder> {
    public static final MessageDirection DEFAULT_DIRECTION;
    public static final Boolean DEFAULT_GET_TOTAL_COUNT;
    public static final Boolean DEFAULT_WITH_USER_PROFILE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageDirection#ADAPTER", tag = 4)
    public final MessageDirection direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean get_total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean with_user_profile;
    public static final ProtoAdapter<GetBlackListRequestBody> ADAPTER = new ProtoAdapter_GetBlackListRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;

    public static final class ProtoAdapter_GetBlackListRequestBody extends ProtoAdapter<GetBlackListRequestBody> {
        public ProtoAdapter_GetBlackListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetBlackListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetBlackListRequestBody redact(GetBlackListRequestBody getBlackListRequestBody) {
            Builder builderNewBuilder = getBlackListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetBlackListRequestBody getBlackListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getBlackListRequestBody.cursor) + protoAdapter.encodedSizeWithTag(2, getBlackListRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, getBlackListRequestBody.get_total_count) + MessageDirection.ADAPTER.encodedSizeWithTag(4, getBlackListRequestBody.direction) + protoAdapter2.encodedSizeWithTag(5, getBlackListRequestBody.with_user_profile) + getBlackListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetBlackListRequestBody decode(ProtoReader protoReader) {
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
                                        builder.with_user_profile(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    try {
                                        builder.direction(MessageDirection.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get95", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    }
                                }
                            } else {
                                builder.get_total_count(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetBlackListRequestBody getBlackListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getBlackListRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 2, getBlackListRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 3, getBlackListRequestBody.get_total_count);
            MessageDirection.ADAPTER.encodeWithTag(protoWriter, 4, getBlackListRequestBody.direction);
            protoAdapter2.encodeWithTag(protoWriter, 5, getBlackListRequestBody.with_user_profile);
            protoWriter.writeBytes(getBlackListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetBlackListRequestBody, Builder> {
        public Long cursor;
        public MessageDirection direction;
        public Boolean get_total_count;
        public Long limit;
        public Boolean with_user_profile;

        @Override // com.squareup.wire.Message.Builder
        public GetBlackListRequestBody build() {
            return new GetBlackListRequestBody(this.cursor, this.limit, this.get_total_count, this.direction, this.with_user_profile, buildUnknownFields());
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder direction(MessageDirection messageDirection) {
            this.direction = messageDirection;
            return this;
        }

        public Builder get_total_count(Boolean bool) {
            this.get_total_count = bool;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder with_user_profile(Boolean bool) {
            this.with_user_profile = bool;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_GET_TOTAL_COUNT = bool;
        DEFAULT_DIRECTION = MessageDirection.OLDER;
        DEFAULT_WITH_USER_PROFILE = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.get_total_count = this.get_total_count;
        builder.direction = this.direction;
        builder.with_user_profile = this.with_user_profile;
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
            Long l = this.cursor;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l2 = this.limit;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.get_total_count;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            MessageDirection messageDirection = this.direction;
            if (messageDirection != null) {
                iHashCode4 = messageDirection.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Boolean bool2 = this.with_user_profile;
            if (bool2 != null) {
                iHashCode6 = bool2.hashCode();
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
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.get_total_count != null) {
            sb.append(", get_total_count=");
            sb.append(this.get_total_count);
        }
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        if (this.with_user_profile != null) {
            sb.append(", with_user_profile=");
            sb.append(this.with_user_profile);
        }
        sb.replace(0, 2, "GetBlackListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBlackListRequestBody)) {
            return false;
        }
        GetBlackListRequestBody getBlackListRequestBody = (GetBlackListRequestBody) obj;
        if (unknownFields().equals(getBlackListRequestBody.unknownFields()) && Internal.equals(this.cursor, getBlackListRequestBody.cursor) && Internal.equals(this.limit, getBlackListRequestBody.limit) && Internal.equals(this.get_total_count, getBlackListRequestBody.get_total_count) && Internal.equals(this.direction, getBlackListRequestBody.direction) && Internal.equals(this.with_user_profile, getBlackListRequestBody.with_user_profile)) {
            return true;
        }
        return false;
    }

    public GetBlackListRequestBody(Long l, Long l2, Boolean bool, MessageDirection messageDirection, Boolean bool2) {
        this(l, l2, bool, messageDirection, bool2, ByteString.EMPTY);
    }

    public GetBlackListRequestBody(Long l, Long l2, Boolean bool, MessageDirection messageDirection, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = l2;
        this.get_total_count = bool;
        this.direction = messageDirection;
        this.with_user_profile = bool2;
    }
}
