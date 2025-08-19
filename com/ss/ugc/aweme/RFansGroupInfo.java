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
public final class RFansGroupInfo extends Message<RFansGroupInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("download_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String downloadUrl;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String schema;

    @SerializedName("token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String token;
    public static final Parcelable.Creator<RFansGroupInfo> CREATOR = new C445510HSg(RFansGroupInfo.class);
    public static final ProtoAdapter<RFansGroupInfo> ADAPTER = new ProtoAdapter_RFansGroupInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.schema);
        parcel.writeString(this.token);
        parcel.writeString(this.downloadUrl);
    }

    public static final class ProtoAdapter_RFansGroupInfo extends ProtoAdapter<RFansGroupInfo> {
        public ProtoAdapter_RFansGroupInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RFansGroupInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RFansGroupInfo rFansGroupInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, rFansGroupInfo.schema) + protoAdapter.encodedSizeWithTag(2, rFansGroupInfo.token) + protoAdapter.encodedSizeWithTag(3, rFansGroupInfo.downloadUrl) + rFansGroupInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RFansGroupInfo decode(ProtoReader protoReader) {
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
                                builder.download_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.token(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.schema(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RFansGroupInfo rFansGroupInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, rFansGroupInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 2, rFansGroupInfo.token);
            protoAdapter.encodeWithTag(protoWriter, 3, rFansGroupInfo.downloadUrl);
            protoWriter.writeBytes(rFansGroupInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RFansGroupInfo, Builder> {
        public String download_url;
        public String schema;
        public String token;

        @Override // com.squareup.wire.Message.Builder
        public RFansGroupInfo build() {
            return new RFansGroupInfo(this.schema, this.token, this.download_url, buildUnknownFields());
        }

        public Builder download_url(String str) {
            this.download_url = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder token(String str) {
            this.token = str;
            return this;
        }
    }

    public RFansGroupInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.schema = this.schema;
        builder.token = this.token;
        builder.download_url = this.downloadUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.schema, this.token, this.downloadUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.token != null) {
            sb.append(", token=");
            sb.append(this.token);
        }
        if (this.downloadUrl != null) {
            sb.append(", download_url=");
            sb.append(this.downloadUrl);
        }
        sb.replace(0, 2, "RFansGroupInfo{");
        sb.append('}');
        return sb.toString();
    }

    public RFansGroupInfo(Parcel parcel) {
        super(parcel);
        this.schema = parcel.readString();
        this.token = parcel.readString();
        this.downloadUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RFansGroupInfo)) {
            return false;
        }
        RFansGroupInfo rFansGroupInfo = (RFansGroupInfo) obj;
        if (unknownFields().equals(rFansGroupInfo.unknownFields()) && Internal.equals(this.schema, rFansGroupInfo.schema) && Internal.equals(this.token, rFansGroupInfo.token) && Internal.equals(this.downloadUrl, rFansGroupInfo.downloadUrl)) {
            return true;
        }
        return false;
    }

    public RFansGroupInfo(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public RFansGroupInfo(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.schema = str;
        this.token = str2;
        this.downloadUrl = str3;
    }
}
