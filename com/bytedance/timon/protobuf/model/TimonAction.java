package com.bytedance.timon.protobuf.model;

import X.C1HX1;
import X.C1HX2;
import X.C1HX3;
import X.C1HX5;
import X.InterfaceC19518111Hs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.TimonAction;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes48.dex */
public final class TimonAction extends GeneratedMessageV3 implements InterfaceC19518111Hs {
    public static final TimonAction DEFAULT_INSTANCE = new TimonAction();
    public static final Parser<TimonAction> PARSER = new AbstractParser<TimonAction>() { // from class: X.1HX3
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return new TimonAction(codedInputStream, extensionRegistryLite);
        }
    };
    public static final long serialVersionUID = 0;
    public int action_;
    public int bitField0_;
    public boolean isActive_;
    public byte memoizedIsInitialized;
    public volatile Object name_;
    public MapField<String, Integer> permissions_;
    public int timestampsMemoizedSerializedSize;
    public List<Long> timestamps_;

    public enum Action implements ProtocolMessageEnum {
        Unknown(0),
        AppOnCreate(1),
        AppOnDestroy(2),
        ActivityOnCreate(3),
        ActivityOnDestroy(4),
        SceneEnter(5),
        SceneExit(6),
        InitialAppMode(7),
        ToggleAgreedPrivacy(8),
        ToggleBasicMode(9),
        ToggleTeenMode(10),
        InitialPermissionStatus(11),
        GrantedPermission(12),
        UNRECOGNIZED(-1);

        public final int value;
        public static final Internal.EnumLiteMap<Action> internalValueMap = new Internal.EnumLiteMap<Action>() { // from class: X.1HX4
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public final Internal.EnumLite findValueByNumber(int i) {
                return TimonAction.Action.forNumber(i);
            }
        };
        public static final Action[] VALUES = values();

        public static Internal.EnumLiteMap<Action> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return TimonAction.getDescriptor().getEnumTypes().get(0);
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

        public static Action valueOf(int i) {
            return forNumber(i);
        }

        public static Action valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        public static Action forNumber(int i) {
            switch (i) {
                case 0:
                    return Unknown;
                case 1:
                    return AppOnCreate;
                case 2:
                    return AppOnDestroy;
                case 3:
                    return ActivityOnCreate;
                case 4:
                    return ActivityOnDestroy;
                case 5:
                    return SceneEnter;
                case 6:
                    return SceneExit;
                case 7:
                    return InitialAppMode;
                case 8:
                    return ToggleAgreedPrivacy;
                case 9:
                    return ToggleBasicMode;
                case 10:
                    return ToggleTeenMode;
                case 11:
                    return InitialPermissionStatus;
                case 12:
                    return GrantedPermission;
                default:
                    return null;
            }
        }

        Action(int i) {
            this.value = i;
        }
    }

    public static TimonAction getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LIZLLL;
    }

    public static Parser<TimonAction> parser() {
        return PARSER;
    }

    @Override // X.InterfaceC19518111Hs
    public int getActionValue() {
        return this.action_;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TimonAction getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // X.InterfaceC19518111Hs
    public boolean getIsActive() {
        return this.isActive_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<TimonAction> getParserForType() {
        return PARSER;
    }

    @Override // X.InterfaceC19518111Hs
    public List<Long> getTimestampsList() {
        return this.timestamps_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    public static TimonAction parseFrom(CodedInputStream codedInputStream) {
        return (TimonAction) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static C1HX2 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    @Override // X.InterfaceC19518111Hs
    public Map<String, Integer> getPermissions() {
        return getPermissionsMap();
    }

    @Override // X.InterfaceC19518111Hs
    public int getTimestampsCount() {
        return this.timestamps_.size();
    }

    @Override // X.InterfaceC19518111Hs
    public Action getAction() {
        Action actionValueOf = Action.valueOf(this.action_);
        if (actionValueOf == null) {
            return Action.UNRECOGNIZED;
        }
        return actionValueOf;
    }

    @Override // X.InterfaceC19518111Hs
    public int getPermissionsCount() {
        return internalGetPermissions().getMap().size();
    }

    @Override // X.InterfaceC19518111Hs
    public Map<String, Integer> getPermissionsMap() {
        return internalGetPermissions().getMap();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LJ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TimonAction.class, C1HX2.class);
        return fieldAccessorTable;
    }

    public MapField<String, Integer> internalGetPermissions() {
        MapField<String, Integer> mapField = this.permissions_;
        if (mapField == null) {
            return MapField.emptyMapField(C1HX1.LIZ);
        }
        return mapField;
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

    public TimonAction() {
        this.timestampsMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.timestamps_ = Collections.emptyList();
        this.name_ = "";
        this.isActive_ = false;
    }

    @Override // X.InterfaceC19518111Hs
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // X.InterfaceC19518111Hs
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.name_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C1HX2 toBuilder() {
        C1HX3 c1hx3 = null;
        if (this == DEFAULT_INSTANCE) {
            return new C1HX2();
        }
        C1HX2 c1hx2 = new C1HX2();
        c1hx2.mergeFrom(this);
        return c1hx2;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C1HX2 newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.action_;
        if (getTimestampsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getTimestampsList().hashCode();
        }
        int iHashCode2 = (((((((iHashCode * 37) + 3) * 53) + getName().hashCode()) * 37) + 4) * 53) + Internal.hashBoolean(getIsActive());
        if (!internalGetPermissions().getMap().isEmpty()) {
            iHashCode2 = (((iHashCode2 * 37) + 5) * 53) + internalGetPermissions().hashCode();
        }
        int iHashCode3 = (iHashCode2 * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int iComputeEnumSize;
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        if (this.action_ != Action.Unknown.getNumber()) {
            iComputeEnumSize = CodedOutputStream.computeEnumSize(1, this.action_);
        } else {
            iComputeEnumSize = 0;
        }
        int iComputeInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < this.timestamps_.size(); i2++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(this.timestamps_.get(i2).longValue());
        }
        int iComputeMessageSize = iComputeEnumSize + iComputeInt64SizeNoTag;
        if (!getTimestampsList().isEmpty()) {
            iComputeMessageSize = iComputeMessageSize + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt64SizeNoTag);
        }
        this.timestampsMemoizedSerializedSize = iComputeInt64SizeNoTag;
        if (!getNameBytes().isEmpty()) {
            iComputeMessageSize += GeneratedMessageV3.computeStringSize(3, this.name_);
        }
        boolean z = this.isActive_;
        if (z) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(4, z);
        }
        for (Map.Entry<String, Integer> entry : internalGetPermissions().getMap().entrySet()) {
            MapEntry.Builder<String, Integer> builderNewBuilderForType = C1HX1.LIZ.newBuilderForType();
            builderNewBuilderForType.setKey(entry.getKey());
            builderNewBuilderForType.setValue(entry.getValue());
            iComputeMessageSize += CodedOutputStream.computeMessageSize(5, builderNewBuilderForType.build());
        }
        int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public TimonAction(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.timestampsMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static C1HX2 newBuilder(TimonAction timonAction) {
        C1HX2 builder = DEFAULT_INSTANCE.toBuilder();
        builder.mergeFrom(timonAction);
        return builder;
    }

    @Override // X.InterfaceC19518111Hs
    public long getTimestamps(int i) {
        return this.timestamps_.get(i).longValue();
    }

    public static TimonAction parseDelimitedFrom(InputStream inputStream) {
        return (TimonAction) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    @Override // X.InterfaceC19518111Hs
    public boolean containsPermissions(String str) {
        if (str != null) {
            return internalGetPermissions().getMap().containsKey(str);
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public MapField internalGetMapField(int i) {
        if (i == 5) {
            return internalGetPermissions();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid map field number: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19518111Hs
    public int getPermissionsOrThrow(String str) {
        if (str != null) {
            Map<String, Integer> map = internalGetPermissions().getMap();
            if (map.containsKey(str)) {
                return map.get(str).intValue();
            }
            throw new IllegalArgumentException();
        }
        throw null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimonAction)) {
            return super.equals(obj);
        }
        TimonAction timonAction = (TimonAction) obj;
        if (this.action_ == timonAction.action_ && getTimestampsList().equals(timonAction.getTimestampsList()) && getName().equals(timonAction.getName()) && getIsActive() == timonAction.getIsActive() && internalGetPermissions().equals(timonAction.internalGetPermissions()) && this.unknownFields.equals(timonAction.unknownFields)) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public C1HX2 newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new C1HX2(builderParent);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) {
        getSerializedSize();
        if (this.action_ != Action.Unknown.getNumber()) {
            codedOutputStream.writeEnum(1, this.action_);
        }
        if (getTimestampsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.timestampsMemoizedSerializedSize);
        }
        for (int i = 0; i < this.timestamps_.size(); i++) {
            codedOutputStream.writeInt64NoTag(this.timestamps_.get(i).longValue());
        }
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.name_);
        }
        boolean z = this.isActive_;
        if (z) {
            codedOutputStream.writeBool(4, z);
        }
        GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetPermissions(), C1HX1.LIZ, 5);
        this.unknownFields.writeTo(codedOutputStream);
    }

    public static TimonAction parseFrom(byte[] bArr) {
        return PARSER.parseFrom(bArr);
    }

    public static TimonAction parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static TimonAction parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static TimonAction parseFrom(InputStream inputStream) {
        return (TimonAction) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static TimonAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TimonAction) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TimonAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TimonAction) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public static TimonAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TimonAction) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    @Override // X.InterfaceC19518111Hs
    public int getPermissionsOrDefault(String str, int i) {
        if (str != null) {
            Map<String, Integer> map = internalGetPermissions().getMap();
            if (map.containsKey(str)) {
                return map.get(str).intValue();
            }
            return i;
        }
        throw null;
    }

    public static TimonAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static TimonAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static TimonAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public TimonAction(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            if (tag != 8) {
                                if (tag != 16) {
                                    if (tag != 18) {
                                        if (tag != 26) {
                                            if (tag != 32) {
                                                if (tag != 42) {
                                                    if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                                    }
                                                } else {
                                                    if ((i & 16) != 16) {
                                                        this.permissions_ = MapField.newMapField(C1HX1.LIZ);
                                                        i |= 16;
                                                    }
                                                    MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(C1HX1.LIZ.getParserForType(), extensionRegistryLite);
                                                    this.permissions_.getMutableMap().put((String) mapEntry.getKey(), (Integer) mapEntry.getValue());
                                                }
                                            } else {
                                                this.isActive_ = codedInputStream.readBool();
                                            }
                                        } else {
                                            this.name_ = codedInputStream.readStringRequireUtf8();
                                        }
                                    } else {
                                        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        if ((i & 2) != 2 && codedInputStream.getBytesUntilLimit() > 0) {
                                            this.timestamps_ = new ArrayList();
                                            i |= 2;
                                        }
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.timestamps_.add(Long.valueOf(codedInputStream.readInt64()));
                                        }
                                        codedInputStream.popLimit(iPushLimit);
                                    }
                                } else {
                                    if ((i & 2) != 2) {
                                        this.timestamps_ = new ArrayList();
                                        i |= 2;
                                    }
                                    this.timestamps_.add(Long.valueOf(codedInputStream.readInt64()));
                                }
                            } else {
                                this.action_ = codedInputStream.readEnum();
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.TimonAction", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                        e.setUnfinishedMessage(this);
                        throw e;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.tim.protobuf.mo.TimonAction", "<i", "java/io/IOException", ProfileManager.VERSION);
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } finally {
                    if ((i & 2) == 2) {
                        this.timestamps_ = Collections.unmodifiableList(this.timestamps_);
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
