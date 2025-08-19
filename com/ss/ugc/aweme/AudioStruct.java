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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AudioStruct extends Message<AudioStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("audio_wave")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String audioWave;

    @SerializedName("default_enable_origin_sound")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean defaultEnableOriginSound;

    @SerializedName("enhance_audio_infos")
    @WireField(adapter = "com.ss.ugc.aweme.EnhancedAudioStruct#ADAPTER", tag = 1)
    public EnhancedAudioStruct enhanceAudioInfos;

    @SerializedName("original_sound_infos")
    @WireField(adapter = "com.ss.ugc.aweme.OriginalSoundStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<OriginalSoundStruct> originalSoundInfos;
    public static final Parcelable.Creator<AudioStruct> CREATOR = new C445510HSg(AudioStruct.class);
    public static final ProtoAdapter<AudioStruct> ADAPTER = new ProtoAdapter_AudioStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.enhanceAudioInfos, i);
        parcel.writeTypedList(this.originalSoundInfos);
        parcel.writeByte(this.defaultEnableOriginSound ? (byte) 1 : (byte) 0);
        parcel.writeString(this.audioWave);
    }

    public static final class ProtoAdapter_AudioStruct extends ProtoAdapter<AudioStruct> {
        public ProtoAdapter_AudioStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AudioStruct audioStruct) {
            return EnhancedAudioStruct.ADAPTER.encodedSizeWithTag(1, audioStruct.enhanceAudioInfos) + OriginalSoundStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, audioStruct.originalSoundInfos) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(audioStruct.defaultEnableOriginSound)) + ProtoAdapter.STRING.encodedSizeWithTag(4, audioStruct.audioWave) + audioStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AudioStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.audio_wave(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.default_enable_origin_sound(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.original_sound_infos.add(OriginalSoundStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.enhance_audio_infos(EnhancedAudioStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AudioStruct audioStruct) {
            EnhancedAudioStruct.ADAPTER.encodeWithTag(protoWriter, 1, audioStruct.enhanceAudioInfos);
            OriginalSoundStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, audioStruct.originalSoundInfos);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(audioStruct.defaultEnableOriginSound));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, audioStruct.audioWave);
            protoWriter.writeBytes(audioStruct.unknownFields());
        }
    }

    public AudioStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AudioStruct, Builder> {
        public String audio_wave;
        public boolean default_enable_origin_sound;
        public EnhancedAudioStruct enhance_audio_infos;
        public List<OriginalSoundStruct> original_sound_infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AudioStruct build() {
            return new AudioStruct(this.enhance_audio_infos, this.original_sound_infos, Boolean.valueOf(this.default_enable_origin_sound), this.audio_wave, buildUnknownFields());
        }

        public Builder audio_wave(String str) {
            this.audio_wave = str;
            return this;
        }

        public Builder enhance_audio_infos(EnhancedAudioStruct enhancedAudioStruct) {
            this.enhance_audio_infos = enhancedAudioStruct;
            return this;
        }

        public Builder original_sound_infos(List<OriginalSoundStruct> list) {
            Internal.checkElementsNotNull(list);
            this.original_sound_infos = list;
            return this;
        }

        public Builder default_enable_origin_sound(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.default_enable_origin_sound = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.enhanceAudioInfos, this.originalSoundInfos, Boolean.valueOf(this.defaultEnableOriginSound), this.audioWave);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.enhance_audio_infos = this.enhanceAudioInfos;
        builder.original_sound_infos = Internal.copyOf("originalSoundInfos", this.originalSoundInfos);
        builder.default_enable_origin_sound = this.defaultEnableOriginSound;
        builder.audio_wave = this.audioWave;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.enhanceAudioInfos != null) {
            sb.append(", enhance_audio_infos=");
            sb.append(this.enhanceAudioInfos);
        }
        List<OriginalSoundStruct> list = this.originalSoundInfos;
        if (list != null && !list.isEmpty()) {
            sb.append(", original_sound_infos=");
            sb.append(this.originalSoundInfos);
        }
        sb.append(", default_enable_origin_sound=");
        sb.append(this.defaultEnableOriginSound);
        if (this.audioWave != null) {
            sb.append(", audio_wave=");
            sb.append(this.audioWave);
        }
        sb.replace(0, 2, "AudioStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AudioStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.enhanceAudioInfos = (EnhancedAudioStruct) parcel.readParcelable(EnhancedAudioStruct.class.getClassLoader());
        this.originalSoundInfos = parcel.createTypedArrayList(OriginalSoundStruct.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.defaultEnableOriginSound = z;
        this.audioWave = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioStruct)) {
            return false;
        }
        AudioStruct audioStruct = (AudioStruct) obj;
        if (unknownFields().equals(audioStruct.unknownFields()) && Internal.equals(this.enhanceAudioInfos, audioStruct.enhanceAudioInfos) && Internal.equals(this.originalSoundInfos, audioStruct.originalSoundInfos) && Internal.equals(Boolean.valueOf(this.defaultEnableOriginSound), Boolean.valueOf(audioStruct.defaultEnableOriginSound)) && Internal.equals(this.audioWave, audioStruct.audioWave)) {
            return true;
        }
        return false;
    }

    public AudioStruct(EnhancedAudioStruct enhancedAudioStruct, List<OriginalSoundStruct> list, Boolean bool, String str) {
        this(enhancedAudioStruct, list, bool, str, ByteString.EMPTY);
    }

    public AudioStruct(EnhancedAudioStruct enhancedAudioStruct, List<OriginalSoundStruct> list, Boolean bool, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.enhanceAudioInfos = enhancedAudioStruct;
        this.originalSoundInfos = Internal.immutableCopyOf("originalSoundInfos", list);
        this.defaultEnableOriginSound = bool.booleanValue();
        this.audioWave = str;
    }
}
