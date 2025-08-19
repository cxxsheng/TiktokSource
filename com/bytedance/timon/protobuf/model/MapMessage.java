package com.bytedance.timon.protobuf.model;

import X.C1HX5;
import X.C2363451HWy;
import X.C2363461HWz;
import X.InterfaceC19518011Hr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.MapMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes48.dex */
public final class MapMessage extends GeneratedMessageV3 implements InterfaceC19518011Hr {
    public static final MapMessage DEFAULT_INSTANCE = new MapMessage();
    public static final Parser<MapMessage> PARSER = new AbstractParser<MapMessage>() { // from class: X.1HX0
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return new MapMessage(codedInputStream, extensionRegistryLite);
        }
    };
    public static final long serialVersionUID = 0;
    public MapField<String, String> content_;
    public byte memoizedIsInitialized;

    public static MapMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LJIIIIZZ;
    }

    public static Parser<MapMessage> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public MapMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<MapMessage> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    public static MapMessage parseFrom(InputStream inputStream) {
        return (MapMessage) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static C2363451HWy newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    @Override // X.InterfaceC19518011Hr
    public Map<String, String> getContent() {
        return getContentMap();
    }

    public MapMessage() {
        this.memoizedIsInitialized = (byte) -1;
    }

    @Override // X.InterfaceC19518011Hr
    public int getContentCount() {
        return internalGetContent().getMap().size();
    }

    @Override // X.InterfaceC19518011Hr
    public Map<String, String> getContentMap() {
        return internalGetContent().getMap();
    }

    public MapField<String, String> internalGetContent() {
        MapField<String, String> mapField = this.content_;
        if (mapField == null) {
            return MapField.emptyMapField(C2363461HWz.LIZ);
        }
        return mapField;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LJIIIZ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(MapMessage.class, C2363451HWy.class);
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
    public C2363451HWy toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new C2363451HWy();
        }
        C2363451HWy c2363451HWy = new C2363451HWy();
        c2363451HWy.mergeFrom(this);
        return c2363451HWy;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = 779 + getDescriptor().hashCode();
        if (!internalGetContent().getMap().isEmpty()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + internalGetContent().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C2363451HWy newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = 0;
        for (Map.Entry<String, String> entry : internalGetContent().getMap().entrySet()) {
            MapEntry.Builder<String, String> builderNewBuilderForType = C2363461HWz.LIZ.newBuilderForType();
            builderNewBuilderForType.setKey(entry.getKey());
            builderNewBuilderForType.setValue(entry.getValue());
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, builderNewBuilderForType.build());
        }
        int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public static C2363451HWy newBuilder(MapMessage mapMessage) {
        C2363451HWy builder = DEFAULT_INSTANCE.toBuilder();
        builder.mergeFrom(mapMessage);
        return builder;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) {
        GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetContent(), C2363461HWz.LIZ, 1);
        this.unknownFields.writeTo(codedOutputStream);
    }

    public MapMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static MapMessage parseDelimitedFrom(InputStream inputStream) {
        return (MapMessage) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    @Override // X.InterfaceC19518011Hr
    public boolean containsContent(String str) {
        if (str != null) {
            return internalGetContent().getMap().containsKey(str);
        }
        throw null;
    }

    @Override // X.InterfaceC19518011Hr
    public String getContentOrThrow(String str) {
        if (str != null) {
            Map<String, String> map = internalGetContent().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            throw new IllegalArgumentException();
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public MapField internalGetMapField(int i) {
        if (i == 1) {
            return internalGetContent();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid map field number: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapMessage)) {
            return super.equals(obj);
        }
        MapMessage mapMessage = (MapMessage) obj;
        if (internalGetContent().equals(mapMessage.internalGetContent()) && this.unknownFields.equals(mapMessage.unknownFields)) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public C2363451HWy newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new C2363451HWy(builderParent);
    }

    public static MapMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static MapMessage parseFrom(byte[] bArr) {
        return PARSER.parseFrom(bArr);
    }

    public static MapMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static MapMessage parseFrom(CodedInputStream codedInputStream) {
        return (MapMessage) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static MapMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (MapMessage) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MapMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (MapMessage) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MapMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (MapMessage) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override // X.InterfaceC19518011Hr
    public String getContentOrDefault(String str, String str2) {
        if (str != null) {
            Map<String, String> map = internalGetContent().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return str2;
        }
        throw null;
    }

    public static MapMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static MapMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public MapMessage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        if (extensionRegistryLite != null) {
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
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
                                if (!(z & true)) {
                                    this.content_ = MapField.newMapField(C2363461HWz.LIZ);
                                    z |= true;
                                }
                                MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(C2363461HWz.LIZ.getParserForType(), extensionRegistryLite);
                                this.content_.getMutableMap().put((String) mapEntry.getKey(), (String) mapEntry.getValue());
                            }
                        } catch (InvalidProtocolBufferException e) {
                            CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.MapMessage", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                            e.setUnfinishedMessage(this);
                            throw e;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.tim.protobuf.mo.MapMessage", "<i", "java/io/IOException", ProfileManager.VERSION);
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

    public static MapMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }
}
