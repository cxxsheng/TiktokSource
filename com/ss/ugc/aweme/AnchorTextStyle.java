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

/* loaded from: classes37.dex */
public final class AnchorTextStyle extends Message<AnchorTextStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bold")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int bold;

    @SerializedName("ellipsis")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int ellipsis;

    @SerializedName("font_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String fontColor;

    @SerializedName("font_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int fontSize;

    @SerializedName("max_len")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int maxLen;
    public static final Parcelable.Creator<AnchorTextStyle> CREATOR = new C445510HSg(AnchorTextStyle.class);
    public static final ProtoAdapter<AnchorTextStyle> ADAPTER = new ProtoAdapter_AnchorTextStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.maxLen);
        parcel.writeInt(this.fontSize);
        parcel.writeString(this.fontColor);
        parcel.writeInt(this.bold);
        parcel.writeInt(this.ellipsis);
    }

    public static final class ProtoAdapter_AnchorTextStyle extends ProtoAdapter<AnchorTextStyle> {
        public ProtoAdapter_AnchorTextStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorTextStyle.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorTextStyle decode(ProtoReader protoReader) {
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
                                        builder.ellipsis(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.bold(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.font_color(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.font_size(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.max_len(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorTextStyle anchorTextStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(anchorTextStyle.maxLen)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(anchorTextStyle.fontSize)) + ProtoAdapter.STRING.encodedSizeWithTag(3, anchorTextStyle.fontColor) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(anchorTextStyle.bold)) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(anchorTextStyle.ellipsis)) + anchorTextStyle.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorTextStyle anchorTextStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorTextStyle.maxLen));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(anchorTextStyle.fontSize));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, anchorTextStyle.fontColor);
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(anchorTextStyle.bold));
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(anchorTextStyle.ellipsis));
            protoWriter.writeBytes(anchorTextStyle.unknownFields());
        }
    }

    public AnchorTextStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorTextStyle, Builder> {
        public int bold;
        public int ellipsis;
        public String font_color;
        public int font_size;
        public int max_len;

        @Override // com.squareup.wire.Message.Builder
        public AnchorTextStyle build() {
            return new AnchorTextStyle(Integer.valueOf(this.max_len), Integer.valueOf(this.font_size), this.font_color, Integer.valueOf(this.bold), Integer.valueOf(this.ellipsis), buildUnknownFields());
        }

        public Builder font_color(String str) {
            this.font_color = str;
            return this;
        }

        public Builder bold(Integer num) {
            if (num == null) {
                return this;
            }
            this.bold = num.intValue();
            return this;
        }

        public Builder ellipsis(Integer num) {
            if (num == null) {
                return this;
            }
            this.ellipsis = num.intValue();
            return this;
        }

        public Builder font_size(Integer num) {
            if (num == null) {
                return this;
            }
            this.font_size = num.intValue();
            return this;
        }

        public Builder max_len(Integer num) {
            if (num == null) {
                return this;
            }
            this.max_len = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.maxLen), Integer.valueOf(this.fontSize), this.fontColor, Integer.valueOf(this.bold), Integer.valueOf(this.ellipsis));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.max_len = this.maxLen;
        builder.font_size = this.fontSize;
        builder.font_color = this.fontColor;
        builder.bold = this.bold;
        builder.ellipsis = this.ellipsis;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", max_len=");
        sb.append(this.maxLen);
        sb.append(", font_size=");
        sb.append(this.fontSize);
        if (this.fontColor != null) {
            sb.append(", font_color=");
            sb.append(this.fontColor);
        }
        sb.append(", bold=");
        sb.append(this.bold);
        sb.append(", ellipsis=");
        sb.append(this.ellipsis);
        sb.replace(0, 2, "AnchorTextStyle{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorTextStyle(Parcel parcel) {
        super(parcel);
        this.maxLen = parcel.readInt();
        this.fontSize = parcel.readInt();
        this.fontColor = parcel.readString();
        this.bold = parcel.readInt();
        this.ellipsis = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorTextStyle)) {
            return false;
        }
        AnchorTextStyle anchorTextStyle = (AnchorTextStyle) obj;
        if (unknownFields().equals(anchorTextStyle.unknownFields()) && Internal.equals(Integer.valueOf(this.maxLen), Integer.valueOf(anchorTextStyle.maxLen)) && Internal.equals(Integer.valueOf(this.fontSize), Integer.valueOf(anchorTextStyle.fontSize)) && Internal.equals(this.fontColor, anchorTextStyle.fontColor) && Internal.equals(Integer.valueOf(this.bold), Integer.valueOf(anchorTextStyle.bold)) && Internal.equals(Integer.valueOf(this.ellipsis), Integer.valueOf(anchorTextStyle.ellipsis))) {
            return true;
        }
        return false;
    }

    public AnchorTextStyle(Integer num, Integer num2, String str, Integer num3, Integer num4) {
        this(num, num2, str, num3, num4, ByteString.EMPTY);
    }

    public AnchorTextStyle(Integer num, Integer num2, String str, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.maxLen = num.intValue();
        this.fontSize = num2.intValue();
        this.fontColor = str;
        this.bold = num3.intValue();
        this.ellipsis = num4.intValue();
    }
}
