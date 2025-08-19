package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetMediaUrlsRequestBody extends Message<GetMediaUrlsRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AudioOption#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<AudioOption> audio_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean encrypted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String encrypted_uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.FileOption#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<FileOption> file_options;

    @WireField(adapter = "com.bytedance.im.core.proto.ImgOption#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<ImgOption> img_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer media_type;

    @WireField(adapter = "com.bytedance.im.core.proto.ReadURLFrom#ADAPTER", tag = 10)
    public final ReadURLFrom read_url_from;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer source_appid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String uri;

    @WireField(adapter = "com.bytedance.im.core.proto.VideoOption#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<VideoOption> video_options;
    public static final ProtoAdapter<GetMediaUrlsRequestBody> ADAPTER = new ProtoAdapter_GetMediaUrlsRequestBody();
    public static final Integer DEFAULT_SOURCE_APPID = 0;
    public static final Integer DEFAULT_MEDIA_TYPE = 0;
    public static final Boolean DEFAULT_ENCRYPTED = Boolean.FALSE;
    public static final ReadURLFrom DEFAULT_READ_URL_FROM = ReadURLFrom.URL_VSDK;

    public static final class ProtoAdapter_GetMediaUrlsRequestBody extends ProtoAdapter<GetMediaUrlsRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetMediaUrlsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMediaUrlsRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMediaUrlsRequestBody redact(GetMediaUrlsRequestBody getMediaUrlsRequestBody) {
            Builder builderNewBuilder = getMediaUrlsRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.img_options, ImgOption.ADAPTER);
            Internal.redactElements(builderNewBuilder.video_options, VideoOption.ADAPTER);
            Internal.redactElements(builderNewBuilder.audio_options, AudioOption.ADAPTER);
            Internal.redactElements(builderNewBuilder.file_options, FileOption.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMediaUrlsRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.source_appid(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.media_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.encrypted(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.img_options.add(ImgOption.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.video_options.add(VideoOption.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.audio_options.add(AudioOption.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.file_options.add(FileOption.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.encrypted_uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            try {
                                builder.read_url_from(ReadURLFrom.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get101", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 11:
                            builder.ext.putAll(this.ext.decode(protoReader));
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
        public int encodedSize(GetMediaUrlsRequestBody getMediaUrlsRequestBody) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getMediaUrlsRequestBody.source_appid);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, getMediaUrlsRequestBody.uri) + protoAdapter.encodedSizeWithTag(3, getMediaUrlsRequestBody.media_type) + ProtoAdapter.BOOL.encodedSizeWithTag(4, getMediaUrlsRequestBody.encrypted) + ImgOption.ADAPTER.asRepeated().encodedSizeWithTag(5, getMediaUrlsRequestBody.img_options) + VideoOption.ADAPTER.asRepeated().encodedSizeWithTag(6, getMediaUrlsRequestBody.video_options) + AudioOption.ADAPTER.asRepeated().encodedSizeWithTag(7, getMediaUrlsRequestBody.audio_options) + FileOption.ADAPTER.asRepeated().encodedSizeWithTag(8, getMediaUrlsRequestBody.file_options) + protoAdapter2.encodedSizeWithTag(9, getMediaUrlsRequestBody.encrypted_uri) + ReadURLFrom.ADAPTER.encodedSizeWithTag(10, getMediaUrlsRequestBody.read_url_from) + this.ext.encodedSizeWithTag(11, getMediaUrlsRequestBody.ext) + getMediaUrlsRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMediaUrlsRequestBody getMediaUrlsRequestBody) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, getMediaUrlsRequestBody.source_appid);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, getMediaUrlsRequestBody.uri);
            protoAdapter.encodeWithTag(protoWriter, 3, getMediaUrlsRequestBody.media_type);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, getMediaUrlsRequestBody.encrypted);
            ImgOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, getMediaUrlsRequestBody.img_options);
            VideoOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, getMediaUrlsRequestBody.video_options);
            AudioOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, getMediaUrlsRequestBody.audio_options);
            FileOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, getMediaUrlsRequestBody.file_options);
            protoAdapter2.encodeWithTag(protoWriter, 9, getMediaUrlsRequestBody.encrypted_uri);
            ReadURLFrom.ADAPTER.encodeWithTag(protoWriter, 10, getMediaUrlsRequestBody.read_url_from);
            this.ext.encodeWithTag(protoWriter, 11, getMediaUrlsRequestBody.ext);
            protoWriter.writeBytes(getMediaUrlsRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMediaUrlsRequestBody, Builder> {
        public Boolean encrypted;
        public String encrypted_uri;
        public Integer media_type;
        public ReadURLFrom read_url_from;
        public Integer source_appid;
        public String uri;
        public List<ImgOption> img_options = Internal.newMutableList();
        public List<VideoOption> video_options = Internal.newMutableList();
        public List<AudioOption> audio_options = Internal.newMutableList();
        public List<FileOption> file_options = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public GetMediaUrlsRequestBody build() {
            return new GetMediaUrlsRequestBody(this.source_appid, this.uri, this.media_type, this.encrypted, this.img_options, this.video_options, this.audio_options, this.file_options, this.encrypted_uri, this.read_url_from, this.ext, buildUnknownFields());
        }

        public Builder encrypted(Boolean bool) {
            this.encrypted = bool;
            return this;
        }

        public Builder encrypted_uri(String str) {
            this.encrypted_uri = str;
            return this;
        }

        public Builder media_type(Integer num) {
            this.media_type = num;
            return this;
        }

        public Builder read_url_from(ReadURLFrom readURLFrom) {
            this.read_url_from = readURLFrom;
            return this;
        }

        public Builder source_appid(Integer num) {
            this.source_appid = num;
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

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.source_appid = this.source_appid;
        builder.uri = this.uri;
        builder.media_type = this.media_type;
        builder.encrypted = this.encrypted;
        builder.img_options = Internal.copyOf("img_options", this.img_options);
        builder.video_options = Internal.copyOf("video_options", this.video_options);
        builder.audio_options = Internal.copyOf("audio_options", this.audio_options);
        builder.file_options = Internal.copyOf("file_options", this.file_options);
        builder.encrypted_uri = this.encrypted_uri;
        builder.read_url_from = this.read_url_from;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Integer num = this.source_appid;
            int iHashCode7 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            String str = this.uri;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.media_type;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Boolean bool = this.encrypted;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode8 = (((((((((i4 + iHashCode4) * 37) + this.img_options.hashCode()) * 37) + this.video_options.hashCode()) * 37) + this.audio_options.hashCode()) * 37) + this.file_options.hashCode()) * 37;
            String str2 = this.encrypted_uri;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (iHashCode8 + iHashCode5) * 37;
            ReadURLFrom readURLFrom = this.read_url_from;
            if (readURLFrom != null) {
                iHashCode7 = readURLFrom.hashCode();
            }
            int iHashCode9 = ((i5 + iHashCode7) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.source_appid != null) {
            sb.append(", source_appid=");
            sb.append(this.source_appid);
        }
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        if (this.media_type != null) {
            sb.append(", media_type=");
            sb.append(this.media_type);
        }
        if (this.encrypted != null) {
            sb.append(", encrypted=");
            sb.append(this.encrypted);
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
        if (this.encrypted_uri != null) {
            sb.append(", encrypted_uri=");
            sb.append(this.encrypted_uri);
        }
        if (this.read_url_from != null) {
            sb.append(", read_url_from=");
            sb.append(this.read_url_from);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "GetMediaUrlsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMediaUrlsRequestBody)) {
            return false;
        }
        GetMediaUrlsRequestBody getMediaUrlsRequestBody = (GetMediaUrlsRequestBody) obj;
        if (unknownFields().equals(getMediaUrlsRequestBody.unknownFields()) && Internal.equals(this.source_appid, getMediaUrlsRequestBody.source_appid) && Internal.equals(this.uri, getMediaUrlsRequestBody.uri) && Internal.equals(this.media_type, getMediaUrlsRequestBody.media_type) && Internal.equals(this.encrypted, getMediaUrlsRequestBody.encrypted) && this.img_options.equals(getMediaUrlsRequestBody.img_options) && this.video_options.equals(getMediaUrlsRequestBody.video_options) && this.audio_options.equals(getMediaUrlsRequestBody.audio_options) && this.file_options.equals(getMediaUrlsRequestBody.file_options) && Internal.equals(this.encrypted_uri, getMediaUrlsRequestBody.encrypted_uri) && Internal.equals(this.read_url_from, getMediaUrlsRequestBody.read_url_from) && this.ext.equals(getMediaUrlsRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public GetMediaUrlsRequestBody(Integer num, String str, Integer num2, Boolean bool, List<ImgOption> list, List<VideoOption> list2, List<AudioOption> list3, List<FileOption> list4, String str2, ReadURLFrom readURLFrom, Map<String, String> map) {
        this(num, str, num2, bool, list, list2, list3, list4, str2, readURLFrom, map, ByteString.EMPTY);
    }

    public GetMediaUrlsRequestBody(Integer num, String str, Integer num2, Boolean bool, List<ImgOption> list, List<VideoOption> list2, List<AudioOption> list3, List<FileOption> list4, String str2, ReadURLFrom readURLFrom, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.source_appid = num;
        this.uri = str;
        this.media_type = num2;
        this.encrypted = bool;
        this.img_options = Internal.immutableCopyOf("img_options", list);
        this.video_options = Internal.immutableCopyOf("video_options", list2);
        this.audio_options = Internal.immutableCopyOf("audio_options", list3);
        this.file_options = Internal.immutableCopyOf("file_options", list4);
        this.encrypted_uri = str2;
        this.read_url_from = readURLFrom;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
