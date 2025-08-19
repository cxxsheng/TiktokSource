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
public final class FeedCardDislikeButtonInfo extends Message<FeedCardDislikeButtonInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String bgColor;

    @SerializedName("border_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String borderColor;

    @SerializedName("border_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String borderWidth;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String color;

    @SerializedName("icon_svg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String iconSvg;

    @SerializedName("need_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean needShow;
    public static final Parcelable.Creator<FeedCardDislikeButtonInfo> CREATOR = new C445510HSg(FeedCardDislikeButtonInfo.class);
    public static final ProtoAdapter<FeedCardDislikeButtonInfo> ADAPTER = new ProtoAdapter_FeedCardDislikeButtonInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.bgColor);
        parcel.writeString(this.color);
        parcel.writeByte(this.needShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.iconSvg);
        parcel.writeString(this.borderWidth);
        parcel.writeString(this.borderColor);
    }

    public static final class ProtoAdapter_FeedCardDislikeButtonInfo extends ProtoAdapter<FeedCardDislikeButtonInfo> {
        public ProtoAdapter_FeedCardDislikeButtonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardDislikeButtonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardDislikeButtonInfo feedCardDislikeButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardDislikeButtonInfo.bgColor) + protoAdapter.encodedSizeWithTag(2, feedCardDislikeButtonInfo.color) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(feedCardDislikeButtonInfo.needShow)) + protoAdapter.encodedSizeWithTag(4, feedCardDislikeButtonInfo.iconSvg) + protoAdapter.encodedSizeWithTag(5, feedCardDislikeButtonInfo.borderWidth) + protoAdapter.encodedSizeWithTag(6, feedCardDislikeButtonInfo.borderColor) + feedCardDislikeButtonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardDislikeButtonInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.bg_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.need_show(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.icon_svg(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.border_width(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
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
        public void encode(ProtoWriter protoWriter, FeedCardDislikeButtonInfo feedCardDislikeButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardDislikeButtonInfo.bgColor);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardDislikeButtonInfo.color);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(feedCardDislikeButtonInfo.needShow));
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardDislikeButtonInfo.iconSvg);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardDislikeButtonInfo.borderWidth);
            protoAdapter.encodeWithTag(protoWriter, 6, feedCardDislikeButtonInfo.borderColor);
            protoWriter.writeBytes(feedCardDislikeButtonInfo.unknownFields());
        }
    }

    public FeedCardDislikeButtonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardDislikeButtonInfo, Builder> {
        public String bg_color;
        public String border_color;
        public String border_width;
        public String color;
        public String icon_svg;
        public boolean need_show;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardDislikeButtonInfo build() {
            return new FeedCardDislikeButtonInfo(this.bg_color, this.color, Boolean.valueOf(this.need_show), this.icon_svg, this.border_width, this.border_color, buildUnknownFields());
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

        public Builder need_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_show = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.bgColor, this.color, Boolean.valueOf(this.needShow), this.iconSvg, this.borderWidth, this.borderColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.bg_color = this.bgColor;
        builder.color = this.color;
        builder.need_show = this.needShow;
        builder.icon_svg = this.iconSvg;
        builder.border_width = this.borderWidth;
        builder.border_color = this.borderColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.bgColor != null) {
            sb.append(", bg_color=");
            sb.append(this.bgColor);
        }
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.append(", need_show=");
        sb.append(this.needShow);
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
        sb.replace(0, 2, "FeedCardDislikeButtonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardDislikeButtonInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.bgColor = parcel.readString();
        this.color = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needShow = z;
        this.iconSvg = parcel.readString();
        this.borderWidth = parcel.readString();
        this.borderColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardDislikeButtonInfo)) {
            return false;
        }
        FeedCardDislikeButtonInfo feedCardDislikeButtonInfo = (FeedCardDislikeButtonInfo) obj;
        if (unknownFields().equals(feedCardDislikeButtonInfo.unknownFields()) && Internal.equals(this.bgColor, feedCardDislikeButtonInfo.bgColor) && Internal.equals(this.color, feedCardDislikeButtonInfo.color) && Internal.equals(Boolean.valueOf(this.needShow), Boolean.valueOf(feedCardDislikeButtonInfo.needShow)) && Internal.equals(this.iconSvg, feedCardDislikeButtonInfo.iconSvg) && Internal.equals(this.borderWidth, feedCardDislikeButtonInfo.borderWidth) && Internal.equals(this.borderColor, feedCardDislikeButtonInfo.borderColor)) {
            return true;
        }
        return false;
    }

    public FeedCardDislikeButtonInfo(String str, String str2, Boolean bool, String str3, String str4, String str5) {
        this(str, str2, bool, str3, str4, str5, ByteString.EMPTY);
    }

    public FeedCardDislikeButtonInfo(String str, String str2, Boolean bool, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.bgColor = str;
        this.color = str2;
        this.needShow = bool.booleanValue();
        this.iconSvg = str3;
        this.borderWidth = str4;
        this.borderColor = str5;
    }
}
