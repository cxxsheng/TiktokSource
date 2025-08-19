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
public final class EntertainmentItemLabel extends Message<EntertainmentItemLabel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("back_ground_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String backGroundColor;

    @SerializedName("backgroud_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String backgroudColor;

    @SerializedName("background_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String backgroundColor;

    @SerializedName("position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int position;

    @SerializedName("right_label")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentRightLabel#ADAPTER", tag = 6)
    public EntertainmentRightLabel rightLabel;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("text_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String textColor;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int type;
    public static final Parcelable.Creator<EntertainmentItemLabel> CREATOR = new C445510HSg(EntertainmentItemLabel.class);
    public static final ProtoAdapter<EntertainmentItemLabel> ADAPTER = new ProtoAdapter_EntertainmentItemLabel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeInt(this.type);
        parcel.writeString(this.backgroudColor);
        parcel.writeString(this.textColor);
        parcel.writeInt(this.position);
        parcel.writeParcelable(this.rightLabel, i);
        parcel.writeString(this.backGroundColor);
        parcel.writeString(this.backgroundColor);
    }

    public static final class ProtoAdapter_EntertainmentItemLabel extends ProtoAdapter<EntertainmentItemLabel> {
        public ProtoAdapter_EntertainmentItemLabel() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentItemLabel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentItemLabel entertainmentItemLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, entertainmentItemLabel.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(entertainmentItemLabel.type)) + protoAdapter.encodedSizeWithTag(3, entertainmentItemLabel.backgroudColor) + protoAdapter.encodedSizeWithTag(4, entertainmentItemLabel.textColor) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(entertainmentItemLabel.position)) + EntertainmentRightLabel.ADAPTER.encodedSizeWithTag(6, entertainmentItemLabel.rightLabel) + protoAdapter.encodedSizeWithTag(7, entertainmentItemLabel.backGroundColor) + protoAdapter.encodedSizeWithTag(8, entertainmentItemLabel.backgroundColor) + entertainmentItemLabel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentItemLabel decode(ProtoReader protoReader) {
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
                            builder.backgroud_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.text_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.position(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.right_label(EntertainmentRightLabel.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.back_ground_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.background_color(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, EntertainmentItemLabel entertainmentItemLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, entertainmentItemLabel.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(entertainmentItemLabel.type));
            protoAdapter.encodeWithTag(protoWriter, 3, entertainmentItemLabel.backgroudColor);
            protoAdapter.encodeWithTag(protoWriter, 4, entertainmentItemLabel.textColor);
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(entertainmentItemLabel.position));
            EntertainmentRightLabel.ADAPTER.encodeWithTag(protoWriter, 6, entertainmentItemLabel.rightLabel);
            protoAdapter.encodeWithTag(protoWriter, 7, entertainmentItemLabel.backGroundColor);
            protoAdapter.encodeWithTag(protoWriter, 8, entertainmentItemLabel.backgroundColor);
            protoWriter.writeBytes(entertainmentItemLabel.unknownFields());
        }
    }

    public EntertainmentItemLabel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentItemLabel, Builder> {
        public String back_ground_color;
        public String backgroud_color;
        public String background_color;
        public int position;
        public EntertainmentRightLabel right_label;
        public String text;
        public String text_color;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentItemLabel build() {
            return new EntertainmentItemLabel(this.text, Integer.valueOf(this.type), this.backgroud_color, this.text_color, Integer.valueOf(this.position), this.right_label, this.back_ground_color, this.background_color, buildUnknownFields());
        }

        public Builder back_ground_color(String str) {
            this.back_ground_color = str;
            return this;
        }

        public Builder backgroud_color(String str) {
            this.backgroud_color = str;
            return this;
        }

        public Builder background_color(String str) {
            this.background_color = str;
            return this;
        }

        public Builder right_label(EntertainmentRightLabel entertainmentRightLabel) {
            this.right_label = entertainmentRightLabel;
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

        public Builder position(Integer num) {
            if (num == null) {
                return this;
            }
            this.position = num.intValue();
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
        builder.backgroud_color = this.backgroudColor;
        builder.text_color = this.textColor;
        builder.position = this.position;
        builder.right_label = this.rightLabel;
        builder.back_ground_color = this.backGroundColor;
        builder.background_color = this.backgroundColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, Integer.valueOf(this.type), this.backgroudColor, this.textColor, Integer.valueOf(this.position), this.rightLabel, this.backGroundColor, this.backgroundColor);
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
        if (this.backgroudColor != null) {
            sb.append(", backgroud_color=");
            sb.append(this.backgroudColor);
        }
        if (this.textColor != null) {
            sb.append(", text_color=");
            sb.append(this.textColor);
        }
        sb.append(", position=");
        sb.append(this.position);
        if (this.rightLabel != null) {
            sb.append(", right_label=");
            sb.append(this.rightLabel);
        }
        if (this.backGroundColor != null) {
            sb.append(", back_ground_color=");
            sb.append(this.backGroundColor);
        }
        if (this.backgroundColor != null) {
            sb.append(", background_color=");
            sb.append(this.backgroundColor);
        }
        sb.replace(0, 2, "EntertainmentItemLabel{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentItemLabel(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.type = parcel.readInt();
        this.backgroudColor = parcel.readString();
        this.textColor = parcel.readString();
        this.position = parcel.readInt();
        this.rightLabel = (EntertainmentRightLabel) parcel.readParcelable(EntertainmentRightLabel.class.getClassLoader());
        this.backGroundColor = parcel.readString();
        this.backgroundColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentItemLabel)) {
            return false;
        }
        EntertainmentItemLabel entertainmentItemLabel = (EntertainmentItemLabel) obj;
        if (unknownFields().equals(entertainmentItemLabel.unknownFields()) && Internal.equals(this.text, entertainmentItemLabel.text) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(entertainmentItemLabel.type)) && Internal.equals(this.backgroudColor, entertainmentItemLabel.backgroudColor) && Internal.equals(this.textColor, entertainmentItemLabel.textColor) && Internal.equals(Integer.valueOf(this.position), Integer.valueOf(entertainmentItemLabel.position)) && Internal.equals(this.rightLabel, entertainmentItemLabel.rightLabel) && Internal.equals(this.backGroundColor, entertainmentItemLabel.backGroundColor) && Internal.equals(this.backgroundColor, entertainmentItemLabel.backgroundColor)) {
            return true;
        }
        return false;
    }

    public EntertainmentItemLabel(String str, Integer num, String str2, String str3, Integer num2, EntertainmentRightLabel entertainmentRightLabel, String str4, String str5) {
        this(str, num, str2, str3, num2, entertainmentRightLabel, str4, str5, ByteString.EMPTY);
    }

    public EntertainmentItemLabel(String str, Integer num, String str2, String str3, Integer num2, EntertainmentRightLabel entertainmentRightLabel, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.type = num.intValue();
        this.backgroudColor = str2;
        this.textColor = str3;
        this.position = num2.intValue();
        this.rightLabel = entertainmentRightLabel;
        this.backGroundColor = str4;
        this.backgroundColor = str5;
    }
}
