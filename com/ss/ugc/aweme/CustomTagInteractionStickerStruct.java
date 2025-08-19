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
public final class CustomTagInteractionStickerStruct extends Message<CustomTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;
    public static final Parcelable.Creator<CustomTagInteractionStickerStruct> CREATOR = new C445510HSg(CustomTagInteractionStickerStruct.class);
    public static final ProtoAdapter<CustomTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_CustomTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
    }

    public static final class ProtoAdapter_CustomTagInteractionStickerStruct extends ProtoAdapter<CustomTagInteractionStickerStruct> {
        public ProtoAdapter_CustomTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CustomTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CustomTagInteractionStickerStruct customTagInteractionStickerStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, customTagInteractionStickerStruct.name) + customTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CustomTagInteractionStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CustomTagInteractionStickerStruct customTagInteractionStickerStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, customTagInteractionStickerStruct.name);
            protoWriter.writeBytes(customTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CustomTagInteractionStickerStruct, Builder> {
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public CustomTagInteractionStickerStruct build() {
            return new CustomTagInteractionStickerStruct(this.name, buildUnknownFields());
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    public CustomTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        sb.replace(0, 2, "CustomTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CustomTagInteractionStickerStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public CustomTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CustomTagInteractionStickerStruct)) {
            return false;
        }
        CustomTagInteractionStickerStruct customTagInteractionStickerStruct = (CustomTagInteractionStickerStruct) obj;
        if (unknownFields().equals(customTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.name, customTagInteractionStickerStruct.name)) {
            return true;
        }
        return false;
    }

    public CustomTagInteractionStickerStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
    }
}
