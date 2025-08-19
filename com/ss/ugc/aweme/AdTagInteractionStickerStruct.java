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
public final class AdTagInteractionStickerStruct extends Message<AdTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("lynx_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String lynxSchema;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String openUrl;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String webUrl;
    public static final Parcelable.Creator<AdTagInteractionStickerStruct> CREATOR = new C445510HSg(AdTagInteractionStickerStruct.class);
    public static final ProtoAdapter<AdTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_AdTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.lynxSchema);
    }

    public static final class ProtoAdapter_AdTagInteractionStickerStruct extends ProtoAdapter<AdTagInteractionStickerStruct> {
        public ProtoAdapter_AdTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AdTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AdTagInteractionStickerStruct adTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, adTagInteractionStickerStruct.openUrl) + protoAdapter.encodedSizeWithTag(2, adTagInteractionStickerStruct.webUrl) + protoAdapter.encodedSizeWithTag(3, adTagInteractionStickerStruct.lynxSchema) + adTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdTagInteractionStickerStruct decode(ProtoReader protoReader) {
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
                                builder.lynx_schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.web_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdTagInteractionStickerStruct adTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, adTagInteractionStickerStruct.openUrl);
            protoAdapter.encodeWithTag(protoWriter, 2, adTagInteractionStickerStruct.webUrl);
            protoAdapter.encodeWithTag(protoWriter, 3, adTagInteractionStickerStruct.lynxSchema);
            protoWriter.writeBytes(adTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AdTagInteractionStickerStruct, Builder> {
        public String lynx_schema;
        public String open_url;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public AdTagInteractionStickerStruct build() {
            return new AdTagInteractionStickerStruct(this.open_url, this.web_url, this.lynx_schema, buildUnknownFields());
        }

        public Builder lynx_schema(String str) {
            this.lynx_schema = str;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder web_url(String str) {
            this.web_url = str;
            return this;
        }
    }

    public AdTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.open_url = this.openUrl;
        builder.web_url = this.webUrl;
        builder.lynx_schema = this.lynxSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.openUrl, this.webUrl, this.lynxSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        if (this.webUrl != null) {
            sb.append(", web_url=");
            sb.append(this.webUrl);
        }
        if (this.lynxSchema != null) {
            sb.append(", lynx_schema=");
            sb.append(this.lynxSchema);
        }
        sb.replace(0, 2, "AdTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AdTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.openUrl = parcel.readString();
        this.webUrl = parcel.readString();
        this.lynxSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdTagInteractionStickerStruct)) {
            return false;
        }
        AdTagInteractionStickerStruct adTagInteractionStickerStruct = (AdTagInteractionStickerStruct) obj;
        if (unknownFields().equals(adTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.openUrl, adTagInteractionStickerStruct.openUrl) && Internal.equals(this.webUrl, adTagInteractionStickerStruct.webUrl) && Internal.equals(this.lynxSchema, adTagInteractionStickerStruct.lynxSchema)) {
            return true;
        }
        return false;
    }

    public AdTagInteractionStickerStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public AdTagInteractionStickerStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.openUrl = str;
        this.webUrl = str2;
        this.lynxSchema = str3;
    }
}
