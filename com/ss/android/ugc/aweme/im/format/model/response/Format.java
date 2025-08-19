package com.ss.android.ugc.aweme.im.format.model.response;

import X.C2394841IiF;
import X.C2396031IkA;
import X.C2396081IkF;
import X.C2396161IkN;
import X.C2396171IkO;
import X.InterfaceC2394761Ii7;
import X.InterfaceC2394771Ii8;
import X.InterfaceC2394811IiC;
import X.InterfaceC2394821IiD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UnknownFieldSet;
import com.ss.android.ugc.aweme.im.format.model.response.Format;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes50.dex */
public final class Format {
    public static final Descriptors.Descriptor LIZ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZIZ;
    public static final Descriptors.Descriptor LIZJ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZLLL;
    public static final Descriptors.Descriptor LJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJFF;
    public static final Descriptors.Descriptor LJI;
    public static final GeneratedMessageV3.FieldAccessorTable LJII;
    public static Descriptors.FileDescriptor LJIIIIZZ;

    public static final class PBResponse extends GeneratedMessageV3 implements InterfaceC2394771Ii8 {
        public static final PBResponse DEFAULT_INSTANCE = new PBResponse();
        public static final Parser<PBResponse> PARSER = new AbstractParser<PBResponse>() { // from class: X.1Ijr
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Format.PBResponse(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public ByteString body_;
        public Header header_;
        public byte memoizedIsInitialized;

        public static final class Header extends GeneratedMessageV3 implements InterfaceC2394761Ii7 {
            public static final Header DEFAULT_INSTANCE = new Header();
            public static final Parser<Header> PARSER = new AbstractParser<Header>() { // from class: X.1Ik8
                @Override // com.google.protobuf.Parser
                public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Format.PBResponse.Header(codedInputStream, extensionRegistryLite);
                }
            };
            public static final long serialVersionUID = 0;
            public volatile Object alert_;
            public volatile Object extra_;
            public byte memoizedIsInitialized;
            public volatile Object message_;
            public long now_;
            public volatile Object prompts_;
            public long statusCode_;

            public static Header getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Format.LJI;
            }

            public static Parser<Header> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            public Header getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // X.InterfaceC2394761Ii7
            public long getNow() {
                return this.now_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Parser<Header> getParserForType() {
                return PARSER;
            }

            @Override // X.InterfaceC2394761Ii7
            public long getStatusCode() {
                return this.statusCode_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static Header parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Header) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Header parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Header) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static C2396171IkO newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LJII;
                fieldAccessorTable.ensureFieldAccessorsInitialized(Header.class, C2396171IkO.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == 1) {
                    return true;
                }
                if (b == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public Header() {
                this.memoizedIsInitialized = (byte) -1;
                this.message_ = "";
                this.prompts_ = "";
                this.alert_ = "";
                this.extra_ = "";
            }

            @Override // X.InterfaceC2394761Ii7
            public String getAlert() {
                Object obj = this.alert_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.alert_ = stringUtf8;
                return stringUtf8;
            }

            @Override // X.InterfaceC2394761Ii7
            public ByteString getAlertBytes() {
                Object obj = this.alert_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.alert_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // X.InterfaceC2394761Ii7
            public String getExtra() {
                Object obj = this.extra_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.extra_ = stringUtf8;
                return stringUtf8;
            }

            @Override // X.InterfaceC2394761Ii7
            public ByteString getExtraBytes() {
                Object obj = this.extra_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.extra_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // X.InterfaceC2394761Ii7
            public String getMessage() {
                Object obj = this.message_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.message_ = stringUtf8;
                return stringUtf8;
            }

            @Override // X.InterfaceC2394761Ii7
            public ByteString getMessageBytes() {
                Object obj = this.message_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.message_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // X.InterfaceC2394761Ii7
            public String getPrompts() {
                Object obj = this.prompts_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.prompts_ = stringUtf8;
                return stringUtf8;
            }

            @Override // X.InterfaceC2394761Ii7
            public ByteString getPromptsBytes() {
                Object obj = this.prompts_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.prompts_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public C2396171IkO toBuilder() {
                C2394841IiF c2394841IiF = null;
                if (this == DEFAULT_INSTANCE) {
                    return new C2396171IkO();
                }
                C2396171IkO c2396171IkO = new C2396171IkO();
                c2396171IkO.mergeFrom(this);
                return c2396171IkO;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public C2396171IkO newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                long j = this.statusCode_;
                int iComputeStringSize = 0;
                if (j != 0) {
                    iComputeStringSize = 0 + CodedOutputStream.computeInt64Size(1, j);
                }
                if (!getMessageBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.message_);
                }
                if (!getPromptsBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.prompts_);
                }
                if (!getAlertBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.alert_);
                }
                long j2 = this.now_;
                if (j2 != 0) {
                    iComputeStringSize += CodedOutputStream.computeInt64Size(5, j2);
                }
                if (!getExtraBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.extra_);
                }
                int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getStatusCode())) * 37) + 2) * 53) + getMessage().hashCode()) * 37) + 3) * 53) + getPrompts().hashCode()) * 37) + 4) * 53) + getAlert().hashCode()) * 37) + 5) * 53) + Internal.hashLong(getNow())) * 37) + 6) * 53) + getExtra().hashCode()) * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public Header(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static C2396171IkO newBuilder(Header header) {
                C2396171IkO builder = DEFAULT_INSTANCE.toBuilder();
                builder.mergeFrom(header);
                return builder;
            }

            public static Header parseDelimitedFrom(InputStream inputStream) {
                return (Header) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Header parseFrom(byte[] bArr) {
                return PARSER.parseFrom(bArr);
            }

            public static Header parseFrom(ByteString byteString) {
                return PARSER.parseFrom(byteString);
            }

            public static Header parseFrom(ByteBuffer byteBuffer) {
                return PARSER.parseFrom(byteBuffer);
            }

            public static Header parseFrom(InputStream inputStream) {
                return (Header) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Header)) {
                    return super.equals(obj);
                }
                Header header = (Header) obj;
                if (getStatusCode() == header.getStatusCode() && getMessage().equals(header.getMessage()) && getPrompts().equals(header.getPrompts()) && getAlert().equals(header.getAlert()) && getNow() == header.getNow() && getExtra().equals(header.getExtra()) && this.unknownFields.equals(header.unknownFields)) {
                    return true;
                }
                return false;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public C2396171IkO newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new C2396171IkO(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) {
                long j = this.statusCode_;
                if (j != 0) {
                    codedOutputStream.writeInt64(1, j);
                }
                if (!getMessageBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.message_);
                }
                if (!getPromptsBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 3, this.prompts_);
                }
                if (!getAlertBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 4, this.alert_);
                }
                long j2 = this.now_;
                if (j2 != 0) {
                    codedOutputStream.writeInt64(5, j2);
                }
                if (!getExtraBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 6, this.extra_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            public static Header parseFrom(CodedInputStream codedInputStream) {
                return (Header) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static Header parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Header) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public Header(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this();
                if (extensionRegistryLite != null) {
                    UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                    while (true) {
                        try {
                            try {
                                try {
                                    int tag = codedInputStream.readTag();
                                    if (tag == 0) {
                                        break;
                                    }
                                    if (tag != 8) {
                                        if (tag != 18) {
                                            if (tag != 26) {
                                                if (tag != 34) {
                                                    if (tag != 40) {
                                                        if (tag != 50) {
                                                            if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                                break;
                                                            }
                                                        } else {
                                                            this.extra_ = codedInputStream.readStringRequireUtf8();
                                                        }
                                                    } else {
                                                        this.now_ = codedInputStream.readInt64();
                                                    }
                                                } else {
                                                    this.alert_ = codedInputStream.readStringRequireUtf8();
                                                }
                                            } else {
                                                this.prompts_ = codedInputStream.readStringRequireUtf8();
                                            }
                                        } else {
                                            this.message_ = codedInputStream.readStringRequireUtf8();
                                        }
                                    } else {
                                        this.statusCode_ = codedInputStream.readInt64();
                                    }
                                } catch (InvalidProtocolBufferException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for22", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                    e.setUnfinishedMessage(this);
                                    throw e;
                                }
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.for.mo.res4.for22", "<i", "java/io/IOException", ProfileManager.VERSION);
                                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                                invalidProtocolBufferException.setUnfinishedMessage(this);
                                throw invalidProtocolBufferException;
                            }
                        } finally {
                            this.unknownFields = builderNewBuilder.build();
                            makeExtensionsImmutable();
                        }
                    }
                    return;
                }
                throw null;
            }

            public static Header parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static Header parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Header parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }
        }

        public static PBResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Format.LJ;
        }

        public static Parser<PBResponse> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394771Ii8
        public ByteString getBody() {
            return this.body_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public PBResponse getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<PBResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static PBResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static PBResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static C2396161IkN newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394771Ii8
        public InterfaceC2394761Ii7 getHeaderOrBuilder() {
            return getHeader();
        }

        @Override // X.InterfaceC2394771Ii8
        public boolean hasHeader() {
            if (this.header_ != null) {
                return true;
            }
            return false;
        }

        public PBResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.body_ = ByteString.EMPTY;
        }

        @Override // X.InterfaceC2394771Ii8
        public Header getHeader() {
            Header header = this.header_;
            if (header == null) {
                return Header.getDefaultInstance();
            }
            return header;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LJFF;
            fieldAccessorTable.ensureFieldAccessorsInitialized(PBResponse.class, C2396161IkN.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396161IkN toBuilder() {
            C2394841IiF c2394841IiF = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396161IkN();
            }
            C2396161IkN c2396161IkN = new C2396161IkN();
            c2396161IkN.mergeFrom(this);
            return c2396161IkN;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            if (this.header_ != null) {
                iComputeBytesSize = 0 + CodedOutputStream.computeMessageSize(1, getHeader());
            }
            if (!this.body_.isEmpty()) {
                iComputeBytesSize += CodedOutputStream.computeBytesSize(2, this.body_);
            }
            int serializedSize = iComputeBytesSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasHeader()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getHeader().hashCode();
            }
            int iHashCode2 = (((((iHashCode * 37) + 2) * 53) + getBody().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396161IkN newBuilderForType() {
            return newBuilder();
        }

        public static C2396161IkN newBuilder(PBResponse pBResponse) {
            C2396161IkN builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(pBResponse);
            return builder;
        }

        public static PBResponse parseDelimitedFrom(InputStream inputStream) {
            return (PBResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static PBResponse parseFrom(CodedInputStream codedInputStream) {
            return (PBResponse) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public PBResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static PBResponse parseFrom(InputStream inputStream) {
            return (PBResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.header_ != null) {
                codedOutputStream.writeMessage(1, getHeader());
            }
            if (!this.body_.isEmpty()) {
                codedOutputStream.writeBytes(2, this.body_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static PBResponse parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static PBResponse parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            boolean z;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PBResponse)) {
                return super.equals(obj);
            }
            PBResponse pBResponse = (PBResponse) obj;
            if (hasHeader() == pBResponse.hasHeader()) {
                z = true;
            } else {
                z = false;
            }
            if (hasHeader()) {
                if (!z || !getHeader().equals(pBResponse.getHeader())) {
                    return false;
                }
            } else if (!z) {
                return false;
            }
            if (getBody().equals(pBResponse.getBody()) && this.unknownFields.equals(pBResponse.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396161IkN newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396161IkN(builderParent);
        }

        public static PBResponse parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static PBResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PBResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public PBResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396171IkO builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (tag != 18) {
                                    if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                        break;
                                    }
                                } else {
                                    this.body_ = codedInputStream.readBytes();
                                }
                            } else {
                                Header header = this.header_;
                                if (header != null) {
                                    builder = header.toBuilder();
                                } else {
                                    builder = null;
                                }
                                Header header2 = (Header) codedInputStream.readMessage(Header.parser(), extensionRegistryLite);
                                this.header_ = header2;
                                if (builder != null) {
                                    builder.mergeFrom(header2);
                                    this.header_ = builder.buildPartial();
                                }
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for27", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.for.mo.res4.for27", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static PBResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PBResponse) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static PBResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PBResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PBResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class StreamAudioV1PartResponse extends GeneratedMessageV3 implements InterfaceC2394811IiC {
        public static final StreamAudioV1PartResponse DEFAULT_INSTANCE = new StreamAudioV1PartResponse();
        public static final Parser<StreamAudioV1PartResponse> PARSER = new AbstractParser<StreamAudioV1PartResponse>() { // from class: X.1Ijs
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Format.StreamAudioV1PartResponse(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public Data data_;
        public byte memoizedIsInitialized;

        public static final class Data extends GeneratedMessageV3 implements InterfaceC2394821IiD {
            public static final Data DEFAULT_INSTANCE = new Data();
            public static final Parser<Data> PARSER = new AbstractParser<Data>() { // from class: X.1Ik9
                @Override // com.google.protobuf.Parser
                public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Format.StreamAudioV1PartResponse.Data(codedInputStream, extensionRegistryLite);
                }
            };
            public static final long serialVersionUID = 0;
            public int audioDataPartSize_;
            public ByteString audioData_;
            public int bits_;
            public int channels_;
            public boolean done_;
            public int errCode_;
            public volatile Object format_;
            public int id_;
            public byte memoizedIsInitialized;
            public int rate_;
            public volatile Object streamId_;

            public static Data getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Format.LIZJ;
            }

            public static Parser<Data> parser() {
                return PARSER;
            }

            @Override // X.InterfaceC2394821IiD
            public ByteString getAudioData() {
                return this.audioData_;
            }

            @Override // X.InterfaceC2394821IiD
            public int getAudioDataPartSize() {
                return this.audioDataPartSize_;
            }

            @Override // X.InterfaceC2394821IiD
            public int getBits() {
                return this.bits_;
            }

            @Override // X.InterfaceC2394821IiD
            public int getChannels() {
                return this.channels_;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            public Data getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // X.InterfaceC2394821IiD
            public boolean getDone() {
                return this.done_;
            }

            @Override // X.InterfaceC2394821IiD
            public int getErrCodeValue() {
                return this.errCode_;
            }

            @Override // X.InterfaceC2394821IiD
            public int getId() {
                return this.id_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Parser<Data> getParserForType() {
                return PARSER;
            }

            @Override // X.InterfaceC2394821IiD
            public int getRate() {
                return this.rate_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static Data parseFrom(ByteBuffer byteBuffer) {
                return PARSER.parseFrom(byteBuffer);
            }

            public static Data parseFrom(ByteString byteString) {
                return PARSER.parseFrom(byteString);
            }

            public static C2396031IkA newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            @Override // X.InterfaceC2394821IiD
            public ErrorCode getErrCode() {
                ErrorCode errorCodeValueOf = ErrorCode.valueOf(this.errCode_);
                if (errorCodeValueOf == null) {
                    return ErrorCode.UNRECOGNIZED;
                }
                return errorCodeValueOf;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LIZLLL;
                fieldAccessorTable.ensureFieldAccessorsInitialized(Data.class, C2396031IkA.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == 1) {
                    return true;
                }
                if (b == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public Data() {
                this.memoizedIsInitialized = (byte) -1;
                this.format_ = "";
                this.streamId_ = "";
                this.audioData_ = ByteString.EMPTY;
            }

            @Override // X.InterfaceC2394821IiD
            public String getFormat() {
                Object obj = this.format_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.format_ = stringUtf8;
                return stringUtf8;
            }

            @Override // X.InterfaceC2394821IiD
            public ByteString getFormatBytes() {
                Object obj = this.format_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.format_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // X.InterfaceC2394821IiD
            public String getStreamId() {
                Object obj = this.streamId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.streamId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // X.InterfaceC2394821IiD
            public ByteString getStreamIdBytes() {
                Object obj = this.streamId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.streamId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public C2396031IkA toBuilder() {
                C2394841IiF c2394841IiF = null;
                if (this == DEFAULT_INSTANCE) {
                    return new C2396031IkA();
                }
                C2396031IkA c2396031IkA = new C2396031IkA();
                c2396031IkA.mergeFrom(this);
                return c2396031IkA;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public C2396031IkA newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = this.id_;
                int iComputeBytesSize = 0;
                if (i2 != 0) {
                    iComputeBytesSize = 0 + CodedOutputStream.computeInt32Size(1, i2);
                }
                if (!getFormatBytes().isEmpty()) {
                    iComputeBytesSize += GeneratedMessageV3.computeStringSize(2, this.format_);
                }
                int i3 = this.rate_;
                if (i3 != 0) {
                    iComputeBytesSize += CodedOutputStream.computeInt32Size(3, i3);
                }
                int i4 = this.bits_;
                if (i4 != 0) {
                    iComputeBytesSize += CodedOutputStream.computeInt32Size(4, i4);
                }
                int i5 = this.channels_;
                if (i5 != 0) {
                    iComputeBytesSize += CodedOutputStream.computeInt32Size(5, i5);
                }
                int i6 = this.audioDataPartSize_;
                if (i6 != 0) {
                    iComputeBytesSize += CodedOutputStream.computeInt32Size(6, i6);
                }
                boolean z = this.done_;
                if (z) {
                    iComputeBytesSize += CodedOutputStream.computeBoolSize(7, z);
                }
                if (!getStreamIdBytes().isEmpty()) {
                    iComputeBytesSize += GeneratedMessageV3.computeStringSize(8, this.streamId_);
                }
                if (this.errCode_ != ErrorCode.Success.getNumber()) {
                    iComputeBytesSize += CodedOutputStream.computeEnumSize(9, this.errCode_);
                }
                if (!this.audioData_.isEmpty()) {
                    iComputeBytesSize += CodedOutputStream.computeBytesSize(10, this.audioData_);
                }
                int serializedSize = iComputeBytesSize + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId()) * 37) + 2) * 53) + getFormat().hashCode()) * 37) + 3) * 53) + getRate()) * 37) + 4) * 53) + getBits()) * 37) + 5) * 53) + getChannels()) * 37) + 6) * 53) + getAudioDataPartSize()) * 37) + 7) * 53) + Internal.hashBoolean(getDone())) * 37) + 8) * 53) + getStreamId().hashCode()) * 37) + 9) * 53) + this.errCode_) * 37) + 10) * 53) + getAudioData().hashCode()) * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public Data(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static C2396031IkA newBuilder(Data data) {
                C2396031IkA builder = DEFAULT_INSTANCE.toBuilder();
                builder.mergeFrom(data);
                return builder;
            }

            public static Data parseDelimitedFrom(InputStream inputStream) {
                return (Data) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public C2396031IkA newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new C2396031IkA(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) {
                int i = this.id_;
                if (i != 0) {
                    codedOutputStream.writeInt32(1, i);
                }
                if (!getFormatBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.format_);
                }
                int i2 = this.rate_;
                if (i2 != 0) {
                    codedOutputStream.writeInt32(3, i2);
                }
                int i3 = this.bits_;
                if (i3 != 0) {
                    codedOutputStream.writeInt32(4, i3);
                }
                int i4 = this.channels_;
                if (i4 != 0) {
                    codedOutputStream.writeInt32(5, i4);
                }
                int i5 = this.audioDataPartSize_;
                if (i5 != 0) {
                    codedOutputStream.writeInt32(6, i5);
                }
                boolean z = this.done_;
                if (z) {
                    codedOutputStream.writeBool(7, z);
                }
                if (!getStreamIdBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 8, this.streamId_);
                }
                if (this.errCode_ != ErrorCode.Success.getNumber()) {
                    codedOutputStream.writeEnum(9, this.errCode_);
                }
                if (!this.audioData_.isEmpty()) {
                    codedOutputStream.writeBytes(10, this.audioData_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return super.equals(obj);
                }
                Data data = (Data) obj;
                if (getId() == data.getId() && getFormat().equals(data.getFormat()) && getRate() == data.getRate() && getBits() == data.getBits() && getChannels() == data.getChannels() && getAudioDataPartSize() == data.getAudioDataPartSize() && getDone() == data.getDone() && getStreamId().equals(data.getStreamId()) && this.errCode_ == data.errCode_ && getAudioData().equals(data.getAudioData()) && this.unknownFields.equals(data.unknownFields)) {
                    return true;
                }
                return false;
            }

            public static Data parseFrom(CodedInputStream codedInputStream) {
                return (Data) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static Data parseFrom(InputStream inputStream) {
                return (Data) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Data parseFrom(byte[] bArr) {
                return PARSER.parseFrom(bArr);
            }

            public static Data parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Data) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Data parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Data) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Data parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Data) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static Data parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static Data parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public Data(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this();
                if (extensionRegistryLite != null) {
                    UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                    while (true) {
                        try {
                            try {
                                try {
                                    int tag = codedInputStream.readTag();
                                    switch (tag) {
                                        case 0:
                                            break;
                                        case 8:
                                            this.id_ = codedInputStream.readInt32();
                                        case 18:
                                            this.format_ = codedInputStream.readStringRequireUtf8();
                                        case 24:
                                            this.rate_ = codedInputStream.readInt32();
                                        case 32:
                                            this.bits_ = codedInputStream.readInt32();
                                        case 40:
                                            this.channels_ = codedInputStream.readInt32();
                                        case 48:
                                            this.audioDataPartSize_ = codedInputStream.readInt32();
                                        case 56:
                                            this.done_ = codedInputStream.readBool();
                                        case 66:
                                            this.streamId_ = codedInputStream.readStringRequireUtf8();
                                        case 72:
                                            this.errCode_ = codedInputStream.readEnum();
                                        case 82:
                                            this.audioData_ = codedInputStream.readBytes();
                                        default:
                                            if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                break;
                                            }
                                    }
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for20", "<i", "java/io/IOException", ProfileManager.VERSION);
                                    InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e);
                                    invalidProtocolBufferException.setUnfinishedMessage(this);
                                    throw invalidProtocolBufferException;
                                }
                            } catch (InvalidProtocolBufferException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.for.mo.res4.for20", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e2.setUnfinishedMessage(this);
                                throw e2;
                            }
                        } finally {
                            this.unknownFields = builderNewBuilder.build();
                            makeExtensionsImmutable();
                        }
                    }
                    return;
                }
                throw null;
            }

            public static Data parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }
        }

        public static StreamAudioV1PartResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Format.LIZ;
        }

        public static Parser<StreamAudioV1PartResponse> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public StreamAudioV1PartResponse getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<StreamAudioV1PartResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static StreamAudioV1PartResponse parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static StreamAudioV1PartResponse parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static C2396081IkF newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394811IiC
        public InterfaceC2394821IiD getDataOrBuilder() {
            return getData();
        }

        @Override // X.InterfaceC2394811IiC
        public boolean hasData() {
            if (this.data_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394811IiC
        public Data getData() {
            Data data = this.data_;
            if (data == null) {
                return Data.getDefaultInstance();
            }
            return data;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Format.LIZIZ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(StreamAudioV1PartResponse.class, C2396081IkF.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public StreamAudioV1PartResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (this.data_ != null) {
                iComputeMessageSize = 0 + CodedOutputStream.computeMessageSize(1, getData());
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396081IkF toBuilder() {
            C2394841IiF c2394841IiF = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396081IkF();
            }
            C2396081IkF c2396081IkF = new C2396081IkF();
            c2396081IkF.mergeFrom(this);
            return c2396081IkF;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasData()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getData().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396081IkF newBuilderForType() {
            return newBuilder();
        }

        public StreamAudioV1PartResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396081IkF newBuilder(StreamAudioV1PartResponse streamAudioV1PartResponse) {
            C2396081IkF builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(streamAudioV1PartResponse);
            return builder;
        }

        public static StreamAudioV1PartResponse parseDelimitedFrom(InputStream inputStream) {
            return (StreamAudioV1PartResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.data_ != null) {
                codedOutputStream.writeMessage(1, getData());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            boolean z;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StreamAudioV1PartResponse)) {
                return super.equals(obj);
            }
            StreamAudioV1PartResponse streamAudioV1PartResponse = (StreamAudioV1PartResponse) obj;
            if (hasData() == streamAudioV1PartResponse.hasData()) {
                z = true;
            } else {
                z = false;
            }
            if (hasData()) {
                if (!z || !getData().equals(streamAudioV1PartResponse.getData())) {
                    return false;
                }
            } else if (!z) {
                return false;
            }
            if (this.unknownFields.equals(streamAudioV1PartResponse.unknownFields)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396081IkF newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396081IkF(builderParent);
        }

        public static StreamAudioV1PartResponse parseFrom(InputStream inputStream) {
            return (StreamAudioV1PartResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StreamAudioV1PartResponse parseFrom(CodedInputStream codedInputStream) {
            return (StreamAudioV1PartResponse) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StreamAudioV1PartResponse parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static StreamAudioV1PartResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (StreamAudioV1PartResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StreamAudioV1PartResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (StreamAudioV1PartResponse) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static StreamAudioV1PartResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (StreamAudioV1PartResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StreamAudioV1PartResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public StreamAudioV1PartResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            C2396031IkA builder;
            this();
            if (extensionRegistryLite != null) {
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                while (true) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag == 0) {
                                    break;
                                }
                                if (tag != 10) {
                                    if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                        break;
                                    }
                                } else {
                                    Data data = this.data_;
                                    if (data != null) {
                                        builder = data.toBuilder();
                                    } else {
                                        builder = null;
                                    }
                                    Data data2 = (Data) codedInputStream.readMessage(Data.parser(), extensionRegistryLite);
                                    this.data_ = data2;
                                    if (builder != null) {
                                        builder.mergeFrom(data2);
                                        this.data_ = builder.buildPartial();
                                    }
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.res4.for19", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.for.mo.res4.for19", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                    }
                }
                return;
            }
            throw null;
        }

        public static StreamAudioV1PartResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StreamAudioV1PartResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public enum ErrorCode implements ProtocolMessageEnum {
        Success(0),
        Interrupted(1),
        InternalError(2),
        InvalidParam(3),
        UNRECOGNIZED(-1);

        public final int value;
        public static final Internal.EnumLiteMap<ErrorCode> internalValueMap = new Internal.EnumLiteMap<ErrorCode>() { // from class: X.1IiL
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public final Internal.EnumLite findValueByNumber(int i) {
                return Format.ErrorCode.forNumber(i);
            }
        };
        public static final ErrorCode[] VALUES = values();

        public static Internal.EnumLiteMap<ErrorCode> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Format.LJIIIIZZ.getEnumTypes().get(0);
        }

        @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return getDescriptor().getValues().get(ordinal());
        }

        public static ErrorCode valueOf(int i) {
            return forNumber(i);
        }

        public static ErrorCode forNumber(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return null;
                        }
                        return InvalidParam;
                    }
                    return InternalError;
                }
                return Interrupted;
            }
            return Success;
        }

        public static ErrorCode valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        ErrorCode(int i) {
            this.value = i;
        }
    }

    static {
        Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\fformat.proto\"\u008e\u0002\n\u0019StreamAudioV1PartResponse\u0012-\n\u0004data\u0018\u0001 \u0001(\u000b2\u001f.StreamAudioV1PartResponse.Data\u001aÁ\u0001\n\u0004Data\u0012\n\n\u0002id\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006format\u0018\u0002 \u0001(\t\u0012\f\n\u0004rate\u0018\u0003 \u0001(\u0005\u0012\f\n\u0004bits\u0018\u0004 \u0001(\u0005\u0012\u0010\n\bchannels\u0018\u0005 \u0001(\u0005\u0012\u001c\n\u0014audio_data_part_size\u0018\u0006 \u0001(\u0005\u0012\f\n\u0004done\u0018\u0007 \u0001(\b\u0012\u0011\n\tstream_id\u0018\b \u0001(\t\u0012\u001c\n\berr_code\u0018\t \u0001(\u000e2\n.ErrorCode\u0012\u0012\n\naudio_data\u0018\n \u0001(\f\"ª\u0001\n\nPBResponse\u0012\"\n\u0006header\u0018\u0001 \u0001(\u000b2\u0012.PBResponse.Header\u0012\f\n\u0004body\u0018\u0002 \u0001(\f\u001aj\n\u0006Header\u0012\u0013\n\u000bstatus_code\u0018\u0001 \u0001(\u0003\u0012\u000f\n\u0007message\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007prompts\u0018\u0003 \u0001(\t\u0012\r\n\u0005alert\u0018\u0004 \u0001(\t\u0012\u000b\n\u0003now\u0018\u0005 \u0001(\u0003\u0012\r\n\u0005extra\u0018\u0006 \u0001(\t*N\n\tErrorCode\u0012\u000b\n\u0007Success\u0010\u0000\u0012\u000f\n\u000bInterrupted\u0010\u0001\u0012\u0011\n\rInternalError\u0010\u0002\u0012\u0010\n\fInvalidParam\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0], new Descriptors.FileDescriptor.InternalDescriptorAssigner() { // from class: X.1IiF
            @Override // com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner
            public final ExtensionRegistry assignDescriptors(Descriptors.FileDescriptor fileDescriptor) {
                Format.LJIIIIZZ = fileDescriptor;
                return null;
            }
        });
        Descriptors.Descriptor descriptor = LJIIIIZZ.getMessageTypes().get(0);
        LIZ = descriptor;
        LIZIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor, new String[]{"Data"});
        Descriptors.Descriptor descriptor2 = descriptor.getNestedTypes().get(0);
        LIZJ = descriptor2;
        LIZLLL = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Id", "Format", "Rate", "Bits", "Channels", "AudioDataPartSize", "Done", "StreamId", "ErrCode", "AudioData"});
        Descriptors.Descriptor descriptor3 = LJIIIIZZ.getMessageTypes().get(1);
        LJ = descriptor3;
        LJFF = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Header", "Body"});
        Descriptors.Descriptor descriptor4 = descriptor3.getNestedTypes().get(0);
        LJI = descriptor4;
        LJII = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"StatusCode", "Message", "Prompts", "Alert", "Now", "Extra"});
    }
}
