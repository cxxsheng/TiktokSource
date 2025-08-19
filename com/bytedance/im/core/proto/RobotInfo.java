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
public final class RobotInfo extends Message<RobotInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean enable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 99)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sec_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<RobotInfo> ADAPTER = new ProtoAdapter_RobotInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Boolean DEFAULT_ENABLE = Boolean.FALSE;

    public static final class ProtoAdapter_RobotInfo extends ProtoAdapter<RobotInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_RobotInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RobotInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RobotInfo redact(RobotInfo robotInfo) {
            Builder builderNewBuilder = robotInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RobotInfo robotInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, robotInfo.user_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, robotInfo.sec_uid) + ProtoAdapter.BOOL.encodedSizeWithTag(3, robotInfo.enable) + this.ext.encodedSizeWithTag(99, robotInfo.ext) + robotInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RobotInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 99) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.ext.putAll(this.ext.decode(protoReader));
                                }
                            } else {
                                builder.enable(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RobotInfo robotInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, robotInfo.user_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, robotInfo.sec_uid);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, robotInfo.enable);
            this.ext.encodeWithTag(protoWriter, 99, robotInfo.ext);
            protoWriter.writeBytes(robotInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RobotInfo, Builder> {
        public Boolean enable;
        public Map<String, String> ext = Internal.newMutableMap();
        public String sec_uid;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public RobotInfo build() {
            return new RobotInfo(this.user_id, this.sec_uid, this.enable, this.ext, buildUnknownFields());
        }

        public Builder enable(Boolean bool) {
            this.enable = bool;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.sec_uid;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.enable;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            }
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.sec_uid = this.sec_uid;
        builder.enable = this.enable;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.sec_uid != null) {
            sb.append(", sec_uid=");
            sb.append(this.sec_uid);
        }
        if (this.enable != null) {
            sb.append(", enable=");
            sb.append(this.enable);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "RobotInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RobotInfo)) {
            return false;
        }
        RobotInfo robotInfo = (RobotInfo) obj;
        if (unknownFields().equals(robotInfo.unknownFields()) && Internal.equals(this.user_id, robotInfo.user_id) && Internal.equals(this.sec_uid, robotInfo.sec_uid) && Internal.equals(this.enable, robotInfo.enable) && this.ext.equals(robotInfo.ext)) {
            return true;
        }
        return false;
    }

    public RobotInfo(Long l, String str, Boolean bool, Map<String, String> map) {
        this(l, str, bool, map, ByteString.EMPTY);
    }

    public RobotInfo(Long l, String str, Boolean bool, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.sec_uid = str;
        this.enable = bool;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
