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
public final class AudioRecognitionResponseBody extends Message<AudioRecognitionResponseBody, Builder> {
    public static final ProtoAdapter<AudioRecognitionResponseBody> ADAPTER = new ProtoAdapter_AudioRecognitionResponseBody();
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AudioRecognitionResponseInfo#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public final AudioRecognitionResponseInfo audio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String check_message;

    public static final class ProtoAdapter_AudioRecognitionResponseBody extends ProtoAdapter<AudioRecognitionResponseBody> {
        public ProtoAdapter_AudioRecognitionResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioRecognitionResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionResponseBody redact(AudioRecognitionResponseBody audioRecognitionResponseBody) {
            Builder builderNewBuilder = audioRecognitionResponseBody.newBuilder();
            builderNewBuilder.audio = AudioRecognitionResponseInfo.ADAPTER.redact(builderNewBuilder.audio);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AudioRecognitionResponseBody audioRecognitionResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, audioRecognitionResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(2, audioRecognitionResponseBody.check_message) + AudioRecognitionResponseInfo.ADAPTER.encodedSizeWithTag(3, audioRecognitionResponseBody.audio) + audioRecognitionResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionResponseBody decode(ProtoReader protoReader) {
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
                                builder.audio(AudioRecognitionResponseInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AudioRecognitionResponseBody audioRecognitionResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, audioRecognitionResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, audioRecognitionResponseBody.check_message);
            AudioRecognitionResponseInfo.ADAPTER.encodeWithTag(protoWriter, 3, audioRecognitionResponseBody.audio);
            protoWriter.writeBytes(audioRecognitionResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.audio = this.audio;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<AudioRecognitionResponseBody, Builder> {
        public AudioRecognitionResponseInfo audio;
        public Long check_code;
        public String check_message;

        @Override // com.squareup.wire.Message.Builder
        public AudioRecognitionResponseBody build() {
            AudioRecognitionResponseInfo audioRecognitionResponseInfo = this.audio;
            if (audioRecognitionResponseInfo != null) {
                return new AudioRecognitionResponseBody(this.check_code, this.check_message, this.audio, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(audioRecognitionResponseInfo, "audio");
        }

        public Builder audio(AudioRecognitionResponseInfo audioRecognitionResponseInfo) {
            this.audio = audioRecognitionResponseInfo;
            return this;
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.check_code;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.audio.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        sb.append(", audio=");
        sb.append(this.audio);
        sb.replace(0, 2, "AudioRecognitionResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioRecognitionResponseBody)) {
            return false;
        }
        AudioRecognitionResponseBody audioRecognitionResponseBody = (AudioRecognitionResponseBody) obj;
        if (unknownFields().equals(audioRecognitionResponseBody.unknownFields()) && Internal.equals(this.check_code, audioRecognitionResponseBody.check_code) && Internal.equals(this.check_message, audioRecognitionResponseBody.check_message) && this.audio.equals(audioRecognitionResponseBody.audio)) {
            return true;
        }
        return false;
    }

    public AudioRecognitionResponseBody(Long l, String str, AudioRecognitionResponseInfo audioRecognitionResponseInfo) {
        this(l, str, audioRecognitionResponseInfo, ByteString.EMPTY);
    }

    public AudioRecognitionResponseBody(Long l, String str, AudioRecognitionResponseInfo audioRecognitionResponseInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.check_code = l;
        this.check_message = str;
        this.audio = audioRecognitionResponseInfo;
    }
}
