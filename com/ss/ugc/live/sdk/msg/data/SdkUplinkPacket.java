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
public final class SdkUplinkPacket extends AndroidMessage<SdkUplinkPacket, Builder> {
    public static final ProtoAdapter<SdkUplinkPacket> ADAPTER;
    public static final Parcelable.Creator<SdkUplinkPacket> CREATOR;
    public static final ByteString DEFAULT_PAYLOAD;
    public static final Long DEFAULT_SERVICEID;
    public static final Integer DEFAULT_STATUSCODE;
    public static final Long DEFAULT_UNIQUEID;
    public static final Integer DEFAULT_UPLINKSTRATEGY;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> headers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 6)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> queryParams;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long serviceID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer statusCode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String statusMessage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uniqueID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer uplinkStrategy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String uri;

    public static final class Builder extends Message.Builder<SdkUplinkPacket, Builder> {
        public Long uniqueID = 0L;
        public Long serviceID = 0L;
        public String uri = "";
        public ByteString payload = ByteString.EMPTY;
        public Integer statusCode = 0;
        public String statusMessage = "";
        public Integer uplinkStrategy = 0;
        public Map<String, String> queryParams = Internal.newMutableMap();
        public Map<String, String> headers = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public SdkUplinkPacket build() {
            return new SdkUplinkPacket(this.uniqueID, this.serviceID, this.queryParams, this.headers, this.uri, this.payload, this.statusCode, this.statusMessage, this.uplinkStrategy, buildUnknownFields());
        }

        public Builder payload(ByteString byteString) {
            this.payload = byteString;
            return this;
        }

        public Builder serviceID(Long l) {
            this.serviceID = l;
            return this;
        }

        public Builder statusCode(Integer num) {
            this.statusCode = num;
            return this;
        }

        public Builder statusMessage(String str) {
            this.statusMessage = str;
            return this;
        }

        public Builder uniqueID(Long l) {
            this.uniqueID = l;
            return this;
        }

        public Builder uplinkStrategy(Integer num) {
            this.uplinkStrategy = num;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.headers = map;
            return this;
        }

        public Builder queryParams(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.queryParams = map;
            return this;
        }
    }

    public static final class ProtoAdapter_SdkUplinkPacket extends ProtoAdapter<SdkUplinkPacket> {
        public final ProtoAdapter<Map<String, String>> headers;
        public final ProtoAdapter<Map<String, String>> queryParams;

        public ProtoAdapter_SdkUplinkPacket() {
            super(FieldEncoding.LENGTH_DELIMITED, SdkUplinkPacket.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.queryParams = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.headers = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SdkUplinkPacket redact(SdkUplinkPacket sdkUplinkPacket) {
            Builder builderNewBuilder = sdkUplinkPacket.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SdkUplinkPacket sdkUplinkPacket) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, sdkUplinkPacket.uniqueID) + protoAdapter.encodedSizeWithTag(2, sdkUplinkPacket.serviceID) + this.queryParams.encodedSizeWithTag(3, sdkUplinkPacket.queryParams) + this.headers.encodedSizeWithTag(4, sdkUplinkPacket.headers);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, sdkUplinkPacket.uri) + ProtoAdapter.BYTES.encodedSizeWithTag(6, sdkUplinkPacket.payload);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(7, sdkUplinkPacket.statusCode) + protoAdapter2.encodedSizeWithTag(8, sdkUplinkPacket.statusMessage) + protoAdapter3.encodedSizeWithTag(9, sdkUplinkPacket.uplinkStrategy) + sdkUplinkPacket.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SdkUplinkPacket decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.uniqueID(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.serviceID(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.queryParams.putAll(this.queryParams.decode(protoReader));
                            break;
                        case 4:
                            builder.headers.putAll(this.headers.decode(protoReader));
                            break;
                        case 5:
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.payload(ProtoAdapter.BYTES.decode(protoReader));
                            break;
                        case 7:
                            builder.statusCode(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.statusMessage(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.uplinkStrategy(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SdkUplinkPacket sdkUplinkPacket) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, sdkUplinkPacket.uniqueID);
            protoAdapter.encodeWithTag(protoWriter, 2, sdkUplinkPacket.serviceID);
            this.queryParams.encodeWithTag(protoWriter, 3, sdkUplinkPacket.queryParams);
            this.headers.encodeWithTag(protoWriter, 4, sdkUplinkPacket.headers);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 5, sdkUplinkPacket.uri);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 6, sdkUplinkPacket.payload);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 7, sdkUplinkPacket.statusCode);
            protoAdapter2.encodeWithTag(protoWriter, 8, sdkUplinkPacket.statusMessage);
            protoAdapter3.encodeWithTag(protoWriter, 9, sdkUplinkPacket.uplinkStrategy);
            protoWriter.writeBytes(sdkUplinkPacket.unknownFields());
        }
    }

    static {
        ProtoAdapter_SdkUplinkPacket protoAdapter_SdkUplinkPacket = new ProtoAdapter_SdkUplinkPacket();
        ADAPTER = protoAdapter_SdkUplinkPacket;
        CREATOR = AndroidMessage.newCreator(protoAdapter_SdkUplinkPacket);
        DEFAULT_UNIQUEID = 0L;
        DEFAULT_SERVICEID = 0L;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
        DEFAULT_STATUSCODE = 0;
        DEFAULT_UPLINKSTRATEGY = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uniqueID = this.uniqueID;
        builder.serviceID = this.serviceID;
        builder.queryParams = Internal.copyOf("queryParams", this.queryParams);
        builder.headers = Internal.copyOf("headers", this.headers);
        builder.uri = this.uri;
        builder.payload = this.payload;
        builder.statusCode = this.statusCode;
        builder.statusMessage = this.statusMessage;
        builder.uplinkStrategy = this.uplinkStrategy;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            Long l = this.uniqueID;
            int iHashCode8 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            Long l2 = this.serviceID;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode9 = (((((i2 + iHashCode2) * 37) + this.queryParams.hashCode()) * 37) + this.headers.hashCode()) * 37;
            String str = this.uri;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode9 + iHashCode3) * 37;
            ByteString byteString = this.payload;
            if (byteString != null) {
                iHashCode4 = byteString.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Integer num = this.statusCode;
            if (num != null) {
                iHashCode5 = num.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str2 = this.statusMessage;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            Integer num2 = this.uplinkStrategy;
            if (num2 != null) {
                iHashCode8 = num2.hashCode();
            }
            int i7 = i6 + iHashCode8;
            this.hashCode = i7;
            return i7;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uniqueID != null) {
            sb.append(", uniqueID=");
            sb.append(this.uniqueID);
        }
        if (this.serviceID != null) {
            sb.append(", serviceID=");
            sb.append(this.serviceID);
        }
        Map<String, String> map = this.queryParams;
        if (map != null && !map.isEmpty()) {
            sb.append(", queryParams=");
            sb.append(this.queryParams);
        }
        Map<String, String> map2 = this.headers;
        if (map2 != null && !map2.isEmpty()) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        if (this.statusCode != null) {
            sb.append(", statusCode=");
            sb.append(this.statusCode);
        }
        if (this.statusMessage != null) {
            sb.append(", statusMessage=");
            sb.append(this.statusMessage);
        }
        if (this.uplinkStrategy != null) {
            sb.append(", uplinkStrategy=");
            sb.append(this.uplinkStrategy);
        }
        sb.replace(0, 2, "SdkUplinkPacket{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SdkUplinkPacket)) {
            return false;
        }
        SdkUplinkPacket sdkUplinkPacket = (SdkUplinkPacket) obj;
        if (unknownFields().equals(sdkUplinkPacket.unknownFields()) && Internal.equals(this.uniqueID, sdkUplinkPacket.uniqueID) && Internal.equals(this.serviceID, sdkUplinkPacket.serviceID) && this.queryParams.equals(sdkUplinkPacket.queryParams) && this.headers.equals(sdkUplinkPacket.headers) && Internal.equals(this.uri, sdkUplinkPacket.uri) && Internal.equals(this.payload, sdkUplinkPacket.payload) && Internal.equals(this.statusCode, sdkUplinkPacket.statusCode) && Internal.equals(this.statusMessage, sdkUplinkPacket.statusMessage) && Internal.equals(this.uplinkStrategy, sdkUplinkPacket.uplinkStrategy)) {
            return true;
        }
        return false;
    }

    public SdkUplinkPacket(Long l, Long l2, Map<String, String> map, Map<String, String> map2, String str, ByteString byteString, Integer num, String str2, Integer num2) {
        this(l, l2, map, map2, str, byteString, num, str2, num2, ByteString.EMPTY);
    }

    public SdkUplinkPacket(Long l, Long l2, Map<String, String> map, Map<String, String> map2, String str, ByteString byteString, Integer num, String str2, Integer num2, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.uniqueID = l;
        this.serviceID = l2;
        this.queryParams = Internal.immutableCopyOf("queryParams", map);
        this.headers = Internal.immutableCopyOf("headers", map2);
        this.uri = str;
        this.payload = byteString;
        this.statusCode = num;
        this.statusMessage = str2;
        this.uplinkStrategy = num2;
    }
}
