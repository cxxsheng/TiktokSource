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
public final class FeedCardSubscribeButtonConfigGroup extends Message<FeedCardSubscribeButtonConfigGroup, Builder> {
    public static final ProtoAdapter<FeedCardSubscribeButtonConfigGroup> ADAPTER = new ProtoAdapter_FeedCardSubscribeButtonConfigGroup();
    public static final long serialVersionUID = 0;

    @SerializedName("button_config")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribeButtonConfig#ADAPTER", tag = 3)
    public FeedCardSubscribeButtonConfig buttonConfig;

    @SerializedName("button_config_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String buttonConfigId;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int status;

    public static final class ProtoAdapter_FeedCardSubscribeButtonConfigGroup extends ProtoAdapter<FeedCardSubscribeButtonConfigGroup> {
        public ProtoAdapter_FeedCardSubscribeButtonConfigGroup() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribeButtonConfigGroup.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribeButtonConfigGroup feedCardSubscribeButtonConfigGroup) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, feedCardSubscribeButtonConfigGroup.buttonConfigId) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(feedCardSubscribeButtonConfigGroup.status)) + FeedCardSubscribeButtonConfig.ADAPTER.encodedSizeWithTag(3, feedCardSubscribeButtonConfigGroup.buttonConfig) + feedCardSubscribeButtonConfigGroup.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribeButtonConfigGroup decode(ProtoReader protoReader) {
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
                                builder.button_config(FeedCardSubscribeButtonConfig.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.button_config_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSubscribeButtonConfigGroup feedCardSubscribeButtonConfigGroup) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, feedCardSubscribeButtonConfigGroup.buttonConfigId);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(feedCardSubscribeButtonConfigGroup.status));
            FeedCardSubscribeButtonConfig.ADAPTER.encodeWithTag(protoWriter, 3, feedCardSubscribeButtonConfigGroup.buttonConfig);
            protoWriter.writeBytes(feedCardSubscribeButtonConfigGroup.unknownFields());
        }
    }

    public FeedCardSubscribeButtonConfigGroup() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribeButtonConfigGroup, Builder> {
        public FeedCardSubscribeButtonConfig button_config;
        public String button_config_id;
        public int status;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribeButtonConfigGroup build() {
            return new FeedCardSubscribeButtonConfigGroup(this.button_config_id, Integer.valueOf(this.status), this.button_config, buildUnknownFields());
        }

        public Builder button_config(FeedCardSubscribeButtonConfig feedCardSubscribeButtonConfig) {
            this.button_config = feedCardSubscribeButtonConfig;
            return this;
        }

        public Builder button_config_id(String str) {
            this.button_config_id = str;
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.button_config_id = this.buttonConfigId;
        builder.status = this.status;
        builder.button_config = this.buttonConfig;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.buttonConfigId, Integer.valueOf(this.status), this.buttonConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.buttonConfigId != null) {
            sb.append(", button_config_id=");
            sb.append(this.buttonConfigId);
        }
        sb.append(", status=");
        sb.append(this.status);
        if (this.buttonConfig != null) {
            sb.append(", button_config=");
            sb.append(this.buttonConfig);
        }
        sb.replace(0, 2, "FeedCardSubscribeButtonConfigGroup{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribeButtonConfigGroup)) {
            return false;
        }
        FeedCardSubscribeButtonConfigGroup feedCardSubscribeButtonConfigGroup = (FeedCardSubscribeButtonConfigGroup) obj;
        if (unknownFields().equals(feedCardSubscribeButtonConfigGroup.unknownFields()) && Internal.equals(this.buttonConfigId, feedCardSubscribeButtonConfigGroup.buttonConfigId) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(feedCardSubscribeButtonConfigGroup.status)) && Internal.equals(this.buttonConfig, feedCardSubscribeButtonConfigGroup.buttonConfig)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribeButtonConfigGroup(String str, Integer num, FeedCardSubscribeButtonConfig feedCardSubscribeButtonConfig) {
        this(str, num, feedCardSubscribeButtonConfig, ByteString.EMPTY);
    }

    public FeedCardSubscribeButtonConfigGroup(String str, Integer num, FeedCardSubscribeButtonConfig feedCardSubscribeButtonConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonConfigId = str;
        this.status = num.intValue();
        this.buttonConfig = feedCardSubscribeButtonConfig;
    }
}
