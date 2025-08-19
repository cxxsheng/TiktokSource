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
public final class CustomCoverLabelStruct extends Message<CustomCoverLabelStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String bgColor;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("text_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String textColor;
    public static final Parcelable.Creator<CustomCoverLabelStruct> CREATOR = new C445510HSg(CustomCoverLabelStruct.class);
    public static final ProtoAdapter<CustomCoverLabelStruct> ADAPTER = new ProtoAdapter_CustomCoverLabelStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeString(this.bgColor);
    }

    public static final class ProtoAdapter_CustomCoverLabelStruct extends ProtoAdapter<CustomCoverLabelStruct> {
        public ProtoAdapter_CustomCoverLabelStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CustomCoverLabelStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CustomCoverLabelStruct customCoverLabelStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, customCoverLabelStruct.text) + protoAdapter.encodedSizeWithTag(2, customCoverLabelStruct.textColor) + protoAdapter.encodedSizeWithTag(3, customCoverLabelStruct.bgColor) + customCoverLabelStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CustomCoverLabelStruct decode(ProtoReader protoReader) {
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
                                builder.bg_color(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.text_color(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CustomCoverLabelStruct customCoverLabelStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, customCoverLabelStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 2, customCoverLabelStruct.textColor);
            protoAdapter.encodeWithTag(protoWriter, 3, customCoverLabelStruct.bgColor);
            protoWriter.writeBytes(customCoverLabelStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CustomCoverLabelStruct, Builder> {
        public String bg_color;
        public String text;
        public String text_color;

        @Override // com.squareup.wire.Message.Builder
        public CustomCoverLabelStruct build() {
            return new CustomCoverLabelStruct(this.text, this.text_color, this.bg_color, buildUnknownFields());
        }

        public Builder bg_color(String str) {
            this.bg_color = str;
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

    public CustomCoverLabelStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.text_color = this.textColor;
        builder.bg_color = this.bgColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.textColor, this.bgColor);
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
        if (this.textColor != null) {
            sb.append(", text_color=");
            sb.append(this.textColor);
        }
        if (this.bgColor != null) {
            sb.append(", bg_color=");
            sb.append(this.bgColor);
        }
        sb.replace(0, 2, "CustomCoverLabelStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CustomCoverLabelStruct(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.bgColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CustomCoverLabelStruct)) {
            return false;
        }
        CustomCoverLabelStruct customCoverLabelStruct = (CustomCoverLabelStruct) obj;
        if (unknownFields().equals(customCoverLabelStruct.unknownFields()) && Internal.equals(this.text, customCoverLabelStruct.text) && Internal.equals(this.textColor, customCoverLabelStruct.textColor) && Internal.equals(this.bgColor, customCoverLabelStruct.bgColor)) {
            return true;
        }
        return false;
    }

    public CustomCoverLabelStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public CustomCoverLabelStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.textColor = str2;
        this.bgColor = str3;
    }
}
