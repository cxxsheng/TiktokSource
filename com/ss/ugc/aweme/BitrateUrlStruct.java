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
public final class BitrateUrlStruct extends Message<BitrateUrlStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("backup_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String backupUrl;

    @SerializedName("fallback_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String fallbackUrl;

    @SerializedName("main_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String mainUrl;
    public static final Parcelable.Creator<BitrateUrlStruct> CREATOR = new C445510HSg(BitrateUrlStruct.class);
    public static final ProtoAdapter<BitrateUrlStruct> ADAPTER = new ProtoAdapter_BitrateUrlStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mainUrl);
        parcel.writeString(this.backupUrl);
        parcel.writeString(this.fallbackUrl);
    }

    public static final class ProtoAdapter_BitrateUrlStruct extends ProtoAdapter<BitrateUrlStruct> {
        public ProtoAdapter_BitrateUrlStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BitrateUrlStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BitrateUrlStruct bitrateUrlStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, bitrateUrlStruct.mainUrl) + protoAdapter.encodedSizeWithTag(2, bitrateUrlStruct.backupUrl) + protoAdapter.encodedSizeWithTag(3, bitrateUrlStruct.fallbackUrl) + bitrateUrlStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitrateUrlStruct decode(ProtoReader protoReader) {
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
                                builder.fallback_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.backup_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.main_url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BitrateUrlStruct bitrateUrlStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, bitrateUrlStruct.mainUrl);
            protoAdapter.encodeWithTag(protoWriter, 2, bitrateUrlStruct.backupUrl);
            protoAdapter.encodeWithTag(protoWriter, 3, bitrateUrlStruct.fallbackUrl);
            protoWriter.writeBytes(bitrateUrlStruct.unknownFields());
        }
    }

    public BitrateUrlStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BitrateUrlStruct, Builder> {
        public String backup_url;
        public String fallback_url;
        public String main_url;

        @Override // com.squareup.wire.Message.Builder
        public BitrateUrlStruct build() {
            return new BitrateUrlStruct(this.main_url, this.backup_url, this.fallback_url, buildUnknownFields());
        }

        public Builder backup_url(String str) {
            this.backup_url = str;
            return this;
        }

        public Builder fallback_url(String str) {
            this.fallback_url = str;
            return this;
        }

        public Builder main_url(String str) {
            this.main_url = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.main_url = this.mainUrl;
        builder.backup_url = this.backupUrl;
        builder.fallback_url = this.fallbackUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.mainUrl, this.backupUrl, this.fallbackUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.mainUrl != null) {
            sb.append(", main_url=");
            sb.append(this.mainUrl);
        }
        if (this.backupUrl != null) {
            sb.append(", backup_url=");
            sb.append(this.backupUrl);
        }
        if (this.fallbackUrl != null) {
            sb.append(", fallback_url=");
            sb.append(this.fallbackUrl);
        }
        sb.replace(0, 2, "BitrateUrlStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BitrateUrlStruct(Parcel parcel) {
        super(parcel);
        this.mainUrl = parcel.readString();
        this.backupUrl = parcel.readString();
        this.fallbackUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BitrateUrlStruct)) {
            return false;
        }
        BitrateUrlStruct bitrateUrlStruct = (BitrateUrlStruct) obj;
        if (unknownFields().equals(bitrateUrlStruct.unknownFields()) && Internal.equals(this.mainUrl, bitrateUrlStruct.mainUrl) && Internal.equals(this.backupUrl, bitrateUrlStruct.backupUrl) && Internal.equals(this.fallbackUrl, bitrateUrlStruct.fallbackUrl)) {
            return true;
        }
        return false;
    }

    public BitrateUrlStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public BitrateUrlStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mainUrl = str;
        this.backupUrl = str2;
        this.fallbackUrl = str3;
    }
}
