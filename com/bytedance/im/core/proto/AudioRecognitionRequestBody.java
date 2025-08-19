package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AudioRecognitionRequestBody extends Message<AudioRecognitionRequestBody, Builder> {
    public static final ProtoAdapter<AudioRecognitionRequestBody> ADAPTER = new ProtoAdapter_AudioRecognitionRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AudioRecognitionRequestInfo#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final AudioRecognitionRequestInfo audio;

    public static final class ProtoAdapter_AudioRecognitionRequestBody extends ProtoAdapter<AudioRecognitionRequestBody> {
        public ProtoAdapter_AudioRecognitionRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioRecognitionRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AudioRecognitionRequestBody audioRecognitionRequestBody) {
            return AudioRecognitionRequestInfo.ADAPTER.encodedSizeWithTag(1, audioRecognitionRequestBody.audio) + audioRecognitionRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionRequestBody redact(AudioRecognitionRequestBody audioRecognitionRequestBody) {
            Builder builderNewBuilder = audioRecognitionRequestBody.newBuilder();
            builderNewBuilder.audio = AudioRecognitionRequestInfo.ADAPTER.redact(builderNewBuilder.audio);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.audio(AudioRecognitionRequestInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AudioRecognitionRequestBody audioRecognitionRequestBody) {
            AudioRecognitionRequestInfo.ADAPTER.encodeWithTag(protoWriter, 1, audioRecognitionRequestBody.audio);
            protoWriter.writeBytes(audioRecognitionRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AudioRecognitionRequestBody, Builder> {
        public AudioRecognitionRequestInfo audio;

        @Override // com.squareup.wire.Message.Builder
        public AudioRecognitionRequestBody build() {
            AudioRecognitionRequestInfo audioRecognitionRequestInfo = this.audio;
            if (audioRecognitionRequestInfo != null) {
                return new AudioRecognitionRequestBody(this.audio, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(audioRecognitionRequestInfo, "audio");
        }

        public Builder audio(AudioRecognitionRequestInfo audioRecognitionRequestInfo) {
            this.audio = audioRecognitionRequestInfo;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.audio.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.audio = this.audio;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", audio=");
        sb.append(this.audio);
        sb.replace(0, 2, "AudioRecognitionRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public AudioRecognitionRequestBody(AudioRecognitionRequestInfo audioRecognitionRequestInfo) {
        this(audioRecognitionRequestInfo, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioRecognitionRequestBody)) {
            return false;
        }
        AudioRecognitionRequestBody audioRecognitionRequestBody = (AudioRecognitionRequestBody) obj;
        if (unknownFields().equals(audioRecognitionRequestBody.unknownFields()) && this.audio.equals(audioRecognitionRequestBody.audio)) {
            return true;
        }
        return false;
    }

    public AudioRecognitionRequestBody(AudioRecognitionRequestInfo audioRecognitionRequestInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.audio = audioRecognitionRequestInfo;
    }
}
