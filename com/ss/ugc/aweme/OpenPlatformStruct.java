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
public final class OpenPlatformStruct extends Message<OpenPlatformStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String icon;

    @SerializedName("link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String link;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;

    @SerializedName("raw_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String rawData;
    public static final Parcelable.Creator<OpenPlatformStruct> CREATOR = new C445510HSg(OpenPlatformStruct.class);
    public static final ProtoAdapter<OpenPlatformStruct> ADAPTER = new ProtoAdapter_OpenPlatformStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeString(this.icon);
        parcel.writeString(this.link);
        parcel.writeString(this.rawData);
    }

    public static final class ProtoAdapter_OpenPlatformStruct extends ProtoAdapter<OpenPlatformStruct> {
        public ProtoAdapter_OpenPlatformStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, OpenPlatformStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(OpenPlatformStruct openPlatformStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, openPlatformStruct.name) + protoAdapter.encodedSizeWithTag(2, openPlatformStruct.icon) + protoAdapter.encodedSizeWithTag(3, openPlatformStruct.link) + protoAdapter.encodedSizeWithTag(4, openPlatformStruct.rawData) + openPlatformStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OpenPlatformStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.raw_data(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.link(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.icon(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, OpenPlatformStruct openPlatformStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, openPlatformStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 2, openPlatformStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 3, openPlatformStruct.link);
            protoAdapter.encodeWithTag(protoWriter, 4, openPlatformStruct.rawData);
            protoWriter.writeBytes(openPlatformStruct.unknownFields());
        }
    }

    public OpenPlatformStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<OpenPlatformStruct, Builder> {
        public String icon;
        public String link;
        public String name;
        public String raw_data;

        @Override // com.squareup.wire.Message.Builder
        public OpenPlatformStruct build() {
            return new OpenPlatformStruct(this.name, this.icon, this.link, this.raw_data, buildUnknownFields());
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder link(String str) {
            this.link = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder raw_data(String str) {
            this.raw_data = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.icon = this.icon;
        builder.link = this.link;
        builder.raw_data = this.rawData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.icon, this.link, this.rawData);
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
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.link != null) {
            sb.append(", link=");
            sb.append(this.link);
        }
        if (this.rawData != null) {
            sb.append(", raw_data=");
            sb.append(this.rawData);
        }
        sb.replace(0, 2, "OpenPlatformStruct{");
        sb.append('}');
        return sb.toString();
    }

    public OpenPlatformStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.icon = parcel.readString();
        this.link = parcel.readString();
        this.rawData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OpenPlatformStruct)) {
            return false;
        }
        OpenPlatformStruct openPlatformStruct = (OpenPlatformStruct) obj;
        if (unknownFields().equals(openPlatformStruct.unknownFields()) && Internal.equals(this.name, openPlatformStruct.name) && Internal.equals(this.icon, openPlatformStruct.icon) && Internal.equals(this.link, openPlatformStruct.link) && Internal.equals(this.rawData, openPlatformStruct.rawData)) {
            return true;
        }
        return false;
    }

    public OpenPlatformStruct(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, ByteString.EMPTY);
    }

    public OpenPlatformStruct(String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.icon = str2;
        this.link = str3;
        this.rawData = str4;
    }
}
