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
public final class WannaInterButtonStruct extends Message<WannaInterButtonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("button_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String buttonSchema;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String desc;
    public static final Parcelable.Creator<WannaInterButtonStruct> CREATOR = new C445510HSg(WannaInterButtonStruct.class);
    public static final ProtoAdapter<WannaInterButtonStruct> ADAPTER = new ProtoAdapter_WannaInterButtonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.desc);
        parcel.writeString(this.buttonSchema);
    }

    public static final class ProtoAdapter_WannaInterButtonStruct extends ProtoAdapter<WannaInterButtonStruct> {
        public ProtoAdapter_WannaInterButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, WannaInterButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WannaInterButtonStruct wannaInterButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, wannaInterButtonStruct.desc) + protoAdapter.encodedSizeWithTag(2, wannaInterButtonStruct.buttonSchema) + wannaInterButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WannaInterButtonStruct decode(ProtoReader protoReader) {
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
                            builder.button_schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.desc(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WannaInterButtonStruct wannaInterButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, wannaInterButtonStruct.desc);
            protoAdapter.encodeWithTag(protoWriter, 2, wannaInterButtonStruct.buttonSchema);
            protoWriter.writeBytes(wannaInterButtonStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<WannaInterButtonStruct, Builder> {
        public String button_schema;
        public String desc;

        @Override // com.squareup.wire.Message.Builder
        public WannaInterButtonStruct build() {
            return new WannaInterButtonStruct(this.desc, this.button_schema, buildUnknownFields());
        }

        public Builder button_schema(String str) {
            this.button_schema = str;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }
    }

    public WannaInterButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.desc = this.desc;
        builder.button_schema = this.buttonSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.desc, this.buttonSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.buttonSchema != null) {
            sb.append(", button_schema=");
            sb.append(this.buttonSchema);
        }
        sb.replace(0, 2, "WannaInterButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public WannaInterButtonStruct(Parcel parcel) {
        super(parcel);
        this.desc = parcel.readString();
        this.buttonSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WannaInterButtonStruct)) {
            return false;
        }
        WannaInterButtonStruct wannaInterButtonStruct = (WannaInterButtonStruct) obj;
        if (unknownFields().equals(wannaInterButtonStruct.unknownFields()) && Internal.equals(this.desc, wannaInterButtonStruct.desc) && Internal.equals(this.buttonSchema, wannaInterButtonStruct.buttonSchema)) {
            return true;
        }
        return false;
    }

    public WannaInterButtonStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public WannaInterButtonStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.desc = str;
        this.buttonSchema = str2;
    }
}
