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
public final class GetRecentMessageReqBody extends Message<GetRecentMessageReqBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentConvAndMsgRequestBody#ADAPTER", tag = 15)
    public final GetRecentConvAndMsgRequestBody get_recent_conv_and_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean need_recent_conv_read_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String source;
    public static final ProtoAdapter<GetRecentMessageReqBody> ADAPTER = new ProtoAdapter_GetRecentMessageReqBody();
    public static final Long DEFAULT_CONVERSATION_VERSION = 0L;
    public static final Integer DEFAULT_NEW_USER = 0;
    public static final Boolean DEFAULT_NEED_RECENT_CONV_READ_INFO = Boolean.FALSE;

    public static final class ProtoAdapter_GetRecentMessageReqBody extends ProtoAdapter<GetRecentMessageReqBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetRecentMessageReqBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentMessageReqBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentMessageReqBody redact(GetRecentMessageReqBody getRecentMessageReqBody) {
            Builder builderNewBuilder = getRecentMessageReqBody.newBuilder();
            GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody = builderNewBuilder.get_recent_conv_and_msg;
            if (getRecentConvAndMsgRequestBody != null) {
                builderNewBuilder.get_recent_conv_and_msg = GetRecentConvAndMsgRequestBody.ADAPTER.redact(getRecentConvAndMsgRequestBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentMessageReqBody getRecentMessageReqBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getRecentMessageReqBody.conversation_version) + ProtoAdapter.STRING.encodedSizeWithTag(2, getRecentMessageReqBody.source) + ProtoAdapter.INT32.encodedSizeWithTag(3, getRecentMessageReqBody.new_user) + this.ext.encodedSizeWithTag(4, getRecentMessageReqBody.ext) + GetRecentConvAndMsgRequestBody.ADAPTER.encodedSizeWithTag(15, getRecentMessageReqBody.get_recent_conv_and_msg) + ProtoAdapter.BOOL.encodedSizeWithTag(16, getRecentMessageReqBody.need_recent_conv_read_info) + getRecentMessageReqBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentMessageReqBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 15) {
                                        if (iNextTag != 16) {
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.need_recent_conv_read_info(ProtoAdapter.BOOL.decode(protoReader));
                                        }
                                    } else {
                                        builder.get_recent_conv_and_msg(GetRecentConvAndMsgRequestBody.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.ext.putAll(this.ext.decode(protoReader));
                                }
                            } else {
                                builder.new_user(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.conversation_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentMessageReqBody getRecentMessageReqBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getRecentMessageReqBody.conversation_version);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, getRecentMessageReqBody.source);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getRecentMessageReqBody.new_user);
            this.ext.encodeWithTag(protoWriter, 4, getRecentMessageReqBody.ext);
            GetRecentConvAndMsgRequestBody.ADAPTER.encodeWithTag(protoWriter, 15, getRecentMessageReqBody.get_recent_conv_and_msg);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 16, getRecentMessageReqBody.need_recent_conv_read_info);
            protoWriter.writeBytes(getRecentMessageReqBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentMessageReqBody, Builder> {
        public Long conversation_version;
        public Map<String, String> ext = Internal.newMutableMap();
        public GetRecentConvAndMsgRequestBody get_recent_conv_and_msg;
        public Boolean need_recent_conv_read_info;
        public Integer new_user;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentMessageReqBody build() {
            Long l = this.conversation_version;
            if (l != null && this.source != null) {
                return new GetRecentMessageReqBody(this.conversation_version, this.source, this.new_user, this.ext, this.get_recent_conv_and_msg, this.need_recent_conv_read_info, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_version", this.source, "source");
        }

        public Builder conversation_version(Long l) {
            this.conversation_version = l;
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
        builder.conversation_version = this.conversation_version;
        builder.source = this.source;
        builder.new_user = this.new_user;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.get_recent_conv_and_msg = this.get_recent_conv_and_msg;
        builder.need_recent_conv_read_info = this.need_recent_conv_read_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((unknownFields().hashCode() * 37) + this.conversation_version.hashCode()) * 37) + this.source.hashCode()) * 37;
            Integer num = this.new_user;
            int iHashCode4 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode5 = (((iHashCode3 + iHashCode) * 37) + this.ext.hashCode()) * 37;
            GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody = this.get_recent_conv_and_msg;
            if (getRecentConvAndMsgRequestBody != null) {
                iHashCode2 = getRecentConvAndMsgRequestBody.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode5 + iHashCode2) * 37;
            Boolean bool = this.need_recent_conv_read_info;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            }
            int i3 = i2 + iHashCode4;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_version=");
        sb.append(this.conversation_version);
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
        if (this.get_recent_conv_and_msg != null) {
            sb.append(", get_recent_conv_and_msg=");
            sb.append(this.get_recent_conv_and_msg);
        }
        if (this.need_recent_conv_read_info != null) {
            sb.append(", need_recent_conv_read_info=");
            sb.append(this.need_recent_conv_read_info);
        }
        sb.replace(0, 2, "GetRecentMessageReqBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentMessageReqBody)) {
            return false;
        }
        GetRecentMessageReqBody getRecentMessageReqBody = (GetRecentMessageReqBody) obj;
        if (unknownFields().equals(getRecentMessageReqBody.unknownFields()) && this.conversation_version.equals(getRecentMessageReqBody.conversation_version) && this.source.equals(getRecentMessageReqBody.source) && Internal.equals(this.new_user, getRecentMessageReqBody.new_user) && this.ext.equals(getRecentMessageReqBody.ext) && Internal.equals(this.get_recent_conv_and_msg, getRecentMessageReqBody.get_recent_conv_and_msg) && Internal.equals(this.need_recent_conv_read_info, getRecentMessageReqBody.need_recent_conv_read_info)) {
            return true;
        }
        return false;
    }

    public GetRecentMessageReqBody(Long l, String str, Integer num, Map<String, String> map, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody, Boolean bool) {
        this(l, str, num, map, getRecentConvAndMsgRequestBody, bool, ByteString.EMPTY);
    }

    public GetRecentMessageReqBody(Long l, String str, Integer num, Map<String, String> map, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_version = l;
        this.source = str;
        this.new_user = num;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.get_recent_conv_and_msg = getRecentConvAndMsgRequestBody;
        this.need_recent_conv_read_info = bool;
    }
}
