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
public final class PassiveUnlockBtnConfig extends Message<PassiveUnlockBtnConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("btn_show_frequency")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int btnShowFrequency;

    @SerializedName("btn_show_second")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int btnShowSecond;

    @SerializedName("btn_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String btnText;

    @SerializedName("show_second_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int showSecondType;

    @SerializedName("vip_buy_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String vipBuySchema;
    public static final Parcelable.Creator<PassiveUnlockBtnConfig> CREATOR = new C445510HSg(PassiveUnlockBtnConfig.class);
    public static final ProtoAdapter<PassiveUnlockBtnConfig> ADAPTER = new ProtoAdapter_PassiveUnlockBtnConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.btnShowSecond);
        parcel.writeString(this.btnText);
        parcel.writeInt(this.btnShowFrequency);
        parcel.writeInt(this.showSecondType);
        parcel.writeString(this.vipBuySchema);
    }

    public static final class ProtoAdapter_PassiveUnlockBtnConfig extends ProtoAdapter<PassiveUnlockBtnConfig> {
        public ProtoAdapter_PassiveUnlockBtnConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, PassiveUnlockBtnConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PassiveUnlockBtnConfig decode(ProtoReader protoReader) {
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
                                        builder.vip_buy_schema(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.show_second_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.btn_show_frequency(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.btn_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.btn_show_second(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PassiveUnlockBtnConfig passiveUnlockBtnConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(passiveUnlockBtnConfig.btnShowSecond));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, passiveUnlockBtnConfig.btnText) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(passiveUnlockBtnConfig.btnShowFrequency)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(passiveUnlockBtnConfig.showSecondType)) + protoAdapter2.encodedSizeWithTag(5, passiveUnlockBtnConfig.vipBuySchema) + passiveUnlockBtnConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PassiveUnlockBtnConfig passiveUnlockBtnConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(passiveUnlockBtnConfig.btnShowSecond));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, passiveUnlockBtnConfig.btnText);
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(passiveUnlockBtnConfig.btnShowFrequency));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(passiveUnlockBtnConfig.showSecondType));
            protoAdapter2.encodeWithTag(protoWriter, 5, passiveUnlockBtnConfig.vipBuySchema);
            protoWriter.writeBytes(passiveUnlockBtnConfig.unknownFields());
        }
    }

    public PassiveUnlockBtnConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PassiveUnlockBtnConfig, Builder> {
        public int btn_show_frequency;
        public int btn_show_second;
        public String btn_text;
        public int show_second_type;
        public String vip_buy_schema;

        @Override // com.squareup.wire.Message.Builder
        public PassiveUnlockBtnConfig build() {
            return new PassiveUnlockBtnConfig(Integer.valueOf(this.btn_show_second), this.btn_text, Integer.valueOf(this.btn_show_frequency), Integer.valueOf(this.show_second_type), this.vip_buy_schema, buildUnknownFields());
        }

        public Builder btn_text(String str) {
            this.btn_text = str;
            return this;
        }

        public Builder vip_buy_schema(String str) {
            this.vip_buy_schema = str;
            return this;
        }

        public Builder btn_show_frequency(Integer num) {
            if (num == null) {
                return this;
            }
            this.btn_show_frequency = num.intValue();
            return this;
        }

        public Builder btn_show_second(Integer num) {
            if (num == null) {
                return this;
            }
            this.btn_show_second = num.intValue();
            return this;
        }

        public Builder show_second_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_second_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.btnShowSecond), this.btnText, Integer.valueOf(this.btnShowFrequency), Integer.valueOf(this.showSecondType), this.vipBuySchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.btn_show_second = this.btnShowSecond;
        builder.btn_text = this.btnText;
        builder.btn_show_frequency = this.btnShowFrequency;
        builder.show_second_type = this.showSecondType;
        builder.vip_buy_schema = this.vipBuySchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", btn_show_second=");
        sb.append(this.btnShowSecond);
        if (this.btnText != null) {
            sb.append(", btn_text=");
            sb.append(this.btnText);
        }
        sb.append(", btn_show_frequency=");
        sb.append(this.btnShowFrequency);
        sb.append(", show_second_type=");
        sb.append(this.showSecondType);
        if (this.vipBuySchema != null) {
            sb.append(", vip_buy_schema=");
            sb.append(this.vipBuySchema);
        }
        sb.replace(0, 2, "PassiveUnlockBtnConfig{");
        sb.append('}');
        return sb.toString();
    }

    public PassiveUnlockBtnConfig(Parcel parcel) {
        super(parcel);
        this.btnShowSecond = parcel.readInt();
        this.btnText = parcel.readString();
        this.btnShowFrequency = parcel.readInt();
        this.showSecondType = parcel.readInt();
        this.vipBuySchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PassiveUnlockBtnConfig)) {
            return false;
        }
        PassiveUnlockBtnConfig passiveUnlockBtnConfig = (PassiveUnlockBtnConfig) obj;
        if (unknownFields().equals(passiveUnlockBtnConfig.unknownFields()) && Internal.equals(Integer.valueOf(this.btnShowSecond), Integer.valueOf(passiveUnlockBtnConfig.btnShowSecond)) && Internal.equals(this.btnText, passiveUnlockBtnConfig.btnText) && Internal.equals(Integer.valueOf(this.btnShowFrequency), Integer.valueOf(passiveUnlockBtnConfig.btnShowFrequency)) && Internal.equals(Integer.valueOf(this.showSecondType), Integer.valueOf(passiveUnlockBtnConfig.showSecondType)) && Internal.equals(this.vipBuySchema, passiveUnlockBtnConfig.vipBuySchema)) {
            return true;
        }
        return false;
    }

    public PassiveUnlockBtnConfig(Integer num, String str, Integer num2, Integer num3, String str2) {
        this(num, str, num2, num3, str2, ByteString.EMPTY);
    }

    public PassiveUnlockBtnConfig(Integer num, String str, Integer num2, Integer num3, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.btnShowSecond = num.intValue();
        this.btnText = str;
        this.btnShowFrequency = num2.intValue();
        this.showSecondType = num3.intValue();
        this.vipBuySchema = str2;
    }
}
