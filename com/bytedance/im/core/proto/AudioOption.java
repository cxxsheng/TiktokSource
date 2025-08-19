package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AudioOption extends Message<AudioOption, Builder> {
    public static final ProtoAdapter<AudioOption> ADAPTER = new ProtoAdapter_AudioOption();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 100)
    public final List<String> urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String vid;

    public static final class ProtoAdapter_AudioOption extends ProtoAdapter<AudioOption> {
        public ProtoAdapter_AudioOption() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioOption.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AudioOption redact(AudioOption audioOption) {
            Builder builderNewBuilder = audioOption.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AudioOption audioOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, audioOption.vid) + protoAdapter.asRepeated().encodedSizeWithTag(100, audioOption.urls) + audioOption.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AudioOption decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 100) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.urls.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.vid(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AudioOption audioOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, audioOption.vid);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 100, audioOption.urls);
            protoWriter.writeBytes(audioOption.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AudioOption, Builder> {
        public List<String> urls = Internal.newMutableList();
        public String vid;

        @Override // com.squareup.wire.Message.Builder
        public AudioOption build() {
            return new AudioOption(this.vid, this.urls, buildUnknownFields());
        }

        public Builder vid(String str) {
            this.vid = str;
            return this;
        }

        public Builder urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.urls = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vid = this.vid;
        builder.urls = Internal.copyOf("urls", this.urls);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.vid;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.urls.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.vid != null) {
            sb.append(", vid=");
            sb.append(this.vid);
        }
        if (!this.urls.isEmpty()) {
            sb.append(", urls=");
            sb.append(this.urls);
        }
        sb.replace(0, 2, "AudioOption{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioOption)) {
            return false;
        }
        AudioOption audioOption = (AudioOption) obj;
        if (unknownFields().equals(audioOption.unknownFields()) && Internal.equals(this.vid, audioOption.vid) && this.urls.equals(audioOption.urls)) {
            return true;
        }
        return false;
    }

    public AudioOption(String str, List<String> list) {
        this(str, list, ByteString.EMPTY);
    }

    public AudioOption(String str, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vid = str;
        this.urls = Internal.immutableCopyOf("urls", list);
    }
}
