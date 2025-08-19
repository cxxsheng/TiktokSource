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
public final class IMSmartEmojiStruct extends Message<IMSmartEmojiStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String label;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;
    public static final Parcelable.Creator<IMSmartEmojiStruct> CREATOR = new C445510HSg(IMSmartEmojiStruct.class);
    public static final ProtoAdapter<IMSmartEmojiStruct> ADAPTER = new ProtoAdapter_IMSmartEmojiStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeString(this.label);
    }

    public static final class ProtoAdapter_IMSmartEmojiStruct extends ProtoAdapter<IMSmartEmojiStruct> {
        public ProtoAdapter_IMSmartEmojiStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, IMSmartEmojiStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IMSmartEmojiStruct iMSmartEmojiStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, iMSmartEmojiStruct.name) + protoAdapter.encodedSizeWithTag(2, iMSmartEmojiStruct.label) + iMSmartEmojiStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IMSmartEmojiStruct decode(ProtoReader protoReader) {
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
                            builder.label(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, IMSmartEmojiStruct iMSmartEmojiStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, iMSmartEmojiStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 2, iMSmartEmojiStruct.label);
            protoWriter.writeBytes(iMSmartEmojiStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<IMSmartEmojiStruct, Builder> {
        public String label;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public IMSmartEmojiStruct build() {
            return new IMSmartEmojiStruct(this.name, this.label, buildUnknownFields());
        }

        public Builder label(String str) {
            this.label = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    public IMSmartEmojiStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.label = this.label;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.label);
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
        if (this.label != null) {
            sb.append(", label=");
            sb.append(this.label);
        }
        sb.replace(0, 2, "IMSmartEmojiStruct{");
        sb.append('}');
        return sb.toString();
    }

    public IMSmartEmojiStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.label = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IMSmartEmojiStruct)) {
            return false;
        }
        IMSmartEmojiStruct iMSmartEmojiStruct = (IMSmartEmojiStruct) obj;
        if (unknownFields().equals(iMSmartEmojiStruct.unknownFields()) && Internal.equals(this.name, iMSmartEmojiStruct.name) && Internal.equals(this.label, iMSmartEmojiStruct.label)) {
            return true;
        }
        return false;
    }

    public IMSmartEmojiStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public IMSmartEmojiStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.label = str2;
    }
}
