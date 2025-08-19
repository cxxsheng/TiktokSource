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
public final class NameValuePair extends Message<NameValuePair, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;

    @SerializedName("value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String value;
    public static final Parcelable.Creator<NameValuePair> CREATOR = new C445510HSg(NameValuePair.class);
    public static final ProtoAdapter<NameValuePair> ADAPTER = new ProtoAdapter_NameValuePair();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeString(this.value);
    }

    public static final class ProtoAdapter_NameValuePair extends ProtoAdapter<NameValuePair> {
        public ProtoAdapter_NameValuePair() {
            super(FieldEncoding.LENGTH_DELIMITED, NameValuePair.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NameValuePair nameValuePair) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, nameValuePair.name) + protoAdapter.encodedSizeWithTag(2, nameValuePair.value) + nameValuePair.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NameValuePair decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.value(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, NameValuePair nameValuePair) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, nameValuePair.name);
            protoAdapter.encodeWithTag(protoWriter, 2, nameValuePair.value);
            protoWriter.writeBytes(nameValuePair.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<NameValuePair, Builder> {
        public String name;
        public String value;

        @Override // com.squareup.wire.Message.Builder
        public NameValuePair build() {
            return new NameValuePair(this.name, this.value, buildUnknownFields());
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }
    }

    public NameValuePair() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.value = this.value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.value);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        sb.replace(0, 2, "NameValuePair{");
        sb.append('}');
        return sb.toString();
    }

    public NameValuePair(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.value = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NameValuePair)) {
            return false;
        }
        NameValuePair nameValuePair = (NameValuePair) obj;
        if (unknownFields().equals(nameValuePair.unknownFields()) && Internal.equals(this.name, nameValuePair.name) && Internal.equals(this.value, nameValuePair.value)) {
            return true;
        }
        return false;
    }

    public NameValuePair(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public NameValuePair(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.value = str2;
    }
}
