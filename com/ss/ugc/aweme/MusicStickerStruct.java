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
public final class MusicStickerStruct extends Message<MusicStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("music_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String musicId;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<MusicStickerStruct> CREATOR = new C445510HSg(MusicStickerStruct.class);
    public static final ProtoAdapter<MusicStickerStruct> ADAPTER = new ProtoAdapter_MusicStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.musicId);
    }

    public static final class ProtoAdapter_MusicStickerStruct extends ProtoAdapter<MusicStickerStruct> {
        public ProtoAdapter_MusicStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicStickerStruct musicStickerStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(musicStickerStruct.type)) + ProtoAdapter.STRING.encodedSizeWithTag(2, musicStickerStruct.musicId) + musicStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicStickerStruct decode(ProtoReader protoReader) {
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
                            builder.music_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicStickerStruct musicStickerStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(musicStickerStruct.type));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, musicStickerStruct.musicId);
            protoWriter.writeBytes(musicStickerStruct.unknownFields());
        }
    }

    public MusicStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MusicStickerStruct, Builder> {
        public String music_id;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public MusicStickerStruct build() {
            return new MusicStickerStruct(Integer.valueOf(this.type), this.music_id, buildUnknownFields());
        }

        public Builder music_id(String str) {
            this.music_id = str;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.music_id = this.musicId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.musicId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.musicId != null) {
            sb.append(", music_id=");
            sb.append(this.musicId);
        }
        sb.replace(0, 2, "MusicStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MusicStickerStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.musicId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicStickerStruct)) {
            return false;
        }
        MusicStickerStruct musicStickerStruct = (MusicStickerStruct) obj;
        if (unknownFields().equals(musicStickerStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(musicStickerStruct.type)) && Internal.equals(this.musicId, musicStickerStruct.musicId)) {
            return true;
        }
        return false;
    }

    public MusicStickerStruct(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public MusicStickerStruct(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.musicId = str;
    }
}
