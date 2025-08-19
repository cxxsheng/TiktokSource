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
public final class FeedCardActionButtonInfo extends Message<FeedCardActionButtonInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String bgColor;

    @SerializedName("border_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String borderColor;

    @SerializedName("border_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String borderWidth;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String color;

    @SerializedName("icon_svg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String iconSvg;

    @SerializedName("need_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean needShow;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<FeedCardActionButtonInfo> CREATOR = new C445510HSg(FeedCardActionButtonInfo.class);
    public static final ProtoAdapter<FeedCardActionButtonInfo> ADAPTER = new ProtoAdapter_FeedCardActionButtonInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.needShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.text);
        parcel.writeString(this.bgColor);
        parcel.writeString(this.color);
        parcel.writeString(this.schema);
        parcel.writeString(this.iconSvg);
        parcel.writeString(this.borderWidth);
        parcel.writeString(this.borderColor);
    }

    public static final class ProtoAdapter_FeedCardActionButtonInfo extends ProtoAdapter<FeedCardActionButtonInfo> {
        public ProtoAdapter_FeedCardActionButtonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardActionButtonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardActionButtonInfo feedCardActionButtonInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(feedCardActionButtonInfo.needShow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, feedCardActionButtonInfo.text) + protoAdapter.encodedSizeWithTag(3, feedCardActionButtonInfo.bgColor) + protoAdapter.encodedSizeWithTag(4, feedCardActionButtonInfo.color) + protoAdapter.encodedSizeWithTag(5, feedCardActionButtonInfo.schema) + protoAdapter.encodedSizeWithTag(6, feedCardActionButtonInfo.iconSvg) + protoAdapter.encodedSizeWithTag(7, feedCardActionButtonInfo.borderWidth) + protoAdapter.encodedSizeWithTag(8, feedCardActionButtonInfo.borderColor) + feedCardActionButtonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardActionButtonInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.need_show(ProtoAdapter.BOOL.decode(protoReader));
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
                            builder.icon_svg(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.border_width(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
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
        public void encode(ProtoWriter protoWriter, FeedCardActionButtonInfo feedCardActionButtonInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedCardActionButtonInfo.needShow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardActionButtonInfo.text);
            protoAdapter.encodeWithTag(protoWriter, 3, feedCardActionButtonInfo.bgColor);
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardActionButtonInfo.color);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardActionButtonInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 6, feedCardActionButtonInfo.iconSvg);
            protoAdapter.encodeWithTag(protoWriter, 7, feedCardActionButtonInfo.borderWidth);
            protoAdapter.encodeWithTag(protoWriter, 8, feedCardActionButtonInfo.borderColor);
            protoWriter.writeBytes(feedCardActionButtonInfo.unknownFields());
        }
    }

    public FeedCardActionButtonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardActionButtonInfo, Builder> {
        public String bg_color;
        public String border_color;
        public String border_width;
        public String color;
        public String icon_svg;
        public boolean need_show;
        public String schema;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardActionButtonInfo build() {
            return new FeedCardActionButtonInfo(Boolean.valueOf(this.need_show), this.text, this.bg_color, this.color, this.schema, this.icon_svg, this.border_width, this.border_color, buildUnknownFields());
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

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder need_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_show = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.need_show = this.needShow;
        builder.text = this.text;
        builder.bg_color = this.bgColor;
        builder.color = this.color;
        builder.schema = this.schema;
        builder.icon_svg = this.iconSvg;
        builder.border_width = this.borderWidth;
        builder.border_color = this.borderColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.needShow), this.text, this.bgColor, this.color, this.schema, this.iconSvg, this.borderWidth, this.borderColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", need_show=");
        sb.append(this.needShow);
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
        sb.replace(0, 2, "FeedCardActionButtonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardActionButtonInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needShow = z;
        this.text = parcel.readString();
        this.bgColor = parcel.readString();
        this.color = parcel.readString();
        this.schema = parcel.readString();
        this.iconSvg = parcel.readString();
        this.borderWidth = parcel.readString();
        this.borderColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardActionButtonInfo)) {
            return false;
        }
        FeedCardActionButtonInfo feedCardActionButtonInfo = (FeedCardActionButtonInfo) obj;
        if (unknownFields().equals(feedCardActionButtonInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.needShow), Boolean.valueOf(feedCardActionButtonInfo.needShow)) && Internal.equals(this.text, feedCardActionButtonInfo.text) && Internal.equals(this.bgColor, feedCardActionButtonInfo.bgColor) && Internal.equals(this.color, feedCardActionButtonInfo.color) && Internal.equals(this.schema, feedCardActionButtonInfo.schema) && Internal.equals(this.iconSvg, feedCardActionButtonInfo.iconSvg) && Internal.equals(this.borderWidth, feedCardActionButtonInfo.borderWidth) && Internal.equals(this.borderColor, feedCardActionButtonInfo.borderColor)) {
            return true;
        }
        return false;
    }

    public FeedCardActionButtonInfo(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(bool, str, str2, str3, str4, str5, str6, str7, ByteString.EMPTY);
    }

    public FeedCardActionButtonInfo(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.needShow = bool.booleanValue();
        this.text = str;
        this.bgColor = str2;
        this.color = str3;
        this.schema = str4;
        this.iconSvg = str5;
        this.borderWidth = str6;
        this.borderColor = str7;
    }
}
