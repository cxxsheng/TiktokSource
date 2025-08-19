package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class EntertainmentGuidanceButtonInfo extends Message<EntertainmentGuidanceButtonInfo, Builder> {
    public static final ProtoAdapter<EntertainmentGuidanceButtonInfo> ADAPTER = new ProtoAdapter_EntertainmentGuidanceButtonInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("button_info")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", tag = 1)
    public EntertainmentButtonInfo buttonInfo;

    @SerializedName("switch_config")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentGuidanceButtonSwitchConfig#ADAPTER", tag = 2)
    public EntertainmentGuidanceButtonSwitchConfig switchConfig;

    public static final class ProtoAdapter_EntertainmentGuidanceButtonInfo extends ProtoAdapter<EntertainmentGuidanceButtonInfo> {
        public ProtoAdapter_EntertainmentGuidanceButtonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentGuidanceButtonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentGuidanceButtonInfo entertainmentGuidanceButtonInfo) {
            return EntertainmentButtonInfo.ADAPTER.encodedSizeWithTag(1, entertainmentGuidanceButtonInfo.buttonInfo) + EntertainmentGuidanceButtonSwitchConfig.ADAPTER.encodedSizeWithTag(2, entertainmentGuidanceButtonInfo.switchConfig) + entertainmentGuidanceButtonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentGuidanceButtonInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.switch_config(EntertainmentGuidanceButtonSwitchConfig.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.button_info(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentGuidanceButtonInfo entertainmentGuidanceButtonInfo) {
            EntertainmentButtonInfo.ADAPTER.encodeWithTag(protoWriter, 1, entertainmentGuidanceButtonInfo.buttonInfo);
            EntertainmentGuidanceButtonSwitchConfig.ADAPTER.encodeWithTag(protoWriter, 2, entertainmentGuidanceButtonInfo.switchConfig);
            protoWriter.writeBytes(entertainmentGuidanceButtonInfo.unknownFields());
        }
    }

    public EntertainmentGuidanceButtonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentGuidanceButtonInfo, Builder> {
        public EntertainmentButtonInfo button_info;
        public EntertainmentGuidanceButtonSwitchConfig switch_config;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentGuidanceButtonInfo build() {
            return new EntertainmentGuidanceButtonInfo(this.button_info, this.switch_config, buildUnknownFields());
        }

        public Builder button_info(EntertainmentButtonInfo entertainmentButtonInfo) {
            this.button_info = entertainmentButtonInfo;
            return this;
        }

        public Builder switch_config(EntertainmentGuidanceButtonSwitchConfig entertainmentGuidanceButtonSwitchConfig) {
            this.switch_config = entertainmentGuidanceButtonSwitchConfig;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.button_info = this.buttonInfo;
        builder.switch_config = this.switchConfig;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.buttonInfo, this.switchConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.buttonInfo != null) {
            sb.append(", button_info=");
            sb.append(this.buttonInfo);
        }
        if (this.switchConfig != null) {
            sb.append(", switch_config=");
            sb.append(this.switchConfig);
        }
        sb.replace(0, 2, "EntertainmentGuidanceButtonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentGuidanceButtonInfo)) {
            return false;
        }
        EntertainmentGuidanceButtonInfo entertainmentGuidanceButtonInfo = (EntertainmentGuidanceButtonInfo) obj;
        if (unknownFields().equals(entertainmentGuidanceButtonInfo.unknownFields()) && Internal.equals(this.buttonInfo, entertainmentGuidanceButtonInfo.buttonInfo) && Internal.equals(this.switchConfig, entertainmentGuidanceButtonInfo.switchConfig)) {
            return true;
        }
        return false;
    }

    public EntertainmentGuidanceButtonInfo(EntertainmentButtonInfo entertainmentButtonInfo, EntertainmentGuidanceButtonSwitchConfig entertainmentGuidanceButtonSwitchConfig) {
        this(entertainmentButtonInfo, entertainmentGuidanceButtonSwitchConfig, ByteString.EMPTY);
    }

    public EntertainmentGuidanceButtonInfo(EntertainmentButtonInfo entertainmentButtonInfo, EntertainmentGuidanceButtonSwitchConfig entertainmentGuidanceButtonSwitchConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonInfo = entertainmentButtonInfo;
        this.switchConfig = entertainmentGuidanceButtonSwitchConfig;
    }
}
