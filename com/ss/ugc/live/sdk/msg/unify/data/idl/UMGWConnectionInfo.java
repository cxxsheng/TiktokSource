package com.ss.ugc.live.sdk.msg.unify.data.idl;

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
public final class UMGWConnectionInfo extends AndroidMessage<UMGWConnectionInfo, Builder> {
    public static final ProtoAdapter<UMGWConnectionInfo> ADAPTER;
    public static final Parcelable.Creator<UMGWConnectionInfo> CREATOR;
    public static final Long DEFAULT_FETCH_INTERVAL;
    public static final Integer DEFAULT_FETCH_TYPE;
    public static final Long DEFAULT_HEARTBEAT_DURATION;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long fetch_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer fetch_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long heartbeat_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String wss_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String wss_url_v2;

    public static final class ProtoAdapter_UMGWConnectionInfo extends ProtoAdapter<UMGWConnectionInfo> {
        public ProtoAdapter_UMGWConnectionInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWConnectionInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWConnectionInfo redact(UMGWConnectionInfo uMGWConnectionInfo) {
            Builder builderNewBuilder = uMGWConnectionInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWConnectionInfo uMGWConnectionInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, uMGWConnectionInfo.fetch_interval) + ProtoAdapter.INT32.encodedSizeWithTag(2, uMGWConnectionInfo.fetch_type);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, uMGWConnectionInfo.wss_url) + protoAdapter.encodedSizeWithTag(4, uMGWConnectionInfo.heartbeat_duration) + protoAdapter2.encodedSizeWithTag(5, uMGWConnectionInfo.wss_url_v2) + uMGWConnectionInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWConnectionInfo decode(ProtoReader protoReader) {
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
                                        builder.wss_url_v2(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.heartbeat_duration(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.wss_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.fetch_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.fetch_interval(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWConnectionInfo uMGWConnectionInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, uMGWConnectionInfo.fetch_interval);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, uMGWConnectionInfo.fetch_type);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, uMGWConnectionInfo.wss_url);
            protoAdapter.encodeWithTag(protoWriter, 4, uMGWConnectionInfo.heartbeat_duration);
            protoAdapter2.encodeWithTag(protoWriter, 5, uMGWConnectionInfo.wss_url_v2);
            protoWriter.writeBytes(uMGWConnectionInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWConnectionInfo, Builder> {
        public Long fetch_interval = 0L;
        public Integer fetch_type = 0;
        public String wss_url = "";
        public Long heartbeat_duration = 0L;
        public String wss_url_v2 = "";

        @Override // com.squareup.wire.Message.Builder
        public UMGWConnectionInfo build() {
            return new UMGWConnectionInfo(this.fetch_interval, this.fetch_type, this.wss_url, this.heartbeat_duration, this.wss_url_v2, buildUnknownFields());
        }

        public Builder fetch_interval(Long l) {
            this.fetch_interval = l;
            return this;
        }

        public Builder fetch_type(Integer num) {
            this.fetch_type = num;
            return this;
        }

        public Builder heartbeat_duration(Long l) {
            this.heartbeat_duration = l;
            return this;
        }

        public Builder wss_url(String str) {
            this.wss_url = str;
            return this;
        }

        public Builder wss_url_v2(String str) {
            this.wss_url_v2 = str;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWConnectionInfo protoAdapter_UMGWConnectionInfo = new ProtoAdapter_UMGWConnectionInfo();
        ADAPTER = protoAdapter_UMGWConnectionInfo;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWConnectionInfo);
        DEFAULT_FETCH_INTERVAL = 0L;
        DEFAULT_FETCH_TYPE = 0;
        DEFAULT_HEARTBEAT_DURATION = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.fetch_interval = this.fetch_interval;
        builder.fetch_type = this.fetch_type;
        builder.wss_url = this.wss_url;
        builder.heartbeat_duration = this.heartbeat_duration;
        builder.wss_url_v2 = this.wss_url_v2;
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
            Long l = this.fetch_interval;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Integer num = this.fetch_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.wss_url;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.heartbeat_duration;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.wss_url_v2;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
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
        if (this.fetch_interval != null) {
            sb.append(", fetch_interval=");
            sb.append(this.fetch_interval);
        }
        if (this.fetch_type != null) {
            sb.append(", fetch_type=");
            sb.append(this.fetch_type);
        }
        if (this.wss_url != null) {
            sb.append(", wss_url=");
            sb.append(this.wss_url);
        }
        if (this.heartbeat_duration != null) {
            sb.append(", heartbeat_duration=");
            sb.append(this.heartbeat_duration);
        }
        if (this.wss_url_v2 != null) {
            sb.append(", wss_url_v2=");
            sb.append(this.wss_url_v2);
        }
        sb.replace(0, 2, "UMGWConnectionInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWConnectionInfo)) {
            return false;
        }
        UMGWConnectionInfo uMGWConnectionInfo = (UMGWConnectionInfo) obj;
        if (unknownFields().equals(uMGWConnectionInfo.unknownFields()) && Internal.equals(this.fetch_interval, uMGWConnectionInfo.fetch_interval) && Internal.equals(this.fetch_type, uMGWConnectionInfo.fetch_type) && Internal.equals(this.wss_url, uMGWConnectionInfo.wss_url) && Internal.equals(this.heartbeat_duration, uMGWConnectionInfo.heartbeat_duration) && Internal.equals(this.wss_url_v2, uMGWConnectionInfo.wss_url_v2)) {
            return true;
        }
        return false;
    }

    public UMGWConnectionInfo(Long l, Integer num, String str, Long l2, String str2) {
        this(l, num, str, l2, str2, ByteString.EMPTY);
    }

    public UMGWConnectionInfo(Long l, Integer num, String str, Long l2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.fetch_interval = l;
        this.fetch_type = num;
        this.wss_url = str;
        this.heartbeat_duration = l2;
        this.wss_url_v2 = str2;
    }
}
