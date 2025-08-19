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
public final class LanguageInfoStruct extends Message<LanguageInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("album_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String albumId;

    @SerializedName("language")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String language;
    public static final Parcelable.Creator<LanguageInfoStruct> CREATOR = new C445510HSg(LanguageInfoStruct.class);
    public static final ProtoAdapter<LanguageInfoStruct> ADAPTER = new ProtoAdapter_LanguageInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.albumId);
        parcel.writeString(this.language);
    }

    public static final class ProtoAdapter_LanguageInfoStruct extends ProtoAdapter<LanguageInfoStruct> {
        public ProtoAdapter_LanguageInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LanguageInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LanguageInfoStruct languageInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, languageInfoStruct.albumId) + protoAdapter.encodedSizeWithTag(2, languageInfoStruct.language) + languageInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LanguageInfoStruct decode(ProtoReader protoReader) {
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
                            builder.language(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.album_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LanguageInfoStruct languageInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, languageInfoStruct.albumId);
            protoAdapter.encodeWithTag(protoWriter, 2, languageInfoStruct.language);
            protoWriter.writeBytes(languageInfoStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LanguageInfoStruct, Builder> {
        public String album_id;
        public String language;

        @Override // com.squareup.wire.Message.Builder
        public LanguageInfoStruct build() {
            return new LanguageInfoStruct(this.album_id, this.language, buildUnknownFields());
        }

        public Builder album_id(String str) {
            this.album_id = str;
            return this;
        }

        public Builder language(String str) {
            this.language = str;
            return this;
        }
    }

    public LanguageInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.album_id = this.albumId;
        builder.language = this.language;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.albumId, this.language);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.albumId != null) {
            sb.append(", album_id=");
            sb.append(this.albumId);
        }
        if (this.language != null) {
            sb.append(", language=");
            sb.append(this.language);
        }
        sb.replace(0, 2, "LanguageInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LanguageInfoStruct(Parcel parcel) {
        super(parcel);
        this.albumId = parcel.readString();
        this.language = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LanguageInfoStruct)) {
            return false;
        }
        LanguageInfoStruct languageInfoStruct = (LanguageInfoStruct) obj;
        if (unknownFields().equals(languageInfoStruct.unknownFields()) && Internal.equals(this.albumId, languageInfoStruct.albumId) && Internal.equals(this.language, languageInfoStruct.language)) {
            return true;
        }
        return false;
    }

    public LanguageInfoStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public LanguageInfoStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.albumId = str;
        this.language = str2;
    }
}
