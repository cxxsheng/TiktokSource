package com.bytedance.usergrowth.data.deviceinfo;

import X.C2394851IiG;
import X.C2396221IkT;
import X.C2396231IkU;
import X.C2396241IkV;
import X.C2396251IkW;
import X.C2396261IkX;
import X.C2396271IkY;
import X.C2396281IkZ;
import X.C2396291Ika;
import X.C2396301Ikb;
import X.C2396311Ikc;
import X.C2396321Ikd;
import X.C2396331Ike;
import X.C2396341Ikf;
import X.C2396351Ikg;
import X.C2396361Ikh;
import X.C2396371Iki;
import X.C2396381Ikj;
import X.C2396391Ikk;
import X.C2396401Ikl;
import X.C2396411Ikm;
import X.InterfaceC2394541Ihl;
import X.InterfaceC2394551Ihm;
import X.InterfaceC2394561Ihn;
import X.InterfaceC2394571Iho;
import X.InterfaceC2394581Ihp;
import X.InterfaceC2394591Ihq;
import X.InterfaceC2394601Ihr;
import X.InterfaceC2394611Ihs;
import X.InterfaceC2394621Iht;
import X.InterfaceC2394631Ihu;
import X.InterfaceC2394641Ihv;
import X.InterfaceC2394651Ihw;
import X.InterfaceC2394661Ihx;
import X.InterfaceC2394671Ihy;
import X.InterfaceC2394681Ihz;
import X.InterfaceC2394721Ii3;
import X.InterfaceC2394741Ii5;
import X.InterfaceC2394751Ii6;
import X.InterfaceC2394791IiA;
import X.InterfaceC2394881IiJ;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.DeviceInfo;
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
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes50.dex */
public final class DeviceInfo {
    public static final Descriptors.Descriptor LIZ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZIZ;
    public static final Descriptors.Descriptor LIZJ;
    public static final GeneratedMessageV3.FieldAccessorTable LIZLLL;
    public static final Descriptors.Descriptor LJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJFF;
    public static final Descriptors.Descriptor LJI;
    public static final GeneratedMessageV3.FieldAccessorTable LJII;
    public static final Descriptors.Descriptor LJIIIIZZ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIIZ;
    public static final Descriptors.Descriptor LJIIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIJJI;
    public static final Descriptors.Descriptor LJIIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJIILIIL;
    public static final Descriptors.Descriptor LJIILJJIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJIILL;
    public static final Descriptors.Descriptor LJIILLIIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJIIZILJ;
    public static final Descriptors.Descriptor LJIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIJI;
    public static final Descriptors.Descriptor LJIJJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJIJJLI;
    public static final Descriptors.Descriptor LJIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJJ;
    public static final Descriptors.Descriptor LJJI;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIFFI;
    public static final Descriptors.Descriptor LJJII;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIII;
    public static final Descriptors.Descriptor LJJIIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIIJZLJL;
    public static final Descriptors.Descriptor LJJIIZ;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIIZI;
    public static final Descriptors.Descriptor LJJIJ;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIJIIJI;
    public static final Descriptors.Descriptor LJJIJIIJIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIJIL;
    public static final Descriptors.Descriptor LJJIJL;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIJLIJ;
    public static final Descriptors.Descriptor LJJIL;
    public static final GeneratedMessageV3.FieldAccessorTable LJJIZ;
    public static Descriptors.FileDescriptor LJJJ;

    public static final class Acceleration extends GeneratedMessageV3 implements InterfaceC2394571Iho {
        public static final Acceleration DEFAULT_INSTANCE = new Acceleration();
        public static final Parser<Acceleration> PARSER = new AbstractParser<Acceleration>() { // from class: X.1Ijx
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.Acceleration(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public float x_;
        public float y_;
        public float z_;

        public static Acceleration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJIJL;
        }

        public static Parser<Acceleration> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Acceleration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Acceleration> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394571Iho
        public float getX() {
            return this.x_;
        }

        @Override // X.InterfaceC2394571Iho
        public float getY() {
            return this.y_;
        }

        @Override // X.InterfaceC2394571Iho
        public float getZ() {
            return this.z_;
        }

        public static C2396401Ikl newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIJLIJ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Acceleration.class, C2396401Ikl.class);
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

        public Acceleration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396401Ikl toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new C2396401Ikl();
            }
            C2396401Ikl c2396401Ikl = new C2396401Ikl();
            c2396401Ikl.mergeFrom(this);
            return c2396401Ikl;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            float f = this.x_;
            int iComputeFloatSize = 0;
            if (f != 0.0f) {
                iComputeFloatSize = 0 + CodedOutputStream.computeFloatSize(1, f);
            }
            float f2 = this.y_;
            if (f2 != 0.0f) {
                iComputeFloatSize += CodedOutputStream.computeFloatSize(2, f2);
            }
            float f3 = this.z_;
            if (f3 != 0.0f) {
                iComputeFloatSize += CodedOutputStream.computeFloatSize(3, f3);
            }
            this.memoizedSize = iComputeFloatSize;
            return iComputeFloatSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396401Ikl newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(getX())) * 37) + 2) * 53) + Float.floatToIntBits(getY())) * 37) + 3) * 53) + Float.floatToIntBits(getZ())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public Acceleration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396401Ikl newBuilder(Acceleration acceleration) {
            C2396401Ikl builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(acceleration);
            return builder;
        }

        public static Acceleration parseDelimitedFrom(InputStream inputStream) {
            return (Acceleration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            float f = this.x_;
            if (f != 0.0f) {
                codedOutputStream.writeFloat(1, f);
            }
            float f2 = this.y_;
            if (f2 != 0.0f) {
                codedOutputStream.writeFloat(2, f2);
            }
            float f3 = this.z_;
            if (f3 != 0.0f) {
                codedOutputStream.writeFloat(3, f3);
            }
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Acceleration)) {
                return super.equals(obj);
            }
            Acceleration acceleration = (Acceleration) obj;
            if (Float.floatToIntBits(getX()) == Float.floatToIntBits(acceleration.getX()) && Float.floatToIntBits(getY()) == Float.floatToIntBits(acceleration.getY()) && Float.floatToIntBits(getZ()) == Float.floatToIntBits(acceleration.getZ())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396401Ikl newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396401Ikl(builderParent);
        }

        public static Acceleration parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Acceleration parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static Acceleration parseFrom(InputStream inputStream) {
            return (Acceleration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Acceleration parseFrom(CodedInputStream codedInputStream) {
            return (Acceleration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Acceleration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Acceleration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Acceleration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Acceleration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Acceleration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Acceleration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Acceleration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public Acceleration(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 13) {
                                if (tag != 21) {
                                    if (tag != 29) {
                                        if (!codedInputStream.skipField(tag)) {
                                            break;
                                        }
                                    } else {
                                        this.z_ = codedInputStream.readFloat();
                                    }
                                } else {
                                    this.y_ = codedInputStream.readFloat();
                                }
                            } else {
                                this.x_ = codedInputStream.readFloat();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$Acceleration", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$Acceleration", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static Acceleration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class AppIconLocation extends GeneratedMessageV3 implements InterfaceC2394581Ihp {
        public static final AppIconLocation DEFAULT_INSTANCE = new AppIconLocation();
        public static final Parser<AppIconLocation> PARSER = new AbstractParser<AppIconLocation>() { // from class: X.1Ijy
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.AppIconLocation(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public long currentX_;
        public volatile Object iconLocation_;
        public volatile Object launcherName_;
        public byte memoizedIsInitialized;
        public volatile Object referrer_;
        public long width_;

        public static AppIconLocation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIILLIIL;
        }

        public static Parser<AppIconLocation> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394581Ihp
        public long getCurrentX() {
            return this.currentX_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public AppIconLocation getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<AppIconLocation> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394581Ihp
        public long getWidth() {
            return this.width_;
        }

        public static C2396321Ikd newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public AppIconLocation() {
            this.memoizedIsInitialized = (byte) -1;
            this.launcherName_ = "";
            this.iconLocation_ = "";
            this.referrer_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIIZILJ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(AppIconLocation.class, C2396321Ikd.class);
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

        @Override // X.InterfaceC2394581Ihp
        public String getIconLocation() {
            Object obj = this.iconLocation_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.iconLocation_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394581Ihp
        public ByteString getIconLocationBytes() {
            Object obj = this.iconLocation_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.iconLocation_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394581Ihp
        public String getLauncherName() {
            Object obj = this.launcherName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.launcherName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394581Ihp
        public ByteString getLauncherNameBytes() {
            Object obj = this.launcherName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.launcherName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394581Ihp
        public String getReferrer() {
            Object obj = this.referrer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.referrer_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394581Ihp
        public ByteString getReferrerBytes() {
            Object obj = this.referrer_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.referrer_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396321Ikd toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396321Ikd();
            }
            C2396321Ikd c2396321Ikd = new C2396321Ikd();
            c2396321Ikd.mergeFrom(this);
            return c2396321Ikd;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396321Ikd newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getLauncherNameBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.launcherName_);
            }
            if (!getIconLocationBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.iconLocation_);
            }
            long j = this.currentX_;
            if (j != 0) {
                iComputeStringSize += CodedOutputStream.computeInt64Size(3, j);
            }
            long j2 = this.width_;
            if (j2 != 0) {
                iComputeStringSize += CodedOutputStream.computeInt64Size(4, j2);
            }
            if (!getReferrerBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.referrer_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getLauncherName().hashCode()) * 37) + 2) * 53) + getIconLocation().hashCode()) * 37) + 3) * 53) + Internal.hashLong(getCurrentX())) * 37) + 4) * 53) + Internal.hashLong(getWidth())) * 37) + 5) * 53) + getReferrer().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static C2396321Ikd newBuilder(AppIconLocation appIconLocation) {
            C2396321Ikd builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(appIconLocation);
            return builder;
        }

        public static AppIconLocation parseDelimitedFrom(InputStream inputStream) {
            return (AppIconLocation) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AppIconLocation parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public AppIconLocation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static AppIconLocation parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static AppIconLocation parseFrom(InputStream inputStream) {
            return (AppIconLocation) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AppIconLocation parseFrom(CodedInputStream codedInputStream) {
            return (AppIconLocation) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AppIconLocation)) {
                return super.equals(obj);
            }
            AppIconLocation appIconLocation = (AppIconLocation) obj;
            if (getLauncherName().equals(appIconLocation.getLauncherName()) && getIconLocation().equals(appIconLocation.getIconLocation()) && getCurrentX() == appIconLocation.getCurrentX() && getWidth() == appIconLocation.getWidth() && getReferrer().equals(appIconLocation.getReferrer())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396321Ikd newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396321Ikd(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getLauncherNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.launcherName_);
            }
            if (!getIconLocationBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.iconLocation_);
            }
            long j = this.currentX_;
            if (j != 0) {
                codedOutputStream.writeInt64(3, j);
            }
            long j2 = this.width_;
            if (j2 != 0) {
                codedOutputStream.writeInt64(4, j2);
            }
            if (!getReferrerBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.referrer_);
            }
        }

        public static AppIconLocation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppIconLocation) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public AppIconLocation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (tag != 18) {
                                if (tag != 24) {
                                    if (tag != 32) {
                                        if (tag != 42) {
                                            if (!codedInputStream.skipField(tag)) {
                                                break;
                                            }
                                        } else {
                                            this.referrer_ = codedInputStream.readStringRequireUtf8();
                                        }
                                    } else {
                                        this.width_ = codedInputStream.readInt64();
                                    }
                                } else {
                                    this.currentX_ = codedInputStream.readInt64();
                                }
                            } else {
                                this.iconLocation_ = codedInputStream.readStringRequireUtf8();
                            }
                        } else {
                            this.launcherName_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$AppIconLocation", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$AppIconLocation", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static AppIconLocation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppIconLocation) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static AppIconLocation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppIconLocation) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AppIconLocation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AppIconLocation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class AppListNotUploadReason extends GeneratedMessageV3 implements InterfaceC2394621Iht {
        public static final AppListNotUploadReason DEFAULT_INSTANCE = new AppListNotUploadReason();
        public static final Parser<AppListNotUploadReason> PARSER = new AbstractParser<AppListNotUploadReason>() { // from class: X.1Ijz
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.AppListNotUploadReason(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public int noAppListForGmsInstalled_;
        public int noAppListForGpsInstalled_;
        public int noAppListForNoDiff_;

        public static AppListNotUploadReason getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJI;
        }

        public static Parser<AppListNotUploadReason> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public AppListNotUploadReason getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394621Iht
        public int getNoAppListForGmsInstalled() {
            return this.noAppListForGmsInstalled_;
        }

        @Override // X.InterfaceC2394621Iht
        public int getNoAppListForGpsInstalled() {
            return this.noAppListForGpsInstalled_;
        }

        @Override // X.InterfaceC2394621Iht
        public int getNoAppListForNoDiff() {
            return this.noAppListForNoDiff_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<AppListNotUploadReason> getParserForType() {
            return PARSER;
        }

        public static C2396371Iki newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIFFI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(AppListNotUploadReason.class, C2396371Iki.class);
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

        public AppListNotUploadReason() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396371Iki toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396371Iki();
            }
            C2396371Iki c2396371Iki = new C2396371Iki();
            c2396371Iki.mergeFrom(this);
            return c2396371Iki;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.noAppListForGmsInstalled_;
            int iComputeInt32Size = 0;
            if (i2 != 0) {
                iComputeInt32Size = 0 + CodedOutputStream.computeInt32Size(1, i2);
            }
            int i3 = this.noAppListForGpsInstalled_;
            if (i3 != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(2, i3);
            }
            int i4 = this.noAppListForNoDiff_;
            if (i4 != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(3, i4);
            }
            this.memoizedSize = iComputeInt32Size;
            return iComputeInt32Size;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getNoAppListForGmsInstalled()) * 37) + 2) * 53) + getNoAppListForGpsInstalled()) * 37) + 3) * 53) + getNoAppListForNoDiff()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396371Iki newBuilderForType() {
            return newBuilder();
        }

        public AppListNotUploadReason(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396371Iki newBuilder(AppListNotUploadReason appListNotUploadReason) {
            C2396371Iki builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(appListNotUploadReason);
            return builder;
        }

        public static AppListNotUploadReason parseDelimitedFrom(InputStream inputStream) {
            return (AppListNotUploadReason) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.noAppListForGmsInstalled_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.noAppListForGpsInstalled_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.noAppListForNoDiff_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AppListNotUploadReason)) {
                return super.equals(obj);
            }
            AppListNotUploadReason appListNotUploadReason = (AppListNotUploadReason) obj;
            if (getNoAppListForGmsInstalled() == appListNotUploadReason.getNoAppListForGmsInstalled() && getNoAppListForGpsInstalled() == appListNotUploadReason.getNoAppListForGpsInstalled() && getNoAppListForNoDiff() == appListNotUploadReason.getNoAppListForNoDiff()) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396371Iki newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396371Iki(builderParent);
        }

        public static AppListNotUploadReason parseFrom(CodedInputStream codedInputStream) {
            return (AppListNotUploadReason) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AppListNotUploadReason parseFrom(InputStream inputStream) {
            return (AppListNotUploadReason) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AppListNotUploadReason parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static AppListNotUploadReason parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static AppListNotUploadReason parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppListNotUploadReason) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AppListNotUploadReason parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppListNotUploadReason) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AppListNotUploadReason parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppListNotUploadReason) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static AppListNotUploadReason parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public AppListNotUploadReason(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 8) {
                                if (tag != 16) {
                                    if (tag != 24) {
                                        if (!codedInputStream.skipField(tag)) {
                                            break;
                                        }
                                    } else {
                                        this.noAppListForNoDiff_ = codedInputStream.readInt32();
                                    }
                                } else {
                                    this.noAppListForGpsInstalled_ = codedInputStream.readInt32();
                                }
                            } else {
                                this.noAppListForGmsInstalled_ = codedInputStream.readInt32();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$AppListNotUploadReason", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$AppListNotUploadReason", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static AppListNotUploadReason parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }
    }

    public static final class AppListUploadType extends GeneratedMessageV3 implements InterfaceC2394631Ihu {
        public static final AppListUploadType DEFAULT_INSTANCE = new AppListUploadType();
        public static final Parser<AppListUploadType> PARSER = new AbstractParser<AppListUploadType>() { // from class: X.1Ik0
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.AppListUploadType(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public int collectAppListType_;
        public byte memoizedIsInitialized;

        public static AppListUploadType getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJIIZ;
        }

        public static Parser<AppListUploadType> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394631Ihu
        public int getCollectAppListType() {
            return this.collectAppListType_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public AppListUploadType getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<AppListUploadType> getParserForType() {
            return PARSER;
        }

        public static C2396381Ikj newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIIZI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(AppListUploadType.class, C2396381Ikj.class);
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

        public AppListUploadType() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.collectAppListType_;
            int iComputeInt32Size = 0;
            if (i2 != 0) {
                iComputeInt32Size = 0 + CodedOutputStream.computeInt32Size(1, i2);
            }
            this.memoizedSize = iComputeInt32Size;
            return iComputeInt32Size;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396381Ikj toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396381Ikj();
            }
            C2396381Ikj c2396381Ikj = new C2396381Ikj();
            c2396381Ikj.mergeFrom(this);
            return c2396381Ikj;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getCollectAppListType()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396381Ikj newBuilderForType() {
            return newBuilder();
        }

        public AppListUploadType(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396381Ikj newBuilder(AppListUploadType appListUploadType) {
            C2396381Ikj builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(appListUploadType);
            return builder;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.collectAppListType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
        }

        public static AppListUploadType parseDelimitedFrom(InputStream inputStream) {
            return (AppListUploadType) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AppListUploadType)) {
                return super.equals(obj);
            }
            if (getCollectAppListType() == ((AppListUploadType) obj).getCollectAppListType()) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396381Ikj newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396381Ikj(builderParent);
        }

        public static AppListUploadType parseFrom(InputStream inputStream) {
            return (AppListUploadType) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AppListUploadType parseFrom(CodedInputStream codedInputStream) {
            return (AppListUploadType) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AppListUploadType parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static AppListUploadType parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static AppListUploadType parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppListUploadType) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AppListUploadType parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AppListUploadType parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AppListUploadType parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppListUploadType) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public AppListUploadType(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 8) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.collectAppListType_ = codedInputStream.readInt32();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$AppListUploadType", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$AppListUploadType", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static AppListUploadType parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppListUploadType) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class AppLocationInfo extends GeneratedMessageV3 implements InterfaceC2394591Ihq {
        public static final AppLocationInfo DEFAULT_INSTANCE = new AppLocationInfo();
        public static final Parser<AppLocationInfo> PARSER = new AbstractParser<AppLocationInfo>() { // from class: X.1Ijf
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.AppLocationInfo(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object info_;
        public byte memoizedIsInitialized;

        public static AppLocationInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJI;
        }

        public static Parser<AppLocationInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public AppLocationInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<AppLocationInfo> getParserForType() {
            return PARSER;
        }

        public static C2396231IkU newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public AppLocationInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.info_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJII;
            fieldAccessorTable.ensureFieldAccessorsInitialized(AppLocationInfo.class, C2396231IkU.class);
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

        @Override // X.InterfaceC2394591Ihq
        public String getInfo() {
            Object obj = this.info_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.info_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394591Ihq
        public ByteString getInfoBytes() {
            Object obj = this.info_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.info_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getInfoBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.info_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396231IkU toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396231IkU();
            }
            C2396231IkU c2396231IkU = new C2396231IkU();
            c2396231IkU.mergeFrom(this);
            return c2396231IkU;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getInfo().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396231IkU newBuilderForType() {
            return newBuilder();
        }

        public static C2396231IkU newBuilder(AppLocationInfo appLocationInfo) {
            C2396231IkU builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(appLocationInfo);
            return builder;
        }

        public static AppLocationInfo parseDelimitedFrom(InputStream inputStream) {
            return (AppLocationInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AppLocationInfo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public AppLocationInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static AppLocationInfo parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AppLocationInfo)) {
                return super.equals(obj);
            }
            if (getInfo().equals(((AppLocationInfo) obj).getInfo())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getInfoBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.info_);
            }
        }

        public static AppLocationInfo parseFrom(InputStream inputStream) {
            return (AppLocationInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AppLocationInfo parseFrom(CodedInputStream codedInputStream) {
            return (AppLocationInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396231IkU newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396231IkU(builderParent);
        }

        public static AppLocationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppLocationInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public AppLocationInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.info_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$AppLocationInfo", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$AppLocationInfo", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static AppLocationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AppLocationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AppLocationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppLocationInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AppLocationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppLocationInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class AudioInfo extends GeneratedMessageV3 implements InterfaceC2394601Ihr {
        public static final AudioInfo DEFAULT_INSTANCE = new AudioInfo();
        public static final Parser<AudioInfo> PARSER = new AbstractParser<AudioInfo>() { // from class: X.1Ik1
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.AudioInfo(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public float audioPercent_;
        public int audioValue_;
        public int headSet_;
        public byte memoizedIsInitialized;
        public int mute_;
        public int vibrate_;

        public static AudioInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJII;
        }

        public static Parser<AudioInfo> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394601Ihr
        public float getAudioPercent() {
            return this.audioPercent_;
        }

        @Override // X.InterfaceC2394601Ihr
        public int getAudioValue() {
            return this.audioValue_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public AudioInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394601Ihr
        public int getHeadSet() {
            return this.headSet_;
        }

        @Override // X.InterfaceC2394601Ihr
        public int getMute() {
            return this.mute_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<AudioInfo> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394601Ihr
        public int getVibrate() {
            return this.vibrate_;
        }

        public static C2396361Ikh newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIII;
            fieldAccessorTable.ensureFieldAccessorsInitialized(AudioInfo.class, C2396361Ikh.class);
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

        public AudioInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396361Ikh toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396361Ikh();
            }
            C2396361Ikh c2396361Ikh = new C2396361Ikh();
            c2396361Ikh.mergeFrom(this);
            return c2396361Ikh;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.audioValue_;
            int iComputeInt32Size = 0;
            if (i2 != 0) {
                iComputeInt32Size = 0 + CodedOutputStream.computeInt32Size(1, i2);
            }
            float f = this.audioPercent_;
            if (f != 0.0f) {
                iComputeInt32Size += CodedOutputStream.computeFloatSize(2, f);
            }
            int i3 = this.mute_;
            if (i3 != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(3, i3);
            }
            int i4 = this.vibrate_;
            if (i4 != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(4, i4);
            }
            int i5 = this.headSet_;
            if (i5 != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(5, i5);
            }
            this.memoizedSize = iComputeInt32Size;
            return iComputeInt32Size;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396361Ikh newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getAudioValue()) * 37) + 2) * 53) + Float.floatToIntBits(getAudioPercent())) * 37) + 3) * 53) + getMute()) * 37) + 4) * 53) + getVibrate()) * 37) + 5) * 53) + getHeadSet()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public AudioInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396361Ikh newBuilder(AudioInfo audioInfo) {
            C2396361Ikh builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(audioInfo);
            return builder;
        }

        public static AudioInfo parseDelimitedFrom(InputStream inputStream) {
            return (AudioInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.audioValue_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            float f = this.audioPercent_;
            if (f != 0.0f) {
                codedOutputStream.writeFloat(2, f);
            }
            int i2 = this.mute_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(3, i2);
            }
            int i3 = this.vibrate_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(4, i3);
            }
            int i4 = this.headSet_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(5, i4);
            }
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AudioInfo)) {
                return super.equals(obj);
            }
            AudioInfo audioInfo = (AudioInfo) obj;
            if (getAudioValue() == audioInfo.getAudioValue() && Float.floatToIntBits(getAudioPercent()) == Float.floatToIntBits(audioInfo.getAudioPercent()) && getMute() == audioInfo.getMute() && getVibrate() == audioInfo.getVibrate() && getHeadSet() == audioInfo.getHeadSet()) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396361Ikh newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396361Ikh(builderParent);
        }

        public static AudioInfo parseFrom(CodedInputStream codedInputStream) {
            return (AudioInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AudioInfo parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static AudioInfo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static AudioInfo parseFrom(InputStream inputStream) {
            return (AudioInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AudioInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AudioInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AudioInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AudioInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AudioInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AudioInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public AudioInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 8) {
                            if (tag != 21) {
                                if (tag != 24) {
                                    if (tag != 32) {
                                        if (tag != 40) {
                                            if (!codedInputStream.skipField(tag)) {
                                                break;
                                            }
                                        } else {
                                            this.headSet_ = codedInputStream.readInt32();
                                        }
                                    } else {
                                        this.vibrate_ = codedInputStream.readInt32();
                                    }
                                } else {
                                    this.mute_ = codedInputStream.readInt32();
                                }
                            } else {
                                this.audioPercent_ = codedInputStream.readFloat();
                            }
                        } else {
                            this.audioValue_ = codedInputStream.readInt32();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$AudioInfo", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$AudioInfo", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static AudioInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AudioInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }
    }

    public static final class CronUploadInfo extends GeneratedMessageV3 implements InterfaceC2394751Ii6 {
        public static final CronUploadInfo DEFAULT_INSTANCE = new CronUploadInfo();
        public static final Parser<CronUploadInfo> PARSER = new AbstractParser<CronUploadInfo>() { // from class: X.1Ijp
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.CronUploadInfo(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public Acceleration acceleration_;
        public Gyro gyro_;
        public byte memoizedIsInitialized;

        public static CronUploadInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJIL;
        }

        public static Parser<CronUploadInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CronUploadInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<CronUploadInfo> getParserForType() {
            return PARSER;
        }

        public static C2396391Ikk newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394751Ii6
        public InterfaceC2394571Iho getAccelerationOrBuilder() {
            return getAcceleration();
        }

        @Override // X.InterfaceC2394751Ii6
        public InterfaceC2394741Ii5 getGyroOrBuilder() {
            return getGyro();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // X.InterfaceC2394751Ii6
        public boolean hasAcceleration() {
            if (this.acceleration_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394751Ii6
        public boolean hasGyro() {
            if (this.gyro_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394751Ii6
        public Acceleration getAcceleration() {
            Acceleration acceleration = this.acceleration_;
            if (acceleration == null) {
                return Acceleration.getDefaultInstance();
            }
            return acceleration;
        }

        @Override // X.InterfaceC2394751Ii6
        public Gyro getGyro() {
            Gyro gyro = this.gyro_;
            if (gyro == null) {
                return Gyro.getDefaultInstance();
            }
            return gyro;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIZ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(CronUploadInfo.class, C2396391Ikk.class);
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

        public CronUploadInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396391Ikk toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new C2396391Ikk();
            }
            C2396391Ikk c2396391Ikk = new C2396391Ikk();
            c2396391Ikk.mergeFrom(this);
            return c2396391Ikk;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (this.gyro_ != null) {
                iComputeMessageSize = 0 + CodedOutputStream.computeMessageSize(2, getGyro());
            }
            if (this.acceleration_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(3, getAcceleration());
            }
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396391Ikk newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptorForType().hashCode();
            if (hasGyro()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getGyro().hashCode();
            }
            if (hasAcceleration()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getAcceleration().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public CronUploadInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396391Ikk newBuilder(CronUploadInfo cronUploadInfo) {
            C2396391Ikk builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(cronUploadInfo);
            return builder;
        }

        public static CronUploadInfo parseDelimitedFrom(InputStream inputStream) {
            return (CronUploadInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.gyro_ != null) {
                codedOutputStream.writeMessage(2, getGyro());
            }
            if (this.acceleration_ != null) {
                codedOutputStream.writeMessage(3, getAcceleration());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                r2 = 1
                if (r4 != r3) goto L4
                return r2
            L4:
                boolean r0 = r4 instanceof com.bytedance.usergrowth.data.deviceinfo.DeviceInfo.CronUploadInfo
                if (r0 != 0) goto Ld
                boolean r0 = super.equals(r4)
                return r0
            Ld:
                com.bytedance.usergrowth.data.deviceinfo.DeviceInfo$CronUploadInfo r4 = (com.bytedance.usergrowth.data.deviceinfo.DeviceInfo.CronUploadInfo) r4
                boolean r1 = r3.hasGyro()
                boolean r0 = r4.hasGyro()
                if (r1 != r0) goto L57
                r1 = 1
            L1a:
                boolean r0 = r3.hasGyro()
                if (r0 == 0) goto L52
                if (r1 == 0) goto L55
                com.bytedance.usergrowth.data.deviceinfo.DeviceInfo$Gyro r1 = r3.getGyro()
                com.bytedance.usergrowth.data.deviceinfo.DeviceInfo$Gyro r0 = r4.getGyro()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L55
            L30:
                boolean r1 = r3.hasAcceleration()
                boolean r0 = r4.hasAcceleration()
                if (r1 != r0) goto L55
                r1 = 1
            L3b:
                boolean r0 = r3.hasAcceleration()
                if (r0 == 0) goto L5b
                if (r1 == 0) goto L59
                com.bytedance.usergrowth.data.deviceinfo.DeviceInfo$Acceleration r1 = r3.getAcceleration()
                com.bytedance.usergrowth.data.deviceinfo.DeviceInfo$Acceleration r0 = r4.getAcceleration()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L59
                return r2
            L52:
                if (r1 == 0) goto L55
                goto L30
            L55:
                r1 = 0
                goto L3b
            L57:
                r1 = 0
                goto L1a
            L59:
                r2 = 0
                return r2
            L5b:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.usergrowth.data.deviceinfo.DeviceInfo.CronUploadInfo.equals(java.lang.Object):boolean");
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396391Ikk newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396391Ikk(builderParent);
        }

        public static CronUploadInfo parseFrom(CodedInputStream codedInputStream) {
            return (CronUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CronUploadInfo parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static CronUploadInfo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static CronUploadInfo parseFrom(InputStream inputStream) {
            return (CronUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CronUploadInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CronUploadInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CronUploadInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CronUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CronUploadInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CronUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static CronUploadInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CronUploadInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public CronUploadInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 18) {
                            if (tag != 26) {
                                if (!codedInputStream.skipField(tag)) {
                                    break;
                                }
                            } else {
                                Acceleration acceleration = this.acceleration_;
                                C2396401Ikl builder = acceleration != null ? acceleration.toBuilder() : null;
                                Acceleration acceleration2 = (Acceleration) codedInputStream.readMessage(Acceleration.parser(), extensionRegistryLite);
                                this.acceleration_ = acceleration2;
                                if (builder != null) {
                                    builder.mergeFrom(acceleration2);
                                    this.acceleration_ = builder.buildPartial();
                                }
                            }
                        } else {
                            Gyro gyro = this.gyro_;
                            C2396411Ikm builder2 = gyro != null ? gyro.toBuilder() : null;
                            Gyro gyro2 = (Gyro) codedInputStream.readMessage(Gyro.parser(), extensionRegistryLite);
                            this.gyro_ = gyro2;
                            if (builder2 != null) {
                                builder2.mergeFrom(gyro2);
                                this.gyro_ = builder2.buildPartial();
                            }
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$CronUploadInfo", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$CronUploadInfo", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }
    }

    public static final class DeviceUuid extends GeneratedMessageV3 implements InterfaceC2394611Ihs {
        public static final DeviceUuid DEFAULT_INSTANCE = new DeviceUuid();
        public static final Parser<DeviceUuid> PARSER = new AbstractParser<DeviceUuid>() { // from class: X.1Ijg
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.DeviceUuid(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public long genTime_;
        public byte memoizedIsInitialized;
        public volatile Object packageName_;
        public volatile Object uuid_;

        public static DeviceUuid getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIJJ;
        }

        public static Parser<DeviceUuid> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DeviceUuid getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394611Ihs
        public long getGenTime() {
            return this.genTime_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<DeviceUuid> getParserForType() {
            return PARSER;
        }

        public static C2396271IkY newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIJJLI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceUuid.class, C2396271IkY.class);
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

        public DeviceUuid() {
            this.memoizedIsInitialized = (byte) -1;
            this.uuid_ = "";
            this.packageName_ = "";
        }

        @Override // X.InterfaceC2394611Ihs
        public String getPackageName() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.packageName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394611Ihs
        public ByteString getPackageNameBytes() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.packageName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394611Ihs
        public String getUuid() {
            Object obj = this.uuid_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.uuid_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394611Ihs
        public ByteString getUuidBytes() {
            Object obj = this.uuid_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.uuid_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396271IkY toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396271IkY();
            }
            C2396271IkY c2396271IkY = new C2396271IkY();
            c2396271IkY.mergeFrom(this);
            return c2396271IkY;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt64Size = 0;
            if (!getUuidBytes().isEmpty()) {
                iComputeInt64Size = 0 + GeneratedMessageV3.computeStringSize(1, this.uuid_);
            }
            if (!getPackageNameBytes().isEmpty()) {
                iComputeInt64Size += GeneratedMessageV3.computeStringSize(2, this.packageName_);
            }
            long j = this.genTime_;
            if (j != 0) {
                iComputeInt64Size += CodedOutputStream.computeInt64Size(3, j);
            }
            this.memoizedSize = iComputeInt64Size;
            return iComputeInt64Size;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396271IkY newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getUuid().hashCode()) * 37) + 2) * 53) + getPackageName().hashCode()) * 37) + 3) * 53) + Internal.hashLong(getGenTime())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public DeviceUuid(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396271IkY newBuilder(DeviceUuid deviceUuid) {
            C2396271IkY builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(deviceUuid);
            return builder;
        }

        public static DeviceUuid parseDelimitedFrom(InputStream inputStream) {
            return (DeviceUuid) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceUuid parseFrom(CodedInputStream codedInputStream) {
            return (DeviceUuid) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceUuid parseFrom(InputStream inputStream) {
            return (DeviceUuid) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceUuid parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceUuid)) {
                return super.equals(obj);
            }
            DeviceUuid deviceUuid = (DeviceUuid) obj;
            if (getUuid().equals(deviceUuid.getUuid()) && getPackageName().equals(deviceUuid.getPackageName()) && getGenTime() == deviceUuid.getGenTime()) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getUuidBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.uuid_);
            }
            if (!getPackageNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.packageName_);
            }
            long j = this.genTime_;
            if (j != 0) {
                codedOutputStream.writeInt64(3, j);
            }
        }

        public static DeviceUuid parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396271IkY newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396271IkY(builderParent);
        }

        public static DeviceUuid parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceUuid) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public DeviceUuid(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (tag != 18) {
                                    if (tag != 24) {
                                        if (!codedInputStream.skipField(tag)) {
                                            break;
                                        }
                                    } else {
                                        this.genTime_ = codedInputStream.readInt64();
                                    }
                                } else {
                                    this.packageName_ = codedInputStream.readStringRequireUtf8();
                                }
                            } else {
                                this.uuid_ = codedInputStream.readStringRequireUtf8();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$DeviceUuid", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$DeviceUuid", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static DeviceUuid parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceUuid) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static DeviceUuid parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceUuid) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceUuid parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceUuid parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class Font extends GeneratedMessageV3 implements InterfaceC2394551Ihm {
        public static final Font DEFAULT_INSTANCE = new Font();
        public static final Parser<Font> PARSER = new AbstractParser<Font>() { // from class: X.1Ik2
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.Font(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object detail_;
        public volatile Object digest_;
        public byte memoizedIsInitialized;

        public static Font getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIIL;
        }

        public static Parser<Font> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Font getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Font> getParserForType() {
            return PARSER;
        }

        public static C2396341Ikf newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIILIIL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Font.class, C2396341Ikf.class);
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

        public Font() {
            this.memoizedIsInitialized = (byte) -1;
            this.digest_ = "";
            this.detail_ = "";
        }

        @Override // X.InterfaceC2394551Ihm
        public String getDetail() {
            Object obj = this.detail_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.detail_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394551Ihm
        public ByteString getDetailBytes() {
            Object obj = this.detail_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.detail_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394551Ihm
        public String getDigest() {
            Object obj = this.digest_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.digest_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394551Ihm
        public ByteString getDigestBytes() {
            Object obj = this.digest_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.digest_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396341Ikf toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396341Ikf();
            }
            C2396341Ikf c2396341Ikf = new C2396341Ikf();
            c2396341Ikf.mergeFrom(this);
            return c2396341Ikf;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getDigestBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.digest_);
            }
            if (!getDetailBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.detail_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getDigest().hashCode()) * 37) + 2) * 53) + getDetail().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396341Ikf newBuilderForType() {
            return newBuilder();
        }

        public Font(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396341Ikf newBuilder(Font font) {
            C2396341Ikf builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(font);
            return builder;
        }

        public static Font parseDelimitedFrom(InputStream inputStream) {
            return (Font) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Font)) {
                return super.equals(obj);
            }
            Font font = (Font) obj;
            if (getDigest().equals(font.getDigest()) && getDetail().equals(font.getDetail())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getDigestBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.digest_);
            }
            if (!getDetailBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.detail_);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396341Ikf newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396341Ikf(builderParent);
        }

        public static Font parseFrom(InputStream inputStream) {
            return (Font) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Font parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static Font parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Font parseFrom(CodedInputStream codedInputStream) {
            return (Font) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Font parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Font) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Font parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Font parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Font parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Font) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public Font(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (tag != 18) {
                                    if (!codedInputStream.skipField(tag)) {
                                        break;
                                    }
                                } else {
                                    this.detail_ = codedInputStream.readStringRequireUtf8();
                                }
                            } else {
                                this.digest_ = codedInputStream.readStringRequireUtf8();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$Font", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$Font", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static Font parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Font) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }
    }

    public static final class FontInfo extends GeneratedMessageV3 implements InterfaceC2394541Ihl {
        public static final FontInfo DEFAULT_INSTANCE = new FontInfo();
        public static final Parser<FontInfo> PARSER = new AbstractParser<FontInfo>() { // from class: X.1Ik3
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.FontInfo(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public float fontScale_;
        public volatile Object fontSizeUnify_;
        public byte memoizedIsInitialized;

        public static FontInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJIIJ;
        }

        public static Parser<FontInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public FontInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394541Ihl
        public float getFontScale() {
            return this.fontScale_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<FontInfo> getParserForType() {
            return PARSER;
        }

        public static C2396331Ike newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public FontInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.fontSizeUnify_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIIJZLJL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(FontInfo.class, C2396331Ike.class);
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

        @Override // X.InterfaceC2394541Ihl
        public String getFontSizeUnify() {
            Object obj = this.fontSizeUnify_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.fontSizeUnify_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394541Ihl
        public ByteString getFontSizeUnifyBytes() {
            Object obj = this.fontSizeUnify_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.fontSizeUnify_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396331Ike toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396331Ike();
            }
            C2396331Ike c2396331Ike = new C2396331Ike();
            c2396331Ike.mergeFrom(this);
            return c2396331Ike;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            float f = this.fontScale_;
            int iComputeStringSize = 0;
            if (f != 0.0f) {
                iComputeStringSize = 0 + CodedOutputStream.computeFloatSize(1, f);
            }
            if (!getFontSizeUnifyBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.fontSizeUnify_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(getFontScale())) * 37) + 2) * 53) + getFontSizeUnify().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396331Ike newBuilderForType() {
            return newBuilder();
        }

        public static C2396331Ike newBuilder(FontInfo fontInfo) {
            C2396331Ike builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(fontInfo);
            return builder;
        }

        public FontInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FontInfo parseDelimitedFrom(InputStream inputStream) {
            return (FontInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            float f = this.fontScale_;
            if (f != 0.0f) {
                codedOutputStream.writeFloat(1, f);
            }
            if (!getFontSizeUnifyBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.fontSizeUnify_);
            }
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FontInfo)) {
                return super.equals(obj);
            }
            FontInfo fontInfo = (FontInfo) obj;
            if (Float.floatToIntBits(getFontScale()) == Float.floatToIntBits(fontInfo.getFontScale()) && getFontSizeUnify().equals(fontInfo.getFontSizeUnify())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396331Ike newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396331Ike(builderParent);
        }

        public static FontInfo parseFrom(InputStream inputStream) {
            return (FontInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FontInfo parseFrom(CodedInputStream codedInputStream) {
            return (FontInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static FontInfo parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static FontInfo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static FontInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (FontInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FontInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (FontInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static FontInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (FontInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FontInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public FontInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 13) {
                                if (tag != 18) {
                                    if (!codedInputStream.skipField(tag)) {
                                        break;
                                    }
                                } else {
                                    this.fontSizeUnify_ = codedInputStream.readStringRequireUtf8();
                                }
                            } else {
                                this.fontScale_ = codedInputStream.readFloat();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$FontInfo", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$FontInfo", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static FontInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class Gyro extends GeneratedMessageV3 implements InterfaceC2394741Ii5 {
        public static final Gyro DEFAULT_INSTANCE = new Gyro();
        public static final Parser<Gyro> PARSER = new AbstractParser<Gyro>() { // from class: X.1Ik4
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.Gyro(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public float x_;
        public float y_;
        public float z_;

        public static Gyro getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJIJIIJIL;
        }

        public static Parser<Gyro> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Gyro getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Gyro> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394741Ii5
        public float getX() {
            return this.x_;
        }

        @Override // X.InterfaceC2394741Ii5
        public float getY() {
            return this.y_;
        }

        @Override // X.InterfaceC2394741Ii5
        public float getZ() {
            return this.z_;
        }

        public static C2396411Ikm newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIJIL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Gyro.class, C2396411Ikm.class);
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

        public Gyro() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396411Ikm toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new C2396411Ikm();
            }
            C2396411Ikm c2396411Ikm = new C2396411Ikm();
            c2396411Ikm.mergeFrom(this);
            return c2396411Ikm;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            float f = this.x_;
            int iComputeFloatSize = 0;
            if (f != 0.0f) {
                iComputeFloatSize = 0 + CodedOutputStream.computeFloatSize(1, f);
            }
            float f2 = this.y_;
            if (f2 != 0.0f) {
                iComputeFloatSize += CodedOutputStream.computeFloatSize(2, f2);
            }
            float f3 = this.z_;
            if (f3 != 0.0f) {
                iComputeFloatSize += CodedOutputStream.computeFloatSize(3, f3);
            }
            this.memoizedSize = iComputeFloatSize;
            return iComputeFloatSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396411Ikm newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + Float.floatToIntBits(getX())) * 37) + 2) * 53) + Float.floatToIntBits(getY())) * 37) + 3) * 53) + Float.floatToIntBits(getZ())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public Gyro(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396411Ikm newBuilder(Gyro gyro) {
            C2396411Ikm builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(gyro);
            return builder;
        }

        public static Gyro parseDelimitedFrom(InputStream inputStream) {
            return (Gyro) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            float f = this.x_;
            if (f != 0.0f) {
                codedOutputStream.writeFloat(1, f);
            }
            float f2 = this.y_;
            if (f2 != 0.0f) {
                codedOutputStream.writeFloat(2, f2);
            }
            float f3 = this.z_;
            if (f3 != 0.0f) {
                codedOutputStream.writeFloat(3, f3);
            }
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Gyro)) {
                return super.equals(obj);
            }
            Gyro gyro = (Gyro) obj;
            if (Float.floatToIntBits(getX()) == Float.floatToIntBits(gyro.getX()) && Float.floatToIntBits(getY()) == Float.floatToIntBits(gyro.getY()) && Float.floatToIntBits(getZ()) == Float.floatToIntBits(gyro.getZ())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396411Ikm newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396411Ikm(builderParent);
        }

        public static Gyro parseFrom(InputStream inputStream) {
            return (Gyro) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Gyro parseFrom(CodedInputStream codedInputStream) {
            return (Gyro) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Gyro parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Gyro parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static Gyro parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Gyro) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Gyro parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Gyro parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Gyro parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Gyro) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public Gyro(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 13) {
                                if (tag != 21) {
                                    if (tag != 29) {
                                        if (!codedInputStream.skipField(tag)) {
                                            break;
                                        }
                                    } else {
                                        this.z_ = codedInputStream.readFloat();
                                    }
                                } else {
                                    this.y_ = codedInputStream.readFloat();
                                }
                            } else {
                                this.x_ = codedInputStream.readFloat();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$Gyro", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$Gyro", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static Gyro parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Gyro) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }
    }

    public static final class InstallApp extends GeneratedMessageV3 implements InterfaceC2394791IiA {
        public static final InstallApp DEFAULT_INSTANCE = new InstallApp();
        public static final Parser<InstallApp> PARSER = new AbstractParser<InstallApp>() { // from class: X.1Ijh
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.InstallApp(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object appName_;
        public volatile Object appScheme_;
        public volatile Object appSigningMD5_;
        public int appType_;
        public long appVersionCode_;
        public int isInstalled_;
        public long longVersionCode_;
        public byte memoizedIsInitialized;
        public volatile Object packageName_;
        public volatile Object versionName_;

        public static InstallApp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIIJ;
        }

        public static Parser<InstallApp> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394791IiA
        public int getAppType() {
            return this.appType_;
        }

        @Override // X.InterfaceC2394791IiA
        public long getAppVersionCode() {
            return this.appVersionCode_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public InstallApp getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394791IiA
        public int getIsInstalled() {
            return this.isInstalled_;
        }

        @Override // X.InterfaceC2394791IiA
        public long getLongVersionCode() {
            return this.longVersionCode_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<InstallApp> getParserForType() {
            return PARSER;
        }

        public static C2396311Ikc newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIIJJI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(InstallApp.class, C2396311Ikc.class);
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

        public InstallApp() {
            this.memoizedIsInitialized = (byte) -1;
            this.packageName_ = "";
            this.versionName_ = "";
            this.appName_ = "";
            this.appSigningMD5_ = "";
            this.appScheme_ = "";
        }

        @Override // X.InterfaceC2394791IiA
        public String getAppName() {
            Object obj = this.appName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394791IiA
        public ByteString getAppNameBytes() {
            Object obj = this.appName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.appName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394791IiA
        public String getAppScheme() {
            Object obj = this.appScheme_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appScheme_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394791IiA
        public ByteString getAppSchemeBytes() {
            Object obj = this.appScheme_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.appScheme_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394791IiA
        public String getAppSigningMD5() {
            Object obj = this.appSigningMD5_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appSigningMD5_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394791IiA
        public ByteString getAppSigningMD5Bytes() {
            Object obj = this.appSigningMD5_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.appSigningMD5_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394791IiA
        public String getPackageName() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.packageName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394791IiA
        public ByteString getPackageNameBytes() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.packageName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394791IiA
        public String getVersionName() {
            Object obj = this.versionName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.versionName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394791IiA
        public ByteString getVersionNameBytes() {
            Object obj = this.versionName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.versionName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396311Ikc toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396311Ikc();
            }
            C2396311Ikc c2396311Ikc = new C2396311Ikc();
            c2396311Ikc.mergeFrom(this);
            return c2396311Ikc;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396311Ikc newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getPackageNameBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.packageName_);
            }
            if (!getVersionNameBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.versionName_);
            }
            long j = this.longVersionCode_;
            if (j != 0) {
                iComputeStringSize += CodedOutputStream.computeInt64Size(5, j);
            }
            long j2 = this.appVersionCode_;
            if (j2 != 0) {
                iComputeStringSize += CodedOutputStream.computeInt64Size(6, j2);
            }
            if (!getAppNameBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(7, this.appName_);
            }
            int i2 = this.appType_;
            if (i2 != 0) {
                iComputeStringSize += CodedOutputStream.computeInt32Size(10, i2);
            }
            int i3 = this.isInstalled_;
            if (i3 != 0) {
                iComputeStringSize += CodedOutputStream.computeInt32Size(12, i3);
            }
            if (!getAppSigningMD5Bytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(13, this.appSigningMD5_);
            }
            if (!getAppSchemeBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(14, this.appScheme_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((((((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getPackageName().hashCode()) * 37) + 4) * 53) + getVersionName().hashCode()) * 37) + 5) * 53) + Internal.hashLong(getLongVersionCode())) * 37) + 6) * 53) + Internal.hashLong(getAppVersionCode())) * 37) + 7) * 53) + getAppName().hashCode()) * 37) + 10) * 53) + getAppType()) * 37) + 12) * 53) + getIsInstalled()) * 37) + 13) * 53) + getAppSigningMD5().hashCode()) * 37) + 14) * 53) + getAppScheme().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public InstallApp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396311Ikc newBuilder(InstallApp installApp) {
            C2396311Ikc builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(installApp);
            return builder;
        }

        public static InstallApp parseDelimitedFrom(InputStream inputStream) {
            return (InstallApp) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396311Ikc newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396311Ikc(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getPackageNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.packageName_);
            }
            if (!getVersionNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.versionName_);
            }
            long j = this.longVersionCode_;
            if (j != 0) {
                codedOutputStream.writeInt64(5, j);
            }
            long j2 = this.appVersionCode_;
            if (j2 != 0) {
                codedOutputStream.writeInt64(6, j2);
            }
            if (!getAppNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.appName_);
            }
            int i = this.appType_;
            if (i != 0) {
                codedOutputStream.writeInt32(10, i);
            }
            int i2 = this.isInstalled_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(12, i2);
            }
            if (!getAppSigningMD5Bytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 13, this.appSigningMD5_);
            }
            if (!getAppSchemeBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 14, this.appScheme_);
            }
        }

        public static InstallApp parseFrom(InputStream inputStream) {
            return (InstallApp) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InstallApp)) {
                return super.equals(obj);
            }
            InstallApp installApp = (InstallApp) obj;
            if (getPackageName().equals(installApp.getPackageName()) && getVersionName().equals(installApp.getVersionName()) && getLongVersionCode() == installApp.getLongVersionCode() && getAppVersionCode() == installApp.getAppVersionCode() && getAppName().equals(installApp.getAppName()) && getAppType() == installApp.getAppType() && getIsInstalled() == installApp.getIsInstalled() && getAppSigningMD5().equals(installApp.getAppSigningMD5()) && getAppScheme().equals(installApp.getAppScheme())) {
                return true;
            }
            return false;
        }

        public static InstallApp parseFrom(CodedInputStream codedInputStream) {
            return (InstallApp) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static InstallApp parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static InstallApp parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static InstallApp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (InstallApp) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static InstallApp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static InstallApp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static InstallApp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (InstallApp) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static InstallApp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (InstallApp) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public InstallApp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (tag != 34) {
                                    if (tag != 40) {
                                        if (tag != 48) {
                                            if (tag != 58) {
                                                if (tag != 80) {
                                                    if (tag != 96) {
                                                        if (tag != 106) {
                                                            if (tag != 114) {
                                                                if (!codedInputStream.skipField(tag)) {
                                                                    break;
                                                                }
                                                            } else {
                                                                this.appScheme_ = codedInputStream.readStringRequireUtf8();
                                                            }
                                                        } else {
                                                            this.appSigningMD5_ = codedInputStream.readStringRequireUtf8();
                                                        }
                                                    } else {
                                                        this.isInstalled_ = codedInputStream.readInt32();
                                                    }
                                                } else {
                                                    this.appType_ = codedInputStream.readInt32();
                                                }
                                            } else {
                                                this.appName_ = codedInputStream.readStringRequireUtf8();
                                            }
                                        } else {
                                            this.appVersionCode_ = codedInputStream.readInt64();
                                        }
                                    } else {
                                        this.longVersionCode_ = codedInputStream.readInt64();
                                    }
                                } else {
                                    this.versionName_ = codedInputStream.readStringRequireUtf8();
                                }
                            } else {
                                this.packageName_ = codedInputStream.readStringRequireUtf8();
                            }
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$InstallApp", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$InstallApp", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e2.setUnfinishedMessage(this);
                        throw e2;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }
    }

    public static final class ModelInfo extends GeneratedMessageV3 implements InterfaceC2394721Ii3 {
        public static final ModelInfo DEFAULT_INSTANCE = new ModelInfo();
        public static final Parser<ModelInfo> PARSER = new AbstractParser<ModelInfo>() { // from class: X.1Ik5
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.ModelInfo(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object model_;

        public static ModelInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LIZJ;
        }

        public static Parser<ModelInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ModelInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<ModelInfo> getParserForType() {
            return PARSER;
        }

        public static C2396281IkZ newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public ModelInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.model_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LIZLLL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(ModelInfo.class, C2396281IkZ.class);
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

        @Override // X.InterfaceC2394721Ii3
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.model_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394721Ii3
        public ByteString getModelBytes() {
            Object obj = this.model_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.model_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getModelBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.model_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396281IkZ toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396281IkZ();
            }
            C2396281IkZ c2396281IkZ = new C2396281IkZ();
            c2396281IkZ.mergeFrom(this);
            return c2396281IkZ;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getModel().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396281IkZ newBuilderForType() {
            return newBuilder();
        }

        public static C2396281IkZ newBuilder(ModelInfo modelInfo) {
            C2396281IkZ builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(modelInfo);
            return builder;
        }

        public ModelInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ModelInfo parseDelimitedFrom(InputStream inputStream) {
            return (ModelInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ModelInfo)) {
                return super.equals(obj);
            }
            if (getModel().equals(((ModelInfo) obj).getModel())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getModelBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.model_);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396281IkZ newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396281IkZ(builderParent);
        }

        public static ModelInfo parseFrom(CodedInputStream codedInputStream) {
            return (ModelInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ModelInfo parseFrom(InputStream inputStream) {
            return (ModelInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ModelInfo parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static ModelInfo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static ModelInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ModelInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ModelInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ModelInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static ModelInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ModelInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ModelInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public ModelInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.model_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$ModelInfo", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$ModelInfo", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static ModelInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class NetworkType extends GeneratedMessageV3 implements InterfaceC2394561Ihn {
        public static final NetworkType DEFAULT_INSTANCE = new NetworkType();
        public static final Parser<NetworkType> PARSER = new AbstractParser<NetworkType>() { // from class: X.1Iji
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.NetworkType(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object name_;

        public static NetworkType getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJJIJ;
        }

        public static Parser<NetworkType> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public NetworkType getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<NetworkType> getParserForType() {
            return PARSER;
        }

        public static C2396241IkV newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public NetworkType() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJIJIIJI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(NetworkType.class, C2396241IkV.class);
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

        @Override // X.InterfaceC2394561Ihn
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394561Ihn
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getNameBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.name_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396241IkV toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396241IkV();
            }
            C2396241IkV c2396241IkV = new C2396241IkV();
            c2396241IkV.mergeFrom(this);
            return c2396241IkV;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396241IkV newBuilderForType() {
            return newBuilder();
        }

        public static C2396241IkV newBuilder(NetworkType networkType) {
            C2396241IkV builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(networkType);
            return builder;
        }

        public static NetworkType parseDelimitedFrom(InputStream inputStream) {
            return (NetworkType) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NetworkType parseFrom(InputStream inputStream) {
            return (NetworkType) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public NetworkType(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static NetworkType parseFrom(CodedInputStream codedInputStream) {
            return (NetworkType) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NetworkType)) {
                return super.equals(obj);
            }
            if (getName().equals(((NetworkType) obj).getName())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
        }

        public static NetworkType parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static NetworkType parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396241IkV newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396241IkV(builderParent);
        }

        public static NetworkType parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (NetworkType) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public NetworkType(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$NetworkType", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$NetworkType", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static NetworkType parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (NetworkType) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static NetworkType parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (NetworkType) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NetworkType parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NetworkType parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class PreinstallFile extends GeneratedMessageV3 implements InterfaceC2394661Ihx {
        public static final PreinstallFile DEFAULT_INSTANCE = new PreinstallFile();
        public static final Parser<PreinstallFile> PARSER = new AbstractParser<PreinstallFile>() { // from class: X.1Ijj
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.PreinstallFile(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object file_;
        public byte memoizedIsInitialized;

        public static PreinstallFile getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJ;
        }

        public static Parser<PreinstallFile> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public PreinstallFile getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<PreinstallFile> getParserForType() {
            return PARSER;
        }

        public static C2396251IkW newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public PreinstallFile() {
            this.memoizedIsInitialized = (byte) -1;
            this.file_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJFF;
            fieldAccessorTable.ensureFieldAccessorsInitialized(PreinstallFile.class, C2396251IkW.class);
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

        @Override // X.InterfaceC2394661Ihx
        public String getFile() {
            Object obj = this.file_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.file_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394661Ihx
        public ByteString getFileBytes() {
            Object obj = this.file_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.file_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getFileBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.file_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396251IkW toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396251IkW();
            }
            C2396251IkW c2396251IkW = new C2396251IkW();
            c2396251IkW.mergeFrom(this);
            return c2396251IkW;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getFile().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396251IkW newBuilderForType() {
            return newBuilder();
        }

        public static C2396251IkW newBuilder(PreinstallFile preinstallFile) {
            C2396251IkW builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(preinstallFile);
            return builder;
        }

        public PreinstallFile(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static PreinstallFile parseDelimitedFrom(InputStream inputStream) {
            return (PreinstallFile) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PreinstallFile)) {
                return super.equals(obj);
            }
            if (getFile().equals(((PreinstallFile) obj).getFile())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getFileBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.file_);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396251IkW newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396251IkW(builderParent);
        }

        public static PreinstallFile parseFrom(CodedInputStream codedInputStream) {
            return (PreinstallFile) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static PreinstallFile parseFrom(InputStream inputStream) {
            return (PreinstallFile) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static PreinstallFile parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static PreinstallFile parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static PreinstallFile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PreinstallFile) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PreinstallFile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static PreinstallFile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static PreinstallFile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PreinstallFile) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public PreinstallFile(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.file_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$PreinstallFile", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$PreinstallFile", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static PreinstallFile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PreinstallFile) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }
    }

    public static final class PreinstallPath extends GeneratedMessageV3 implements InterfaceC2394651Ihw {
        public static final PreinstallPath DEFAULT_INSTANCE = new PreinstallPath();
        public static final Parser<PreinstallPath> PARSER = new AbstractParser<PreinstallPath>() { // from class: X.1Ik6
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.PreinstallPath(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object path_;

        public static PreinstallPath getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LIZ;
        }

        public static Parser<PreinstallPath> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public PreinstallPath getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<PreinstallPath> getParserForType() {
            return PARSER;
        }

        public static C2396291Ika newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public PreinstallPath() {
            this.memoizedIsInitialized = (byte) -1;
            this.path_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LIZIZ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(PreinstallPath.class, C2396291Ika.class);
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

        @Override // X.InterfaceC2394651Ihw
        public String getPath() {
            Object obj = this.path_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.path_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394651Ihw
        public ByteString getPathBytes() {
            Object obj = this.path_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.path_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getPathBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.path_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396291Ika toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396291Ika();
            }
            C2396291Ika c2396291Ika = new C2396291Ika();
            c2396291Ika.mergeFrom(this);
            return c2396291Ika;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getPath().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396291Ika newBuilderForType() {
            return newBuilder();
        }

        public static C2396291Ika newBuilder(PreinstallPath preinstallPath) {
            C2396291Ika builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(preinstallPath);
            return builder;
        }

        public static PreinstallPath parseDelimitedFrom(InputStream inputStream) {
            return (PreinstallPath) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static PreinstallPath parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public PreinstallPath(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static PreinstallPath parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PreinstallPath)) {
                return super.equals(obj);
            }
            if (getPath().equals(((PreinstallPath) obj).getPath())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getPathBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.path_);
            }
        }

        public static PreinstallPath parseFrom(InputStream inputStream) {
            return (PreinstallPath) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static PreinstallPath parseFrom(CodedInputStream codedInputStream) {
            return (PreinstallPath) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396291Ika newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396291Ika(builderParent);
        }

        public static PreinstallPath parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PreinstallPath) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public PreinstallPath(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.path_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$PreinstallPath", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$PreinstallPath", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static PreinstallPath parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static PreinstallPath parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static PreinstallPath parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PreinstallPath) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PreinstallPath parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PreinstallPath) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class RecentApp extends GeneratedMessageV3 implements InterfaceC2394681Ihz {
        public static final RecentApp DEFAULT_INSTANCE = new RecentApp();
        public static final Parser<RecentApp> PARSER = new AbstractParser<RecentApp>() { // from class: X.1Ijk
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.RecentApp(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object packageName_;

        public static RecentApp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIJ;
        }

        public static Parser<RecentApp> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public RecentApp getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<RecentApp> getParserForType() {
            return PARSER;
        }

        public static C2396261IkX newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public RecentApp() {
            this.memoizedIsInitialized = (byte) -1;
            this.packageName_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIJI;
            fieldAccessorTable.ensureFieldAccessorsInitialized(RecentApp.class, C2396261IkX.class);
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

        @Override // X.InterfaceC2394681Ihz
        public String getPackageName() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.packageName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394681Ihz
        public ByteString getPackageNameBytes() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.packageName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getPackageNameBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.packageName_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396261IkX toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396261IkX();
            }
            C2396261IkX c2396261IkX = new C2396261IkX();
            c2396261IkX.mergeFrom(this);
            return c2396261IkX;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getPackageName().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396261IkX newBuilderForType() {
            return newBuilder();
        }

        public static C2396261IkX newBuilder(RecentApp recentApp) {
            C2396261IkX builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(recentApp);
            return builder;
        }

        public static RecentApp parseDelimitedFrom(InputStream inputStream) {
            return (RecentApp) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RecentApp parseFrom(InputStream inputStream) {
            return (RecentApp) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public RecentApp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static RecentApp parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RecentApp)) {
                return super.equals(obj);
            }
            if (getPackageName().equals(((RecentApp) obj).getPackageName())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getPackageNameBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.packageName_);
            }
        }

        public static RecentApp parseFrom(CodedInputStream codedInputStream) {
            return (RecentApp) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RecentApp parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396261IkX newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396261IkX(builderParent);
        }

        public static RecentApp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RecentApp) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public RecentApp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.packageName_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$RecentApp", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$RecentApp", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static RecentApp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RecentApp) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RecentApp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RecentApp) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static RecentApp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RecentApp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }
    }

    public static final class RestartUploadInfo extends GeneratedMessageV3 implements InterfaceC2394881IiJ {
        public static final RestartUploadInfo DEFAULT_INSTANCE = new RestartUploadInfo();
        public static final Parser<RestartUploadInfo> PARSER = new AbstractParser<RestartUploadInfo>() { // from class: X.1Ijq
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.RestartUploadInfo(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public AppIconLocation appIconLocation_;
        public AppListNotUploadReason appListNotUploadReason_;
        public AppListUploadType appListUploadType_;
        public List<InstallApp> appList_;
        public List<AppLocationInfo> appLocationInfoList_;
        public AudioInfo audioInfo_;
        public int bitField0_;
        public List<DeviceUuid> deviceUuidList_;
        public FontInfo fontInfo_;
        public Font font_;
        public byte memoizedIsInitialized;
        public ModelInfo modelInfo_;
        public List<NetworkType> networkTypes_;
        public List<PreinstallFile> preinstallFileList_;
        public PreinstallPath preinstallPath_;
        public List<RecentApp> recentAppList_;
        public List<SimSerial> simSerial_;
        public Theme theme_;

        public static RestartUploadInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIL;
        }

        public static Parser<RestartUploadInfo> parser() {
            return PARSER;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<InstallApp> getAppListList() {
            return this.appList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394791IiA> getAppListOrBuilderList() {
            return this.appList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<AppLocationInfo> getAppLocationInfoListList() {
            return this.appLocationInfoList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394591Ihq> getAppLocationInfoListOrBuilderList() {
            return this.appLocationInfoList_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public RestartUploadInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<DeviceUuid> getDeviceUuidListList() {
            return this.deviceUuidList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394611Ihs> getDeviceUuidListOrBuilderList() {
            return this.deviceUuidList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<NetworkType> getNetworkTypesList() {
            return this.networkTypes_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394561Ihn> getNetworkTypesOrBuilderList() {
            return this.networkTypes_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<RestartUploadInfo> getParserForType() {
            return PARSER;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<PreinstallFile> getPreinstallFileListList() {
            return this.preinstallFileList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394661Ihx> getPreinstallFileListOrBuilderList() {
            return this.preinstallFileList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<RecentApp> getRecentAppListList() {
            return this.recentAppList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394681Ihz> getRecentAppListOrBuilderList() {
            return this.recentAppList_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<SimSerial> getSimSerialList() {
            return this.simSerial_;
        }

        @Override // X.InterfaceC2394881IiJ
        public List<? extends InterfaceC2394671Ihy> getSimSerialOrBuilderList() {
            return this.simSerial_;
        }

        public static C2396301Ikb newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394581Ihp getAppIconLocationOrBuilder() {
            return getAppIconLocation();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getAppListCount() {
            return this.appList_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394621Iht getAppListNotUploadReasonOrBuilder() {
            return getAppListNotUploadReason();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394631Ihu getAppListUploadTypeOrBuilder() {
            return getAppListUploadType();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getAppLocationInfoListCount() {
            return this.appLocationInfoList_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394601Ihr getAudioInfoOrBuilder() {
            return getAudioInfo();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getDeviceUuidListCount() {
            return this.deviceUuidList_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394541Ihl getFontInfoOrBuilder() {
            return getFontInfo();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394551Ihm getFontOrBuilder() {
            return getFont();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394721Ii3 getModelInfoOrBuilder() {
            return getModelInfo();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getNetworkTypesCount() {
            return this.networkTypes_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getPreinstallFileListCount() {
            return this.preinstallFileList_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394651Ihw getPreinstallPathOrBuilder() {
            return getPreinstallPath();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getRecentAppListCount() {
            return this.recentAppList_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public int getSimSerialCount() {
            return this.simSerial_.size();
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394641Ihv getThemeOrBuilder() {
            return getTheme();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasAppIconLocation() {
            if (this.appIconLocation_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasAppListNotUploadReason() {
            if (this.appListNotUploadReason_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasAppListUploadType() {
            if (this.appListUploadType_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasAudioInfo() {
            if (this.audioInfo_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasFont() {
            if (this.font_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasFontInfo() {
            if (this.fontInfo_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasModelInfo() {
            if (this.modelInfo_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasPreinstallPath() {
            if (this.preinstallPath_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public boolean hasTheme() {
            if (this.theme_ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2394881IiJ
        public AppIconLocation getAppIconLocation() {
            AppIconLocation appIconLocation = this.appIconLocation_;
            if (appIconLocation == null) {
                return AppIconLocation.getDefaultInstance();
            }
            return appIconLocation;
        }

        @Override // X.InterfaceC2394881IiJ
        public AppListNotUploadReason getAppListNotUploadReason() {
            AppListNotUploadReason appListNotUploadReason = this.appListNotUploadReason_;
            if (appListNotUploadReason == null) {
                return AppListNotUploadReason.getDefaultInstance();
            }
            return appListNotUploadReason;
        }

        @Override // X.InterfaceC2394881IiJ
        public AppListUploadType getAppListUploadType() {
            AppListUploadType appListUploadType = this.appListUploadType_;
            if (appListUploadType == null) {
                return AppListUploadType.getDefaultInstance();
            }
            return appListUploadType;
        }

        @Override // X.InterfaceC2394881IiJ
        public AudioInfo getAudioInfo() {
            AudioInfo audioInfo = this.audioInfo_;
            if (audioInfo == null) {
                return AudioInfo.getDefaultInstance();
            }
            return audioInfo;
        }

        @Override // X.InterfaceC2394881IiJ
        public Font getFont() {
            Font font = this.font_;
            if (font == null) {
                return Font.getDefaultInstance();
            }
            return font;
        }

        @Override // X.InterfaceC2394881IiJ
        public FontInfo getFontInfo() {
            FontInfo fontInfo = this.fontInfo_;
            if (fontInfo == null) {
                return FontInfo.getDefaultInstance();
            }
            return fontInfo;
        }

        @Override // X.InterfaceC2394881IiJ
        public ModelInfo getModelInfo() {
            ModelInfo modelInfo = this.modelInfo_;
            if (modelInfo == null) {
                return ModelInfo.getDefaultInstance();
            }
            return modelInfo;
        }

        @Override // X.InterfaceC2394881IiJ
        public PreinstallPath getPreinstallPath() {
            PreinstallPath preinstallPath = this.preinstallPath_;
            if (preinstallPath == null) {
                return PreinstallPath.getDefaultInstance();
            }
            return preinstallPath;
        }

        @Override // X.InterfaceC2394881IiJ
        public Theme getTheme() {
            Theme theme = this.theme_;
            if (theme == null) {
                return Theme.getDefaultInstance();
            }
            return theme;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJJ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(RestartUploadInfo.class, C2396301Ikb.class);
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
        public C2396301Ikb toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396301Ikb();
            }
            C2396301Ikb c2396301Ikb = new C2396301Ikb();
            c2396301Ikb.mergeFrom(this);
            return c2396301Ikb;
        }

        public RestartUploadInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.simSerial_ = Collections.emptyList();
            this.appList_ = Collections.emptyList();
            this.recentAppList_ = Collections.emptyList();
            this.networkTypes_ = Collections.emptyList();
            this.deviceUuidList_ = Collections.emptyList();
            this.appLocationInfoList_ = Collections.emptyList();
            this.preinstallFileList_ = Collections.emptyList();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396301Ikb newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.simSerial_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.simSerial_.get(i2));
            }
            for (int i3 = 0; i3 < this.appList_.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(5, this.appList_.get(i3));
            }
            for (int i4 = 0; i4 < this.recentAppList_.size(); i4++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(6, this.recentAppList_.get(i4));
            }
            for (int i5 = 0; i5 < this.networkTypes_.size(); i5++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(7, this.networkTypes_.get(i5));
            }
            if (this.font_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(8, getFont());
            }
            if (this.theme_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(9, getTheme());
            }
            if (this.appIconLocation_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(10, getAppIconLocation());
            }
            if (this.appListNotUploadReason_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(11, getAppListNotUploadReason());
            }
            if (this.audioInfo_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(12, getAudioInfo());
            }
            if (this.fontInfo_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(13, getFontInfo());
            }
            if (this.appListUploadType_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(14, getAppListUploadType());
            }
            for (int i6 = 0; i6 < this.deviceUuidList_.size(); i6++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(17, this.deviceUuidList_.get(i6));
            }
            for (int i7 = 0; i7 < this.appLocationInfoList_.size(); i7++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(18, this.appLocationInfoList_.get(i7));
            }
            if (this.modelInfo_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(19, getModelInfo());
            }
            for (int i8 = 0; i8 < this.preinstallFileList_.size(); i8++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(20, this.preinstallFileList_.get(i8));
            }
            if (this.preinstallPath_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(21, getPreinstallPath());
            }
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptorForType().hashCode();
            if (getSimSerialCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSimSerialList().hashCode();
            }
            if (getAppListCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getAppListList().hashCode();
            }
            if (getRecentAppListCount() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + getRecentAppListList().hashCode();
            }
            if (getNetworkTypesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getNetworkTypesList().hashCode();
            }
            if (hasFont()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + getFont().hashCode();
            }
            if (hasTheme()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getTheme().hashCode();
            }
            if (hasAppIconLocation()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + getAppIconLocation().hashCode();
            }
            if (hasAppListNotUploadReason()) {
                iHashCode = (((iHashCode * 37) + 11) * 53) + getAppListNotUploadReason().hashCode();
            }
            if (hasAudioInfo()) {
                iHashCode = (((iHashCode * 37) + 12) * 53) + getAudioInfo().hashCode();
            }
            if (hasFontInfo()) {
                iHashCode = (((iHashCode * 37) + 13) * 53) + getFontInfo().hashCode();
            }
            if (hasAppListUploadType()) {
                iHashCode = (((iHashCode * 37) + 14) * 53) + getAppListUploadType().hashCode();
            }
            if (getDeviceUuidListCount() > 0) {
                iHashCode = (((iHashCode * 37) + 17) * 53) + getDeviceUuidListList().hashCode();
            }
            if (getAppLocationInfoListCount() > 0) {
                iHashCode = (((iHashCode * 37) + 18) * 53) + getAppLocationInfoListList().hashCode();
            }
            if (hasModelInfo()) {
                iHashCode = (((iHashCode * 37) + 19) * 53) + getModelInfo().hashCode();
            }
            if (getPreinstallFileListCount() > 0) {
                iHashCode = (((iHashCode * 37) + 20) * 53) + getPreinstallFileListList().hashCode();
            }
            if (hasPreinstallPath()) {
                iHashCode = (((iHashCode * 37) + 21) * 53) + getPreinstallPath().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public RestartUploadInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396301Ikb newBuilder(RestartUploadInfo restartUploadInfo) {
            C2396301Ikb builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(restartUploadInfo);
            return builder;
        }

        @Override // X.InterfaceC2394881IiJ
        public InstallApp getAppList(int i) {
            return this.appList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394791IiA getAppListOrBuilder(int i) {
            return this.appList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public AppLocationInfo getAppLocationInfoList(int i) {
            return this.appLocationInfoList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394591Ihq getAppLocationInfoListOrBuilder(int i) {
            return this.appLocationInfoList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public DeviceUuid getDeviceUuidList(int i) {
            return this.deviceUuidList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394611Ihs getDeviceUuidListOrBuilder(int i) {
            return this.deviceUuidList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public NetworkType getNetworkTypes(int i) {
            return this.networkTypes_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394561Ihn getNetworkTypesOrBuilder(int i) {
            return this.networkTypes_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public PreinstallFile getPreinstallFileList(int i) {
            return this.preinstallFileList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394661Ihx getPreinstallFileListOrBuilder(int i) {
            return this.preinstallFileList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public RecentApp getRecentAppList(int i) {
            return this.recentAppList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394681Ihz getRecentAppListOrBuilder(int i) {
            return this.recentAppList_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public SimSerial getSimSerial(int i) {
            return this.simSerial_.get(i);
        }

        @Override // X.InterfaceC2394881IiJ
        public InterfaceC2394671Ihy getSimSerialOrBuilder(int i) {
            return this.simSerial_.get(i);
        }

        public static RestartUploadInfo parseDelimitedFrom(InputStream inputStream) {
            return (RestartUploadInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396301Ikb newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396301Ikb(builderParent);
        }

        public static RestartUploadInfo parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static RestartUploadInfo parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:107:0x01b0  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:116:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x01cc  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x019e  */
        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean equals(java.lang.Object r4) {
            /*
                Method dump skipped, instructions count: 469
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.usergrowth.data.deviceinfo.DeviceInfo.RestartUploadInfo.equals(java.lang.Object):boolean");
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            for (int i = 0; i < this.simSerial_.size(); i++) {
                codedOutputStream.writeMessage(1, this.simSerial_.get(i));
            }
            for (int i2 = 0; i2 < this.appList_.size(); i2++) {
                codedOutputStream.writeMessage(5, this.appList_.get(i2));
            }
            for (int i3 = 0; i3 < this.recentAppList_.size(); i3++) {
                codedOutputStream.writeMessage(6, this.recentAppList_.get(i3));
            }
            for (int i4 = 0; i4 < this.networkTypes_.size(); i4++) {
                codedOutputStream.writeMessage(7, this.networkTypes_.get(i4));
            }
            if (this.font_ != null) {
                codedOutputStream.writeMessage(8, getFont());
            }
            if (this.theme_ != null) {
                codedOutputStream.writeMessage(9, getTheme());
            }
            if (this.appIconLocation_ != null) {
                codedOutputStream.writeMessage(10, getAppIconLocation());
            }
            if (this.appListNotUploadReason_ != null) {
                codedOutputStream.writeMessage(11, getAppListNotUploadReason());
            }
            if (this.audioInfo_ != null) {
                codedOutputStream.writeMessage(12, getAudioInfo());
            }
            if (this.fontInfo_ != null) {
                codedOutputStream.writeMessage(13, getFontInfo());
            }
            if (this.appListUploadType_ != null) {
                codedOutputStream.writeMessage(14, getAppListUploadType());
            }
            for (int i5 = 0; i5 < this.deviceUuidList_.size(); i5++) {
                codedOutputStream.writeMessage(17, this.deviceUuidList_.get(i5));
            }
            for (int i6 = 0; i6 < this.appLocationInfoList_.size(); i6++) {
                codedOutputStream.writeMessage(18, this.appLocationInfoList_.get(i6));
            }
            if (this.modelInfo_ != null) {
                codedOutputStream.writeMessage(19, getModelInfo());
            }
            for (int i7 = 0; i7 < this.preinstallFileList_.size(); i7++) {
                codedOutputStream.writeMessage(20, this.preinstallFileList_.get(i7));
            }
            if (this.preinstallPath_ != null) {
                codedOutputStream.writeMessage(21, getPreinstallPath());
            }
        }

        public static RestartUploadInfo parseFrom(CodedInputStream codedInputStream) {
            return (RestartUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RestartUploadInfo parseFrom(InputStream inputStream) {
            return (RestartUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RestartUploadInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RestartUploadInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RestartUploadInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RestartUploadInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RestartUploadInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RestartUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static RestartUploadInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RestartUploadInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RestartUploadInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            boolean z = false;
            int i = 0;
            while (true) {
                if (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    z = true;
                                case 10:
                                    if ((i & 1) != 1) {
                                        this.simSerial_ = new ArrayList();
                                        i |= 1;
                                    }
                                    this.simSerial_.add(codedInputStream.readMessage(SimSerial.parser(), extensionRegistryLite));
                                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                    if ((i & 2) != 2) {
                                        this.appList_ = new ArrayList();
                                        i |= 2;
                                    }
                                    this.appList_.add(codedInputStream.readMessage(InstallApp.parser(), extensionRegistryLite));
                                case 50:
                                    if ((i & 4) != 4) {
                                        this.recentAppList_ = new ArrayList();
                                        i |= 4;
                                    }
                                    this.recentAppList_.add(codedInputStream.readMessage(RecentApp.parser(), extensionRegistryLite));
                                case 58:
                                    if ((i & 8) != 8) {
                                        this.networkTypes_ = new ArrayList();
                                        i |= 8;
                                    }
                                    this.networkTypes_.add(codedInputStream.readMessage(NetworkType.parser(), extensionRegistryLite));
                                case 66:
                                    Font font = this.font_;
                                    C2396341Ikf builder = font != null ? font.toBuilder() : null;
                                    Font font2 = (Font) codedInputStream.readMessage(Font.parser(), extensionRegistryLite);
                                    this.font_ = font2;
                                    if (builder != null) {
                                        builder.mergeFrom(font2);
                                        this.font_ = builder.buildPartial();
                                    }
                                case 74:
                                    Theme theme = this.theme_;
                                    C2396351Ikg builder2 = theme != null ? theme.toBuilder() : null;
                                    Theme theme2 = (Theme) codedInputStream.readMessage(Theme.parser(), extensionRegistryLite);
                                    this.theme_ = theme2;
                                    if (builder2 != null) {
                                        builder2.mergeFrom(theme2);
                                        this.theme_ = builder2.buildPartial();
                                    }
                                case 82:
                                    AppIconLocation appIconLocation = this.appIconLocation_;
                                    C2396321Ikd builder3 = appIconLocation != null ? appIconLocation.toBuilder() : null;
                                    AppIconLocation appIconLocation2 = (AppIconLocation) codedInputStream.readMessage(AppIconLocation.parser(), extensionRegistryLite);
                                    this.appIconLocation_ = appIconLocation2;
                                    if (builder3 != null) {
                                        builder3.mergeFrom(appIconLocation2);
                                        this.appIconLocation_ = builder3.buildPartial();
                                    }
                                case 90:
                                    AppListNotUploadReason appListNotUploadReason = this.appListNotUploadReason_;
                                    C2396371Iki builder4 = appListNotUploadReason != null ? appListNotUploadReason.toBuilder() : null;
                                    AppListNotUploadReason appListNotUploadReason2 = (AppListNotUploadReason) codedInputStream.readMessage(AppListNotUploadReason.parser(), extensionRegistryLite);
                                    this.appListNotUploadReason_ = appListNotUploadReason2;
                                    if (builder4 != null) {
                                        builder4.mergeFrom(appListNotUploadReason2);
                                        this.appListNotUploadReason_ = builder4.buildPartial();
                                    }
                                case 98:
                                    AudioInfo audioInfo = this.audioInfo_;
                                    C2396361Ikh builder5 = audioInfo != null ? audioInfo.toBuilder() : null;
                                    AudioInfo audioInfo2 = (AudioInfo) codedInputStream.readMessage(AudioInfo.parser(), extensionRegistryLite);
                                    this.audioInfo_ = audioInfo2;
                                    if (builder5 != null) {
                                        builder5.mergeFrom(audioInfo2);
                                        this.audioInfo_ = builder5.buildPartial();
                                    }
                                case 106:
                                    FontInfo fontInfo = this.fontInfo_;
                                    C2396331Ike builder6 = fontInfo != null ? fontInfo.toBuilder() : null;
                                    FontInfo fontInfo2 = (FontInfo) codedInputStream.readMessage(FontInfo.parser(), extensionRegistryLite);
                                    this.fontInfo_ = fontInfo2;
                                    if (builder6 != null) {
                                        builder6.mergeFrom(fontInfo2);
                                        this.fontInfo_ = builder6.buildPartial();
                                    }
                                case 114:
                                    AppListUploadType appListUploadType = this.appListUploadType_;
                                    C2396381Ikj builder7 = appListUploadType != null ? appListUploadType.toBuilder() : null;
                                    AppListUploadType appListUploadType2 = (AppListUploadType) codedInputStream.readMessage(AppListUploadType.parser(), extensionRegistryLite);
                                    this.appListUploadType_ = appListUploadType2;
                                    if (builder7 != null) {
                                        builder7.mergeFrom(appListUploadType2);
                                        this.appListUploadType_ = builder7.buildPartial();
                                    }
                                case 138:
                                    if ((i & 2048) != 2048) {
                                        this.deviceUuidList_ = new ArrayList();
                                        i |= 2048;
                                    }
                                    this.deviceUuidList_.add(codedInputStream.readMessage(DeviceUuid.parser(), extensionRegistryLite));
                                case 146:
                                    if ((i & 4096) != 4096) {
                                        this.appLocationInfoList_ = new ArrayList();
                                        i |= 4096;
                                    }
                                    this.appLocationInfoList_.add(codedInputStream.readMessage(AppLocationInfo.parser(), extensionRegistryLite));
                                case 154:
                                    ModelInfo modelInfo = this.modelInfo_;
                                    C2396281IkZ builder8 = modelInfo != null ? modelInfo.toBuilder() : null;
                                    ModelInfo modelInfo2 = (ModelInfo) codedInputStream.readMessage(ModelInfo.parser(), extensionRegistryLite);
                                    this.modelInfo_ = modelInfo2;
                                    if (builder8 != null) {
                                        builder8.mergeFrom(modelInfo2);
                                        this.modelInfo_ = builder8.buildPartial();
                                    }
                                case 162:
                                    if ((i & 16384) != 16384) {
                                        this.preinstallFileList_ = new ArrayList();
                                        i |= 16384;
                                    }
                                    this.preinstallFileList_.add(codedInputStream.readMessage(PreinstallFile.parser(), extensionRegistryLite));
                                case 170:
                                    PreinstallPath preinstallPath = this.preinstallPath_;
                                    C2396291Ika builder9 = preinstallPath != null ? preinstallPath.toBuilder() : null;
                                    PreinstallPath preinstallPath2 = (PreinstallPath) codedInputStream.readMessage(PreinstallPath.parser(), extensionRegistryLite);
                                    this.preinstallPath_ = preinstallPath2;
                                    if (builder9 != null) {
                                        builder9.mergeFrom(preinstallPath2);
                                        this.preinstallPath_ = builder9.buildPartial();
                                    }
                                default:
                                    if (!codedInputStream.skipField(tag)) {
                                        z = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$RestartUploadInfo", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$RestartUploadInfo", "<i", "java/io/IOException", ProfileManager.VERSION);
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                            invalidProtocolBufferException.setUnfinishedMessage(this);
                            throw invalidProtocolBufferException;
                        }
                    } finally {
                        if ((i & 1) == 1) {
                            this.simSerial_ = Collections.unmodifiableList(this.simSerial_);
                        }
                        if ((i & 2) == 2) {
                            this.appList_ = Collections.unmodifiableList(this.appList_);
                        }
                        if ((i & 4) == 4) {
                            this.recentAppList_ = Collections.unmodifiableList(this.recentAppList_);
                        }
                        if ((i & 8) == 8) {
                            this.networkTypes_ = Collections.unmodifiableList(this.networkTypes_);
                        }
                        if ((i & 2048) == 2048) {
                            this.deviceUuidList_ = Collections.unmodifiableList(this.deviceUuidList_);
                        }
                        if ((i & 4096) == 4096) {
                            this.appLocationInfoList_ = Collections.unmodifiableList(this.appLocationInfoList_);
                        }
                        if ((i & 16384) == 16384) {
                            this.preinstallFileList_ = Collections.unmodifiableList(this.preinstallFileList_);
                        }
                        makeExtensionsImmutable();
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static final class SimSerial extends GeneratedMessageV3 implements InterfaceC2394671Ihy {
        public static final SimSerial DEFAULT_INSTANCE = new SimSerial();
        public static final Parser<SimSerial> PARSER = new AbstractParser<SimSerial>() { // from class: X.1Ijl
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.SimSerial(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public byte memoizedIsInitialized;
        public volatile Object simSerialNumber_;

        public static SimSerial getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIIIIZZ;
        }

        public static Parser<SimSerial> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public SimSerial getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<SimSerial> getParserForType() {
            return PARSER;
        }

        public static C2396221IkT newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public SimSerial() {
            this.memoizedIsInitialized = (byte) -1;
            this.simSerialNumber_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIIIZ;
            fieldAccessorTable.ensureFieldAccessorsInitialized(SimSerial.class, C2396221IkT.class);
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getSimSerialNumberBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.simSerialNumber_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // X.InterfaceC2394671Ihy
        public String getSimSerialNumber() {
            Object obj = this.simSerialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.simSerialNumber_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394671Ihy
        public ByteString getSimSerialNumberBytes() {
            Object obj = this.simSerialNumber_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.simSerialNumber_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396221IkT toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396221IkT();
            }
            C2396221IkT c2396221IkT = new C2396221IkT();
            c2396221IkT.mergeFrom(this);
            return c2396221IkT;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getSimSerialNumber().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396221IkT newBuilderForType() {
            return newBuilder();
        }

        public static C2396221IkT newBuilder(SimSerial simSerial) {
            C2396221IkT builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(simSerial);
            return builder;
        }

        public static SimSerial parseDelimitedFrom(InputStream inputStream) {
            return (SimSerial) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SimSerial parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public SimSerial(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SimSerial parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SimSerial)) {
                return super.equals(obj);
            }
            if (getSimSerialNumber().equals(((SimSerial) obj).getSimSerialNumber())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getSimSerialNumberBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.simSerialNumber_);
            }
        }

        public static SimSerial parseFrom(CodedInputStream codedInputStream) {
            return (SimSerial) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SimSerial parseFrom(InputStream inputStream) {
            return (SimSerial) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396221IkT newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396221IkT(builderParent);
        }

        public static SimSerial parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SimSerial) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public SimSerial(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag == 0) {
                            break;
                        }
                        if (tag != 10) {
                            if (!codedInputStream.skipField(tag)) {
                                break;
                            }
                        } else {
                            this.simSerialNumber_ = codedInputStream.readStringRequireUtf8();
                        }
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$SimSerial", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$SimSerial", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static SimSerial parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SimSerial parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SimSerial parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SimSerial) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static SimSerial parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SimSerial) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }
    }

    public static final class Theme extends GeneratedMessageV3 implements InterfaceC2394641Ihv {
        public static final Theme DEFAULT_INSTANCE = new Theme();
        public static final Parser<Theme> PARSER = new AbstractParser<Theme>() { // from class: X.1Ik7
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo.Theme(codedInputStream, extensionRegistryLite);
            }
        };
        public static final long serialVersionUID = 0;
        public volatile Object detail_;
        public volatile Object digest_;
        public byte memoizedIsInitialized;

        public static Theme getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceInfo.LJIILJJIL;
        }

        public static Parser<Theme> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public Theme getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<Theme> getParserForType() {
            return PARSER;
        }

        public static C2396351Ikg newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = DeviceInfo.LJIILL;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Theme.class, C2396351Ikg.class);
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

        public Theme() {
            this.memoizedIsInitialized = (byte) -1;
            this.digest_ = "";
            this.detail_ = "";
        }

        @Override // X.InterfaceC2394641Ihv
        public String getDetail() {
            Object obj = this.detail_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.detail_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394641Ihv
        public ByteString getDetailBytes() {
            Object obj = this.detail_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.detail_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // X.InterfaceC2394641Ihv
        public String getDigest() {
            Object obj = this.digest_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.digest_ = stringUtf8;
            return stringUtf8;
        }

        @Override // X.InterfaceC2394641Ihv
        public ByteString getDigestBytes() {
            Object obj = this.digest_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.digest_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396351Ikg toBuilder() {
            C2394851IiG c2394851IiG = null;
            if (this == DEFAULT_INSTANCE) {
                return new C2396351Ikg();
            }
            C2396351Ikg c2396351Ikg = new C2396351Ikg();
            c2396351Ikg.mergeFrom(this);
            return c2396351Ikg;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!getDigestBytes().isEmpty()) {
                iComputeStringSize = 0 + GeneratedMessageV3.computeStringSize(1, this.digest_);
            }
            if (!getDetailBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.detail_);
            }
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptorForType().hashCode()) * 37) + 1) * 53) + getDigest().hashCode()) * 37) + 2) * 53) + getDetail().hashCode()) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public C2396351Ikg newBuilderForType() {
            return newBuilder();
        }

        public Theme(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static C2396351Ikg newBuilder(Theme theme) {
            C2396351Ikg builder = DEFAULT_INSTANCE.toBuilder();
            builder.mergeFrom(theme);
            return builder;
        }

        public static Theme parseDelimitedFrom(InputStream inputStream) {
            return (Theme) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Theme)) {
                return super.equals(obj);
            }
            Theme theme = (Theme) obj;
            if (getDigest().equals(theme.getDigest()) && getDetail().equals(theme.getDetail())) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!getDigestBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.digest_);
            }
            if (!getDetailBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.detail_);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public C2396351Ikg newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new C2396351Ikg(builderParent);
        }

        public static Theme parseFrom(CodedInputStream codedInputStream) {
            return (Theme) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Theme parseFrom(InputStream inputStream) {
            return (Theme) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Theme parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        public static Theme parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static Theme parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Theme) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Theme parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Theme parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Theme parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Theme) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public Theme(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            while (true) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0) {
                                break;
                            }
                            if (tag != 10) {
                                if (tag != 18) {
                                    if (!codedInputStream.skipField(tag)) {
                                        break;
                                    }
                                } else {
                                    this.detail_ = codedInputStream.readStringRequireUtf8();
                                }
                            } else {
                                this.digest_ = codedInputStream.readStringRequireUtf8();
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfo$Theme", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.DeviceInfo$Theme", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    makeExtensionsImmutable();
                }
            }
        }

        public static Theme parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Theme) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }
    }

    static {
        Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0010DeviceInfo.proto\u0012\ndeviceinfo\"\u001e\n\u000ePreinstallPath\u0012\f\n\u0004path\u0018\u0001 \u0001(\t\"\u001a\n\tModelInfo\u0012\r\n\u0005model\u0018\u0001 \u0001(\t\"\u001e\n\u000ePreinstallFile\u0012\f\n\u0004file\u0018\u0001 \u0001(\t\"\u001f\n\u000fAppLocationInfo\u0012\f\n\u0004info\u0018\u0001 \u0001(\t\"$\n\tSimSerial\u0012\u0017\n\u000fsimSerialNumber\u0018\u0001 \u0001(\t\"È\u0001\n\nInstallApp\u0012\u0013\n\u000bpackageName\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bversionName\u0018\u0004 \u0001(\t\u0012\u0017\n\u000flongVersionCode\u0018\u0005 \u0001(\u0003\u0012\u0016\n\u000eappVersionCode\u0018\u0006 \u0001(\u0003\u0012\u000f\n\u0007appName\u0018\u0007 \u0001(\t\u0012\u000f\n\u0007appType\u0018\n \u0001(\u0005\u0012\u0013\n\u000bisInstalled\u0018\f \u0001(\u0005\u0012\u0015\n\rappSigningMD5\u0018\r \u0001(\t\u0012\u0011\n\tappScheme\u0018\u000e \u0001(\t\"&\n\u0004", "Font\u0012\u000e\n\u0006digest\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006detail\u0018\u0002 \u0001(\t\"'\n\u0005Theme\u0012\u000e\n\u0006digest\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006detail\u0018\u0002 \u0001(\t\"p\n\u000fAppIconLocation\u0012\u0014\n\flauncherName\u0018\u0001 \u0001(\t\u0012\u0014\n\ficonLocation\u0018\u0002 \u0001(\t\u0012\u0010\n\bcurrentX\u0018\u0003 \u0001(\u0003\u0012\r\n\u0005width\u0018\u0004 \u0001(\u0003\u0012\u0010\n\breferrer\u0018\u0005 \u0001(\t\" \n\tRecentApp\u0012\u0013\n\u000bpackageName\u0018\u0001 \u0001(\t\"@\n\nDeviceUuid\u0012\f\n\u0004uuid\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bpackageName\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007genTime\u0018\u0003 \u0001(\u0003\"\u008b\u0006\n\u0011RestartUploadInfo\u0012(\n\tsimSerial\u0018\u0001 \u0003(\u000b2\u0015.deviceinfo.SimSerial\u0012'\n\u0007appList\u0018\u0005 \u0003(\u000b2\u0016.deviceinfo.InstallApp\u0012,\n\r", "recentAppList\u0018\u0006 \u0003(\u000b2\u0015.deviceinfo.RecentApp\u0012-\n\fnetworkTypes\u0018\u0007 \u0003(\u000b2\u0017.deviceinfo.NetworkType\u0012\u001e\n\u0004font\u0018\b \u0001(\u000b2\u0010.deviceinfo.Font\u0012 \n\u0005theme\u0018\t \u0001(\u000b2\u0011.deviceinfo.Theme\u00124\n\u000fappIconLocation\u0018\n \u0001(\u000b2\u001b.deviceinfo.AppIconLocation\u0012B\n\u0016appListNotUploadReason\u0018\u000b \u0001(\u000b2\".deviceinfo.AppListNotUploadReason\u0012(\n\taudioInfo\u0018\f \u0001(\u000b2\u0015.deviceinfo.AudioInfo\u0012&\n\bfontInfo\u0018\r \u0001(\u000b2\u0014.deviceinfo.FontInfo\u00128\n\u0011appListUploadType\u0018\u000e \u0001(\u000b2\u001d.deviceinfo.", "AppListUploadType\u0012.\n\u000edeviceUuidList\u0018\u0011 \u0003(\u000b2\u0016.deviceinfo.DeviceUuid\u00128\n\u0013appLocationInfoList\u0018\u0012 \u0003(\u000b2\u001b.deviceinfo.AppLocationInfo\u0012(\n\tmodelInfo\u0018\u0013 \u0001(\u000b2\u0015.deviceinfo.ModelInfo\u00126\n\u0012preinstallFileList\u0018\u0014 \u0003(\u000b2\u001a.deviceinfo.PreinstallFile\u00122\n\u000epreinstallPath\u0018\u0015 \u0001(\u000b2\u001a.deviceinfo.PreinstallPath\"x\n\u0016AppListNotUploadReason\u0012 \n\u0018noAppListForGmsInstalled\u0018\u0001 \u0001(\u0005\u0012 \n\u0018noAppListForGpsInstalled\u0018\u0002 \u0001(\u0005\u0012\u001a\n\u0012noAppListForNoDiff\u0018\u0003 \u0001(\u0005\"e\n\tA", "udioInfo\u0012\u0012\n\naudioValue\u0018\u0001 \u0001(\u0005\u0012\u0014\n\faudioPercent\u0018\u0002 \u0001(\u0002\u0012\f\n\u0004mute\u0018\u0003 \u0001(\u0005\u0012\u000f\n\u0007vibrate\u0018\u0004 \u0001(\u0005\u0012\u000f\n\u0007headSet\u0018\u0005 \u0001(\u0005\"4\n\bFontInfo\u0012\u0011\n\tfontScale\u0018\u0001 \u0001(\u0002\u0012\u0015\n\rfontSizeUnify\u0018\u0002 \u0001(\t\"/\n\u0011AppListUploadType\u0012\u001a\n\u0012collectAppListType\u0018\u0001 \u0001(\u0005\"\u001b\n\u000bNetworkType\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"'\n\u0004Gyro\u0012\t\n\u0001x\u0018\u0001 \u0001(\u0002\u0012\t\n\u0001y\u0018\u0002 \u0001(\u0002\u0012\t\n\u0001z\u0018\u0003 \u0001(\u0002\"/\n\fAcceleration\u0012\t\n\u0001x\u0018\u0001 \u0001(\u0002\u0012\t\n\u0001y\u0018\u0002 \u0001(\u0002\u0012\t\n\u0001z\u0018\u0003 \u0001(\u0002\"`\n\u000eCronUploadInfo\u0012\u001e\n\u0004gyro\u0018\u0002 \u0001(\u000b2\u0010.deviceinfo.Gyro\u0012.\n\facceleration\u0018\u0003 \u0001(\u000b2\u0018.devic", "einfo.AccelerationB6\n(com.bytedance.usergrowth.data.deviceinfoB\nDeviceInfob\u0006proto3"}, new Descriptors.FileDescriptor[0], new Descriptors.FileDescriptor.InternalDescriptorAssigner() { // from class: X.1IiG
            @Override // com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner
            public final ExtensionRegistry assignDescriptors(Descriptors.FileDescriptor fileDescriptor) {
                DeviceInfo.LJJJ = fileDescriptor;
                return null;
            }
        });
        Descriptors.Descriptor descriptor = LJJJ.getMessageTypes().get(0);
        LIZ = descriptor;
        LIZIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor, new String[]{"Path"});
        Descriptors.Descriptor descriptor2 = LJJJ.getMessageTypes().get(1);
        LIZJ = descriptor2;
        LIZLLL = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Model"});
        Descriptors.Descriptor descriptor3 = LJJJ.getMessageTypes().get(2);
        LJ = descriptor3;
        LJFF = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"File"});
        Descriptors.Descriptor descriptor4 = LJJJ.getMessageTypes().get(3);
        LJI = descriptor4;
        LJII = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Info"});
        Descriptors.Descriptor descriptor5 = LJJJ.getMessageTypes().get(4);
        LJIIIIZZ = descriptor5;
        LJIIIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"SimSerialNumber"});
        Descriptors.Descriptor descriptor6 = LJJJ.getMessageTypes().get(5);
        LJIIJ = descriptor6;
        LJIIJJI = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"PackageName", "VersionName", "LongVersionCode", "AppVersionCode", "AppName", "AppType", "IsInstalled", "AppSigningMD5", "AppScheme"});
        Descriptors.Descriptor descriptor7 = LJJJ.getMessageTypes().get(6);
        LJIIL = descriptor7;
        LJIILIIL = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Digest", "Detail"});
        Descriptors.Descriptor descriptor8 = LJJJ.getMessageTypes().get(7);
        LJIILJJIL = descriptor8;
        LJIILL = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"Digest", "Detail"});
        Descriptors.Descriptor descriptor9 = LJJJ.getMessageTypes().get(8);
        LJIILLIIL = descriptor9;
        LJIIZILJ = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"LauncherName", "IconLocation", "CurrentX", "Width", "Referrer"});
        Descriptors.Descriptor descriptor10 = LJJJ.getMessageTypes().get(9);
        LJIJ = descriptor10;
        LJIJI = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"PackageName"});
        Descriptors.Descriptor descriptor11 = LJJJ.getMessageTypes().get(10);
        LJIJJ = descriptor11;
        LJIJJLI = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"Uuid", "PackageName", "GenTime"});
        Descriptors.Descriptor descriptor12 = LJJJ.getMessageTypes().get(11);
        LJIL = descriptor12;
        LJJ = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"SimSerial", "AppList", "RecentAppList", "NetworkTypes", "Font", "Theme", "AppIconLocation", "AppListNotUploadReason", "AudioInfo", "FontInfo", "AppListUploadType", "DeviceUuidList", "AppLocationInfoList", "ModelInfo", "PreinstallFileList", "PreinstallPath"});
        Descriptors.Descriptor descriptor13 = LJJJ.getMessageTypes().get(12);
        LJJI = descriptor13;
        LJJIFFI = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"NoAppListForGmsInstalled", "NoAppListForGpsInstalled", "NoAppListForNoDiff"});
        Descriptors.Descriptor descriptor14 = LJJJ.getMessageTypes().get(13);
        LJJII = descriptor14;
        LJJIII = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"AudioValue", "AudioPercent", "Mute", "Vibrate", "HeadSet"});
        Descriptors.Descriptor descriptor15 = LJJJ.getMessageTypes().get(14);
        LJJIIJ = descriptor15;
        LJJIIJZLJL = new GeneratedMessageV3.FieldAccessorTable(descriptor15, new String[]{"FontScale", "FontSizeUnify"});
        Descriptors.Descriptor descriptor16 = LJJJ.getMessageTypes().get(15);
        LJJIIZ = descriptor16;
        LJJIIZI = new GeneratedMessageV3.FieldAccessorTable(descriptor16, new String[]{"CollectAppListType"});
        Descriptors.Descriptor descriptor17 = LJJJ.getMessageTypes().get(16);
        LJJIJ = descriptor17;
        LJJIJIIJI = new GeneratedMessageV3.FieldAccessorTable(descriptor17, new String[]{"Name"});
        Descriptors.Descriptor descriptor18 = LJJJ.getMessageTypes().get(17);
        LJJIJIIJIL = descriptor18;
        LJJIJIL = new GeneratedMessageV3.FieldAccessorTable(descriptor18, new String[]{"X", "Y", "Z"});
        Descriptors.Descriptor descriptor19 = LJJJ.getMessageTypes().get(18);
        LJJIJL = descriptor19;
        LJJIJLIJ = new GeneratedMessageV3.FieldAccessorTable(descriptor19, new String[]{"X", "Y", "Z"});
        Descriptors.Descriptor descriptor20 = LJJJ.getMessageTypes().get(19);
        LJJIL = descriptor20;
        LJJIZ = new GeneratedMessageV3.FieldAccessorTable(descriptor20, new String[]{"Gyro", "Acceleration"});
    }
}
