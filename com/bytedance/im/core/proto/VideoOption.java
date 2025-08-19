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
public final class VideoOption extends Message<VideoOption, Builder> {
    public static final ProtoAdapter<VideoOption> ADAPTER = new ProtoAdapter_VideoOption();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cover_uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 101)
    public final List<String> cover_urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 100)
    public final List<String> urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String vid;

    public static final class ProtoAdapter_VideoOption extends ProtoAdapter<VideoOption> {
        public ProtoAdapter_VideoOption() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoOption.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public VideoOption redact(VideoOption videoOption) {
            Builder builderNewBuilder = videoOption.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoOption videoOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, videoOption.vid) + protoAdapter.encodedSizeWithTag(2, videoOption.cover_uri) + protoAdapter.asRepeated().encodedSizeWithTag(100, videoOption.urls) + protoAdapter.asRepeated().encodedSizeWithTag(101, videoOption.cover_urls) + videoOption.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoOption decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 100) {
                                if (iNextTag != 101) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.cover_urls.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.urls.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.cover_uri(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, VideoOption videoOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, videoOption.vid);
            protoAdapter.encodeWithTag(protoWriter, 2, videoOption.cover_uri);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 100, videoOption.urls);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 101, videoOption.cover_urls);
            protoWriter.writeBytes(videoOption.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<VideoOption, Builder> {
        public String cover_uri;
        public String vid;
        public List<String> urls = Internal.newMutableList();
        public List<String> cover_urls = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public VideoOption build() {
            return new VideoOption(this.vid, this.cover_uri, this.urls, this.cover_urls, buildUnknownFields());
        }

        public Builder cover_uri(String str) {
            this.cover_uri = str;
            return this;
        }

        public Builder vid(String str) {
            this.vid = str;
            return this;
        }

        public Builder cover_urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.cover_urls = list;
            return this;
        }

        public Builder urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.urls = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.vid;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str2 = this.cover_uri;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int iHashCode4 = ((((i2 + iHashCode3) * 37) + this.urls.hashCode()) * 37) + this.cover_urls.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vid = this.vid;
        builder.cover_uri = this.cover_uri;
        builder.urls = Internal.copyOf("urls", this.urls);
        builder.cover_urls = Internal.copyOf("cover_urls", this.cover_urls);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.vid != null) {
            sb.append(", vid=");
            sb.append(this.vid);
        }
        if (this.cover_uri != null) {
            sb.append(", cover_uri=");
            sb.append(this.cover_uri);
        }
        if (!this.urls.isEmpty()) {
            sb.append(", urls=");
            sb.append(this.urls);
        }
        if (!this.cover_urls.isEmpty()) {
            sb.append(", cover_urls=");
            sb.append(this.cover_urls);
        }
        sb.replace(0, 2, "VideoOption{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoOption)) {
            return false;
        }
        VideoOption videoOption = (VideoOption) obj;
        if (unknownFields().equals(videoOption.unknownFields()) && Internal.equals(this.vid, videoOption.vid) && Internal.equals(this.cover_uri, videoOption.cover_uri) && this.urls.equals(videoOption.urls) && this.cover_urls.equals(videoOption.cover_urls)) {
            return true;
        }
        return false;
    }

    public VideoOption(String str, String str2, List<String> list, List<String> list2) {
        this(str, str2, list, list2, ByteString.EMPTY);
    }

    public VideoOption(String str, String str2, List<String> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vid = str;
        this.cover_uri = str2;
        this.urls = Internal.immutableCopyOf("urls", list);
        this.cover_urls = Internal.immutableCopyOf("cover_urls", list2);
    }
}
