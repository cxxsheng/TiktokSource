package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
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
public final class FeedCardSubscribeButtonConfig extends Message<FeedCardSubscribeButtonConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String bgColor;

    @SerializedName("border_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String borderColor;

    @SerializedName("border_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String borderWidth;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String color;

    @SerializedName("icon_svg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String iconSvg;

    @SerializedName("open_schema_config_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String openSchemaConfigId;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<FeedCardSubscribeButtonConfig> CREATOR = new C445510HSg(FeedCardSubscribeButtonConfig.class);
    public static final ProtoAdapter<FeedCardSubscribeButtonConfig> ADAPTER = new ProtoAdapter_FeedCardSubscribeButtonConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.text);
        parcel.writeString(this.bgColor);
        parcel.writeString(this.color);
        parcel.writeString(this.schema);
        parcel.writeString(this.openSchemaConfigId);
        parcel.writeString(this.iconSvg);
        parcel.writeString(this.borderWidth);
        parcel.writeString(this.borderColor);
    }

    public static final class ProtoAdapter_FeedCardSubscribeButtonConfig extends ProtoAdapter<FeedCardSubscribeButtonConfig> {
        public ProtoAdapter_FeedCardSubscribeButtonConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribeButtonConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribeButtonConfig feedCardSubscribeButtonConfig) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(feedCardSubscribeButtonConfig.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, feedCardSubscribeButtonConfig.text) + protoAdapter.encodedSizeWithTag(3, feedCardSubscribeButtonConfig.bgColor) + protoAdapter.encodedSizeWithTag(4, feedCardSubscribeButtonConfig.color) + protoAdapter.encodedSizeWithTag(5, feedCardSubscribeButtonConfig.schema) + protoAdapter.encodedSizeWithTag(6, feedCardSubscribeButtonConfig.openSchemaConfigId) + protoAdapter.encodedSizeWithTag(7, feedCardSubscribeButtonConfig.iconSvg) + protoAdapter.encodedSizeWithTag(8, feedCardSubscribeButtonConfig.borderWidth) + protoAdapter.encodedSizeWithTag(9, feedCardSubscribeButtonConfig.borderColor) + feedCardSubscribeButtonConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribeButtonConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.bg_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.open_schema_config_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.icon_svg(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.border_width(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.border_color(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedCardSubscribeButtonConfig feedCardSubscribeButtonConfig) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(feedCardSubscribeButtonConfig.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardSubscribeButtonConfig.text);
            protoAdapter.encodeWithTag(protoWriter, 3, feedCardSubscribeButtonConfig.bgColor);
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardSubscribeButtonConfig.color);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardSubscribeButtonConfig.schema);
            protoAdapter.encodeWithTag(protoWriter, 6, feedCardSubscribeButtonConfig.openSchemaConfigId);
            protoAdapter.encodeWithTag(protoWriter, 7, feedCardSubscribeButtonConfig.iconSvg);
            protoAdapter.encodeWithTag(protoWriter, 8, feedCardSubscribeButtonConfig.borderWidth);
            protoAdapter.encodeWithTag(protoWriter, 9, feedCardSubscribeButtonConfig.borderColor);
            protoWriter.writeBytes(feedCardSubscribeButtonConfig.unknownFields());
        }
    }

    public FeedCardSubscribeButtonConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribeButtonConfig, Builder> {
        public String bg_color;
        public String border_color;
        public String border_width;
        public String color;
        public String icon_svg;
        public String open_schema_config_id;
        public String schema;
        public String text;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribeButtonConfig build() {
            return new FeedCardSubscribeButtonConfig(Integer.valueOf(this.type), this.text, this.bg_color, this.color, this.schema, this.open_schema_config_id, this.icon_svg, this.border_width, this.border_color, buildUnknownFields());
        }

        public Builder bg_color(String str) {
            this.bg_color = str;
            return this;
        }

        public Builder border_color(String str) {
            this.border_color = str;
            return this;
        }

        public Builder border_width(String str) {
            this.border_width = str;
            return this;
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder icon_svg(String str) {
            this.icon_svg = str;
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

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.text = this.text;
        builder.bg_color = this.bgColor;
        builder.color = this.color;
        builder.schema = this.schema;
        builder.open_schema_config_id = this.openSchemaConfigId;
        builder.icon_svg = this.iconSvg;
        builder.border_width = this.borderWidth;
        builder.border_color = this.borderColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.text, this.bgColor, this.color, this.schema, this.openSchemaConfigId, this.iconSvg, this.borderWidth, this.borderColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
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
        if (this.iconSvg != null) {
            sb.append(", icon_svg=");
            sb.append(this.iconSvg);
        }
        if (this.borderWidth != null) {
            sb.append(", border_width=");
            sb.append(this.borderWidth);
        }
        if (this.borderColor != null) {
            sb.append(", border_color=");
            sb.append(this.borderColor);
        }
        sb.replace(0, 2, "FeedCardSubscribeButtonConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSubscribeButtonConfig(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.text = parcel.readString();
        this.bgColor = parcel.readString();
        this.color = parcel.readString();
        this.schema = parcel.readString();
        this.openSchemaConfigId = parcel.readString();
        this.iconSvg = parcel.readString();
        this.borderWidth = parcel.readString();
        this.borderColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribeButtonConfig)) {
            return false;
        }
        FeedCardSubscribeButtonConfig feedCardSubscribeButtonConfig = (FeedCardSubscribeButtonConfig) obj;
        if (unknownFields().equals(feedCardSubscribeButtonConfig.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(feedCardSubscribeButtonConfig.type)) && Internal.equals(this.text, feedCardSubscribeButtonConfig.text) && Internal.equals(this.bgColor, feedCardSubscribeButtonConfig.bgColor) && Internal.equals(this.color, feedCardSubscribeButtonConfig.color) && Internal.equals(this.schema, feedCardSubscribeButtonConfig.schema) && Internal.equals(this.openSchemaConfigId, feedCardSubscribeButtonConfig.openSchemaConfigId) && Internal.equals(this.iconSvg, feedCardSubscribeButtonConfig.iconSvg) && Internal.equals(this.borderWidth, feedCardSubscribeButtonConfig.borderWidth) && Internal.equals(this.borderColor, feedCardSubscribeButtonConfig.borderColor)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribeButtonConfig(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this(num, str, str2, str3, str4, str5, str6, str7, str8, ByteString.EMPTY);
    }

    public FeedCardSubscribeButtonConfig(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.text = str;
        this.bgColor = str2;
        this.color = str3;
        this.schema = str4;
        this.openSchemaConfigId = str5;
        this.iconSvg = str6;
        this.borderWidth = str7;
        this.borderColor = str8;
    }
}
