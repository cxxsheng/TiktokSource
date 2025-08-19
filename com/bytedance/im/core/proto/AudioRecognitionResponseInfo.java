package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AudioRecognitionResponseInfo extends Message<AudioRecognitionResponseInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String audio_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long uid;
    public static final ProtoAdapter<AudioRecognitionResponseInfo> ADAPTER = new ProtoAdapter_AudioRecognitionResponseInfo();
    public static final Long DEFAULT_UID = 0L;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;

    public static final class ProtoAdapter_AudioRecognitionResponseInfo extends ProtoAdapter<AudioRecognitionResponseInfo> {
        public ProtoAdapter_AudioRecognitionResponseInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioRecognitionResponseInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionResponseInfo redact(AudioRecognitionResponseInfo audioRecognitionResponseInfo) {
            Builder builderNewBuilder = audioRecognitionResponseInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AudioRecognitionResponseInfo audioRecognitionResponseInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, audioRecognitionResponseInfo.uid) + protoAdapter.encodedSizeWithTag(2, audioRecognitionResponseInfo.server_message_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, audioRecognitionResponseInfo.audio_text) + protoAdapter2.encodedSizeWithTag(4, audioRecognitionResponseInfo.content) + audioRecognitionResponseInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionResponseInfo decode(ProtoReader protoReader) {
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
                                    builder.content(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.audio_text(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.uid(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AudioRecognitionResponseInfo audioRecognitionResponseInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, audioRecognitionResponseInfo.uid);
            protoAdapter.encodeWithTag(protoWriter, 2, audioRecognitionResponseInfo.server_message_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, audioRecognitionResponseInfo.audio_text);
            protoAdapter2.encodeWithTag(protoWriter, 4, audioRecognitionResponseInfo.content);
            protoWriter.writeBytes(audioRecognitionResponseInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.server_message_id = this.server_message_id;
        builder.audio_text = this.audio_text;
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.uid.hashCode()) * 37) + this.server_message_id.hashCode()) * 37) + this.audio_text.hashCode()) * 37) + this.content.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", server_message_id=");
        sb.append(this.server_message_id);
        sb.append(", audio_text=");
        sb.append(this.audio_text);
        sb.append(", content=");
        sb.append(this.content);
        sb.replace(0, 2, "AudioRecognitionResponseInfo{");
        sb.append('}');
        return sb.toString();
    }

    public static final class Builder extends Message.Builder<AudioRecognitionResponseInfo, Builder> {
        public String audio_text;
        public String content;
        public Long server_message_id;
        public Long uid;

        @Override // com.squareup.wire.Message.Builder
        public AudioRecognitionResponseInfo build() {
            Long l = this.uid;
            if (l != null && this.server_message_id != null && this.audio_text != null && this.content != null) {
                return new AudioRecognitionResponseInfo(this.uid, this.server_message_id, this.audio_text, this.content, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "uid", this.server_message_id, "server_message_id", this.audio_text, "audio_text", this.content, MiPushMessage.KEY_CONTENT);
        }

        public Builder audio_text(String str) {
            this.audio_text = str;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder uid(Long l) {
            this.uid = l;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioRecognitionResponseInfo)) {
            return false;
        }
        AudioRecognitionResponseInfo audioRecognitionResponseInfo = (AudioRecognitionResponseInfo) obj;
        if (unknownFields().equals(audioRecognitionResponseInfo.unknownFields()) && this.uid.equals(audioRecognitionResponseInfo.uid) && this.server_message_id.equals(audioRecognitionResponseInfo.server_message_id) && this.audio_text.equals(audioRecognitionResponseInfo.audio_text) && this.content.equals(audioRecognitionResponseInfo.content)) {
            return true;
        }
        return false;
    }

    public AudioRecognitionResponseInfo(Long l, Long l2, String str, String str2) {
        this(l, l2, str, str2, ByteString.EMPTY);
    }

    public AudioRecognitionResponseInfo(Long l, Long l2, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = l;
        this.server_message_id = l2;
        this.audio_text = str;
        this.content = str2;
    }
}
