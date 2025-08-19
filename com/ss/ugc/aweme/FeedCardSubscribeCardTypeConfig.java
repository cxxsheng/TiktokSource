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
public final class FeedCardSubscribeCardTypeConfig extends Message<FeedCardSubscribeCardTypeConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("card_icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String cardIcon;

    @SerializedName("card_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String cardName;

    @SerializedName("card_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String cardType;
    public static final Parcelable.Creator<FeedCardSubscribeCardTypeConfig> CREATOR = new C445510HSg(FeedCardSubscribeCardTypeConfig.class);
    public static final ProtoAdapter<FeedCardSubscribeCardTypeConfig> ADAPTER = new ProtoAdapter_FeedCardSubscribeCardTypeConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cardType);
        parcel.writeString(this.cardIcon);
        parcel.writeString(this.cardName);
    }

    public static final class ProtoAdapter_FeedCardSubscribeCardTypeConfig extends ProtoAdapter<FeedCardSubscribeCardTypeConfig> {
        public ProtoAdapter_FeedCardSubscribeCardTypeConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribeCardTypeConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribeCardTypeConfig feedCardSubscribeCardTypeConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardSubscribeCardTypeConfig.cardType) + protoAdapter.encodedSizeWithTag(2, feedCardSubscribeCardTypeConfig.cardIcon) + protoAdapter.encodedSizeWithTag(3, feedCardSubscribeCardTypeConfig.cardName) + feedCardSubscribeCardTypeConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribeCardTypeConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.card_name(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.card_icon(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.card_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSubscribeCardTypeConfig feedCardSubscribeCardTypeConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardSubscribeCardTypeConfig.cardType);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardSubscribeCardTypeConfig.cardIcon);
            protoAdapter.encodeWithTag(protoWriter, 3, feedCardSubscribeCardTypeConfig.cardName);
            protoWriter.writeBytes(feedCardSubscribeCardTypeConfig.unknownFields());
        }
    }

    public FeedCardSubscribeCardTypeConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribeCardTypeConfig, Builder> {
        public String card_icon;
        public String card_name;
        public String card_type;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribeCardTypeConfig build() {
            return new FeedCardSubscribeCardTypeConfig(this.card_type, this.card_icon, this.card_name, buildUnknownFields());
        }

        public Builder card_icon(String str) {
            this.card_icon = str;
            return this;
        }

        public Builder card_name(String str) {
            this.card_name = str;
            return this;
        }

        public Builder card_type(String str) {
            this.card_type = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.card_type = this.cardType;
        builder.card_icon = this.cardIcon;
        builder.card_name = this.cardName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cardType, this.cardIcon, this.cardName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cardType != null) {
            sb.append(", card_type=");
            sb.append(this.cardType);
        }
        if (this.cardIcon != null) {
            sb.append(", card_icon=");
            sb.append(this.cardIcon);
        }
        if (this.cardName != null) {
            sb.append(", card_name=");
            sb.append(this.cardName);
        }
        sb.replace(0, 2, "FeedCardSubscribeCardTypeConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSubscribeCardTypeConfig(Parcel parcel) {
        super(parcel);
        this.cardType = parcel.readString();
        this.cardIcon = parcel.readString();
        this.cardName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribeCardTypeConfig)) {
            return false;
        }
        FeedCardSubscribeCardTypeConfig feedCardSubscribeCardTypeConfig = (FeedCardSubscribeCardTypeConfig) obj;
        if (unknownFields().equals(feedCardSubscribeCardTypeConfig.unknownFields()) && Internal.equals(this.cardType, feedCardSubscribeCardTypeConfig.cardType) && Internal.equals(this.cardIcon, feedCardSubscribeCardTypeConfig.cardIcon) && Internal.equals(this.cardName, feedCardSubscribeCardTypeConfig.cardName)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribeCardTypeConfig(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public FeedCardSubscribeCardTypeConfig(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cardType = str;
        this.cardIcon = str2;
        this.cardName = str3;
    }
}
