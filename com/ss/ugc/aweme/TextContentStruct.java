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
public final class TextContentStruct extends Message<TextContentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String color;

    @SerializedName("size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String size;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<TextContentStruct> CREATOR = new C445510HSg(TextContentStruct.class);
    public static final ProtoAdapter<TextContentStruct> ADAPTER = new ProtoAdapter_TextContentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.color);
        parcel.writeString(this.size);
    }

    public static final class ProtoAdapter_TextContentStruct extends ProtoAdapter<TextContentStruct> {
        public ProtoAdapter_TextContentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, TextContentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TextContentStruct textContentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, textContentStruct.text) + protoAdapter.encodedSizeWithTag(2, textContentStruct.color) + protoAdapter.encodedSizeWithTag(3, textContentStruct.size) + textContentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TextContentStruct decode(ProtoReader protoReader) {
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
                                builder.size(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.color(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, TextContentStruct textContentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, textContentStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 2, textContentStruct.color);
            protoAdapter.encodeWithTag(protoWriter, 3, textContentStruct.size);
            protoWriter.writeBytes(textContentStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<TextContentStruct, Builder> {
        public String color;
        public String size;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public TextContentStruct build() {
            return new TextContentStruct(this.text, this.color, this.size, buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder size(String str) {
            this.size = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public TextContentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.color = this.color;
        builder.size = this.size;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.color, this.size);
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
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        if (this.size != null) {
            sb.append(", size=");
            sb.append(this.size);
        }
        sb.replace(0, 2, "TextContentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public TextContentStruct(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.color = parcel.readString();
        this.size = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextContentStruct)) {
            return false;
        }
        TextContentStruct textContentStruct = (TextContentStruct) obj;
        if (unknownFields().equals(textContentStruct.unknownFields()) && Internal.equals(this.text, textContentStruct.text) && Internal.equals(this.color, textContentStruct.color) && Internal.equals(this.size, textContentStruct.size)) {
            return true;
        }
        return false;
    }

    public TextContentStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public TextContentStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.color = str2;
        this.size = str3;
    }
}
