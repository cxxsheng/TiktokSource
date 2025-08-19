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
public final class HotsoonIncentiveTaskCard extends Message<HotsoonIncentiveTaskCard, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("button_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String buttonSchema;

    @SerializedName("button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String buttonText;

    @SerializedName("icon_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String iconUrl;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<HotsoonIncentiveTaskCard> CREATOR = new C445510HSg(HotsoonIncentiveTaskCard.class);
    public static final ProtoAdapter<HotsoonIncentiveTaskCard> ADAPTER = new ProtoAdapter_HotsoonIncentiveTaskCard();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.buttonSchema);
    }

    public static final class ProtoAdapter_HotsoonIncentiveTaskCard extends ProtoAdapter<HotsoonIncentiveTaskCard> {
        public ProtoAdapter_HotsoonIncentiveTaskCard() {
            super(FieldEncoding.LENGTH_DELIMITED, HotsoonIncentiveTaskCard.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotsoonIncentiveTaskCard hotsoonIncentiveTaskCard) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(hotsoonIncentiveTaskCard.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, hotsoonIncentiveTaskCard.title) + protoAdapter.encodedSizeWithTag(3, hotsoonIncentiveTaskCard.subTitle) + protoAdapter.encodedSizeWithTag(4, hotsoonIncentiveTaskCard.iconUrl) + protoAdapter.encodedSizeWithTag(5, hotsoonIncentiveTaskCard.buttonText) + protoAdapter.encodedSizeWithTag(6, hotsoonIncentiveTaskCard.buttonSchema) + hotsoonIncentiveTaskCard.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotsoonIncentiveTaskCard decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.icon_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.button_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.button_schema(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, HotsoonIncentiveTaskCard hotsoonIncentiveTaskCard) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(hotsoonIncentiveTaskCard.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, hotsoonIncentiveTaskCard.title);
            protoAdapter.encodeWithTag(protoWriter, 3, hotsoonIncentiveTaskCard.subTitle);
            protoAdapter.encodeWithTag(protoWriter, 4, hotsoonIncentiveTaskCard.iconUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, hotsoonIncentiveTaskCard.buttonText);
            protoAdapter.encodeWithTag(protoWriter, 6, hotsoonIncentiveTaskCard.buttonSchema);
            protoWriter.writeBytes(hotsoonIncentiveTaskCard.unknownFields());
        }
    }

    public HotsoonIncentiveTaskCard() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotsoonIncentiveTaskCard, Builder> {
        public String button_schema;
        public String button_text;
        public String icon_url;
        public String sub_title;
        public String title;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public HotsoonIncentiveTaskCard build() {
            return new HotsoonIncentiveTaskCard(Integer.valueOf(this.type), this.title, this.sub_title, this.icon_url, this.button_text, this.button_schema, buildUnknownFields());
        }

        public Builder button_schema(String str) {
            this.button_schema = str;
            return this;
        }

        public Builder button_text(String str) {
            this.button_text = str;
            return this;
        }

        public Builder icon_url(String str) {
            this.icon_url = str;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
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

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.title, this.subTitle, this.iconUrl, this.buttonText, this.buttonSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.title = this.title;
        builder.sub_title = this.subTitle;
        builder.icon_url = this.iconUrl;
        builder.button_text = this.buttonText;
        builder.button_schema = this.buttonSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        if (this.buttonText != null) {
            sb.append(", button_text=");
            sb.append(this.buttonText);
        }
        if (this.buttonSchema != null) {
            sb.append(", button_schema=");
            sb.append(this.buttonSchema);
        }
        sb.replace(0, 2, "HotsoonIncentiveTaskCard{");
        sb.append('}');
        return sb.toString();
    }

    public HotsoonIncentiveTaskCard(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.iconUrl = parcel.readString();
        this.buttonText = parcel.readString();
        this.buttonSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotsoonIncentiveTaskCard)) {
            return false;
        }
        HotsoonIncentiveTaskCard hotsoonIncentiveTaskCard = (HotsoonIncentiveTaskCard) obj;
        if (unknownFields().equals(hotsoonIncentiveTaskCard.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(hotsoonIncentiveTaskCard.type)) && Internal.equals(this.title, hotsoonIncentiveTaskCard.title) && Internal.equals(this.subTitle, hotsoonIncentiveTaskCard.subTitle) && Internal.equals(this.iconUrl, hotsoonIncentiveTaskCard.iconUrl) && Internal.equals(this.buttonText, hotsoonIncentiveTaskCard.buttonText) && Internal.equals(this.buttonSchema, hotsoonIncentiveTaskCard.buttonSchema)) {
            return true;
        }
        return false;
    }

    public HotsoonIncentiveTaskCard(Integer num, String str, String str2, String str3, String str4, String str5) {
        this(num, str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public HotsoonIncentiveTaskCard(Integer num, String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.title = str;
        this.subTitle = str2;
        this.iconUrl = str3;
        this.buttonText = str4;
        this.buttonSchema = str5;
    }
}
