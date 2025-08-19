package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetRecentStrangerMessageReqBody extends Message<GetRecentStrangerMessageReqBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String biz_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long earliest_stranger_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long latest_stranger_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String source;
    public static final ProtoAdapter<GetRecentStrangerMessageReqBody> ADAPTER = new ProtoAdapter_GetRecentStrangerMessageReqBody();
    public static final Long DEFAULT_LATEST_STRANGER_VERSION = 0L;
    public static final Long DEFAULT_EARLIEST_STRANGER_VERSION = 0L;
    public static final Integer DEFAULT_NEW_USER = 0;

    public static final class ProtoAdapter_GetRecentStrangerMessageReqBody extends ProtoAdapter<GetRecentStrangerMessageReqBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetRecentStrangerMessageReqBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentStrangerMessageReqBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentStrangerMessageReqBody redact(GetRecentStrangerMessageReqBody getRecentStrangerMessageReqBody) {
            Builder builderNewBuilder = getRecentStrangerMessageReqBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentStrangerMessageReqBody getRecentStrangerMessageReqBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getRecentStrangerMessageReqBody.latest_stranger_version) + protoAdapter.encodedSizeWithTag(2, getRecentStrangerMessageReqBody.earliest_stranger_version);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, getRecentStrangerMessageReqBody.source) + ProtoAdapter.INT32.encodedSizeWithTag(4, getRecentStrangerMessageReqBody.new_user) + this.ext.encodedSizeWithTag(5, getRecentStrangerMessageReqBody.ext) + protoAdapter2.encodedSizeWithTag(6, getRecentStrangerMessageReqBody.biz_info) + getRecentStrangerMessageReqBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentStrangerMessageReqBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.latest_stranger_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.earliest_stranger_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.new_user(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 6:
                            builder.biz_info(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetRecentStrangerMessageReqBody getRecentStrangerMessageReqBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getRecentStrangerMessageReqBody.latest_stranger_version);
            protoAdapter.encodeWithTag(protoWriter, 2, getRecentStrangerMessageReqBody.earliest_stranger_version);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, getRecentStrangerMessageReqBody.source);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, getRecentStrangerMessageReqBody.new_user);
            this.ext.encodeWithTag(protoWriter, 5, getRecentStrangerMessageReqBody.ext);
            protoAdapter2.encodeWithTag(protoWriter, 6, getRecentStrangerMessageReqBody.biz_info);
            protoWriter.writeBytes(getRecentStrangerMessageReqBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentStrangerMessageReqBody, Builder> {
        public String biz_info;
        public Long earliest_stranger_version;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long latest_stranger_version;
        public Integer new_user;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentStrangerMessageReqBody build() {
            Long l = this.earliest_stranger_version;
            if (l != null && this.source != null) {
                return new GetRecentStrangerMessageReqBody(this.latest_stranger_version, this.earliest_stranger_version, this.source, this.new_user, this.ext, this.biz_info, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "earliest_stranger_version", this.source, "source");
        }

        public Builder biz_info(String str) {
            this.biz_info = str;
            return this;
        }

        public Builder earliest_stranger_version(Long l) {
            this.earliest_stranger_version = l;
            return this;
        }

        public Builder latest_stranger_version(Long l) {
            this.latest_stranger_version = l;
            return this;
        }

        public Builder new_user(Integer num) {
            this.new_user = num;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.latest_stranger_version = this.latest_stranger_version;
        builder.earliest_stranger_version = this.earliest_stranger_version;
        builder.source = this.source;
        builder.new_user = this.new_user;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.biz_info = this.biz_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.latest_stranger_version;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode5 = (((((iHashCode3 + iHashCode) * 37) + this.earliest_stranger_version.hashCode()) * 37) + this.source.hashCode()) * 37;
            Integer num = this.new_user;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode6 = (((iHashCode5 + iHashCode2) * 37) + this.ext.hashCode()) * 37;
            String str = this.biz_info;
            if (str != null) {
                iHashCode4 = str.hashCode();
            }
            int i2 = iHashCode6 + iHashCode4;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.latest_stranger_version != null) {
            sb.append(", latest_stranger_version=");
            sb.append(this.latest_stranger_version);
        }
        sb.append(", earliest_stranger_version=");
        sb.append(this.earliest_stranger_version);
        sb.append(", source=");
        sb.append(this.source);
        if (this.new_user != null) {
            sb.append(", new_user=");
            sb.append(this.new_user);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.biz_info != null) {
            sb.append(", biz_info=");
            sb.append(this.biz_info);
        }
        sb.replace(0, 2, "GetRecentStrangerMessageReqBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentStrangerMessageReqBody)) {
            return false;
        }
        GetRecentStrangerMessageReqBody getRecentStrangerMessageReqBody = (GetRecentStrangerMessageReqBody) obj;
        if (unknownFields().equals(getRecentStrangerMessageReqBody.unknownFields()) && Internal.equals(this.latest_stranger_version, getRecentStrangerMessageReqBody.latest_stranger_version) && this.earliest_stranger_version.equals(getRecentStrangerMessageReqBody.earliest_stranger_version) && this.source.equals(getRecentStrangerMessageReqBody.source) && Internal.equals(this.new_user, getRecentStrangerMessageReqBody.new_user) && this.ext.equals(getRecentStrangerMessageReqBody.ext) && Internal.equals(this.biz_info, getRecentStrangerMessageReqBody.biz_info)) {
            return true;
        }
        return false;
    }

    public GetRecentStrangerMessageReqBody(Long l, Long l2, String str, Integer num, Map<String, String> map, String str2) {
        this(l, l2, str, num, map, str2, ByteString.EMPTY);
    }

    public GetRecentStrangerMessageReqBody(Long l, Long l2, String str, Integer num, Map<String, String> map, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.latest_stranger_version = l;
        this.earliest_stranger_version = l2;
        this.source = str;
        this.new_user = num;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.biz_info = str2;
    }
}
