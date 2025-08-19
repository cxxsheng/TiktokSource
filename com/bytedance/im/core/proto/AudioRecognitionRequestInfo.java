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
public final class AudioRecognitionRequestInfo extends Message<AudioRecognitionRequestInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AudioOption#ADAPTER", label = WireField.Label.REQUIRED, tag = 5)
    public final AudioOption audio_option;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 6)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long uid;
    public static final ProtoAdapter<AudioRecognitionRequestInfo> ADAPTER = new ProtoAdapter_AudioRecognitionRequestInfo();
    public static final Long DEFAULT_UID = 0L;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;

    public static final class ProtoAdapter_AudioRecognitionRequestInfo extends ProtoAdapter<AudioRecognitionRequestInfo> {
        public ProtoAdapter_AudioRecognitionRequestInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioRecognitionRequestInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionRequestInfo redact(AudioRecognitionRequestInfo audioRecognitionRequestInfo) {
            Builder builderNewBuilder = audioRecognitionRequestInfo.newBuilder();
            builderNewBuilder.audio_option = AudioOption.ADAPTER.redact(builderNewBuilder.audio_option);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AudioRecognitionRequestInfo audioRecognitionRequestInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, audioRecognitionRequestInfo.content);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, audioRecognitionRequestInfo.uid) + protoAdapter.encodedSizeWithTag(3, audioRecognitionRequestInfo.server_message_id) + AudioOption.ADAPTER.encodedSizeWithTag(5, audioRecognitionRequestInfo.audio_option) + protoAdapter.encodedSizeWithTag(6, audioRecognitionRequestInfo.conv_short_id) + audioRecognitionRequestInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AudioRecognitionRequestInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 5) {
                                    if (iNextTag != 6) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.audio_option(AudioOption.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.uid(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.content(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AudioRecognitionRequestInfo audioRecognitionRequestInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, audioRecognitionRequestInfo.content);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, audioRecognitionRequestInfo.uid);
            protoAdapter.encodeWithTag(protoWriter, 3, audioRecognitionRequestInfo.server_message_id);
            AudioOption.ADAPTER.encodeWithTag(protoWriter, 5, audioRecognitionRequestInfo.audio_option);
            protoAdapter.encodeWithTag(protoWriter, 6, audioRecognitionRequestInfo.conv_short_id);
            protoWriter.writeBytes(audioRecognitionRequestInfo.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((unknownFields().hashCode() * 37) + this.content.hashCode()) * 37) + this.uid.hashCode()) * 37) + this.server_message_id.hashCode()) * 37) + this.audio_option.hashCode()) * 37) + this.conv_short_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.uid = this.uid;
        builder.server_message_id = this.server_message_id;
        builder.audio_option = this.audio_option;
        builder.conv_short_id = this.conv_short_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<AudioRecognitionRequestInfo, Builder> {
        public AudioOption audio_option;
        public String content;
        public Long conv_short_id;
        public Long server_message_id;
        public Long uid;

        @Override // com.squareup.wire.Message.Builder
        public AudioRecognitionRequestInfo build() {
            String str = this.content;
            if (str != null && this.uid != null && this.server_message_id != null && this.audio_option != null && this.conv_short_id != null) {
                return new AudioRecognitionRequestInfo(this.content, this.uid, this.server_message_id, this.audio_option, this.conv_short_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, MiPushMessage.KEY_CONTENT, this.uid, "uid", this.server_message_id, "server_message_id", this.audio_option, "audio_option", this.conv_short_id, "conv_short_id");
        }

        public Builder audio_option(AudioOption audioOption) {
            this.audio_option = audioOption;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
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

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", server_message_id=");
        sb.append(this.server_message_id);
        sb.append(", audio_option=");
        sb.append(this.audio_option);
        sb.append(", conv_short_id=");
        sb.append(this.conv_short_id);
        sb.replace(0, 2, "AudioRecognitionRequestInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioRecognitionRequestInfo)) {
            return false;
        }
        AudioRecognitionRequestInfo audioRecognitionRequestInfo = (AudioRecognitionRequestInfo) obj;
        if (unknownFields().equals(audioRecognitionRequestInfo.unknownFields()) && this.content.equals(audioRecognitionRequestInfo.content) && this.uid.equals(audioRecognitionRequestInfo.uid) && this.server_message_id.equals(audioRecognitionRequestInfo.server_message_id) && this.audio_option.equals(audioRecognitionRequestInfo.audio_option) && this.conv_short_id.equals(audioRecognitionRequestInfo.conv_short_id)) {
            return true;
        }
        return false;
    }

    public AudioRecognitionRequestInfo(String str, Long l, Long l2, AudioOption audioOption, Long l3) {
        this(str, l, l2, audioOption, l3, ByteString.EMPTY);
    }

    public AudioRecognitionRequestInfo(String str, Long l, Long l2, AudioOption audioOption, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
        this.uid = l;
        this.server_message_id = l2;
        this.audio_option = audioOption;
        this.conv_short_id = l3;
    }
}
