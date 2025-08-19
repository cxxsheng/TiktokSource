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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SuctionBottomInfo extends Message<SuctionBottomInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("btn_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String btnText;

    @SerializedName("button_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String buttonSchema;

    @SerializedName("container_height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int containerHeight;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String desc;

    @SerializedName("duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int duration;

    @SerializedName("frequency_control")
    @WireField(adapter = "com.ss.ugc.aweme.SuctionBottomFrequency#ADAPTER", tag = 7)
    public SuctionBottomFrequency frequencyControl;

    @SerializedName("lynx_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String lynxUrl;

    @SerializedName("suction_bottom_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int suctionBottomType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<SuctionBottomInfo> CREATOR = new C445510HSg(SuctionBottomInfo.class);
    public static final ProtoAdapter<SuctionBottomInfo> ADAPTER = new ProtoAdapter_SuctionBottomInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.btnText);
        parcel.writeString(this.lynxUrl);
        parcel.writeInt(this.containerHeight);
        parcel.writeInt(this.duration);
        parcel.writeParcelable(this.frequencyControl, i);
        parcel.writeString(this.buttonSchema);
        parcel.writeInt(this.suctionBottomType);
    }

    public static final class ProtoAdapter_SuctionBottomInfo extends ProtoAdapter<SuctionBottomInfo> {
        public ProtoAdapter_SuctionBottomInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SuctionBottomInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SuctionBottomInfo suctionBottomInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, suctionBottomInfo.title) + protoAdapter.encodedSizeWithTag(2, suctionBottomInfo.desc) + protoAdapter.encodedSizeWithTag(3, suctionBottomInfo.btnText) + protoAdapter.encodedSizeWithTag(4, suctionBottomInfo.lynxUrl);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(suctionBottomInfo.containerHeight)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(suctionBottomInfo.duration)) + SuctionBottomFrequency.ADAPTER.encodedSizeWithTag(7, suctionBottomInfo.frequencyControl) + protoAdapter.encodedSizeWithTag(8, suctionBottomInfo.buttonSchema) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(suctionBottomInfo.suctionBottomType)) + suctionBottomInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SuctionBottomInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.btn_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.lynx_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.container_height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.duration(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.frequency_control(SuctionBottomFrequency.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.button_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.suction_bottom_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SuctionBottomInfo suctionBottomInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, suctionBottomInfo.title);
            protoAdapter.encodeWithTag(protoWriter, 2, suctionBottomInfo.desc);
            protoAdapter.encodeWithTag(protoWriter, 3, suctionBottomInfo.btnText);
            protoAdapter.encodeWithTag(protoWriter, 4, suctionBottomInfo.lynxUrl);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(suctionBottomInfo.containerHeight));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(suctionBottomInfo.duration));
            SuctionBottomFrequency.ADAPTER.encodeWithTag(protoWriter, 7, suctionBottomInfo.frequencyControl);
            protoAdapter.encodeWithTag(protoWriter, 8, suctionBottomInfo.buttonSchema);
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(suctionBottomInfo.suctionBottomType));
            protoWriter.writeBytes(suctionBottomInfo.unknownFields());
        }
    }

    public SuctionBottomInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SuctionBottomInfo, Builder> {
        public String btn_text;
        public String button_schema;
        public int container_height;
        public String desc;
        public int duration;
        public SuctionBottomFrequency frequency_control;
        public String lynx_url;
        public int suction_bottom_type;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public SuctionBottomInfo build() {
            return new SuctionBottomInfo(this.title, this.desc, this.btn_text, this.lynx_url, Integer.valueOf(this.container_height), Integer.valueOf(this.duration), this.frequency_control, this.button_schema, Integer.valueOf(this.suction_bottom_type), buildUnknownFields());
        }

        public Builder btn_text(String str) {
            this.btn_text = str;
            return this;
        }

        public Builder button_schema(String str) {
            this.button_schema = str;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder frequency_control(SuctionBottomFrequency suctionBottomFrequency) {
            this.frequency_control = suctionBottomFrequency;
            return this;
        }

        public Builder lynx_url(String str) {
            this.lynx_url = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder container_height(Integer num) {
            if (num == null) {
                return this;
            }
            this.container_height = num.intValue();
            return this;
        }

        public Builder duration(Integer num) {
            if (num == null) {
                return this;
            }
            this.duration = num.intValue();
            return this;
        }

        public Builder suction_bottom_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.suction_bottom_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.desc = this.desc;
        builder.btn_text = this.btnText;
        builder.lynx_url = this.lynxUrl;
        builder.container_height = this.containerHeight;
        builder.duration = this.duration;
        builder.frequency_control = this.frequencyControl;
        builder.button_schema = this.buttonSchema;
        builder.suction_bottom_type = this.suctionBottomType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.desc, this.btnText, this.lynxUrl, Integer.valueOf(this.containerHeight), Integer.valueOf(this.duration), this.frequencyControl, this.buttonSchema, Integer.valueOf(this.suctionBottomType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.btnText != null) {
            sb.append(", btn_text=");
            sb.append(this.btnText);
        }
        if (this.lynxUrl != null) {
            sb.append(", lynx_url=");
            sb.append(this.lynxUrl);
        }
        sb.append(", container_height=");
        sb.append(this.containerHeight);
        sb.append(", duration=");
        sb.append(this.duration);
        if (this.frequencyControl != null) {
            sb.append(", frequency_control=");
            sb.append(this.frequencyControl);
        }
        if (this.buttonSchema != null) {
            sb.append(", button_schema=");
            sb.append(this.buttonSchema);
        }
        sb.append(", suction_bottom_type=");
        sb.append(this.suctionBottomType);
        sb.replace(0, 2, "SuctionBottomInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SuctionBottomInfo(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.btnText = parcel.readString();
        this.lynxUrl = parcel.readString();
        this.containerHeight = parcel.readInt();
        this.duration = parcel.readInt();
        this.frequencyControl = (SuctionBottomFrequency) parcel.readParcelable(SuctionBottomFrequency.class.getClassLoader());
        this.buttonSchema = parcel.readString();
        this.suctionBottomType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuctionBottomInfo)) {
            return false;
        }
        SuctionBottomInfo suctionBottomInfo = (SuctionBottomInfo) obj;
        if (unknownFields().equals(suctionBottomInfo.unknownFields()) && Internal.equals(this.title, suctionBottomInfo.title) && Internal.equals(this.desc, suctionBottomInfo.desc) && Internal.equals(this.btnText, suctionBottomInfo.btnText) && Internal.equals(this.lynxUrl, suctionBottomInfo.lynxUrl) && Internal.equals(Integer.valueOf(this.containerHeight), Integer.valueOf(suctionBottomInfo.containerHeight)) && Internal.equals(Integer.valueOf(this.duration), Integer.valueOf(suctionBottomInfo.duration)) && Internal.equals(this.frequencyControl, suctionBottomInfo.frequencyControl) && Internal.equals(this.buttonSchema, suctionBottomInfo.buttonSchema) && Internal.equals(Integer.valueOf(this.suctionBottomType), Integer.valueOf(suctionBottomInfo.suctionBottomType))) {
            return true;
        }
        return false;
    }

    public SuctionBottomInfo(String str, String str2, String str3, String str4, Integer num, Integer num2, SuctionBottomFrequency suctionBottomFrequency, String str5, Integer num3) {
        this(str, str2, str3, str4, num, num2, suctionBottomFrequency, str5, num3, ByteString.EMPTY);
    }

    public SuctionBottomInfo(String str, String str2, String str3, String str4, Integer num, Integer num2, SuctionBottomFrequency suctionBottomFrequency, String str5, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.desc = str2;
        this.btnText = str3;
        this.lynxUrl = str4;
        this.containerHeight = num.intValue();
        this.duration = num2.intValue();
        this.frequencyControl = suctionBottomFrequency;
        this.buttonSchema = str5;
        this.suctionBottomType = num3.intValue();
    }
}
