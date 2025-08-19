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
public final class MusicArtistStruct extends Message<MusicArtistStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("artist_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String artistName;

    @SerializedName("uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uid;
    public static final Parcelable.Creator<MusicArtistStruct> CREATOR = new C445510HSg(MusicArtistStruct.class);
    public static final ProtoAdapter<MusicArtistStruct> ADAPTER = new ProtoAdapter_MusicArtistStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uid);
        parcel.writeString(this.artistName);
    }

    public static final class ProtoAdapter_MusicArtistStruct extends ProtoAdapter<MusicArtistStruct> {
        public ProtoAdapter_MusicArtistStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicArtistStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicArtistStruct musicArtistStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, musicArtistStruct.uid) + protoAdapter.encodedSizeWithTag(2, musicArtistStruct.artistName) + musicArtistStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicArtistStruct decode(ProtoReader protoReader) {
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
                            builder.artist_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.uid(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicArtistStruct musicArtistStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, musicArtistStruct.uid);
            protoAdapter.encodeWithTag(protoWriter, 2, musicArtistStruct.artistName);
            protoWriter.writeBytes(musicArtistStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MusicArtistStruct, Builder> {
        public String artist_name;
        public String uid;

        @Override // com.squareup.wire.Message.Builder
        public MusicArtistStruct build() {
            return new MusicArtistStruct(this.uid, this.artist_name, buildUnknownFields());
        }

        public Builder artist_name(String str) {
            this.artist_name = str;
            return this;
        }

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }
    }

    public MusicArtistStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.artist_name = this.artistName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uid, this.artistName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (this.artistName != null) {
            sb.append(", artist_name=");
            sb.append(this.artistName);
        }
        sb.replace(0, 2, "MusicArtistStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MusicArtistStruct(Parcel parcel) {
        super(parcel);
        this.uid = parcel.readString();
        this.artistName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicArtistStruct)) {
            return false;
        }
        MusicArtistStruct musicArtistStruct = (MusicArtistStruct) obj;
        if (unknownFields().equals(musicArtistStruct.unknownFields()) && Internal.equals(this.uid, musicArtistStruct.uid) && Internal.equals(this.artistName, musicArtistStruct.artistName)) {
            return true;
        }
        return false;
    }

    public MusicArtistStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public MusicArtistStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = str;
        this.artistName = str2;
    }
}
