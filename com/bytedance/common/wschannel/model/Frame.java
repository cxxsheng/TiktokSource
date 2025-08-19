package com.bytedance.common.wschannel.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class Frame extends Message<Frame, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.article.wschannel.model.Frame$ExtendedEntry#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<ExtendedEntry> headers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long logid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String logidnew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer method;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String msgId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 8)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String payload_encoding;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String payload_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String serverTiming;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public final Integer service;
    public static final ProtoAdapter<Frame> ADAPTER = new ProtoAdapter_Frame();
    public static final Long DEFAULT_SEQID = 0L;
    public static final Long DEFAULT_LOGID = 0L;
    public static final Integer DEFAULT_SERVICE = 0;
    public static final Integer DEFAULT_METHOD = 0;
    public static final ByteString DEFAULT_PAYLOAD = ByteString.EMPTY;

    public static final class ExtendedEntry extends Message<ExtendedEntry, Builder> {
        public static final ProtoAdapter<ExtendedEntry> ADAPTER = new ProtoAdapter_ExtendedEntry();
        public static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
        public final String key;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
        public final String value;

        public static final class ProtoAdapter_ExtendedEntry extends ProtoAdapter<ExtendedEntry> {
            public ProtoAdapter_ExtendedEntry() {
                super(FieldEncoding.LENGTH_DELIMITED, ExtendedEntry.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public ExtendedEntry redact(ExtendedEntry extendedEntry) {
                Builder builderNewBuilder = extendedEntry.newBuilder();
                builderNewBuilder.clearUnknownFields();
                return builderNewBuilder.build();
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(ExtendedEntry extendedEntry) {
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                return protoAdapter.encodedSizeWithTag(1, extendedEntry.key) + protoAdapter.encodedSizeWithTag(2, extendedEntry.value) + extendedEntry.unknownFields().size();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            public ExtendedEntry decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long jBeginMessage = protoReader.beginMessage();
                while (true) {
                    int iNextTag = protoReader.nextTag();
                    if (iNextTag != -1) {
                        if (iNextTag != 1) {
                            if (iNextTag != 2) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.value(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.key(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(jBeginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter protoWriter, ExtendedEntry extendedEntry) {
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                protoAdapter.encodeWithTag(protoWriter, 1, extendedEntry.key);
                protoAdapter.encodeWithTag(protoWriter, 2, extendedEntry.value);
                protoWriter.writeBytes(extendedEntry.unknownFields());
            }
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.key = this.key;
            builder.value = this.value;
            builder.addUnknownFields(unknownFields());
            return builder;
        }

        public static final class Builder extends Message.Builder<ExtendedEntry, Builder> {
            public String key;
            public String value;

            @Override // com.squareup.wire.Message.Builder
            public ExtendedEntry build() {
                String str = this.key;
                if (str != null && this.value != null) {
                    return new ExtendedEntry(this.key, this.value, buildUnknownFields());
                }
                throw Internal.missingRequiredFields(str, "key", this.value, "value");
            }

            public Builder key(String str) {
                this.key = str;
                return this;
            }

            public Builder value(String str) {
                this.value = str;
                return this;
            }
        }

        public int hashCode() {
            int iHashCode;
            int i = this.hashCode;
            if (i == 0) {
                int iHashCode2 = unknownFields().hashCode() * 37;
                String str = this.key;
                int iHashCode3 = 0;
                if (str != null) {
                    iHashCode = str.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i2 = (iHashCode2 + iHashCode) * 37;
                String str2 = this.value;
                if (str2 != null) {
                    iHashCode3 = str2.hashCode();
                }
                int i3 = i2 + iHashCode3;
                this.hashCode = i3;
                return i3;
            }
            return i;
        }

        @Override // com.squareup.wire.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.key != null) {
                sb.append(", key=");
                sb.append(this.key);
            }
            if (this.value != null) {
                sb.append(", value=");
                sb.append(this.value);
            }
            sb.replace(0, 2, "ExtendedEntry{");
            sb.append('}');
            return sb.toString();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ExtendedEntry)) {
                return false;
            }
            ExtendedEntry extendedEntry = (ExtendedEntry) obj;
            if (Internal.equals(unknownFields(), extendedEntry.unknownFields()) && Internal.equals(this.key, extendedEntry.key) && Internal.equals(this.value, extendedEntry.value)) {
                return true;
            }
            return false;
        }

        public ExtendedEntry(String str, String str2) {
            this(str, str2, ByteString.EMPTY);
        }

        public ExtendedEntry(String str, String str2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.key = str;
            this.value = str2;
        }
    }

    public static final class ProtoAdapter_Frame extends ProtoAdapter<Frame> {
        public ProtoAdapter_Frame() {
            super(FieldEncoding.LENGTH_DELIMITED, Frame.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Frame redact(Frame frame) {
            Builder builderNewBuilder = frame.newBuilder();
            Internal.redactElements(builderNewBuilder.headers, ExtendedEntry.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Frame decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.seqid(ProtoAdapter.UINT64.decode(protoReader));
                            break;
                        case 2:
                            builder.logid(ProtoAdapter.UINT64.decode(protoReader));
                            break;
                        case 3:
                            builder.service(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.method(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.headers.add(ExtendedEntry.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.payload_encoding(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.payload_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.payload(ProtoAdapter.BYTES.decode(protoReader));
                            break;
                        case 9:
                            builder.logidnew(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.serverTiming(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.msgId(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(Frame frame) {
            int iEncodedSizeWithTag;
            int iEncodedSizeWithTag2;
            int iEncodedSizeWithTag3;
            int iEncodedSizeWithTag4;
            int iEncodedSizeWithTag5;
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.UINT64;
            int iEncodedSizeWithTag6 = protoAdapter.encodedSizeWithTag(1, frame.seqid) + protoAdapter.encodedSizeWithTag(2, frame.logid);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag7 = iEncodedSizeWithTag6 + protoAdapter2.encodedSizeWithTag(3, frame.service) + protoAdapter2.encodedSizeWithTag(4, frame.method) + ExtendedEntry.ADAPTER.asRepeated().encodedSizeWithTag(5, frame.headers);
            String str = frame.payload_encoding;
            int iEncodedSizeWithTag8 = 0;
            if (str != null) {
                iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(6, str);
            } else {
                iEncodedSizeWithTag = 0;
            }
            int i = iEncodedSizeWithTag7 + iEncodedSizeWithTag;
            String str2 = frame.payload_type;
            if (str2 != null) {
                iEncodedSizeWithTag2 = ProtoAdapter.STRING.encodedSizeWithTag(7, str2);
            } else {
                iEncodedSizeWithTag2 = 0;
            }
            int i2 = i + iEncodedSizeWithTag2;
            ByteString byteString = frame.payload;
            if (byteString != null) {
                iEncodedSizeWithTag3 = ProtoAdapter.BYTES.encodedSizeWithTag(8, byteString);
            } else {
                iEncodedSizeWithTag3 = 0;
            }
            int i3 = i2 + iEncodedSizeWithTag3;
            String str3 = frame.logidnew;
            if (str3 != null) {
                iEncodedSizeWithTag4 = ProtoAdapter.STRING.encodedSizeWithTag(9, str3);
            } else {
                iEncodedSizeWithTag4 = 0;
            }
            int i4 = i3 + iEncodedSizeWithTag4;
            String str4 = frame.serverTiming;
            if (str4 != null) {
                iEncodedSizeWithTag5 = ProtoAdapter.STRING.encodedSizeWithTag(10, str4);
            } else {
                iEncodedSizeWithTag5 = 0;
            }
            int i5 = i4 + iEncodedSizeWithTag5;
            String str5 = frame.msgId;
            if (str5 != null) {
                iEncodedSizeWithTag8 = ProtoAdapter.STRING.encodedSizeWithTag(11, str5);
            }
            return i5 + iEncodedSizeWithTag8 + frame.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Frame frame) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.UINT64;
            protoAdapter.encodeWithTag(protoWriter, 1, frame.seqid);
            protoAdapter.encodeWithTag(protoWriter, 2, frame.logid);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, frame.service);
            protoAdapter2.encodeWithTag(protoWriter, 4, frame.method);
            if (frame.headers != null) {
                ExtendedEntry.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, frame.headers);
            }
            String str = frame.payload_encoding;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str);
            }
            String str2 = frame.payload_type;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, str2);
            }
            ByteString byteString = frame.payload;
            if (byteString != null) {
                ProtoAdapter.BYTES.encodeWithTag(protoWriter, 8, byteString);
            }
            String str3 = frame.logidnew;
            if (str3 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, str3);
            }
            String str4 = frame.serverTiming;
            if (str4 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, str4);
            }
            String str5 = frame.msgId;
            if (str5 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, str5);
            }
            protoWriter.writeBytes(frame.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.seqid = this.seqid;
        builder.logid = this.logid;
        builder.service = this.service;
        builder.method = this.method;
        builder.headers = Internal.copyOf("headers", this.headers);
        builder.payload_encoding = this.payload_encoding;
        builder.payload_type = this.payload_type;
        builder.payload = this.payload;
        builder.logidnew = this.logidnew;
        builder.serverTiming = this.serverTiming;
        builder.msgId = this.msgId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<Frame, Builder> {
        public List<ExtendedEntry> headers = Internal.newMutableList();
        public Long logid;
        public String logidnew;
        public Integer method;
        public String msgId;
        public ByteString payload;
        public String payload_encoding;
        public String payload_type;
        public Long seqid;
        public String serverTiming;
        public Integer service;

        @Override // com.squareup.wire.Message.Builder
        public Frame build() {
            Long l = this.seqid;
            if (l != null && this.logid != null && this.service != null && this.method != null) {
                return new Frame(this.seqid, this.logid, this.service, this.method, this.headers, this.payload_encoding, this.payload_type, this.payload, this.logidnew, this.serverTiming, this.msgId, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "seqid", this.logid, "logid", this.service, "service", this.method, "method");
        }

        public Builder logid(Long l) {
            this.logid = l;
            return this;
        }

        public Builder logidnew(String str) {
            this.logidnew = str;
            return this;
        }

        public Builder method(Integer num) {
            this.method = num;
            return this;
        }

        public Builder msgId(String str) {
            this.msgId = str;
            return this;
        }

        public Builder payload(ByteString byteString) {
            this.payload = byteString;
            return this;
        }

        public Builder payload_encoding(String str) {
            this.payload_encoding = str;
            return this;
        }

        public Builder payload_type(String str) {
            this.payload_type = str;
            return this;
        }

        public Builder seqid(Long l) {
            this.seqid = l;
            return this;
        }

        public Builder serverTiming(String str) {
            this.serverTiming = str;
            return this;
        }

        public Builder service(Integer num) {
            this.service = num;
            return this;
        }

        public Builder headers(List<ExtendedEntry> list) {
            Internal.checkElementsNotNull(list);
            this.headers = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode11 = unknownFields().hashCode() * 37;
            Long l = this.seqid;
            int iHashCode12 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode11 + iHashCode) * 37;
            Long l2 = this.logid;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.service;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num2 = this.method;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            List<ExtendedEntry> list = this.headers;
            if (list != null) {
                iHashCode5 = list.hashCode();
            } else {
                iHashCode5 = 1;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str = this.payload_encoding;
            if (str != null) {
                iHashCode6 = str.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str2 = this.payload_type;
            if (str2 != null) {
                iHashCode7 = str2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            ByteString byteString = this.payload;
            if (byteString != null) {
                iHashCode8 = byteString.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str3 = this.logidnew;
            if (str3 != null) {
                iHashCode9 = str3.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            String str4 = this.serverTiming;
            if (str4 != null) {
                iHashCode10 = str4.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            String str5 = this.msgId;
            if (str5 != null) {
                iHashCode12 = str5.hashCode();
            }
            int i12 = i11 + iHashCode12;
            this.hashCode = i12;
            return i12;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.seqid != null) {
            sb.append(", seqid=");
            sb.append(this.seqid);
        }
        if (this.logid != null) {
            sb.append(", logid=");
            sb.append(this.logid);
        }
        if (this.service != null) {
            sb.append(", service=");
            sb.append(this.service);
        }
        if (this.method != null) {
            sb.append(", method=");
            sb.append(this.method);
        }
        if (this.headers != null) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.payload_encoding != null) {
            sb.append(", payload_encoding=");
            sb.append(this.payload_encoding);
        }
        if (this.payload_type != null) {
            sb.append(", payload_type=");
            sb.append(this.payload_type);
        }
        if (this.payload != null) {
            sb.append(", payload=");
            sb.append(this.payload);
        }
        if (this.logidnew != null) {
            sb.append(", logidnew=");
            sb.append(this.logidnew);
        }
        if (this.serverTiming != null) {
            sb.append(", serverTiming=");
            sb.append(this.serverTiming);
        }
        if (this.msgId != null) {
            sb.append(", msgId=");
            sb.append(this.msgId);
        }
        sb.replace(0, 2, "Frame{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Frame)) {
            return false;
        }
        Frame frame = (Frame) obj;
        if (Internal.equals(unknownFields(), frame.unknownFields()) && Internal.equals(this.seqid, frame.seqid) && Internal.equals(this.logid, frame.logid) && Internal.equals(this.service, frame.service) && Internal.equals(this.method, frame.method) && Internal.equals(this.headers, frame.headers) && Internal.equals(this.payload_encoding, frame.payload_encoding) && Internal.equals(this.payload_type, frame.payload_type) && Internal.equals(this.payload, frame.payload) && Internal.equals(this.logidnew, frame.logidnew) && Internal.equals(this.serverTiming, frame.serverTiming) && Internal.equals(this.msgId, frame.msgId)) {
            return true;
        }
        return false;
    }

    public Frame(Long l, Long l2, Integer num, Integer num2, List<ExtendedEntry> list, String str, String str2, ByteString byteString, String str3, String str4, String str5) {
        this(l, l2, num, num2, list, str, str2, byteString, str3, str4, str5, ByteString.EMPTY);
    }

    public Frame(Long l, Long l2, Integer num, Integer num2, List<ExtendedEntry> list, String str, String str2, ByteString byteString, String str3, String str4, String str5, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.seqid = l;
        this.logid = l2;
        this.service = num;
        this.method = num2;
        this.headers = Internal.immutableCopyOf("headers", list);
        this.payload_encoding = str;
        this.payload_type = str2;
        this.payload = byteString;
        this.logidnew = str3;
        this.serverTiming = str4;
        this.msgId = str5;
    }
}
