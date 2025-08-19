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
public final class FileOption extends Message<FileOption, Builder> {
    public static final ProtoAdapter<FileOption> ADAPTER = new ProtoAdapter_FileOption();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 100)
    public final List<String> urls;

    public static final class ProtoAdapter_FileOption extends ProtoAdapter<FileOption> {
        public ProtoAdapter_FileOption() {
            super(FieldEncoding.LENGTH_DELIMITED, FileOption.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public FileOption redact(FileOption fileOption) {
            Builder builderNewBuilder = fileOption.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FileOption fileOption) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(100, fileOption.urls) + fileOption.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FileOption decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 100) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.urls.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FileOption fileOption) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 100, fileOption.urls);
            protoWriter.writeBytes(fileOption.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FileOption, Builder> {
        public List<String> urls = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FileOption build() {
            return new FileOption(this.urls, buildUnknownFields());
        }

        public Builder urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.urls = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.urls.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.urls = Internal.copyOf("urls", this.urls);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.urls.isEmpty()) {
            sb.append(", urls=");
            sb.append(this.urls);
        }
        sb.replace(0, 2, "FileOption{");
        sb.append('}');
        return sb.toString();
    }

    public FileOption(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FileOption)) {
            return false;
        }
        FileOption fileOption = (FileOption) obj;
        if (unknownFields().equals(fileOption.unknownFields()) && this.urls.equals(fileOption.urls)) {
            return true;
        }
        return false;
    }

    public FileOption(List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.urls = Internal.immutableCopyOf("urls", list);
    }
}
