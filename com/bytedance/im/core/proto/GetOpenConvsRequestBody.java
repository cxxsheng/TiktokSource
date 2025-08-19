package com.bytedance.im.core.proto;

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
public final class GetOpenConvsRequestBody extends Message<GetOpenConvsRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer open_conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean open_conv_reverse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long open_conv_version;
    public static final ProtoAdapter<GetOpenConvsRequestBody> ADAPTER = new ProtoAdapter_GetOpenConvsRequestBody();
    public static final Long DEFAULT_OPEN_CONV_VERSION = 0L;
    public static final Boolean DEFAULT_OPEN_CONV_REVERSE = Boolean.FALSE;
    public static final Integer DEFAULT_OPEN_CONV_LIMIT = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);

    public static final class ProtoAdapter_GetOpenConvsRequestBody extends ProtoAdapter<GetOpenConvsRequestBody> {
        public ProtoAdapter_GetOpenConvsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetOpenConvsRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetOpenConvsRequestBody redact(GetOpenConvsRequestBody getOpenConvsRequestBody) {
            Builder builderNewBuilder = getOpenConvsRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetOpenConvsRequestBody getOpenConvsRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getOpenConvsRequestBody.open_conv_version) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getOpenConvsRequestBody.open_conv_reverse) + ProtoAdapter.INT32.encodedSizeWithTag(3, getOpenConvsRequestBody.open_conv_limit) + getOpenConvsRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetOpenConvsRequestBody decode(ProtoReader protoReader) {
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
                                builder.open_conv_limit(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.open_conv_reverse(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.open_conv_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetOpenConvsRequestBody getOpenConvsRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getOpenConvsRequestBody.open_conv_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getOpenConvsRequestBody.open_conv_reverse);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getOpenConvsRequestBody.open_conv_limit);
            protoWriter.writeBytes(getOpenConvsRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetOpenConvsRequestBody, Builder> {
        public Integer open_conv_limit;
        public Boolean open_conv_reverse;
        public Long open_conv_version;

        @Override // com.squareup.wire.Message.Builder
        public GetOpenConvsRequestBody build() {
            return new GetOpenConvsRequestBody(this.open_conv_version, this.open_conv_reverse, this.open_conv_limit, buildUnknownFields());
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
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.open_conv_version = this.open_conv_version;
        builder.open_conv_reverse = this.open_conv_reverse;
        builder.open_conv_limit = this.open_conv_limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.open_conv_version;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Boolean bool = this.open_conv_reverse;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.open_conv_limit;
            if (num != null) {
                iHashCode4 = num.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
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
        sb.replace(0, 2, "GetOpenConvsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetOpenConvsRequestBody)) {
            return false;
        }
        GetOpenConvsRequestBody getOpenConvsRequestBody = (GetOpenConvsRequestBody) obj;
        if (unknownFields().equals(getOpenConvsRequestBody.unknownFields()) && Internal.equals(this.open_conv_version, getOpenConvsRequestBody.open_conv_version) && Internal.equals(this.open_conv_reverse, getOpenConvsRequestBody.open_conv_reverse) && Internal.equals(this.open_conv_limit, getOpenConvsRequestBody.open_conv_limit)) {
            return true;
        }
        return false;
    }

    public GetOpenConvsRequestBody(Long l, Boolean bool, Integer num) {
        this(l, bool, num, ByteString.EMPTY);
    }

    public GetOpenConvsRequestBody(Long l, Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.open_conv_version = l;
        this.open_conv_reverse = bool;
        this.open_conv_limit = num;
    }
}
