package com.bytedance.timon.protobuf.model;

import X.C1HX5;
import X.C1HX7;
import X.C1HXB;
import X.C1HXC;
import X.InterfaceC19518211Ht;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.protobuf.model.TimonLog;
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
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes48.dex */
public final class TimonLog extends GeneratedMessageV3 implements InterfaceC19518211Ht {
    public static final TimonLog DEFAULT_INSTANCE = new TimonLog();
    public static final Parser<TimonLog> PARSER = new AbstractParser<TimonLog>() { // from class: X.1HXC
        @Override // com.google.protobuf.Parser
        public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return new TimonLog(codedInputStream, extensionRegistryLite);
        }
    };
    public static final long serialVersionUID = 0;
    public int action_;
    public int apiId_;
    public volatile Object apiName_;
    public int appMode_;
    public int bitField0_;
    public volatile Object bpeaToken_;
    public int count_;
    public int hashToken_;
    public boolean isDowngrade_;
    public byte memoizedIsInitialized;
    public MapField<String, String> params_;
    public int timestampsMemoizedSerializedSize;
    public List<Long> timestamps_;
    public volatile Object topPage_;
    public int type_;

    public enum Action implements ProtocolMessageEnum {
        UnknownAction(0),
        EnterForeground(1),
        EnterBackground(2),
        UNRECOGNIZED(-1);

        public final int value;
        public static final Internal.EnumLiteMap<Action> internalValueMap = new Internal.EnumLiteMap<Action>() { // from class: X.1HXD
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public final Internal.EnumLite findValueByNumber(int i) {
                return TimonLog.Action.forNumber(i);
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
            return TimonLog.getDescriptor().getEnumTypes().get(1);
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

        public static Action forNumber(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return EnterBackground;
                }
                return EnterForeground;
            }
            return UnknownAction;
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

        Action(int i) {
            this.value = i;
        }
    }

    public enum LogType implements ProtocolMessageEnum {
        Unknown(0),
        ApiCall(1),
        AppLaunch(2),
        PageSwitch(3),
        AppSwitch(4),
        RequestPermissionResult(5),
        Group(6),
        ShieldFilter(7),
        UNRECOGNIZED(-1);

        public final int value;
        public static final Internal.EnumLiteMap<LogType> internalValueMap = new Internal.EnumLiteMap<LogType>() { // from class: X.1HXE
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public final Internal.EnumLite findValueByNumber(int i) {
                return TimonLog.LogType.forNumber(i);
            }
        };
        public static final LogType[] VALUES = values();

        public static Internal.EnumLiteMap<LogType> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return TimonLog.getDescriptor().getEnumTypes().get(0);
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

        public static LogType valueOf(int i) {
            return forNumber(i);
        }

        public static LogType forNumber(int i) {
            switch (i) {
                case 0:
                    return Unknown;
                case 1:
                    return ApiCall;
                case 2:
                    return AppLaunch;
                case 3:
                    return PageSwitch;
                case 4:
                    return AppSwitch;
                case 5:
                    return RequestPermissionResult;
                case 6:
                    return Group;
                case 7:
                    return ShieldFilter;
                default:
                    return null;
            }
        }

        public static LogType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        LogType(int i) {
            this.value = i;
        }
    }

    public static TimonLog getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return C1HX5.LIZ;
    }

    public static Parser<TimonLog> parser() {
        return PARSER;
    }

    @Override // X.InterfaceC19518211Ht
    public int getActionValue() {
        return this.action_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getApiId() {
        return this.apiId_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getAppMode() {
        return this.appMode_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getCount() {
        return this.count_;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public TimonLog getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // X.InterfaceC19518211Ht
    public int getHashToken() {
        return this.hashToken_;
    }

    @Override // X.InterfaceC19518211Ht
    public boolean getIsDowngrade() {
        return this.isDowngrade_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<TimonLog> getParserForType() {
        return PARSER;
    }

    @Override // X.InterfaceC19518211Ht
    public List<Long> getTimestampsList() {
        return this.timestamps_;
    }

    @Override // X.InterfaceC19518211Ht
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    public static TimonLog parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static C1HXB newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    @Override // X.InterfaceC19518211Ht
    public Map<String, String> getParams() {
        return getParamsMap();
    }

    @Override // X.InterfaceC19518211Ht
    public int getTimestampsCount() {
        return this.timestamps_.size();
    }

    @Override // X.InterfaceC19518211Ht
    public Action getAction() {
        Action actionValueOf = Action.valueOf(this.action_);
        if (actionValueOf == null) {
            return Action.UNRECOGNIZED;
        }
        return actionValueOf;
    }

    @Override // X.InterfaceC19518211Ht
    public int getParamsCount() {
        return internalGetParams().getMap().size();
    }

    @Override // X.InterfaceC19518211Ht
    public Map<String, String> getParamsMap() {
        return internalGetParams().getMap();
    }

    @Override // X.InterfaceC19518211Ht
    public LogType getType() {
        LogType logTypeValueOf = LogType.valueOf(this.type_);
        if (logTypeValueOf == null) {
            return LogType.UNRECOGNIZED;
        }
        return logTypeValueOf;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = C1HX5.LIZIZ;
        fieldAccessorTable.ensureFieldAccessorsInitialized(TimonLog.class, C1HXB.class);
        return fieldAccessorTable;
    }

    public MapField<String, String> internalGetParams() {
        MapField<String, String> mapField = this.params_;
        if (mapField == null) {
            return MapField.emptyMapField(C1HX7.LIZ);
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

    @Override // X.InterfaceC19518211Ht
    public String getApiName() {
        Object obj = this.apiName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.apiName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // X.InterfaceC19518211Ht
    public ByteString getApiNameBytes() {
        Object obj = this.apiName_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.apiName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC19518211Ht
    public String getBpeaToken() {
        Object obj = this.bpeaToken_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.bpeaToken_ = stringUtf8;
        return stringUtf8;
    }

    @Override // X.InterfaceC19518211Ht
    public ByteString getBpeaTokenBytes() {
        Object obj = this.bpeaToken_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bpeaToken_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // X.InterfaceC19518211Ht
    public String getTopPage() {
        Object obj = this.topPage_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.topPage_ = stringUtf8;
        return stringUtf8;
    }

    @Override // X.InterfaceC19518211Ht
    public ByteString getTopPageBytes() {
        Object obj = this.topPage_;
        if (obj instanceof String) {
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.topPage_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }
        return (ByteString) obj;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C1HXB toBuilder() {
        C1HXC c1hxc = null;
        if (this == DEFAULT_INSTANCE) {
            return new C1HXB();
        }
        C1HXB c1hxb = new C1HXB();
        c1hxb.mergeFrom(this);
        return c1hxb;
    }

    public TimonLog() {
        this.timestampsMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.timestamps_ = Collections.emptyList();
        this.apiId_ = 0;
        this.apiName_ = "";
        this.bpeaToken_ = "";
        this.isDowngrade_ = false;
        this.count_ = 0;
        this.action_ = 0;
        this.topPage_ = "";
        this.appMode_ = 0;
        this.hashToken_ = 0;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public C1HXB newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_;
        if (getTimestampsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getTimestampsList().hashCode();
        }
        int apiId = (((((((((((((((iHashCode * 37) + 3) * 53) + getApiId()) * 37) + 4) * 53) + getApiName().hashCode()) * 37) + 5) * 53) + getBpeaToken().hashCode()) * 37) + 6) * 53) + Internal.hashBoolean(getIsDowngrade());
        if (!internalGetParams().getMap().isEmpty()) {
            apiId = (((apiId * 37) + 7) * 53) + internalGetParams().hashCode();
        }
        int count = (((((((((((((((((((((apiId * 37) + 8) * 53) + getCount()) * 37) + 9) * 53) + this.action_) * 37) + 10) * 53) + getTopPage().hashCode()) * 37) + 11) * 53) + getAppMode()) * 37) + 12) * 53) + getHashToken()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = count;
        return count;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int iComputeEnumSize;
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        if (this.type_ != LogType.Unknown.getNumber()) {
            iComputeEnumSize = CodedOutputStream.computeEnumSize(1, this.type_);
        } else {
            iComputeEnumSize = 0;
        }
        int iComputeInt64SizeNoTag = 0;
        for (int i2 = 0; i2 < this.timestamps_.size(); i2++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(this.timestamps_.get(i2).longValue());
        }
        int iComputeInt32Size = iComputeEnumSize + iComputeInt64SizeNoTag;
        if (!getTimestampsList().isEmpty()) {
            iComputeInt32Size = iComputeInt32Size + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt64SizeNoTag);
        }
        this.timestampsMemoizedSerializedSize = iComputeInt64SizeNoTag;
        int i3 = this.apiId_;
        if (i3 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(3, i3);
        }
        if (!getApiNameBytes().isEmpty()) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(4, this.apiName_);
        }
        if (!getBpeaTokenBytes().isEmpty()) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(5, this.bpeaToken_);
        }
        boolean z = this.isDowngrade_;
        if (z) {
            iComputeInt32Size += CodedOutputStream.computeBoolSize(6, z);
        }
        for (Map.Entry<String, String> entry : internalGetParams().getMap().entrySet()) {
            MapEntry.Builder<String, String> builderNewBuilderForType = C1HX7.LIZ.newBuilderForType();
            builderNewBuilderForType.setKey(entry.getKey());
            builderNewBuilderForType.setValue(entry.getValue());
            iComputeInt32Size += CodedOutputStream.computeMessageSize(7, builderNewBuilderForType.build());
        }
        int i4 = this.count_;
        if (i4 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(8, i4);
        }
        if (this.action_ != Action.UnknownAction.getNumber()) {
            iComputeInt32Size += CodedOutputStream.computeEnumSize(9, this.action_);
        }
        if (!getTopPageBytes().isEmpty()) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(10, this.topPage_);
        }
        int i5 = this.appMode_;
        if (i5 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(11, i5);
        }
        int i6 = this.hashToken_;
        if (i6 != 0) {
            iComputeInt32Size += CodedOutputStream.computeInt32Size(12, i6);
        }
        int serializedSize = iComputeInt32Size + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public TimonLog(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.timestampsMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static C1HXB newBuilder(TimonLog timonLog) {
        C1HXB builder = DEFAULT_INSTANCE.toBuilder();
        builder.mergeFrom(timonLog);
        return builder;
    }

    public static TimonLog parseDelimitedFrom(InputStream inputStream) {
        return (TimonLog) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static TimonLog parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    @Override // X.InterfaceC19518211Ht
    public long getTimestamps(int i) {
        return this.timestamps_.get(i).longValue();
    }

    public static TimonLog parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    @Override // X.InterfaceC19518211Ht
    public boolean containsParams(String str) {
        if (str != null) {
            return internalGetParams().getMap().containsKey(str);
        }
        throw null;
    }

    @Override // X.InterfaceC19518211Ht
    public String getParamsOrThrow(String str) {
        if (str != null) {
            Map<String, String> map = internalGetParams().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            throw new IllegalArgumentException();
        }
        throw null;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public MapField internalGetMapField(int i) {
        if (i == 7) {
            return internalGetParams();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid map field number: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static TimonLog parseFrom(byte[] bArr) {
        return PARSER.parseFrom(bArr);
    }

    public static TimonLog parseFrom(CodedInputStream codedInputStream) {
        return (TimonLog) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public C1HXB newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new C1HXB(builderParent);
    }

    public static TimonLog parseFrom(InputStream inputStream) {
        return (TimonLog) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimonLog)) {
            return super.equals(obj);
        }
        TimonLog timonLog = (TimonLog) obj;
        if (this.type_ == timonLog.type_ && getTimestampsList().equals(timonLog.getTimestampsList()) && getApiId() == timonLog.getApiId() && getApiName().equals(timonLog.getApiName()) && getBpeaToken().equals(timonLog.getBpeaToken()) && getIsDowngrade() == timonLog.getIsDowngrade() && internalGetParams().equals(timonLog.internalGetParams()) && getCount() == timonLog.getCount() && this.action_ == timonLog.action_ && getTopPage().equals(timonLog.getTopPage()) && getAppMode() == timonLog.getAppMode() && getHashToken() == timonLog.getHashToken() && this.unknownFields.equals(timonLog.unknownFields)) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) {
        getSerializedSize();
        if (this.type_ != LogType.Unknown.getNumber()) {
            codedOutputStream.writeEnum(1, this.type_);
        }
        if (getTimestampsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.timestampsMemoizedSerializedSize);
        }
        for (int i = 0; i < this.timestamps_.size(); i++) {
            codedOutputStream.writeInt64NoTag(this.timestamps_.get(i).longValue());
        }
        int i2 = this.apiId_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(3, i2);
        }
        if (!getApiNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.apiName_);
        }
        if (!getBpeaTokenBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.bpeaToken_);
        }
        boolean z = this.isDowngrade_;
        if (z) {
            codedOutputStream.writeBool(6, z);
        }
        GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetParams(), C1HX7.LIZ, 7);
        int i3 = this.count_;
        if (i3 != 0) {
            codedOutputStream.writeInt32(8, i3);
        }
        if (this.action_ != Action.UnknownAction.getNumber()) {
            codedOutputStream.writeEnum(9, this.action_);
        }
        if (!getTopPageBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 10, this.topPage_);
        }
        int i4 = this.appMode_;
        if (i4 != 0) {
            codedOutputStream.writeInt32(11, i4);
        }
        int i5 = this.hashToken_;
        if (i5 != 0) {
            codedOutputStream.writeInt32(12, i5);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    public static TimonLog parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TimonLog) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    @Override // X.InterfaceC19518211Ht
    public String getParamsOrDefault(String str, String str2) {
        if (str != null) {
            Map<String, String> map = internalGetParams().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return str2;
        }
        throw null;
    }

    public TimonLog(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        if (extensionRegistryLite != null) {
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            int i = 0;
            while (true) {
                if (!z) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                switch (tag) {
                                    case 0:
                                        z = true;
                                    case 8:
                                        this.type_ = codedInputStream.readEnum();
                                    case 16:
                                        if ((i & 2) != 2) {
                                            this.timestamps_ = new ArrayList();
                                            i |= 2;
                                        }
                                        this.timestamps_.add(Long.valueOf(codedInputStream.readInt64()));
                                    case 18:
                                        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        if ((i & 2) != 2 && codedInputStream.getBytesUntilLimit() > 0) {
                                            this.timestamps_ = new ArrayList();
                                            i |= 2;
                                        }
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.timestamps_.add(Long.valueOf(codedInputStream.readInt64()));
                                        }
                                        codedInputStream.popLimit(iPushLimit);
                                        break;
                                    case 24:
                                        this.apiId_ = codedInputStream.readInt32();
                                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                        this.apiName_ = codedInputStream.readStringRequireUtf8();
                                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                        this.bpeaToken_ = codedInputStream.readStringRequireUtf8();
                                    case 48:
                                        this.isDowngrade_ = codedInputStream.readBool();
                                    case 58:
                                        if ((i & 64) != 64) {
                                            this.params_ = MapField.newMapField(C1HX7.LIZ);
                                            i |= 64;
                                        }
                                        MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(C1HX7.LIZ.getParserForType(), extensionRegistryLite);
                                        this.params_.getMutableMap().put((String) mapEntry.getKey(), (String) mapEntry.getValue());
                                    case 64:
                                        this.count_ = codedInputStream.readInt32();
                                    case 72:
                                        this.action_ = codedInputStream.readEnum();
                                    case 82:
                                        this.topPage_ = codedInputStream.readStringRequireUtf8();
                                    case 88:
                                        this.appMode_ = codedInputStream.readInt32();
                                    case BalanceExecutionNormalHighType0.ID /* 96 */:
                                        this.hashToken_ = codedInputStream.readInt32();
                                    default:
                                        if (!parseUnknownFieldProto3(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                            z = true;
                                        }
                                }
                            } catch (InvalidProtocolBufferException e) {
                                CatcherTrace.reportThrowable(e, "c.b.tim.protobuf.mo.TimonLog", "<i", "com/google/protobuf/InvalidProtocolBufferException", ProfileManager.VERSION);
                                e.setUnfinishedMessage(this);
                                throw e;
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.tim.protobuf.mo.TimonLog", "<i", "java/io/IOException", ProfileManager.VERSION);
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
                } else {
                    return;
                }
            }
        } else {
            throw null;
        }
    }

    public static TimonLog parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TimonLog) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TimonLog parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TimonLog) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public static TimonLog parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static TimonLog parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }
}
