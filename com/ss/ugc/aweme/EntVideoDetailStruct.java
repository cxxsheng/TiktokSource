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
public final class EntVideoDetailStruct extends Message<EntVideoDetailStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("is_ent_encrypt_video")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isEntEncryptVideo;
    public static final Parcelable.Creator<EntVideoDetailStruct> CREATOR = new C445510HSg(EntVideoDetailStruct.class);
    public static final ProtoAdapter<EntVideoDetailStruct> ADAPTER = new ProtoAdapter_EntVideoDetailStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isEntEncryptVideo ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_EntVideoDetailStruct extends ProtoAdapter<EntVideoDetailStruct> {
        public ProtoAdapter_EntVideoDetailStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EntVideoDetailStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntVideoDetailStruct entVideoDetailStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(entVideoDetailStruct.isEntEncryptVideo)) + entVideoDetailStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntVideoDetailStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.is_ent_encrypt_video(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntVideoDetailStruct entVideoDetailStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(entVideoDetailStruct.isEntEncryptVideo));
            protoWriter.writeBytes(entVideoDetailStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EntVideoDetailStruct, Builder> {
        public boolean is_ent_encrypt_video;

        @Override // com.squareup.wire.Message.Builder
        public EntVideoDetailStruct build() {
            return new EntVideoDetailStruct(Boolean.valueOf(this.is_ent_encrypt_video), buildUnknownFields());
        }

        public Builder is_ent_encrypt_video(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_ent_encrypt_video = bool.booleanValue();
            return this;
        }
    }

    public EntVideoDetailStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isEntEncryptVideo));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_ent_encrypt_video = this.isEntEncryptVideo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_ent_encrypt_video=");
        sb.append(this.isEntEncryptVideo);
        sb.replace(0, 2, "EntVideoDetailStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EntVideoDetailStruct(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public EntVideoDetailStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isEntEncryptVideo = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntVideoDetailStruct)) {
            return false;
        }
        EntVideoDetailStruct entVideoDetailStruct = (EntVideoDetailStruct) obj;
        if (unknownFields().equals(entVideoDetailStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.isEntEncryptVideo), Boolean.valueOf(entVideoDetailStruct.isEntEncryptVideo))) {
            return true;
        }
        return false;
    }

    public EntVideoDetailStruct(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isEntEncryptVideo = bool.booleanValue();
    }
}
