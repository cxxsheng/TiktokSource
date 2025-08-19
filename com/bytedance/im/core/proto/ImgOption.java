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
public final class ImgOption extends Message<ImgOption, Builder> {
    public static final ProtoAdapter<ImgOption> ADAPTER = new ProtoAdapter_ImgOption();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String format;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> params;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tplv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 100)
    public final List<String> urls;

    public static final class ProtoAdapter_ImgOption extends ProtoAdapter<ImgOption> {
        public ProtoAdapter_ImgOption() {
            super(FieldEncoding.LENGTH_DELIMITED, ImgOption.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ImgOption redact(ImgOption imgOption) {
            Builder builderNewBuilder = imgOption.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImgOption imgOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, imgOption.tplv) + protoAdapter.asRepeated().encodedSizeWithTag(2, imgOption.params) + protoAdapter.encodedSizeWithTag(3, imgOption.format) + protoAdapter.asRepeated().encodedSizeWithTag(100, imgOption.urls) + imgOption.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImgOption decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 100) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.urls.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.format(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.params.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.tplv(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImgOption imgOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imgOption.tplv);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, imgOption.params);
            protoAdapter.encodeWithTag(protoWriter, 3, imgOption.format);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 100, imgOption.urls);
            protoWriter.writeBytes(imgOption.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ImgOption, Builder> {
        public String format;
        public String tplv;
        public List<String> params = Internal.newMutableList();
        public List<String> urls = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ImgOption build() {
            return new ImgOption(this.tplv, this.params, this.format, this.urls, buildUnknownFields());
        }

        public Builder format(String str) {
            this.format = str;
            return this;
        }

        public Builder tplv(String str) {
            this.tplv = str;
            return this;
        }

        public Builder params(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.params = list;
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
            String str = this.tplv;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode4 = (((iHashCode2 + iHashCode) * 37) + this.params.hashCode()) * 37;
            String str2 = this.format;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int iHashCode5 = ((iHashCode4 + iHashCode3) * 37) + this.urls.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tplv = this.tplv;
        builder.params = Internal.copyOf("params", this.params);
        builder.format = this.format;
        builder.urls = Internal.copyOf("urls", this.urls);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.tplv != null) {
            sb.append(", tplv=");
            sb.append(this.tplv);
        }
        if (!this.params.isEmpty()) {
            sb.append(", params=");
            sb.append(this.params);
        }
        if (this.format != null) {
            sb.append(", format=");
            sb.append(this.format);
        }
        if (!this.urls.isEmpty()) {
            sb.append(", urls=");
            sb.append(this.urls);
        }
        sb.replace(0, 2, "ImgOption{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImgOption)) {
            return false;
        }
        ImgOption imgOption = (ImgOption) obj;
        if (unknownFields().equals(imgOption.unknownFields()) && Internal.equals(this.tplv, imgOption.tplv) && this.params.equals(imgOption.params) && Internal.equals(this.format, imgOption.format) && this.urls.equals(imgOption.urls)) {
            return true;
        }
        return false;
    }

    public ImgOption(String str, List<String> list, String str2, List<String> list2) {
        this(str, list, str2, list2, ByteString.EMPTY);
    }

    public ImgOption(String str, List<String> list, String str2, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tplv = str;
        this.params = Internal.immutableCopyOf("params", list);
        this.format = str2;
        this.urls = Internal.immutableCopyOf("urls", list2);
    }
}
