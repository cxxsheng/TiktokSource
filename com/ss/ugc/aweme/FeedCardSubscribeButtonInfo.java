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
public final class FeedCardSubscribeButtonInfo extends Message<FeedCardSubscribeButtonInfo, Builder> {
    public static final ProtoAdapter<FeedCardSubscribeButtonInfo> ADAPTER = new ProtoAdapter_FeedCardSubscribeButtonInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String bgColor;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String color;

    @SerializedName("is_dislike_button")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String isDislikeButton;

    @SerializedName("open_schema_config_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String openSchemaConfigId;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    public static final class ProtoAdapter_FeedCardSubscribeButtonInfo extends ProtoAdapter<FeedCardSubscribeButtonInfo> {
        public ProtoAdapter_FeedCardSubscribeButtonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribeButtonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribeButtonInfo feedCardSubscribeButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardSubscribeButtonInfo.text) + protoAdapter.encodedSizeWithTag(2, feedCardSubscribeButtonInfo.bgColor) + protoAdapter.encodedSizeWithTag(3, feedCardSubscribeButtonInfo.color) + protoAdapter.encodedSizeWithTag(4, feedCardSubscribeButtonInfo.schema) + protoAdapter.encodedSizeWithTag(5, feedCardSubscribeButtonInfo.openSchemaConfigId) + protoAdapter.encodedSizeWithTag(6, feedCardSubscribeButtonInfo.isDislikeButton) + feedCardSubscribeButtonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribeButtonInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.bg_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.open_schema_config_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.is_dislike_button(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedCardSubscribeButtonInfo feedCardSubscribeButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardSubscribeButtonInfo.text);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardSubscribeButtonInfo.bgColor);
            protoAdapter.encodeWithTag(protoWriter, 3, feedCardSubscribeButtonInfo.color);
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardSubscribeButtonInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardSubscribeButtonInfo.openSchemaConfigId);
            protoAdapter.encodeWithTag(protoWriter, 6, feedCardSubscribeButtonInfo.isDislikeButton);
            protoWriter.writeBytes(feedCardSubscribeButtonInfo.unknownFields());
        }
    }

    public FeedCardSubscribeButtonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribeButtonInfo, Builder> {
        public String bg_color;
        public String color;
        public String is_dislike_button;
        public String open_schema_config_id;
        public String schema;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribeButtonInfo build() {
            return new FeedCardSubscribeButtonInfo(this.text, this.bg_color, this.color, this.schema, this.open_schema_config_id, this.is_dislike_button, buildUnknownFields());
        }

        public Builder bg_color(String str) {
            this.bg_color = str;
            return this;
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder is_dislike_button(String str) {
            this.is_dislike_button = str;
            return this;
        }

        public Builder open_schema_config_id(String str) {
            this.open_schema_config_id = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.bgColor, this.color, this.schema, this.openSchemaConfigId, this.isDislikeButton);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.bg_color = this.bgColor;
        builder.color = this.color;
        builder.schema = this.schema;
        builder.open_schema_config_id = this.openSchemaConfigId;
        builder.is_dislike_button = this.isDislikeButton;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.bgColor != null) {
            sb.append(", bg_color=");
            sb.append(this.bgColor);
        }
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.openSchemaConfigId != null) {
            sb.append(", open_schema_config_id=");
            sb.append(this.openSchemaConfigId);
        }
        if (this.isDislikeButton != null) {
            sb.append(", is_dislike_button=");
            sb.append(this.isDislikeButton);
        }
        sb.replace(0, 2, "FeedCardSubscribeButtonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribeButtonInfo)) {
            return false;
        }
        FeedCardSubscribeButtonInfo feedCardSubscribeButtonInfo = (FeedCardSubscribeButtonInfo) obj;
        if (unknownFields().equals(feedCardSubscribeButtonInfo.unknownFields()) && Internal.equals(this.text, feedCardSubscribeButtonInfo.text) && Internal.equals(this.bgColor, feedCardSubscribeButtonInfo.bgColor) && Internal.equals(this.color, feedCardSubscribeButtonInfo.color) && Internal.equals(this.schema, feedCardSubscribeButtonInfo.schema) && Internal.equals(this.openSchemaConfigId, feedCardSubscribeButtonInfo.openSchemaConfigId) && Internal.equals(this.isDislikeButton, feedCardSubscribeButtonInfo.isDislikeButton)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribeButtonInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, str6, ByteString.EMPTY);
    }

    public FeedCardSubscribeButtonInfo(String str, String str2, String str3, String str4, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.bgColor = str2;
        this.color = str3;
        this.schema = str4;
        this.openSchemaConfigId = str5;
        this.isDislikeButton = str6;
    }
}
