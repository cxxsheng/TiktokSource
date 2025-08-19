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
public final class LabelTextStyle extends Message<LabelTextStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bold")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean bold;

    @SerializedName("font_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String fontColor;

    @SerializedName("max_character")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int maxCharacter;

    @SerializedName("omit_strategy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int omitStrategy;

    @SerializedName("size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int size;
    public static final Parcelable.Creator<LabelTextStyle> CREATOR = new C445510HSg(LabelTextStyle.class);
    public static final ProtoAdapter<LabelTextStyle> ADAPTER = new ProtoAdapter_LabelTextStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.size);
        parcel.writeByte(this.bold ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.omitStrategy);
        parcel.writeInt(this.maxCharacter);
        parcel.writeString(this.fontColor);
    }

    public static final class ProtoAdapter_LabelTextStyle extends ProtoAdapter<LabelTextStyle> {
        public ProtoAdapter_LabelTextStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelTextStyle.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelTextStyle decode(ProtoReader protoReader) {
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
                                        builder.font_color(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.max_character(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.omit_strategy(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.bold(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.size(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelTextStyle labelTextStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(labelTextStyle.size)) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(labelTextStyle.bold)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(labelTextStyle.omitStrategy)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(labelTextStyle.maxCharacter)) + ProtoAdapter.STRING.encodedSizeWithTag(5, labelTextStyle.fontColor) + labelTextStyle.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelTextStyle labelTextStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(labelTextStyle.size));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(labelTextStyle.bold));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(labelTextStyle.omitStrategy));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(labelTextStyle.maxCharacter));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, labelTextStyle.fontColor);
            protoWriter.writeBytes(labelTextStyle.unknownFields());
        }
    }

    public LabelTextStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelTextStyle, Builder> {
        public boolean bold;
        public String font_color;
        public int max_character;
        public int omit_strategy;
        public int size;

        @Override // com.squareup.wire.Message.Builder
        public LabelTextStyle build() {
            return new LabelTextStyle(Integer.valueOf(this.size), Boolean.valueOf(this.bold), Integer.valueOf(this.omit_strategy), Integer.valueOf(this.max_character), this.font_color, buildUnknownFields());
        }

        public Builder font_color(String str) {
            this.font_color = str;
            return this;
        }

        public Builder bold(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.bold = bool.booleanValue();
            return this;
        }

        public Builder max_character(Integer num) {
            if (num == null) {
                return this;
            }
            this.max_character = num.intValue();
            return this;
        }

        public Builder omit_strategy(Integer num) {
            if (num == null) {
                return this;
            }
            this.omit_strategy = num.intValue();
            return this;
        }

        public Builder size(Integer num) {
            if (num == null) {
                return this;
            }
            this.size = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.size), Boolean.valueOf(this.bold), Integer.valueOf(this.omitStrategy), Integer.valueOf(this.maxCharacter), this.fontColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.size = this.size;
        builder.bold = this.bold;
        builder.omit_strategy = this.omitStrategy;
        builder.max_character = this.maxCharacter;
        builder.font_color = this.fontColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", bold=");
        sb.append(this.bold);
        sb.append(", omit_strategy=");
        sb.append(this.omitStrategy);
        sb.append(", max_character=");
        sb.append(this.maxCharacter);
        if (this.fontColor != null) {
            sb.append(", font_color=");
            sb.append(this.fontColor);
        }
        sb.replace(0, 2, "LabelTextStyle{");
        sb.append('}');
        return sb.toString();
    }

    public LabelTextStyle(Parcel parcel) {
        boolean z;
        super(parcel);
        this.size = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.bold = z;
        this.omitStrategy = parcel.readInt();
        this.maxCharacter = parcel.readInt();
        this.fontColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelTextStyle)) {
            return false;
        }
        LabelTextStyle labelTextStyle = (LabelTextStyle) obj;
        if (unknownFields().equals(labelTextStyle.unknownFields()) && Internal.equals(Integer.valueOf(this.size), Integer.valueOf(labelTextStyle.size)) && Internal.equals(Boolean.valueOf(this.bold), Boolean.valueOf(labelTextStyle.bold)) && Internal.equals(Integer.valueOf(this.omitStrategy), Integer.valueOf(labelTextStyle.omitStrategy)) && Internal.equals(Integer.valueOf(this.maxCharacter), Integer.valueOf(labelTextStyle.maxCharacter)) && Internal.equals(this.fontColor, labelTextStyle.fontColor)) {
            return true;
        }
        return false;
    }

    public LabelTextStyle(Integer num, Boolean bool, Integer num2, Integer num3, String str) {
        this(num, bool, num2, num3, str, ByteString.EMPTY);
    }

    public LabelTextStyle(Integer num, Boolean bool, Integer num2, Integer num3, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.size = num.intValue();
        this.bold = bool.booleanValue();
        this.omitStrategy = num2.intValue();
        this.maxCharacter = num3.intValue();
        this.fontColor = str;
    }
}
