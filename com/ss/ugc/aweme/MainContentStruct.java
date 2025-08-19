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
public final class MainContentStruct extends Message<MainContentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bold")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int bold;

    @SerializedName("ellipsis")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int ellipsis;

    @SerializedName("font_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String fontColor;

    @SerializedName("font_family")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int fontFamily;

    @SerializedName("font_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String fontName;

    @SerializedName("font_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int fontSize;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("truncate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int truncate;
    public static final Parcelable.Creator<MainContentStruct> CREATOR = new C445510HSg(MainContentStruct.class);
    public static final ProtoAdapter<MainContentStruct> ADAPTER = new ProtoAdapter_MainContentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeInt(this.fontSize);
        parcel.writeString(this.fontColor);
        parcel.writeInt(this.bold);
        parcel.writeInt(this.truncate);
        parcel.writeInt(this.ellipsis);
        parcel.writeInt(this.fontFamily);
        parcel.writeString(this.fontName);
    }

    public static final class ProtoAdapter_MainContentStruct extends ProtoAdapter<MainContentStruct> {
        public ProtoAdapter_MainContentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MainContentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MainContentStruct mainContentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, mainContentStruct.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(mainContentStruct.fontSize)) + protoAdapter.encodedSizeWithTag(3, mainContentStruct.fontColor) + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(mainContentStruct.bold)) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(mainContentStruct.truncate)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(mainContentStruct.ellipsis)) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(mainContentStruct.fontFamily)) + protoAdapter.encodedSizeWithTag(8, mainContentStruct.fontName) + mainContentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MainContentStruct decode(ProtoReader protoReader) {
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
                            builder.font_size(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.font_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.bold(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.truncate(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.ellipsis(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.font_family(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.font_name(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MainContentStruct mainContentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, mainContentStruct.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(mainContentStruct.fontSize));
            protoAdapter.encodeWithTag(protoWriter, 3, mainContentStruct.fontColor);
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(mainContentStruct.bold));
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(mainContentStruct.truncate));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(mainContentStruct.ellipsis));
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(mainContentStruct.fontFamily));
            protoAdapter.encodeWithTag(protoWriter, 8, mainContentStruct.fontName);
            protoWriter.writeBytes(mainContentStruct.unknownFields());
        }
    }

    public MainContentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MainContentStruct, Builder> {
        public int bold;
        public int ellipsis;
        public String font_color;
        public int font_family;
        public String font_name;
        public int font_size;
        public String text;
        public int truncate;

        @Override // com.squareup.wire.Message.Builder
        public MainContentStruct build() {
            return new MainContentStruct(this.text, Integer.valueOf(this.font_size), this.font_color, Integer.valueOf(this.bold), Integer.valueOf(this.truncate), Integer.valueOf(this.ellipsis), Integer.valueOf(this.font_family), this.font_name, buildUnknownFields());
        }

        public Builder font_color(String str) {
            this.font_color = str;
            return this;
        }

        public Builder font_name(String str) {
            this.font_name = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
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

        public Builder font_family(Integer num) {
            if (num == null) {
                return this;
            }
            this.font_family = num.intValue();
            return this;
        }

        public Builder font_size(Integer num) {
            if (num == null) {
                return this;
            }
            this.font_size = num.intValue();
            return this;
        }

        public Builder truncate(Integer num) {
            if (num == null) {
                return this;
            }
            this.truncate = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.font_size = this.fontSize;
        builder.font_color = this.fontColor;
        builder.bold = this.bold;
        builder.truncate = this.truncate;
        builder.ellipsis = this.ellipsis;
        builder.font_family = this.fontFamily;
        builder.font_name = this.fontName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, Integer.valueOf(this.fontSize), this.fontColor, Integer.valueOf(this.bold), Integer.valueOf(this.truncate), Integer.valueOf(this.ellipsis), Integer.valueOf(this.fontFamily), this.fontName);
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
        sb.append(", font_size=");
        sb.append(this.fontSize);
        if (this.fontColor != null) {
            sb.append(", font_color=");
            sb.append(this.fontColor);
        }
        sb.append(", bold=");
        sb.append(this.bold);
        sb.append(", truncate=");
        sb.append(this.truncate);
        sb.append(", ellipsis=");
        sb.append(this.ellipsis);
        sb.append(", font_family=");
        sb.append(this.fontFamily);
        if (this.fontName != null) {
            sb.append(", font_name=");
            sb.append(this.fontName);
        }
        sb.replace(0, 2, "MainContentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MainContentStruct(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.fontSize = parcel.readInt();
        this.fontColor = parcel.readString();
        this.bold = parcel.readInt();
        this.truncate = parcel.readInt();
        this.ellipsis = parcel.readInt();
        this.fontFamily = parcel.readInt();
        this.fontName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MainContentStruct)) {
            return false;
        }
        MainContentStruct mainContentStruct = (MainContentStruct) obj;
        if (unknownFields().equals(mainContentStruct.unknownFields()) && Internal.equals(this.text, mainContentStruct.text) && Internal.equals(Integer.valueOf(this.fontSize), Integer.valueOf(mainContentStruct.fontSize)) && Internal.equals(this.fontColor, mainContentStruct.fontColor) && Internal.equals(Integer.valueOf(this.bold), Integer.valueOf(mainContentStruct.bold)) && Internal.equals(Integer.valueOf(this.truncate), Integer.valueOf(mainContentStruct.truncate)) && Internal.equals(Integer.valueOf(this.ellipsis), Integer.valueOf(mainContentStruct.ellipsis)) && Internal.equals(Integer.valueOf(this.fontFamily), Integer.valueOf(mainContentStruct.fontFamily)) && Internal.equals(this.fontName, mainContentStruct.fontName)) {
            return true;
        }
        return false;
    }

    public MainContentStruct(String str, Integer num, String str2, Integer num2, Integer num3, Integer num4, Integer num5, String str3) {
        this(str, num, str2, num2, num3, num4, num5, str3, ByteString.EMPTY);
    }

    public MainContentStruct(String str, Integer num, String str2, Integer num2, Integer num3, Integer num4, Integer num5, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.fontSize = num.intValue();
        this.fontColor = str2;
        this.bold = num2.intValue();
        this.truncate = num3.intValue();
        this.ellipsis = num4.intValue();
        this.fontFamily = num5.intValue();
        this.fontName = str3;
    }
}
