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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class NearbyTradingDecisionInfo extends Message<NearbyTradingDecisionInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("first_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String firstText;

    @SerializedName("first_text_dark_background_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String firstTextDarkBackgroundColor;

    @SerializedName("first_text_dark_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String firstTextDarkColor;

    @SerializedName("first_text_light_background_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String firstTextLightBackgroundColor;

    @SerializedName("first_text_light_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String firstTextLightColor;

    @SerializedName("item_recruited_text")
    public String itemRecruitedText;

    @SerializedName("second_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String secondText;

    @SerializedName("style")
    public Integer style;

    @SerializedName("third_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String thirdText;
    public static final Parcelable.Creator<NearbyTradingDecisionInfo> CREATOR = new C445510HSg(NearbyTradingDecisionInfo.class);
    public static final ProtoAdapter<NearbyTradingDecisionInfo> ADAPTER = new ProtoAdapter_NearbyTradingDecisionInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.firstText);
        parcel.writeString(this.firstTextDarkColor);
        parcel.writeString(this.firstTextDarkBackgroundColor);
        parcel.writeString(this.firstTextLightColor);
        parcel.writeString(this.firstTextLightBackgroundColor);
        parcel.writeString(this.secondText);
        parcel.writeString(this.thirdText);
        if (this.style == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.style.intValue());
        }
        parcel.writeString(this.itemRecruitedText);
    }

    public static final class ProtoAdapter_NearbyTradingDecisionInfo extends ProtoAdapter<NearbyTradingDecisionInfo> {
        public ProtoAdapter_NearbyTradingDecisionInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, NearbyTradingDecisionInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NearbyTradingDecisionInfo nearbyTradingDecisionInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, nearbyTradingDecisionInfo.firstText) + protoAdapter.encodedSizeWithTag(2, nearbyTradingDecisionInfo.firstTextDarkColor) + protoAdapter.encodedSizeWithTag(3, nearbyTradingDecisionInfo.firstTextDarkBackgroundColor) + protoAdapter.encodedSizeWithTag(4, nearbyTradingDecisionInfo.firstTextLightColor) + protoAdapter.encodedSizeWithTag(5, nearbyTradingDecisionInfo.firstTextLightBackgroundColor) + protoAdapter.encodedSizeWithTag(6, nearbyTradingDecisionInfo.secondText) + protoAdapter.encodedSizeWithTag(7, nearbyTradingDecisionInfo.thirdText) + nearbyTradingDecisionInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NearbyTradingDecisionInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.first_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.first_text_dark_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.first_text_dark_background_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.first_text_light_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.first_text_light_background_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.second_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.third_text(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, NearbyTradingDecisionInfo nearbyTradingDecisionInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, nearbyTradingDecisionInfo.firstText);
            protoAdapter.encodeWithTag(protoWriter, 2, nearbyTradingDecisionInfo.firstTextDarkColor);
            protoAdapter.encodeWithTag(protoWriter, 3, nearbyTradingDecisionInfo.firstTextDarkBackgroundColor);
            protoAdapter.encodeWithTag(protoWriter, 4, nearbyTradingDecisionInfo.firstTextLightColor);
            protoAdapter.encodeWithTag(protoWriter, 5, nearbyTradingDecisionInfo.firstTextLightBackgroundColor);
            protoAdapter.encodeWithTag(protoWriter, 6, nearbyTradingDecisionInfo.secondText);
            protoAdapter.encodeWithTag(protoWriter, 7, nearbyTradingDecisionInfo.thirdText);
            protoWriter.writeBytes(nearbyTradingDecisionInfo.unknownFields());
        }
    }

    public NearbyTradingDecisionInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<NearbyTradingDecisionInfo, Builder> {
        public String first_text;
        public String first_text_dark_background_color;
        public String first_text_dark_color;
        public String first_text_light_background_color;
        public String first_text_light_color;
        public String second_text;
        public String third_text;

        @Override // com.squareup.wire.Message.Builder
        public NearbyTradingDecisionInfo build() {
            return new NearbyTradingDecisionInfo(this.first_text, this.first_text_dark_color, this.first_text_dark_background_color, this.first_text_light_color, this.first_text_light_background_color, this.second_text, this.third_text, buildUnknownFields());
        }

        public Builder first_text(String str) {
            this.first_text = str;
            return this;
        }

        public Builder first_text_dark_background_color(String str) {
            this.first_text_dark_background_color = str;
            return this;
        }

        public Builder first_text_dark_color(String str) {
            this.first_text_dark_color = str;
            return this;
        }

        public Builder first_text_light_background_color(String str) {
            this.first_text_light_background_color = str;
            return this;
        }

        public Builder first_text_light_color(String str) {
            this.first_text_light_color = str;
            return this;
        }

        public Builder second_text(String str) {
            this.second_text = str;
            return this;
        }

        public Builder third_text(String str) {
            this.third_text = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.first_text = this.firstText;
        builder.first_text_dark_color = this.firstTextDarkColor;
        builder.first_text_dark_background_color = this.firstTextDarkBackgroundColor;
        builder.first_text_light_color = this.firstTextLightColor;
        builder.first_text_light_background_color = this.firstTextLightBackgroundColor;
        builder.second_text = this.secondText;
        builder.third_text = this.thirdText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            String str = this.firstText;
            int iHashCode8 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            String str2 = this.firstTextDarkColor;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str3 = this.firstTextDarkBackgroundColor;
            if (str3 != null) {
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str4 = this.firstTextLightColor;
            if (str4 != null) {
                iHashCode4 = str4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str5 = this.firstTextLightBackgroundColor;
            if (str5 != null) {
                iHashCode5 = str5.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str6 = this.secondText;
            if (str6 != null) {
                iHashCode6 = str6.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str7 = this.thirdText;
            if (str7 != null) {
                iHashCode8 = str7.hashCode();
            }
            int i8 = i7 + iHashCode8;
            this.hashCode = i8;
            return i8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.firstText != null) {
            sb.append(", first_text=");
            sb.append(this.firstText);
        }
        if (this.firstTextDarkColor != null) {
            sb.append(", first_text_dark_color=");
            sb.append(this.firstTextDarkColor);
        }
        if (this.firstTextDarkBackgroundColor != null) {
            sb.append(", first_text_dark_background_color=");
            sb.append(this.firstTextDarkBackgroundColor);
        }
        if (this.firstTextLightColor != null) {
            sb.append(", first_text_light_color=");
            sb.append(this.firstTextLightColor);
        }
        if (this.firstTextLightBackgroundColor != null) {
            sb.append(", first_text_light_background_color=");
            sb.append(this.firstTextLightBackgroundColor);
        }
        if (this.secondText != null) {
            sb.append(", second_text=");
            sb.append(this.secondText);
        }
        if (this.thirdText != null) {
            sb.append(", third_text=");
            sb.append(this.thirdText);
        }
        sb.replace(0, 2, "NearbyTradingDecisionInfo{");
        sb.append('}');
        return sb.toString();
    }

    public NearbyTradingDecisionInfo(Parcel parcel) {
        Integer numValueOf;
        super(parcel);
        this.firstText = parcel.readString();
        this.firstTextDarkColor = parcel.readString();
        this.firstTextDarkBackgroundColor = parcel.readString();
        this.firstTextLightColor = parcel.readString();
        this.firstTextLightBackgroundColor = parcel.readString();
        this.secondText = parcel.readString();
        this.thirdText = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.style = numValueOf;
        this.itemRecruitedText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NearbyTradingDecisionInfo)) {
            return false;
        }
        NearbyTradingDecisionInfo nearbyTradingDecisionInfo = (NearbyTradingDecisionInfo) obj;
        if (unknownFields().equals(nearbyTradingDecisionInfo.unknownFields()) && Internal.equals(this.firstText, nearbyTradingDecisionInfo.firstText) && Internal.equals(this.firstTextDarkColor, nearbyTradingDecisionInfo.firstTextDarkColor) && Internal.equals(this.firstTextDarkBackgroundColor, nearbyTradingDecisionInfo.firstTextDarkBackgroundColor) && Internal.equals(this.firstTextLightColor, nearbyTradingDecisionInfo.firstTextLightColor) && Internal.equals(this.firstTextLightBackgroundColor, nearbyTradingDecisionInfo.firstTextLightBackgroundColor) && Internal.equals(this.secondText, nearbyTradingDecisionInfo.secondText) && Internal.equals(this.thirdText, nearbyTradingDecisionInfo.thirdText)) {
            return true;
        }
        return false;
    }

    public NearbyTradingDecisionInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, ByteString.EMPTY);
    }

    public NearbyTradingDecisionInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.firstText = str;
        this.firstTextDarkColor = str2;
        this.firstTextDarkBackgroundColor = str3;
        this.firstTextLightColor = str4;
        this.firstTextLightBackgroundColor = str5;
        this.secondText = str6;
        this.thirdText = str7;
    }
}
