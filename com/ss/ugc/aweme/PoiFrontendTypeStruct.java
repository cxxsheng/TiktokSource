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
public final class PoiFrontendTypeStruct extends Message<PoiFrontendTypeStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String code;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String desc;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;
    public static final Parcelable.Creator<PoiFrontendTypeStruct> CREATOR = new C445510HSg(PoiFrontendTypeStruct.class);
    public static final ProtoAdapter<PoiFrontendTypeStruct> ADAPTER = new ProtoAdapter_PoiFrontendTypeStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.code);
        parcel.writeString(this.name);
        parcel.writeString(this.desc);
    }

    public static final class ProtoAdapter_PoiFrontendTypeStruct extends ProtoAdapter<PoiFrontendTypeStruct> {
        public ProtoAdapter_PoiFrontendTypeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiFrontendTypeStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiFrontendTypeStruct poiFrontendTypeStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, poiFrontendTypeStruct.code) + protoAdapter.encodedSizeWithTag(2, poiFrontendTypeStruct.name) + protoAdapter.encodedSizeWithTag(3, poiFrontendTypeStruct.desc) + poiFrontendTypeStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiFrontendTypeStruct decode(ProtoReader protoReader) {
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
                                builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.code(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PoiFrontendTypeStruct poiFrontendTypeStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, poiFrontendTypeStruct.code);
            protoAdapter.encodeWithTag(protoWriter, 2, poiFrontendTypeStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 3, poiFrontendTypeStruct.desc);
            protoWriter.writeBytes(poiFrontendTypeStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PoiFrontendTypeStruct, Builder> {
        public String code;
        public String desc;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public PoiFrontendTypeStruct build() {
            return new PoiFrontendTypeStruct(this.code, this.name, this.desc, buildUnknownFields());
        }

        public Builder code(String str) {
            this.code = str;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    public PoiFrontendTypeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.code = this.code;
        builder.name = this.name;
        builder.desc = this.desc;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.code, this.name, this.desc);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.code != null) {
            sb.append(", code=");
            sb.append(this.code);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        sb.replace(0, 2, "PoiFrontendTypeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiFrontendTypeStruct(Parcel parcel) {
        super(parcel);
        this.code = parcel.readString();
        this.name = parcel.readString();
        this.desc = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiFrontendTypeStruct)) {
            return false;
        }
        PoiFrontendTypeStruct poiFrontendTypeStruct = (PoiFrontendTypeStruct) obj;
        if (unknownFields().equals(poiFrontendTypeStruct.unknownFields()) && Internal.equals(this.code, poiFrontendTypeStruct.code) && Internal.equals(this.name, poiFrontendTypeStruct.name) && Internal.equals(this.desc, poiFrontendTypeStruct.desc)) {
            return true;
        }
        return false;
    }

    public PoiFrontendTypeStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public PoiFrontendTypeStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.code = str;
        this.name = str2;
        this.desc = str3;
    }
}
