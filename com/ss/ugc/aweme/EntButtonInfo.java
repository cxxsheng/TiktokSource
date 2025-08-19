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
public final class EntButtonInfo extends Message<EntButtonInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("text_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String textColor;
    public static final Parcelable.Creator<EntButtonInfo> CREATOR = new C445510HSg(EntButtonInfo.class);
    public static final ProtoAdapter<EntButtonInfo> ADAPTER = new ProtoAdapter_EntButtonInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.textColor);
    }

    public static final class ProtoAdapter_EntButtonInfo extends ProtoAdapter<EntButtonInfo> {
        public ProtoAdapter_EntButtonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EntButtonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntButtonInfo entButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, entButtonInfo.text) + protoAdapter.encodedSizeWithTag(2, entButtonInfo.schema) + protoAdapter.encodedSizeWithTag(3, entButtonInfo.textColor) + entButtonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntButtonInfo decode(ProtoReader protoReader) {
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
                                builder.text_color(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntButtonInfo entButtonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, entButtonInfo.text);
            protoAdapter.encodeWithTag(protoWriter, 2, entButtonInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 3, entButtonInfo.textColor);
            protoWriter.writeBytes(entButtonInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EntButtonInfo, Builder> {
        public String schema;
        public String text;
        public String text_color;

        @Override // com.squareup.wire.Message.Builder
        public EntButtonInfo build() {
            return new EntButtonInfo(this.text, this.schema, this.text_color, buildUnknownFields());
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder text_color(String str) {
            this.text_color = str;
            return this;
        }
    }

    public EntButtonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.schema = this.schema;
        builder.text_color = this.textColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.schema, this.textColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.textColor != null) {
            sb.append(", text_color=");
            sb.append(this.textColor);
        }
        sb.replace(0, 2, "EntButtonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EntButtonInfo(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.textColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntButtonInfo)) {
            return false;
        }
        EntButtonInfo entButtonInfo = (EntButtonInfo) obj;
        if (unknownFields().equals(entButtonInfo.unknownFields()) && Internal.equals(this.text, entButtonInfo.text) && Internal.equals(this.schema, entButtonInfo.schema) && Internal.equals(this.textColor, entButtonInfo.textColor)) {
            return true;
        }
        return false;
    }

    public EntButtonInfo(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public EntButtonInfo(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.schema = str2;
        this.textColor = str3;
    }
}
