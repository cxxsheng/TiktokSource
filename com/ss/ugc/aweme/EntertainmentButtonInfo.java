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
public final class EntertainmentButtonInfo extends Message<EntertainmentButtonInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("combine_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int combineType;

    @SerializedName("guide_watch_all_switch_config")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonSwitchConfig#ADAPTER", tag = 7)
    public EntertainmentButtonSwitchConfig guideWatchAllSwitchConfig;

    @SerializedName("rich_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String richText;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("text_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String textColor;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int type;
    public static final Parcelable.Creator<EntertainmentButtonInfo> CREATOR = new C445510HSg(EntertainmentButtonInfo.class);
    public static final ProtoAdapter<EntertainmentButtonInfo> ADAPTER = new ProtoAdapter_EntertainmentButtonInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeInt(this.type);
        parcel.writeString(this.schema);
        parcel.writeString(this.richText);
        parcel.writeInt(this.combineType);
        parcel.writeString(this.textColor);
        parcel.writeParcelable(this.guideWatchAllSwitchConfig, i);
    }

    public static final class ProtoAdapter_EntertainmentButtonInfo extends ProtoAdapter<EntertainmentButtonInfo> {
        public ProtoAdapter_EntertainmentButtonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentButtonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentButtonInfo entertainmentButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, entertainmentButtonInfo.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(entertainmentButtonInfo.type)) + protoAdapter.encodedSizeWithTag(3, entertainmentButtonInfo.schema) + protoAdapter.encodedSizeWithTag(4, entertainmentButtonInfo.richText) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(entertainmentButtonInfo.combineType)) + protoAdapter.encodedSizeWithTag(6, entertainmentButtonInfo.textColor) + EntertainmentButtonSwitchConfig.ADAPTER.encodedSizeWithTag(7, entertainmentButtonInfo.guideWatchAllSwitchConfig) + entertainmentButtonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentButtonInfo decode(ProtoReader protoReader) {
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
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.rich_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.combine_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.text_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.guide_watch_all_switch_config(EntertainmentButtonSwitchConfig.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, EntertainmentButtonInfo entertainmentButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, entertainmentButtonInfo.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(entertainmentButtonInfo.type));
            protoAdapter.encodeWithTag(protoWriter, 3, entertainmentButtonInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 4, entertainmentButtonInfo.richText);
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(entertainmentButtonInfo.combineType));
            protoAdapter.encodeWithTag(protoWriter, 6, entertainmentButtonInfo.textColor);
            EntertainmentButtonSwitchConfig.ADAPTER.encodeWithTag(protoWriter, 7, entertainmentButtonInfo.guideWatchAllSwitchConfig);
            protoWriter.writeBytes(entertainmentButtonInfo.unknownFields());
        }
    }

    public EntertainmentButtonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentButtonInfo, Builder> {
        public int combine_type;
        public EntertainmentButtonSwitchConfig guide_watch_all_switch_config;
        public String rich_text;
        public String schema;
        public String text;
        public String text_color;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentButtonInfo build() {
            return new EntertainmentButtonInfo(this.text, Integer.valueOf(this.type), this.schema, this.rich_text, Integer.valueOf(this.combine_type), this.text_color, this.guide_watch_all_switch_config, buildUnknownFields());
        }

        public Builder guide_watch_all_switch_config(EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig) {
            this.guide_watch_all_switch_config = entertainmentButtonSwitchConfig;
            return this;
        }

        public Builder rich_text(String str) {
            this.rich_text = str;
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

        public Builder text_color(String str) {
            this.text_color = str;
            return this;
        }

        public Builder combine_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.combine_type = num.intValue();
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
        builder.text = this.text;
        builder.type = this.type;
        builder.schema = this.schema;
        builder.rich_text = this.richText;
        builder.combine_type = this.combineType;
        builder.text_color = this.textColor;
        builder.guide_watch_all_switch_config = this.guideWatchAllSwitchConfig;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, Integer.valueOf(this.type), this.schema, this.richText, Integer.valueOf(this.combineType), this.textColor, this.guideWatchAllSwitchConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", type=");
        sb.append(this.type);
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.richText != null) {
            sb.append(", rich_text=");
            sb.append(this.richText);
        }
        sb.append(", combine_type=");
        sb.append(this.combineType);
        if (this.textColor != null) {
            sb.append(", text_color=");
            sb.append(this.textColor);
        }
        if (this.guideWatchAllSwitchConfig != null) {
            sb.append(", guide_watch_all_switch_config=");
            sb.append(this.guideWatchAllSwitchConfig);
        }
        sb.replace(0, 2, "EntertainmentButtonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentButtonInfo(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.type = parcel.readInt();
        this.schema = parcel.readString();
        this.richText = parcel.readString();
        this.combineType = parcel.readInt();
        this.textColor = parcel.readString();
        this.guideWatchAllSwitchConfig = (EntertainmentButtonSwitchConfig) parcel.readParcelable(EntertainmentButtonSwitchConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentButtonInfo)) {
            return false;
        }
        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) obj;
        if (unknownFields().equals(entertainmentButtonInfo.unknownFields()) && Internal.equals(this.text, entertainmentButtonInfo.text) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(entertainmentButtonInfo.type)) && Internal.equals(this.schema, entertainmentButtonInfo.schema) && Internal.equals(this.richText, entertainmentButtonInfo.richText) && Internal.equals(Integer.valueOf(this.combineType), Integer.valueOf(entertainmentButtonInfo.combineType)) && Internal.equals(this.textColor, entertainmentButtonInfo.textColor) && Internal.equals(this.guideWatchAllSwitchConfig, entertainmentButtonInfo.guideWatchAllSwitchConfig)) {
            return true;
        }
        return false;
    }

    public EntertainmentButtonInfo(String str, Integer num, String str2, String str3, Integer num2, String str4, EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig) {
        this(str, num, str2, str3, num2, str4, entertainmentButtonSwitchConfig, ByteString.EMPTY);
    }

    public EntertainmentButtonInfo(String str, Integer num, String str2, String str3, Integer num2, String str4, EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.type = num.intValue();
        this.schema = str2;
        this.richText = str3;
        this.combineType = num2.intValue();
        this.textColor = str4;
        this.guideWatchAllSwitchConfig = entertainmentButtonSwitchConfig;
    }
}
