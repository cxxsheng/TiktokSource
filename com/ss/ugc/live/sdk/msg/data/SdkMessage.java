package com.ss.ugc.live.sdk.msg.data;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class SdkMessage extends AndroidMessage<SdkMessage, Builder> {
    public static final ProtoAdapter<SdkMessage> ADAPTER;
    public static final Parcelable.Creator<SdkMessage> CREATOR;
    public static final Long DEFAULT_MSG_ID;
    public static final Integer DEFAULT_MSG_TYPE;
    public static final Boolean DEFAULT_NEED_WRDS_STORE;
    public static final Long DEFAULT_OFFSET;
    public static final ByteString DEFAULT_PAYLOAD;
    public static final Long DEFAULT_WRDS_VERSION;
    public static final long serialVersionUID = 0;
    public transient boolean fromHttp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> message_extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String method;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long msg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer msg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean need_wrds_store;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String tenant_id;
    public transient long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String wrds_sub_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long wrds_version;

    public static final class ProtoAdapter_SdkMessage extends ProtoAdapter<SdkMessage> {
        public final ProtoAdapter<Map<String, String>> message_extra;

        public ProtoAdapter_SdkMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, SdkMessage.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.message_extra = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SdkMessage redact(SdkMessage sdkMessage) {
            Builder builderNewBuilder = sdkMessage.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SdkMessage sdkMessage) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, sdkMessage.method) + ProtoAdapter.BYTES.encodedSizeWithTag(2, sdkMessage.payload);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, sdkMessage.msg_id) + ProtoAdapter.INT32.encodedSizeWithTag(4, sdkMessage.msg_type) + protoAdapter2.encodedSizeWithTag(5, sdkMessage.offset) + ProtoAdapter.BOOL.encodedSizeWithTag(6, sdkMessage.need_wrds_store) + protoAdapter2.encodedSizeWithTag(7, sdkMessage.wrds_version) + protoAdapter.encodedSizeWithTag(8, sdkMessage.wrds_sub_key) + this.message_extra.encodedSizeWithTag(9, sdkMessage.message_extra) + protoAdapter.encodedSizeWithTag(10, sdkMessage.tenant_id) + sdkMessage.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SdkMessage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.method(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.payload(ProtoAdapter.BYTES.decode(protoReader));
                            break;
                        case 3:
                            builder.msg_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.msg_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.offset(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.need_wrds_store(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.wrds_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.wrds_sub_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.message_extra.putAll(this.message_extra.decode(protoReader));
                            break;
                        case 10:
                            builder.tenant_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SdkMessage sdkMessage) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, sdkMessage.method);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 2, sdkMessage.payload);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, sdkMessage.msg_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, sdkMessage.msg_type);
            protoAdapter2.encodeWithTag(protoWriter, 5, sdkMessage.offset);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, sdkMessage.need_wrds_store);
            protoAdapter2.encodeWithTag(protoWriter, 7, sdkMessage.wrds_version);
            protoAdapter.encodeWithTag(protoWriter, 8, sdkMessage.wrds_sub_key);
            this.message_extra.encodeWithTag(protoWriter, 9, sdkMessage.message_extra);
            protoAdapter.encodeWithTag(protoWriter, 10, sdkMessage.tenant_id);
            protoWriter.writeBytes(sdkMessage.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SdkMessage, Builder> {
        public String method = "";
        public ByteString payload = ByteString.EMPTY;
        public Long msg_id = 0L;
        public Integer msg_type = 0;
        public Long offset = 0L;
        public Boolean need_wrds_store = Boolean.FALSE;
        public Long wrds_version = 0L;
        public String wrds_sub_key = "";
        public String tenant_id = "";
        public Map<String, String> message_extra = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public SdkMessage build() {
            return new SdkMessage(this.method, this.payload, this.msg_id, this.msg_type, this.offset, this.need_wrds_store, this.wrds_version, this.wrds_sub_key, this.message_extra, this.tenant_id, buildUnknownFields());
        }

        public Builder method(String str) {
            this.method = str;
            return this;
        }

        public Builder msg_id(Long l) {
            this.msg_id = l;
            return this;
        }

        public Builder msg_type(Integer num) {
            this.msg_type = num;
            return this;
        }

        public Builder need_wrds_store(Boolean bool) {
            this.need_wrds_store = bool;
            return this;
        }

        public Builder offset(Long l) {
            this.offset = l;
            return this;
        }

        public Builder payload(ByteString byteString) {
            this.payload = byteString;
            return this;
        }

        public Builder tenant_id(String str) {
            this.tenant_id = str;
            return this;
        }

        public Builder wrds_sub_key(String str) {
            this.wrds_sub_key = str;
            return this;
        }

        public Builder wrds_version(Long l) {
            this.wrds_version = l;
            return this;
        }

        public Builder message_extra(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.message_extra = map;
            return this;
        }
    }

    static {
        ProtoAdapter_SdkMessage protoAdapter_SdkMessage = new ProtoAdapter_SdkMessage();
        ADAPTER = protoAdapter_SdkMessage;
        CREATOR = AndroidMessage.newCreator(protoAdapter_SdkMessage);
        DEFAULT_PAYLOAD = ByteString.EMPTY;
        DEFAULT_MSG_ID = 0L;
        DEFAULT_MSG_TYPE = 0;
        DEFAULT_OFFSET = 0L;
        DEFAULT_NEED_WRDS_STORE = Boolean.FALSE;
        DEFAULT_WRDS_VERSION = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.method = this.method;
        builder.payload = this.payload;
        builder.msg_id = this.msg_id;
        builder.msg_type = this.msg_type;
        builder.offset = this.offset;
        builder.need_wrds_store = this.need_wrds_store;
        builder.wrds_version = this.wrds_version;
        builder.wrds_sub_key = this.wrds_sub_key;
        builder.message_extra = Internal.copyOf("message_extra", this.message_extra);
        builder.tenant_id = this.tenant_id;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode9 = unknownFields().hashCode() * 37;
            String str = this.method;
            int iHashCode10 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode9 + iHashCode) * 37;
            ByteString byteString = this.payload;
            if (byteString != null) {
                iHashCode2 = byteString.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.msg_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num = this.msg_type;
            if (num != null) {
                iHashCode4 = num.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.offset;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Boolean bool = this.need_wrds_store;
            if (bool != null) {
                iHashCode6 = bool.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l3 = this.wrds_version;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            String str2 = this.wrds_sub_key;
            if (str2 != null) {
                iHashCode8 = str2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode11 = (((i8 + iHashCode8) * 37) + this.message_extra.hashCode()) * 37;
            String str3 = this.tenant_id;
            if (str3 != null) {
                iHashCode10 = str3.hashCode();
            }
            int i9 = iHashCode11 + iHashCode10;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.method != null) {
            sb.append(", method=");
            sb.append(this.method);
        }
        if (this.msg_id != null) {
            sb.append(", msg_id=");
            sb.append(this.msg_id);
        }
        if (this.msg_type != null) {
            sb.append(", msg_type=");
            sb.append(this.msg_type);
        }
        if (this.offset != null) {
            sb.append(", offset=");
            sb.append(this.offset);
        }
        if (this.need_wrds_store != null) {
            sb.append(", need_wrds_store=");
            sb.append(this.need_wrds_store);
        }
        if (this.wrds_version != null) {
            sb.append(", wrds_version=");
            sb.append(this.wrds_version);
        }
        if (this.wrds_sub_key != null) {
            sb.append(", wrds_sub_key=");
            sb.append(this.wrds_sub_key);
        }
        Map<String, String> map = this.message_extra;
        if (map != null && !map.isEmpty()) {
            sb.append(", message_extra=");
            sb.append(this.message_extra);
        }
        if (this.tenant_id != null) {
            sb.append(", tenant_id=");
            sb.append(this.tenant_id);
        }
        sb.replace(0, 2, "SdkMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SdkMessage)) {
            return false;
        }
        SdkMessage sdkMessage = (SdkMessage) obj;
        if (unknownFields().equals(sdkMessage.unknownFields()) && Internal.equals(this.method, sdkMessage.method) && Internal.equals(this.payload, sdkMessage.payload) && Internal.equals(this.msg_id, sdkMessage.msg_id) && Internal.equals(this.msg_type, sdkMessage.msg_type) && Internal.equals(this.offset, sdkMessage.offset) && Internal.equals(this.need_wrds_store, sdkMessage.need_wrds_store) && Internal.equals(this.wrds_version, sdkMessage.wrds_version) && Internal.equals(this.wrds_sub_key, sdkMessage.wrds_sub_key) && this.message_extra.equals(sdkMessage.message_extra) && Internal.equals(this.tenant_id, sdkMessage.tenant_id)) {
            return true;
        }
        return false;
    }

    public SdkMessage(String str, ByteString byteString, Long l, Integer num, Long l2, Boolean bool, Long l3, String str2, Map<String, String> map, String str3) {
        this(str, byteString, l, num, l2, bool, l3, str2, map, str3, ByteString.EMPTY);
    }

    public SdkMessage(String str, ByteString byteString, Long l, Integer num, Long l2, Boolean bool, Long l3, String str2, Map<String, String> map, String str3, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.method = str;
        this.payload = byteString;
        this.msg_id = l;
        this.msg_type = num;
        this.offset = l2;
        this.need_wrds_store = bool;
        this.wrds_version = l3;
        this.wrds_sub_key = str2;
        this.message_extra = Internal.immutableCopyOf("message_extra", map);
        this.tenant_id = str3;
    }
}
