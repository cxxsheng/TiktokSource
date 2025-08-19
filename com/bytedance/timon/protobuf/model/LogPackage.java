package com.bytedance.timon.protobuf.model;

import X.C1HX5;
import X.C1HX8;
import X.C1HX9;
import X.C1HXA;
import X.InterfaceC19518111Hs;
import X.InterfaceC19518211Ht;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.LogPackage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes48.dex */
public final class LogPackage extends GeneratedMessageV3 implements C1HX8 {
    public static final LogPackage DEFAULT_INSTANCE = new LogPackage();
    public static final Parser<LogPackage> PARSER = new AbstractParser<LogPackage>() { // from class: X.1HX9
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return new LogPackage(codedInputStream, extensionRegistryLite);
        }
    };
    public static final long serialVersionUID = 0;
    public List<TimonAction> actions_;
    public List<TimonLog> logs_;
    public byte memoizedIsInitialized;
    public int stackTreeMemoizedSerializedSize;
    public List<Integer> stackTree_;

    public static LogPackage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LJI;
    }

    public static Parser<LogPackage> parser() {
        return PARSER;
    }

    @Override // X.C1HX8
    public List<TimonAction> getActionsList() {
        return this.actions_;
    }

    @Override // X.C1HX8
    public List<? extends InterfaceC19518111Hs> getActionsOrBuilderList() {
        return this.actions_;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public LogPackage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // X.C1HX8
    public List<TimonLog> getLogsList() {
        return this.logs_;
    }

    @Override // X.C1HX8
    public List<? extends InterfaceC19518211Ht> getLogsOrBuilderList() {
        return this.logs_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<LogPackage> getParserForType() {
        return PARSER;
    }

    @Override // X.C1HX8
    public List<Integer> getStackTreeList() {
        return this.stackTree_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    public static LogPackage parseFrom(CodedInputStream codedInputStream) {
        return (LogPackage) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static C1HXA newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    @Override // X.C1HX8
    public int getActionsCount() {
        return this.actions_.size();
    }

    @Override // X.C1HX8
    public int getLogsCount() {
        return this.logs_.size();
    }

    @Override // X.C1HX8
    public int getStackTreeCount() {
        return this.stackTree_.size();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LJII;
        fieldAccessorTable.ensureFieldAccessorsInitialized(LogPackage.class, C1HXA.class);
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

    public LogPackage() {
        this.stackTreeMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.logs_ = Collections.emptyList();
        this.actions_ = Collections.emptyList();
        this.stackTree_ = Collections.emptyList();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C1HXA toBuilder() {
        C1HX9 c1hx9 = null;
        if (this == DEFAULT_INSTANCE) {
            return new C1HXA();
        }
        C1HXA c1hxa = new C1HXA();
        c1hxa.mergeFrom(this);
        return c1hxa;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C1HXA newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = 0;
        for (int i2 = 0; i2 < this.logs_.size(); i2++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.logs_.get(i2));
        }
        for (int i3 = 0; i3 < this.actions_.size(); i3++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.actions_.get(i3));
        }
        int iComputeInt32SizeNoTag = 0;
        for (int i4 = 0; i4 < this.stackTree_.size(); i4++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(this.stackTree_.get(i4).intValue());
        }
        int iComputeInt32SizeNoTag2 = iComputeMessageSize + iComputeInt32SizeNoTag;
        if (!getStackTreeList().isEmpty()) {
            iComputeInt32SizeNoTag2 = iComputeInt32SizeNoTag2 + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag);
        }
        this.stackTreeMemoizedSerializedSize = iComputeInt32SizeNoTag;
        int serializedSize = iComputeInt32SizeNoTag2 + this.unknownFields.getSerializedSize();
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
        if (getLogsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getLogsList().hashCode();
        }
        if (getActionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getActionsList().hashCode();
        }
        if (getStackTreeCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getStackTreeList().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public LogPackage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.stackTreeMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static C1HXA newBuilder(LogPackage logPackage) {
        C1HXA builder = DEFAULT_INSTANCE.toBuilder();
        builder.mergeFrom(logPackage);
        return builder;
    }

    @Override // X.C1HX8
    public TimonAction getActions(int i) {
        return this.actions_.get(i);
    }

    @Override // X.C1HX8
    public InterfaceC19518111Hs getActionsOrBuilder(int i) {
        return this.actions_.get(i);
    }

    @Override // X.C1HX8
    public TimonLog getLogs(int i) {
        return this.logs_.get(i);
    }

    @Override // X.C1HX8
    public InterfaceC19518211Ht getLogsOrBuilder(int i) {
        return this.logs_.get(i);
    }

    @Override // X.C1HX8
    public int getStackTree(int i) {
        return this.stackTree_.get(i).intValue();
    }

    public static LogPackage parseDelimitedFrom(InputStream inputStream) {
        return (LogPackage) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogPackage)) {
            return super.equals(obj);
        }
        LogPackage logPackage = (LogPackage) obj;
        if (getLogsList().equals(logPackage.getLogsList()) && getActionsList().equals(logPackage.getActionsList()) && getStackTreeList().equals(logPackage.getStackTreeList()) && this.unknownFields.equals(logPackage.unknownFields)) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public C1HXA newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new C1HXA(builderParent);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) {
        getSerializedSize();
        for (int i = 0; i < this.logs_.size(); i++) {
            codedOutputStream.writeMessage(1, this.logs_.get(i));
        }
        for (int i2 = 0; i2 < this.actions_.size(); i2++) {
            codedOutputStream.writeMessage(2, this.actions_.get(i2));
        }
        if (getStackTreeList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(26);
            codedOutputStream.writeUInt32NoTag(this.stackTreeMemoizedSerializedSize);
        }
        for (int i3 = 0; i3 < this.stackTree_.size(); i3++) {
            codedOutputStream.writeInt32NoTag(this.stackTree_.get(i3).intValue());
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    public static LogPackage parseFrom(byte[] bArr) {
        return PARSER.parseFrom(bArr);
    }

    public static LogPackage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LogPackage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LogPackage parseFrom(InputStream inputStream) {
        return (LogPackage) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LogPackage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (LogPackage) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LogPackage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static LogPackage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LogPackage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (LogPackage) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LogPackage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LogPackage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (LogPackage) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public LogPackage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        if (extensionRegistryLite != null) {
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            int i = 0;
            while (true) {
                if (z) {
                    break;
                }
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag != 10) {
                                if (tag != 18) {
                                    if (tag != 24) {
                                        if (tag != 26) {
                                            if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                            }
                                        } else {
                                            int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                            if ((i & 4) != 4 && codedInputStream.getBytesUntilLimit() > 0) {
                                                this.stackTree_ = new ArrayList();
                                                i |= 4;
                                            }
                                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                                this.stackTree_.add(Integer.valueOf(codedInputStream.readInt32()));
                                            }
                                            codedInputStream.popLimit(iPushLimit);
                                        }
                                    } else {
                                        if ((i & 4) != 4) {
                                            this.stackTree_ = new ArrayList();
                                            i |= 4;
                                        }
                                        this.stackTree_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                } else {
                                    if ((i & 2) != 2) {
                                        this.actions_ = new ArrayList();
                                        i |= 2;
                                    }
                                    this.actions_.add((TimonAction) codedInputStream.readMessage(TimonAction.parser(), extensionRegistryLite));
                                }
                            } else {
                                if ((i & 1) != 1) {
                                    this.logs_ = new ArrayList();
                                    i |= 1;
                                }
                                this.logs_.add((TimonLog) codedInputStream.readMessage(TimonLog.parser(), extensionRegistryLite));
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.LogPackage", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.tim.protobuf.mo.LogPackage", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    if ((i & 1) == 1) {
                        this.logs_ = Collections.unmodifiableList(this.logs_);
                    }
                    if ((i & 2) == 2) {
                        this.actions_ = Collections.unmodifiableList(this.actions_);
                    }
                    if ((i & 4) == 4) {
                        this.stackTree_ = Collections.unmodifiableList(this.stackTree_);
                    }
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
            return;
        }
        throw null;
    }
}
