package com.ss.ugc.live.sdk.message.wrsc.data;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class WebcastRoomDataSyncKeyValue extends AndroidMessage<WebcastRoomDataSyncKeyValue, Builder> {
    public static final ProtoAdapter<WebcastRoomDataSyncKeyValue> ADAPTER;
    public static final Parcelable.Creator<WebcastRoomDataSyncKeyValue> CREATOR;
    public static final Long DEFAULT_MSGID;
    public static final ByteString DEFAULT_PAYLOAD;
    public static final Long DEFAULT_VERSION;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String bizLogID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long msgID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long version;

    public static final class ProtoAdapter_WebcastRoomDataSyncKeyValue extends ProtoAdapter<WebcastRoomDataSyncKeyValue> {
        public ProtoAdapter_WebcastRoomDataSyncKeyValue() {
            super(FieldEncoding.LENGTH_DELIMITED, WebcastRoomDataSyncKeyValue.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public WebcastRoomDataSyncKeyValue redact(WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValue) {
            Builder builderNewBuilder = webcastRoomDataSyncKeyValue.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValue) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, webcastRoomDataSyncKeyValue.version) + ProtoAdapter.BYTES.encodedSizeWithTag(2, webcastRoomDataSyncKeyValue.payload) + protoAdapter.encodedSizeWithTag(3, webcastRoomDataSyncKeyValue.msgID) + ProtoAdapter.STRING.encodedSizeWithTag(4, webcastRoomDataSyncKeyValue.bizLogID) + webcastRoomDataSyncKeyValue.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WebcastRoomDataSyncKeyValue decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.bizLogID(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.msgID(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.payload(ProtoAdapter.BYTES.decode(protoReader));
                        }
                    } else {
                        builder.version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValue) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, webcastRoomDataSyncKeyValue.version);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 2, webcastRoomDataSyncKeyValue.payload);
            protoAdapter.encodeWithTag(protoWriter, 3, webcastRoomDataSyncKeyValue.msgID);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, webcastRoomDataSyncKeyValue.bizLogID);
            protoWriter.writeBytes(webcastRoomDataSyncKeyValue.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<WebcastRoomDataSyncKeyValue, Builder> {
        public Long version = 0L;
        public ByteString payload = ByteString.EMPTY;
        public Long msgID = 0L;
        public String bizLogID = "";

        @Override // com.squareup.wire.Message.Builder
        public WebcastRoomDataSyncKeyValue build() {
            return new WebcastRoomDataSyncKeyValue(this.version, this.payload, this.msgID, this.bizLogID, buildUnknownFields());
        }

        public Builder bizLogID(String str) {
            this.bizLogID = str;
            return this;
        }

        public Builder msgID(Long l) {
            this.msgID = l;
            return this;
        }

        public Builder payload(ByteString byteString) {
            this.payload = byteString;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    static {
        ProtoAdapter_WebcastRoomDataSyncKeyValue protoAdapter_WebcastRoomDataSyncKeyValue = new ProtoAdapter_WebcastRoomDataSyncKeyValue();
        ADAPTER = protoAdapter_WebcastRoomDataSyncKeyValue;
        CREATOR = AndroidMessage.newCreator(protoAdapter_WebcastRoomDataSyncKeyValue);
        DEFAULT_VERSION = 0L;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
        DEFAULT_MSGID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.payload = this.payload;
        builder.msgID = this.msgID;
        builder.bizLogID = this.bizLogID;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.msgID != null) {
            sb.append(", msgID=");
            sb.append(this.msgID);
        }
        if (this.bizLogID != null) {
            sb.append(", bizLogID=");
            sb.append(this.bizLogID);
        }
        sb.replace(0, 2, "WebcastRoomDataSyncKeyValue{");
        sb.append('}');
        return sb.toString();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Long l = this.version;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            ByteString byteString = this.payload;
            if (byteString != null) {
                iHashCode2 = byteString.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.msgID;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.bizLogID;
            if (str != null) {
                iHashCode5 = str.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebcastRoomDataSyncKeyValue)) {
            return false;
        }
        WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValue = (WebcastRoomDataSyncKeyValue) obj;
        if (unknownFields().equals(webcastRoomDataSyncKeyValue.unknownFields()) && Internal.equals(this.version, webcastRoomDataSyncKeyValue.version) && Internal.equals(this.payload, webcastRoomDataSyncKeyValue.payload) && Internal.equals(this.msgID, webcastRoomDataSyncKeyValue.msgID) && Internal.equals(this.bizLogID, webcastRoomDataSyncKeyValue.bizLogID)) {
            return true;
        }
        return false;
    }

    public WebcastRoomDataSyncKeyValue(Long l, ByteString byteString, Long l2, String str) {
        this(l, byteString, l2, str, ByteString.EMPTY);
    }

    public WebcastRoomDataSyncKeyValue(Long l, ByteString byteString, Long l2, String str, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.version = l;
        this.payload = byteString;
        this.msgID = l2;
        this.bizLogID = str;
    }
}
