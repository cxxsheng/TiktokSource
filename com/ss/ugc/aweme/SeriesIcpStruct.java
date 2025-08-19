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
public final class SeriesIcpStruct extends Message<SeriesIcpStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("card_font_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int cardFontSize;

    @SerializedName("card_pos")
    @WireField(adapter = "com.ss.ugc.aweme.SeriesIcpPosStruct#ADAPTER", tag = 8)
    public SeriesIcpPosStruct cardPos;

    @SerializedName("disappear_time_sec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int disappearTimeSec;

    @SerializedName("font_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String fontColor;

    @SerializedName("font_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int fontSize;

    @SerializedName("horizonal_pos")
    @WireField(adapter = "com.ss.ugc.aweme.SeriesIcpPosStruct#ADAPTER", tag = 1)
    public SeriesIcpPosStruct horizonalPos;

    @SerializedName("icp_number")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String icpNumber;

    @SerializedName("icp_number_split")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String icpNumberSplit;

    @SerializedName("start_time_sec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int startTimeSec;

    @SerializedName("vertical_pos")
    @WireField(adapter = "com.ss.ugc.aweme.SeriesIcpPosStruct#ADAPTER", tag = 2)
    public SeriesIcpPosStruct verticalPos;
    public static final Parcelable.Creator<SeriesIcpStruct> CREATOR = new C445510HSg(SeriesIcpStruct.class);
    public static final ProtoAdapter<SeriesIcpStruct> ADAPTER = new ProtoAdapter_SeriesIcpStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.horizonalPos, i);
        parcel.writeParcelable(this.verticalPos, i);
        parcel.writeString(this.fontColor);
        parcel.writeInt(this.fontSize);
        parcel.writeInt(this.startTimeSec);
        parcel.writeInt(this.disappearTimeSec);
        parcel.writeString(this.icpNumber);
        parcel.writeParcelable(this.cardPos, i);
        parcel.writeString(this.icpNumberSplit);
        parcel.writeInt(this.cardFontSize);
    }

    public static final class ProtoAdapter_SeriesIcpStruct extends ProtoAdapter<SeriesIcpStruct> {
        public ProtoAdapter_SeriesIcpStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesIcpStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesIcpStruct seriesIcpStruct) {
            ProtoAdapter<SeriesIcpPosStruct> protoAdapter = SeriesIcpPosStruct.ADAPTER;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, seriesIcpStruct.horizonalPos) + protoAdapter.encodedSizeWithTag(2, seriesIcpStruct.verticalPos);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, seriesIcpStruct.fontColor);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, Integer.valueOf(seriesIcpStruct.fontSize)) + protoAdapter3.encodedSizeWithTag(5, Integer.valueOf(seriesIcpStruct.startTimeSec)) + protoAdapter3.encodedSizeWithTag(6, Integer.valueOf(seriesIcpStruct.disappearTimeSec)) + protoAdapter2.encodedSizeWithTag(7, seriesIcpStruct.icpNumber) + protoAdapter.encodedSizeWithTag(8, seriesIcpStruct.cardPos) + protoAdapter2.encodedSizeWithTag(9, seriesIcpStruct.icpNumberSplit) + protoAdapter3.encodedSizeWithTag(10, Integer.valueOf(seriesIcpStruct.cardFontSize)) + seriesIcpStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesIcpStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.horizonal_pos(SeriesIcpPosStruct.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.vertical_pos(SeriesIcpPosStruct.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.font_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.font_size(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.start_time_sec(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.disappear_time_sec(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.icp_number(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.card_pos(SeriesIcpPosStruct.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.icp_number_split(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.card_font_size(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SeriesIcpStruct seriesIcpStruct) {
            ProtoAdapter<SeriesIcpPosStruct> protoAdapter = SeriesIcpPosStruct.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesIcpStruct.horizonalPos);
            protoAdapter.encodeWithTag(protoWriter, 2, seriesIcpStruct.verticalPos);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, seriesIcpStruct.fontColor);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 4, Integer.valueOf(seriesIcpStruct.fontSize));
            protoAdapter3.encodeWithTag(protoWriter, 5, Integer.valueOf(seriesIcpStruct.startTimeSec));
            protoAdapter3.encodeWithTag(protoWriter, 6, Integer.valueOf(seriesIcpStruct.disappearTimeSec));
            protoAdapter2.encodeWithTag(protoWriter, 7, seriesIcpStruct.icpNumber);
            protoAdapter.encodeWithTag(protoWriter, 8, seriesIcpStruct.cardPos);
            protoAdapter2.encodeWithTag(protoWriter, 9, seriesIcpStruct.icpNumberSplit);
            protoAdapter3.encodeWithTag(protoWriter, 10, Integer.valueOf(seriesIcpStruct.cardFontSize));
            protoWriter.writeBytes(seriesIcpStruct.unknownFields());
        }
    }

    public SeriesIcpStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesIcpStruct, Builder> {
        public int card_font_size;
        public SeriesIcpPosStruct card_pos;
        public int disappear_time_sec;
        public String font_color;
        public int font_size;
        public SeriesIcpPosStruct horizonal_pos;
        public String icp_number;
        public String icp_number_split;
        public int start_time_sec;
        public SeriesIcpPosStruct vertical_pos;

        @Override // com.squareup.wire.Message.Builder
        public SeriesIcpStruct build() {
            return new SeriesIcpStruct(this.horizonal_pos, this.vertical_pos, this.font_color, Integer.valueOf(this.font_size), Integer.valueOf(this.start_time_sec), Integer.valueOf(this.disappear_time_sec), this.icp_number, this.card_pos, this.icp_number_split, Integer.valueOf(this.card_font_size), buildUnknownFields());
        }

        public Builder card_pos(SeriesIcpPosStruct seriesIcpPosStruct) {
            this.card_pos = seriesIcpPosStruct;
            return this;
        }

        public Builder font_color(String str) {
            this.font_color = str;
            return this;
        }

        public Builder horizonal_pos(SeriesIcpPosStruct seriesIcpPosStruct) {
            this.horizonal_pos = seriesIcpPosStruct;
            return this;
        }

        public Builder icp_number(String str) {
            this.icp_number = str;
            return this;
        }

        public Builder icp_number_split(String str) {
            this.icp_number_split = str;
            return this;
        }

        public Builder vertical_pos(SeriesIcpPosStruct seriesIcpPosStruct) {
            this.vertical_pos = seriesIcpPosStruct;
            return this;
        }

        public Builder card_font_size(Integer num) {
            if (num == null) {
                return this;
            }
            this.card_font_size = num.intValue();
            return this;
        }

        public Builder disappear_time_sec(Integer num) {
            if (num == null) {
                return this;
            }
            this.disappear_time_sec = num.intValue();
            return this;
        }

        public Builder font_size(Integer num) {
            if (num == null) {
                return this;
            }
            this.font_size = num.intValue();
            return this;
        }

        public Builder start_time_sec(Integer num) {
            if (num == null) {
                return this;
            }
            this.start_time_sec = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.horizonal_pos = this.horizonalPos;
        builder.vertical_pos = this.verticalPos;
        builder.font_color = this.fontColor;
        builder.font_size = this.fontSize;
        builder.start_time_sec = this.startTimeSec;
        builder.disappear_time_sec = this.disappearTimeSec;
        builder.icp_number = this.icpNumber;
        builder.card_pos = this.cardPos;
        builder.icp_number_split = this.icpNumberSplit;
        builder.card_font_size = this.cardFontSize;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.horizonalPos, this.verticalPos, this.fontColor, Integer.valueOf(this.fontSize), Integer.valueOf(this.startTimeSec), Integer.valueOf(this.disappearTimeSec), this.icpNumber, this.cardPos, this.icpNumberSplit, Integer.valueOf(this.cardFontSize));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.horizonalPos != null) {
            sb.append(", horizonal_pos=");
            sb.append(this.horizonalPos);
        }
        if (this.verticalPos != null) {
            sb.append(", vertical_pos=");
            sb.append(this.verticalPos);
        }
        if (this.fontColor != null) {
            sb.append(", font_color=");
            sb.append(this.fontColor);
        }
        sb.append(", font_size=");
        sb.append(this.fontSize);
        sb.append(", start_time_sec=");
        sb.append(this.startTimeSec);
        sb.append(", disappear_time_sec=");
        sb.append(this.disappearTimeSec);
        if (this.icpNumber != null) {
            sb.append(", icp_number=");
            sb.append(this.icpNumber);
        }
        if (this.cardPos != null) {
            sb.append(", card_pos=");
            sb.append(this.cardPos);
        }
        if (this.icpNumberSplit != null) {
            sb.append(", icp_number_split=");
            sb.append(this.icpNumberSplit);
        }
        sb.append(", card_font_size=");
        sb.append(this.cardFontSize);
        sb.replace(0, 2, "SeriesIcpStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesIcpStruct(Parcel parcel) {
        super(parcel);
        this.horizonalPos = (SeriesIcpPosStruct) parcel.readParcelable(SeriesIcpPosStruct.class.getClassLoader());
        this.verticalPos = (SeriesIcpPosStruct) parcel.readParcelable(SeriesIcpPosStruct.class.getClassLoader());
        this.fontColor = parcel.readString();
        this.fontSize = parcel.readInt();
        this.startTimeSec = parcel.readInt();
        this.disappearTimeSec = parcel.readInt();
        this.icpNumber = parcel.readString();
        this.cardPos = (SeriesIcpPosStruct) parcel.readParcelable(SeriesIcpPosStruct.class.getClassLoader());
        this.icpNumberSplit = parcel.readString();
        this.cardFontSize = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesIcpStruct)) {
            return false;
        }
        SeriesIcpStruct seriesIcpStruct = (SeriesIcpStruct) obj;
        if (unknownFields().equals(seriesIcpStruct.unknownFields()) && Internal.equals(this.horizonalPos, seriesIcpStruct.horizonalPos) && Internal.equals(this.verticalPos, seriesIcpStruct.verticalPos) && Internal.equals(this.fontColor, seriesIcpStruct.fontColor) && Internal.equals(Integer.valueOf(this.fontSize), Integer.valueOf(seriesIcpStruct.fontSize)) && Internal.equals(Integer.valueOf(this.startTimeSec), Integer.valueOf(seriesIcpStruct.startTimeSec)) && Internal.equals(Integer.valueOf(this.disappearTimeSec), Integer.valueOf(seriesIcpStruct.disappearTimeSec)) && Internal.equals(this.icpNumber, seriesIcpStruct.icpNumber) && Internal.equals(this.cardPos, seriesIcpStruct.cardPos) && Internal.equals(this.icpNumberSplit, seriesIcpStruct.icpNumberSplit) && Internal.equals(Integer.valueOf(this.cardFontSize), Integer.valueOf(seriesIcpStruct.cardFontSize))) {
            return true;
        }
        return false;
    }

    public SeriesIcpStruct(SeriesIcpPosStruct seriesIcpPosStruct, SeriesIcpPosStruct seriesIcpPosStruct2, String str, Integer num, Integer num2, Integer num3, String str2, SeriesIcpPosStruct seriesIcpPosStruct3, String str3, Integer num4) {
        this(seriesIcpPosStruct, seriesIcpPosStruct2, str, num, num2, num3, str2, seriesIcpPosStruct3, str3, num4, ByteString.EMPTY);
    }

    public SeriesIcpStruct(SeriesIcpPosStruct seriesIcpPosStruct, SeriesIcpPosStruct seriesIcpPosStruct2, String str, Integer num, Integer num2, Integer num3, String str2, SeriesIcpPosStruct seriesIcpPosStruct3, String str3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.horizonalPos = seriesIcpPosStruct;
        this.verticalPos = seriesIcpPosStruct2;
        this.fontColor = str;
        this.fontSize = num.intValue();
        this.startTimeSec = num2.intValue();
        this.disappearTimeSec = num3.intValue();
        this.icpNumber = str2;
        this.cardPos = seriesIcpPosStruct3;
        this.icpNumberSplit = str3;
        this.cardFontSize = num4.intValue();
    }
}
