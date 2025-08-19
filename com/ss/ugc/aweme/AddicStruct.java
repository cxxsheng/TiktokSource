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
public final class AddicStruct extends Message<AddicStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String info;
    public static final Parcelable.Creator<AddicStruct> CREATOR = new C445510HSg(AddicStruct.class);
    public static final ProtoAdapter<AddicStruct> ADAPTER = new ProtoAdapter_AddicStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.info);
    }

    public static final class ProtoAdapter_AddicStruct extends ProtoAdapter<AddicStruct> {
        public ProtoAdapter_AddicStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AddicStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AddicStruct addicStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, addicStruct.info) + addicStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AddicStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.info(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AddicStruct addicStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addicStruct.info);
            protoWriter.writeBytes(addicStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AddicStruct, Builder> {
        public String info;

        @Override // com.squareup.wire.Message.Builder
        public AddicStruct build() {
            return new AddicStruct(this.info, buildUnknownFields());
        }

        public Builder info(String str) {
            this.info = str;
            return this;
        }
    }

    public AddicStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.info);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.info = this.info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.info != null) {
            sb.append(", info=");
            sb.append(this.info);
        }
        sb.replace(0, 2, "AddicStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AddicStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public AddicStruct(Parcel parcel) {
        super(parcel);
        this.info = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddicStruct)) {
            return false;
        }
        AddicStruct addicStruct = (AddicStruct) obj;
        if (unknownFields().equals(addicStruct.unknownFields()) && Internal.equals(this.info, addicStruct.info)) {
            return true;
        }
        return false;
    }

    public AddicStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = str;
    }
}
