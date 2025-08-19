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
public final class GetMediaUrlsResponseBody extends Message<GetMediaUrlsResponseBody, Builder> {
    public static final ProtoAdapter<GetMediaUrlsResponseBody> ADAPTER = new ProtoAdapter_GetMediaUrlsResponseBody();
    public static final Integer DEFAULT_MEDIA_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AudioOption#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<AudioOption> audio_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> encrypted_urls;

    @WireField(adapter = "com.bytedance.im.core.proto.FileOption#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<FileOption> file_options;

    @WireField(adapter = "com.bytedance.im.core.proto.ImgOption#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ImgOption> img_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer media_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String uri;

    @WireField(adapter = "com.bytedance.im.core.proto.VideoOption#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<VideoOption> video_options;

    public static final class ProtoAdapter_GetMediaUrlsResponseBody extends ProtoAdapter<GetMediaUrlsResponseBody> {
        public ProtoAdapter_GetMediaUrlsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMediaUrlsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMediaUrlsResponseBody redact(GetMediaUrlsResponseBody getMediaUrlsResponseBody) {
            Builder builderNewBuilder = getMediaUrlsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.img_options, ImgOption.ADAPTER);
            Internal.redactElements(builderNewBuilder.video_options, VideoOption.ADAPTER);
            Internal.redactElements(builderNewBuilder.audio_options, AudioOption.ADAPTER);
            Internal.redactElements(builderNewBuilder.file_options, FileOption.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMediaUrlsResponseBody getMediaUrlsResponseBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, getMediaUrlsResponseBody.uri) + ProtoAdapter.INT32.encodedSizeWithTag(2, getMediaUrlsResponseBody.media_type) + ImgOption.ADAPTER.asRepeated().encodedSizeWithTag(3, getMediaUrlsResponseBody.img_options) + VideoOption.ADAPTER.asRepeated().encodedSizeWithTag(4, getMediaUrlsResponseBody.video_options) + AudioOption.ADAPTER.asRepeated().encodedSizeWithTag(5, getMediaUrlsResponseBody.audio_options) + FileOption.ADAPTER.asRepeated().encodedSizeWithTag(6, getMediaUrlsResponseBody.file_options) + protoAdapter.asRepeated().encodedSizeWithTag(7, getMediaUrlsResponseBody.encrypted_urls) + getMediaUrlsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMediaUrlsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.media_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.img_options.add(ImgOption.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.video_options.add(VideoOption.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.audio_options.add(AudioOption.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.file_options.add(FileOption.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.encrypted_urls.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMediaUrlsResponseBody getMediaUrlsResponseBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, getMediaUrlsResponseBody.uri);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getMediaUrlsResponseBody.media_type);
            ImgOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getMediaUrlsResponseBody.img_options);
            VideoOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, getMediaUrlsResponseBody.video_options);
            AudioOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, getMediaUrlsResponseBody.audio_options);
            FileOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, getMediaUrlsResponseBody.file_options);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, getMediaUrlsResponseBody.encrypted_urls);
            protoWriter.writeBytes(getMediaUrlsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMediaUrlsResponseBody, Builder> {
        public Integer media_type;
        public String uri;
        public List<ImgOption> img_options = Internal.newMutableList();
        public List<VideoOption> video_options = Internal.newMutableList();
        public List<AudioOption> audio_options = Internal.newMutableList();
        public List<FileOption> file_options = Internal.newMutableList();
        public List<String> encrypted_urls = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMediaUrlsResponseBody build() {
            return new GetMediaUrlsResponseBody(this.uri, this.media_type, this.img_options, this.video_options, this.audio_options, this.file_options, this.encrypted_urls, buildUnknownFields());
        }

        public Builder media_type(Integer num) {
            this.media_type = num;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder audio_options(List<AudioOption> list) {
            Internal.checkElementsNotNull(list);
            this.audio_options = list;
            return this;
        }

        public Builder encrypted_urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.encrypted_urls = list;
            return this;
        }

        public Builder file_options(List<FileOption> list) {
            Internal.checkElementsNotNull(list);
            this.file_options = list;
            return this;
        }

        public Builder img_options(List<ImgOption> list) {
            Internal.checkElementsNotNull(list);
            this.img_options = list;
            return this;
        }

        public Builder video_options(List<VideoOption> list) {
            Internal.checkElementsNotNull(list);
            this.video_options = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.uri;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num = this.media_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            }
            int iHashCode4 = ((((((((((i2 + iHashCode3) * 37) + this.img_options.hashCode()) * 37) + this.video_options.hashCode()) * 37) + this.audio_options.hashCode()) * 37) + this.file_options.hashCode()) * 37) + this.encrypted_urls.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.media_type = this.media_type;
        builder.img_options = Internal.copyOf("img_options", this.img_options);
        builder.video_options = Internal.copyOf("video_options", this.video_options);
        builder.audio_options = Internal.copyOf("audio_options", this.audio_options);
        builder.file_options = Internal.copyOf("file_options", this.file_options);
        builder.encrypted_urls = Internal.copyOf("encrypted_urls", this.encrypted_urls);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        if (this.media_type != null) {
            sb.append(", media_type=");
            sb.append(this.media_type);
        }
        if (!this.img_options.isEmpty()) {
            sb.append(", img_options=");
            sb.append(this.img_options);
        }
        if (!this.video_options.isEmpty()) {
            sb.append(", video_options=");
            sb.append(this.video_options);
        }
        if (!this.audio_options.isEmpty()) {
            sb.append(", audio_options=");
            sb.append(this.audio_options);
        }
        if (!this.file_options.isEmpty()) {
            sb.append(", file_options=");
            sb.append(this.file_options);
        }
        if (!this.encrypted_urls.isEmpty()) {
            sb.append(", encrypted_urls=");
            sb.append(this.encrypted_urls);
        }
        sb.replace(0, 2, "GetMediaUrlsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMediaUrlsResponseBody)) {
            return false;
        }
        GetMediaUrlsResponseBody getMediaUrlsResponseBody = (GetMediaUrlsResponseBody) obj;
        if (unknownFields().equals(getMediaUrlsResponseBody.unknownFields()) && Internal.equals(this.uri, getMediaUrlsResponseBody.uri) && Internal.equals(this.media_type, getMediaUrlsResponseBody.media_type) && this.img_options.equals(getMediaUrlsResponseBody.img_options) && this.video_options.equals(getMediaUrlsResponseBody.video_options) && this.audio_options.equals(getMediaUrlsResponseBody.audio_options) && this.file_options.equals(getMediaUrlsResponseBody.file_options) && this.encrypted_urls.equals(getMediaUrlsResponseBody.encrypted_urls)) {
            return true;
        }
        return false;
    }

    public GetMediaUrlsResponseBody(String str, Integer num, List<ImgOption> list, List<VideoOption> list2, List<AudioOption> list3, List<FileOption> list4, List<String> list5) {
        this(str, num, list, list2, list3, list4, list5, ByteString.EMPTY);
    }

    public GetMediaUrlsResponseBody(String str, Integer num, List<ImgOption> list, List<VideoOption> list2, List<AudioOption> list3, List<FileOption> list4, List<String> list5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = str;
        this.media_type = num;
        this.img_options = Internal.immutableCopyOf("img_options", list);
        this.video_options = Internal.immutableCopyOf("video_options", list2);
        this.audio_options = Internal.immutableCopyOf("audio_options", list3);
        this.file_options = Internal.immutableCopyOf("file_options", list4);
        this.encrypted_urls = Internal.immutableCopyOf("encrypted_urls", list5);
    }
}
