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
public final class PoiFootprintStruct extends Message<PoiFootprintStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<PoiFootprintStruct> CREATOR = new C445510HSg(PoiFootprintStruct.class);
    public static final ProtoAdapter<PoiFootprintStruct> ADAPTER = new ProtoAdapter_PoiFootprintStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_PoiFootprintStruct extends ProtoAdapter<PoiFootprintStruct> {
        public ProtoAdapter_PoiFootprintStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiFootprintStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiFootprintStruct poiFootprintStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, poiFootprintStruct.title) + protoAdapter.encodedSizeWithTag(2, poiFootprintStruct.schema) + poiFootprintStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiFootprintStruct decode(ProtoReader protoReader) {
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
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PoiFootprintStruct poiFootprintStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, poiFootprintStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 2, poiFootprintStruct.schema);
            protoWriter.writeBytes(poiFootprintStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PoiFootprintStruct, Builder> {
        public String schema;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public PoiFootprintStruct build() {
            return new PoiFootprintStruct(this.title, this.schema, buildUnknownFields());
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public PoiFootprintStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "PoiFootprintStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiFootprintStruct(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiFootprintStruct)) {
            return false;
        }
        PoiFootprintStruct poiFootprintStruct = (PoiFootprintStruct) obj;
        if (unknownFields().equals(poiFootprintStruct.unknownFields()) && Internal.equals(this.title, poiFootprintStruct.title) && Internal.equals(this.schema, poiFootprintStruct.schema)) {
            return true;
        }
        return false;
    }

    public PoiFootprintStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public PoiFootprintStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.schema = str2;
    }
}
