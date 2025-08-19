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
public final class WebcastRoomDataSyncMessage extends AndroidMessage<WebcastRoomDataSyncMessage, Builder> {
    public static final ProtoAdapter<WebcastRoomDataSyncMessage> ADAPTER;
    public static final Parcelable.Creator<WebcastRoomDataSyncMessage> CREATOR;
    public static final ByteString DEFAULT_PAYLOAD;
    public static final Long DEFAULT_ROOMID;
    public static final Long DEFAULT_VERSION;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String bizLogID;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.Common#ADAPTER", tag = 1)
    public final Common common;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 5)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long roomID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String syncKey;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long version;

    public static final class ProtoAdapter_WebcastRoomDataSyncMessage extends ProtoAdapter<WebcastRoomDataSyncMessage> {
        public ProtoAdapter_WebcastRoomDataSyncMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, WebcastRoomDataSyncMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public WebcastRoomDataSyncMessage redact(WebcastRoomDataSyncMessage webcastRoomDataSyncMessage) {
            Builder builderNewBuilder = webcastRoomDataSyncMessage.newBuilder();
            Common common = builderNewBuilder.common;
            if (common != null) {
                builderNewBuilder.common = Common.ADAPTER.redact(common);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WebcastRoomDataSyncMessage webcastRoomDataSyncMessage) {
            int iEncodedSizeWithTag = Common.ADAPTER.encodedSizeWithTag(1, webcastRoomDataSyncMessage.common);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, webcastRoomDataSyncMessage.roomID);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, webcastRoomDataSyncMessage.syncKey) + protoAdapter.encodedSizeWithTag(4, webcastRoomDataSyncMessage.version) + ProtoAdapter.BYTES.encodedSizeWithTag(5, webcastRoomDataSyncMessage.payload) + protoAdapter2.encodedSizeWithTag(6, webcastRoomDataSyncMessage.bizLogID) + webcastRoomDataSyncMessage.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WebcastRoomDataSyncMessage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.common(Common.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.roomID(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.syncKey(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.payload(ProtoAdapter.BYTES.decode(protoReader));
                            break;
                        case 6:
                            builder.bizLogID(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, WebcastRoomDataSyncMessage webcastRoomDataSyncMessage) {
            Common.ADAPTER.encodeWithTag(protoWriter, 1, webcastRoomDataSyncMessage.common);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, webcastRoomDataSyncMessage.roomID);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, webcastRoomDataSyncMessage.syncKey);
            protoAdapter.encodeWithTag(protoWriter, 4, webcastRoomDataSyncMessage.version);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 5, webcastRoomDataSyncMessage.payload);
            protoAdapter2.encodeWithTag(protoWriter, 6, webcastRoomDataSyncMessage.bizLogID);
            protoWriter.writeBytes(webcastRoomDataSyncMessage.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<WebcastRoomDataSyncMessage, Builder> {
        public Common common;
        public Long roomID = 0L;
        public String syncKey = "";
        public Long version = 0L;
        public ByteString payload = ByteString.EMPTY;
        public String bizLogID = "";

        @Override // com.squareup.wire.Message.Builder
        public WebcastRoomDataSyncMessage build() {
            return new WebcastRoomDataSyncMessage(this.common, this.roomID, this.syncKey, this.version, this.payload, this.bizLogID, buildUnknownFields());
        }

        public Builder bizLogID(String str) {
            this.bizLogID = str;
            return this;
        }

        public Builder common(Common common) {
            this.common = common;
            return this;
        }

        public Builder payload(ByteString byteString) {
            this.payload = byteString;
            return this;
        }

        public Builder roomID(Long l) {
            this.roomID = l;
            return this;
        }

        public Builder syncKey(String str) {
            this.syncKey = str;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    static {
        ProtoAdapter_WebcastRoomDataSyncMessage protoAdapter_WebcastRoomDataSyncMessage = new ProtoAdapter_WebcastRoomDataSyncMessage();
        ADAPTER = protoAdapter_WebcastRoomDataSyncMessage;
        CREATOR = AndroidMessage.newCreator(protoAdapter_WebcastRoomDataSyncMessage);
        DEFAULT_ROOMID = 0L;
        DEFAULT_VERSION = 0L;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.common = this.common;
        builder.roomID = this.roomID;
        builder.syncKey = this.syncKey;
        builder.version = this.version;
        builder.payload = this.payload;
        builder.bizLogID = this.bizLogID;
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
            Common common = this.common;
            int iHashCode7 = 0;
            if (common != null) {
                iHashCode = common.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Long l = this.roomID;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.syncKey;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.version;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            ByteString byteString = this.payload;
            if (byteString != null) {
                iHashCode5 = byteString.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str2 = this.bizLogID;
            if (str2 != null) {
                iHashCode7 = str2.hashCode();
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
        if (this.common != null) {
            sb.append(", common=");
            sb.append(this.common);
        }
        if (this.roomID != null) {
            sb.append(", roomID=");
            sb.append(this.roomID);
        }
        if (this.syncKey != null) {
            sb.append(", syncKey=");
            sb.append(this.syncKey);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.bizLogID != null) {
            sb.append(", bizLogID=");
            sb.append(this.bizLogID);
        }
        sb.replace(0, 2, "WebcastRoomDataSyncMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebcastRoomDataSyncMessage)) {
            return false;
        }
        WebcastRoomDataSyncMessage webcastRoomDataSyncMessage = (WebcastRoomDataSyncMessage) obj;
        if (unknownFields().equals(webcastRoomDataSyncMessage.unknownFields()) && Internal.equals(this.common, webcastRoomDataSyncMessage.common) && Internal.equals(this.roomID, webcastRoomDataSyncMessage.roomID) && Internal.equals(this.syncKey, webcastRoomDataSyncMessage.syncKey) && Internal.equals(this.version, webcastRoomDataSyncMessage.version) && Internal.equals(this.payload, webcastRoomDataSyncMessage.payload) && Internal.equals(this.bizLogID, webcastRoomDataSyncMessage.bizLogID)) {
            return true;
        }
        return false;
    }

    public WebcastRoomDataSyncMessage(Common common, Long l, String str, Long l2, ByteString byteString, String str2) {
        this(common, l, str, l2, byteString, str2, ByteString.EMPTY);
    }

    public WebcastRoomDataSyncMessage(Common common, Long l, String str, Long l2, ByteString byteString, String str2, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.common = common;
        this.roomID = l;
        this.syncKey = str;
        this.version = l2;
        this.payload = byteString;
        this.bizLogID = str2;
    }
}
