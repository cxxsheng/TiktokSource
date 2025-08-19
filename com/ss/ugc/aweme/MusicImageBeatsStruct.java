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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MusicImageBeatsStruct extends Message<MusicImageBeatsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("music_image_beats_raw")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String musicImageBeatsRaw;

    @SerializedName("music_image_beats_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel musicImageBeatsUrl;
    public static final Parcelable.Creator<MusicImageBeatsStruct> CREATOR = new C445510HSg(MusicImageBeatsStruct.class);
    public static final ProtoAdapter<MusicImageBeatsStruct> ADAPTER = new ProtoAdapter_MusicImageBeatsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.musicImageBeatsUrl, i);
        parcel.writeString(this.musicImageBeatsRaw);
    }

    public static final class ProtoAdapter_MusicImageBeatsStruct extends ProtoAdapter<MusicImageBeatsStruct> {
        public ProtoAdapter_MusicImageBeatsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicImageBeatsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicImageBeatsStruct musicImageBeatsStruct) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, musicImageBeatsStruct.musicImageBeatsUrl) + ProtoAdapter.STRING.encodedSizeWithTag(2, musicImageBeatsStruct.musicImageBeatsRaw) + musicImageBeatsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicImageBeatsStruct decode(ProtoReader protoReader) {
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
                            builder.music_image_beats_raw(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.music_image_beats_url(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicImageBeatsStruct musicImageBeatsStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, musicImageBeatsStruct.musicImageBeatsUrl);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, musicImageBeatsStruct.musicImageBeatsRaw);
            protoWriter.writeBytes(musicImageBeatsStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MusicImageBeatsStruct, Builder> {
        public String music_image_beats_raw;
        public UrlModel music_image_beats_url;

        @Override // com.squareup.wire.Message.Builder
        public MusicImageBeatsStruct build() {
            return new MusicImageBeatsStruct(this.music_image_beats_url, this.music_image_beats_raw, buildUnknownFields());
        }

        public Builder music_image_beats_raw(String str) {
            this.music_image_beats_raw = str;
            return this;
        }

        public Builder music_image_beats_url(UrlModel urlModel) {
            this.music_image_beats_url = urlModel;
            return this;
        }
    }

    public MusicImageBeatsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.music_image_beats_url = this.musicImageBeatsUrl;
        builder.music_image_beats_raw = this.musicImageBeatsRaw;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.musicImageBeatsUrl, this.musicImageBeatsRaw);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.musicImageBeatsUrl != null) {
            sb.append(", music_image_beats_url=");
            sb.append(this.musicImageBeatsUrl);
        }
        if (this.musicImageBeatsRaw != null) {
            sb.append(", music_image_beats_raw=");
            sb.append(this.musicImageBeatsRaw);
        }
        sb.replace(0, 2, "MusicImageBeatsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MusicImageBeatsStruct(Parcel parcel) {
        super(parcel);
        this.musicImageBeatsUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.musicImageBeatsRaw = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicImageBeatsStruct)) {
            return false;
        }
        MusicImageBeatsStruct musicImageBeatsStruct = (MusicImageBeatsStruct) obj;
        if (unknownFields().equals(musicImageBeatsStruct.unknownFields()) && Internal.equals(this.musicImageBeatsUrl, musicImageBeatsStruct.musicImageBeatsUrl) && Internal.equals(this.musicImageBeatsRaw, musicImageBeatsStruct.musicImageBeatsRaw)) {
            return true;
        }
        return false;
    }

    public MusicImageBeatsStruct(UrlModel urlModel, String str) {
        this(urlModel, str, ByteString.EMPTY);
    }

    public MusicImageBeatsStruct(UrlModel urlModel, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.musicImageBeatsUrl = urlModel;
        this.musicImageBeatsRaw = str;
    }
}
