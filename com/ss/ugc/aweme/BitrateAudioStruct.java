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
public final class BitrateAudioStruct extends Message<BitrateAudioStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("audio_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String audioExtra;

    @SerializedName("audio_meta")
    @WireField(adapter = "com.ss.ugc.aweme.BitrateMetaStruct#ADAPTER", tag = 1)
    public BitrateMetaStruct audioMeta;

    @SerializedName("audio_quality")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long audioQuality;
    public static final Parcelable.Creator<BitrateAudioStruct> CREATOR = new C445510HSg(BitrateAudioStruct.class);
    public static final ProtoAdapter<BitrateAudioStruct> ADAPTER = new ProtoAdapter_BitrateAudioStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.audioMeta, i);
        parcel.writeLong(this.audioQuality);
        parcel.writeString(this.audioExtra);
    }

    public static final class ProtoAdapter_BitrateAudioStruct extends ProtoAdapter<BitrateAudioStruct> {
        public ProtoAdapter_BitrateAudioStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BitrateAudioStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BitrateAudioStruct bitrateAudioStruct) {
            return BitrateMetaStruct.ADAPTER.encodedSizeWithTag(1, bitrateAudioStruct.audioMeta) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(bitrateAudioStruct.audioQuality)) + ProtoAdapter.STRING.encodedSizeWithTag(3, bitrateAudioStruct.audioExtra) + bitrateAudioStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitrateAudioStruct decode(ProtoReader protoReader) {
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
                                builder.audio_extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.audio_quality(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.audio_meta(BitrateMetaStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BitrateAudioStruct bitrateAudioStruct) {
            BitrateMetaStruct.ADAPTER.encodeWithTag(protoWriter, 1, bitrateAudioStruct.audioMeta);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(bitrateAudioStruct.audioQuality));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, bitrateAudioStruct.audioExtra);
            protoWriter.writeBytes(bitrateAudioStruct.unknownFields());
        }
    }

    public BitrateAudioStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BitrateAudioStruct, Builder> {
        public String audio_extra;
        public BitrateMetaStruct audio_meta;
        public long audio_quality;

        @Override // com.squareup.wire.Message.Builder
        public BitrateAudioStruct build() {
            return new BitrateAudioStruct(this.audio_meta, Long.valueOf(this.audio_quality), this.audio_extra, buildUnknownFields());
        }

        public Builder audio_extra(String str) {
            this.audio_extra = str;
            return this;
        }

        public Builder audio_meta(BitrateMetaStruct bitrateMetaStruct) {
            this.audio_meta = bitrateMetaStruct;
            return this;
        }

        public Builder audio_quality(Long l) {
            if (l == null) {
                return this;
            }
            this.audio_quality = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.audio_meta = this.audioMeta;
        builder.audio_quality = this.audioQuality;
        builder.audio_extra = this.audioExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.audioMeta, Long.valueOf(this.audioQuality), this.audioExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.audioMeta != null) {
            sb.append(", audio_meta=");
            sb.append(this.audioMeta);
        }
        sb.append(", audio_quality=");
        sb.append(this.audioQuality);
        if (this.audioExtra != null) {
            sb.append(", audio_extra=");
            sb.append(this.audioExtra);
        }
        sb.replace(0, 2, "BitrateAudioStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BitrateAudioStruct(Parcel parcel) {
        super(parcel);
        this.audioMeta = (BitrateMetaStruct) parcel.readParcelable(BitrateMetaStruct.class.getClassLoader());
        this.audioQuality = parcel.readLong();
        this.audioExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BitrateAudioStruct)) {
            return false;
        }
        BitrateAudioStruct bitrateAudioStruct = (BitrateAudioStruct) obj;
        if (unknownFields().equals(bitrateAudioStruct.unknownFields()) && Internal.equals(this.audioMeta, bitrateAudioStruct.audioMeta) && Internal.equals(Long.valueOf(this.audioQuality), Long.valueOf(bitrateAudioStruct.audioQuality)) && Internal.equals(this.audioExtra, bitrateAudioStruct.audioExtra)) {
            return true;
        }
        return false;
    }

    public BitrateAudioStruct(BitrateMetaStruct bitrateMetaStruct, Long l, String str) {
        this(bitrateMetaStruct, l, str, ByteString.EMPTY);
    }

    public BitrateAudioStruct(BitrateMetaStruct bitrateMetaStruct, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.audioMeta = bitrateMetaStruct;
        this.audioQuality = l.longValue();
        this.audioExtra = str;
    }
}
