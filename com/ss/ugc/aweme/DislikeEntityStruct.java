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
public final class DislikeEntityStruct extends Message<DislikeEntityStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("server_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String serverExtra;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<DislikeEntityStruct> CREATOR = new C445510HSg(DislikeEntityStruct.class);
    public static final ProtoAdapter<DislikeEntityStruct> ADAPTER = new ProtoAdapter_DislikeEntityStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.serverExtra);
    }

    public static final class ProtoAdapter_DislikeEntityStruct extends ProtoAdapter<DislikeEntityStruct> {
        public ProtoAdapter_DislikeEntityStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DislikeEntityStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DislikeEntityStruct dislikeEntityStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, dislikeEntityStruct.text) + protoAdapter.encodedSizeWithTag(2, dislikeEntityStruct.serverExtra) + dislikeEntityStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DislikeEntityStruct decode(ProtoReader protoReader) {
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
                            builder.server_extra(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, DislikeEntityStruct dislikeEntityStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, dislikeEntityStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 2, dislikeEntityStruct.serverExtra);
            protoWriter.writeBytes(dislikeEntityStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DislikeEntityStruct, Builder> {
        public String server_extra;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public DislikeEntityStruct build() {
            return new DislikeEntityStruct(this.text, this.server_extra, buildUnknownFields());
        }

        public Builder server_extra(String str) {
            this.server_extra = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public DislikeEntityStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.server_extra = this.serverExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.serverExtra);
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
        if (this.serverExtra != null) {
            sb.append(", server_extra=");
            sb.append(this.serverExtra);
        }
        sb.replace(0, 2, "DislikeEntityStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DislikeEntityStruct(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.serverExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DislikeEntityStruct)) {
            return false;
        }
        DislikeEntityStruct dislikeEntityStruct = (DislikeEntityStruct) obj;
        if (unknownFields().equals(dislikeEntityStruct.unknownFields()) && Internal.equals(this.text, dislikeEntityStruct.text) && Internal.equals(this.serverExtra, dislikeEntityStruct.serverExtra)) {
            return true;
        }
        return false;
    }

    public DislikeEntityStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public DislikeEntityStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.serverExtra = str2;
    }
}
