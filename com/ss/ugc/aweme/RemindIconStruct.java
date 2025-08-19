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
public final class RemindIconStruct extends Message<RemindIconStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon_gecko_channel")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String iconGeckoChannel;

    @SerializedName("icon_image")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String iconImage;

    @SerializedName("icon_lottie")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String iconLottie;
    public static final Parcelable.Creator<RemindIconStruct> CREATOR = new C445510HSg(RemindIconStruct.class);
    public static final ProtoAdapter<RemindIconStruct> ADAPTER = new ProtoAdapter_RemindIconStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.iconGeckoChannel);
        parcel.writeString(this.iconLottie);
        parcel.writeString(this.iconImage);
    }

    public static final class ProtoAdapter_RemindIconStruct extends ProtoAdapter<RemindIconStruct> {
        public ProtoAdapter_RemindIconStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RemindIconStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RemindIconStruct remindIconStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, remindIconStruct.iconGeckoChannel) + protoAdapter.encodedSizeWithTag(2, remindIconStruct.iconLottie) + protoAdapter.encodedSizeWithTag(3, remindIconStruct.iconImage) + remindIconStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RemindIconStruct decode(ProtoReader protoReader) {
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
                                builder.icon_image(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.icon_lottie(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.icon_gecko_channel(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RemindIconStruct remindIconStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, remindIconStruct.iconGeckoChannel);
            protoAdapter.encodeWithTag(protoWriter, 2, remindIconStruct.iconLottie);
            protoAdapter.encodeWithTag(protoWriter, 3, remindIconStruct.iconImage);
            protoWriter.writeBytes(remindIconStruct.unknownFields());
        }
    }

    public RemindIconStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RemindIconStruct, Builder> {
        public String icon_gecko_channel;
        public String icon_image;
        public String icon_lottie;

        @Override // com.squareup.wire.Message.Builder
        public RemindIconStruct build() {
            return new RemindIconStruct(this.icon_gecko_channel, this.icon_lottie, this.icon_image, buildUnknownFields());
        }

        public Builder icon_gecko_channel(String str) {
            this.icon_gecko_channel = str;
            return this;
        }

        public Builder icon_image(String str) {
            this.icon_image = str;
            return this;
        }

        public Builder icon_lottie(String str) {
            this.icon_lottie = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon_gecko_channel = this.iconGeckoChannel;
        builder.icon_lottie = this.iconLottie;
        builder.icon_image = this.iconImage;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.iconGeckoChannel, this.iconLottie, this.iconImage);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.iconGeckoChannel != null) {
            sb.append(", icon_gecko_channel=");
            sb.append(this.iconGeckoChannel);
        }
        if (this.iconLottie != null) {
            sb.append(", icon_lottie=");
            sb.append(this.iconLottie);
        }
        if (this.iconImage != null) {
            sb.append(", icon_image=");
            sb.append(this.iconImage);
        }
        sb.replace(0, 2, "RemindIconStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RemindIconStruct(Parcel parcel) {
        super(parcel);
        this.iconGeckoChannel = parcel.readString();
        this.iconLottie = parcel.readString();
        this.iconImage = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemindIconStruct)) {
            return false;
        }
        RemindIconStruct remindIconStruct = (RemindIconStruct) obj;
        if (unknownFields().equals(remindIconStruct.unknownFields()) && Internal.equals(this.iconGeckoChannel, remindIconStruct.iconGeckoChannel) && Internal.equals(this.iconLottie, remindIconStruct.iconLottie) && Internal.equals(this.iconImage, remindIconStruct.iconImage)) {
            return true;
        }
        return false;
    }

    public RemindIconStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public RemindIconStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.iconGeckoChannel = str;
        this.iconLottie = str2;
        this.iconImage = str3;
    }
}
