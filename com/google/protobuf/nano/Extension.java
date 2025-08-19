package com.google.protobuf.nano;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class Extension<M extends ExtendableMessageNano<M>, T> {
    public final Class<T> clazz;
    public final boolean repeated;
    public final int tag;
    public final int type;

    public static class PrimitiveExtension<M extends ExtendableMessageNano<M>, T> extends Extension<M, T> {
        public final int nonPackedTag;
        public final int packedTag;

        @Override // com.google.protobuf.nano.Extension
        public Object readData(CodedInputByteBufferNano codedInputByteBufferNano) {
            try {
                return codedInputByteBufferNano.readPrimitiveField(this.type);
            } catch (IOException e) {
                throw new IllegalArgumentException("Error reading extension field", e);
            }
        }

        @Override // com.google.protobuf.nano.Extension
        public int computeRepeatedSerializedSize(Object obj) {
            int i = this.tag;
            if (i == this.nonPackedTag) {
                return super.computeRepeatedSerializedSize(obj);
            }
            if (i == this.packedTag) {
                int iComputePackedDataSize = computePackedDataSize(obj);
                return iComputePackedDataSize + CodedOutputByteBufferNano.computeRawVarint32Size(iComputePackedDataSize) + CodedOutputByteBufferNano.computeRawVarint32Size(this.tag);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected repeated extension tag ");
            sb.append(this.tag);
            sb.append(", unequal to both non-packed variant ");
            sb.append(this.nonPackedTag);
            sb.append(" and packed variant ");
            sb.append(this.packedTag);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        private int computePackedDataSize(Object obj) {
            int iComputeSInt64SizeNoTag;
            int length = Array.getLength(obj);
            int i = 0;
            switch (this.type) {
                case 1:
                case 6:
                case 16:
                    return length * 8;
                case 2:
                case 7:
                case 15:
                    return length * 4;
                case 3:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeInt64SizeNoTag(Array.getLong(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
                case 4:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeUInt64SizeNoTag(Array.getLong(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
                case 5:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeInt32SizeNoTag(Array.getInt(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
                case 8:
                    return length;
                case 9:
                case 10:
                case 11:
                case 12:
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected non-packable type ");
                    sb.append(this.type);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                case 13:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeUInt32SizeNoTag(Array.getInt(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
                case 14:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeEnumSizeNoTag(Array.getInt(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeSInt32SizeNoTag(Array.getInt(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
                case 18:
                    iComputeSInt64SizeNoTag = 0;
                    while (i < length) {
                        iComputeSInt64SizeNoTag += CodedOutputByteBufferNano.computeSInt64SizeNoTag(Array.getLong(obj, i));
                        i++;
                    }
                    return iComputeSInt64SizeNoTag;
            }
        }

        @Override // com.google.protobuf.nano.Extension
        public final int computeSingularSerializedSize(Object obj) {
            int tagFieldNumber = WireFormatNano.getTagFieldNumber(this.tag);
            switch (this.type) {
                case 1:
                    return CodedOutputByteBufferNano.computeDoubleSize(tagFieldNumber, ((Double) obj).doubleValue());
                case 2:
                    return CodedOutputByteBufferNano.computeFloatSize(tagFieldNumber, ((Float) obj).floatValue());
                case 3:
                    return CodedOutputByteBufferNano.computeInt64Size(tagFieldNumber, ((Long) obj).longValue());
                case 4:
                    return CodedOutputByteBufferNano.computeUInt64Size(tagFieldNumber, ((Long) obj).longValue());
                case 5:
                    return CodedOutputByteBufferNano.computeInt32Size(tagFieldNumber, ((Integer) obj).intValue());
                case 6:
                    return CodedOutputByteBufferNano.computeFixed64Size(tagFieldNumber, ((Long) obj).longValue());
                case 7:
                    return CodedOutputByteBufferNano.computeFixed32Size(tagFieldNumber, ((Integer) obj).intValue());
                case 8:
                    return CodedOutputByteBufferNano.computeBoolSize(tagFieldNumber, ((Boolean) obj).booleanValue());
                case 9:
                    return CodedOutputByteBufferNano.computeStringSize(tagFieldNumber, (String) obj);
                case 10:
                case 11:
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown type ");
                    sb.append(this.type);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                case 12:
                    return CodedOutputByteBufferNano.computeBytesSize(tagFieldNumber, (byte[]) obj);
                case 13:
                    return CodedOutputByteBufferNano.computeUInt32Size(tagFieldNumber, ((Integer) obj).intValue());
                case 14:
                    return CodedOutputByteBufferNano.computeEnumSize(tagFieldNumber, ((Integer) obj).intValue());
                case 15:
                    return CodedOutputByteBufferNano.computeSFixed32Size(tagFieldNumber, ((Integer) obj).intValue());
                case 16:
                    return CodedOutputByteBufferNano.computeSFixed64Size(tagFieldNumber, ((Long) obj).longValue());
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    return CodedOutputByteBufferNano.computeSInt32Size(tagFieldNumber, ((Integer) obj).intValue());
                case 18:
                    return CodedOutputByteBufferNano.computeSInt64Size(tagFieldNumber, ((Long) obj).longValue());
            }
        }

        @Override // com.google.protobuf.nano.Extension
        public void readDataInto(UnknownFieldData unknownFieldData, List<Object> list) {
            if (unknownFieldData.tag == this.nonPackedTag) {
                list.add(readData(CodedInputByteBufferNano.newInstance(unknownFieldData.bytes)));
                return;
            }
            CodedInputByteBufferNano codedInputByteBufferNanoNewInstance = CodedInputByteBufferNano.newInstance(unknownFieldData.bytes);
            try {
                codedInputByteBufferNanoNewInstance.pushLimit(codedInputByteBufferNanoNewInstance.readRawVarint32());
                while (!codedInputByteBufferNanoNewInstance.isAtEnd()) {
                    list.add(readData(codedInputByteBufferNanoNewInstance));
                }
            } catch (IOException e) {
                throw new IllegalArgumentException("Error reading extension field", e);
            }
        }

        @Override // com.google.protobuf.nano.Extension
        public final void writeSingularData(Object obj, CodedOutputByteBufferNano codedOutputByteBufferNano) {
            try {
                codedOutputByteBufferNano.writeRawVarint32(this.tag);
                switch (this.type) {
                    case 1:
                        codedOutputByteBufferNano.writeDoubleNoTag(((Double) obj).doubleValue());
                        return;
                    case 2:
                        codedOutputByteBufferNano.writeFloatNoTag(((Float) obj).floatValue());
                        return;
                    case 3:
                        codedOutputByteBufferNano.writeInt64NoTag(((Long) obj).longValue());
                        return;
                    case 4:
                        codedOutputByteBufferNano.writeUInt64NoTag(((Long) obj).longValue());
                        return;
                    case 5:
                        codedOutputByteBufferNano.writeInt32NoTag(((Integer) obj).intValue());
                        return;
                    case 6:
                        codedOutputByteBufferNano.writeFixed64NoTag(((Long) obj).longValue());
                        return;
                    case 7:
                        codedOutputByteBufferNano.writeFixed32NoTag(((Integer) obj).intValue());
                        return;
                    case 8:
                        codedOutputByteBufferNano.writeBoolNoTag(((Boolean) obj).booleanValue());
                        return;
                    case 9:
                        codedOutputByteBufferNano.writeStringNoTag((String) obj);
                        return;
                    case 10:
                    case 11:
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown type ");
                        sb.append(this.type);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    case 12:
                        codedOutputByteBufferNano.writeBytesNoTag((byte[]) obj);
                        return;
                    case 13:
                        codedOutputByteBufferNano.writeUInt32NoTag(((Integer) obj).intValue());
                        return;
                    case 14:
                        codedOutputByteBufferNano.writeEnumNoTag(((Integer) obj).intValue());
                        return;
                    case 15:
                        codedOutputByteBufferNano.writeSFixed32NoTag(((Integer) obj).intValue());
                        return;
                    case 16:
                        codedOutputByteBufferNano.writeSFixed64NoTag(((Long) obj).longValue());
                        return;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        codedOutputByteBufferNano.writeSInt32NoTag(((Integer) obj).intValue());
                        return;
                    case 18:
                        codedOutputByteBufferNano.writeSInt64NoTag(((Long) obj).longValue());
                        return;
                }
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.nano.Extension
        public void writeRepeatedData(Object obj, CodedOutputByteBufferNano codedOutputByteBufferNano) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
            int i = this.tag;
            if (i == this.nonPackedTag) {
                super.writeRepeatedData(obj, codedOutputByteBufferNano);
                return;
            }
            if (i == this.packedTag) {
                int length = Array.getLength(obj);
                int iComputePackedDataSize = computePackedDataSize(obj);
                try {
                    codedOutputByteBufferNano.writeRawVarint32(this.tag);
                    codedOutputByteBufferNano.writeRawVarint32(iComputePackedDataSize);
                    int i2 = 0;
                    switch (this.type) {
                        case 1:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeDoubleNoTag(Array.getDouble(obj, i2));
                                i2++;
                            }
                            return;
                        case 2:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeFloatNoTag(Array.getFloat(obj, i2));
                                i2++;
                            }
                            return;
                        case 3:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeInt64NoTag(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 4:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeUInt64NoTag(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 5:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeInt32NoTag(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 6:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeFixed64NoTag(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 7:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeFixed32NoTag(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 8:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeBoolNoTag(Array.getBoolean(obj, i2));
                                i2++;
                            }
                            return;
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        default:
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unpackable type ");
                            sb.append(this.type);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        case 13:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeUInt32NoTag(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 14:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeEnumNoTag(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 15:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeSFixed32NoTag(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 16:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeSFixed64NoTag(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeSInt32NoTag(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 18:
                            while (i2 < length) {
                                codedOutputByteBufferNano.writeSInt64NoTag(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                    }
                } catch (IOException e) {
                    throw new IllegalStateException(e);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unexpected repeated extension tag ");
            sb2.append(this.tag);
            sb2.append(", unequal to both non-packed variant ");
            sb2.append(this.nonPackedTag);
            sb2.append(" and packed variant ");
            sb2.append(this.packedTag);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }

        public PrimitiveExtension(int i, Class<T> cls, int i2, boolean z, int i3, int i4) {
            super(i, cls, i2, z);
            this.nonPackedTag = i3;
            this.packedTag = i4;
        }
    }

    public int computeSerializedSize(Object obj) {
        if (this.repeated) {
            return computeRepeatedSerializedSize(obj);
        }
        return computeSingularSerializedSize(obj);
    }

    public int computeRepeatedSerializedSize(Object obj) {
        int length = Array.getLength(obj);
        int iComputeSingularSerializedSize = 0;
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                iComputeSingularSerializedSize += computeSingularSerializedSize(Array.get(obj, i));
            }
        }
        return iComputeSingularSerializedSize;
    }

    public final T getValueFrom(List<UnknownFieldData> list) {
        if (list == null) {
            return null;
        }
        if (this.repeated) {
            return getRepeatedValueFrom(list);
        }
        return getSingularValueFrom(list);
    }

    private T getSingularValueFrom(List<UnknownFieldData> list) {
        if (list.isEmpty()) {
            return null;
        }
        return this.clazz.cast(readData(CodedInputByteBufferNano.newInstance(list.get(list.size() - 1).bytes)));
    }

    public int computeSingularSerializedSize(Object obj) {
        int tagFieldNumber = WireFormatNano.getTagFieldNumber(this.tag);
        int i = this.type;
        if (i != 10) {
            if (i == 11) {
                return CodedOutputByteBufferNano.computeMessageSize(tagFieldNumber, (MessageNano) obj);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown type ");
            sb.append(this.type);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return CodedOutputByteBufferNano.computeGroupSize(tagFieldNumber, (MessageNano) obj);
    }

    private T getRepeatedValueFrom(List<UnknownFieldData> list) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            UnknownFieldData unknownFieldData = list.get(i);
            if (unknownFieldData.bytes.length != 0) {
                readDataInto(unknownFieldData, arrayList);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        Class<T> cls = this.clazz;
        T tCast = cls.cast(Array.newInstance(cls.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(tCast, i2, arrayList.get(i2));
        }
        return tCast;
    }

    public Object readData(CodedInputByteBufferNano codedInputByteBufferNano) {
        Class componentType;
        if (this.repeated) {
            componentType = this.clazz.getComponentType();
        } else {
            componentType = this.clazz;
        }
        try {
            int i = this.type;
            if (i != 10) {
                if (i == 11) {
                    MessageNano messageNano = (MessageNano) componentType.newInstance();
                    codedInputByteBufferNano.readMessage(messageNano);
                    return messageNano;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown type ");
                sb.append(this.type);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            MessageNano messageNano2 = (MessageNano) componentType.newInstance();
            codedInputByteBufferNano.readGroup(messageNano2, WireFormatNano.getTagFieldNumber(this.tag));
            return messageNano2;
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error creating instance of class ");
            sb2.append(componentType);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2), e2);
        } catch (InstantiationException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Error creating instance of class ");
            sb3.append(componentType);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3), e3);
        }
    }

    public void readDataInto(UnknownFieldData unknownFieldData, List<Object> list) {
        list.add(readData(CodedInputByteBufferNano.newInstance(unknownFieldData.bytes)));
    }

    public void writeTo(Object obj, CodedOutputByteBufferNano codedOutputByteBufferNano) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (this.repeated) {
            writeRepeatedData(obj, codedOutputByteBufferNano);
        } else {
            writeSingularData(obj, codedOutputByteBufferNano);
        }
    }

    public void writeRepeatedData(Object obj, CodedOutputByteBufferNano codedOutputByteBufferNano) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj2 = Array.get(obj, i);
            if (obj2 != null) {
                writeSingularData(obj2, codedOutputByteBufferNano);
            }
        }
    }

    public void writeSingularData(Object obj, CodedOutputByteBufferNano codedOutputByteBufferNano) {
        try {
            codedOutputByteBufferNano.writeRawVarint32(this.tag);
            int i = this.type;
            if (i != 10) {
                if (i == 11) {
                    codedOutputByteBufferNano.writeMessageNoTag((MessageNano) obj);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown type ");
                sb.append(this.type);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            int tagFieldNumber = WireFormatNano.getTagFieldNumber(this.tag);
            codedOutputByteBufferNano.writeGroupNoTag((MessageNano) obj);
            codedOutputByteBufferNano.writeTag(tagFieldNumber, 4);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static <M extends ExtendableMessageNano<M>, T extends MessageNano> Extension<M, T> createMessageTyped(int i, Class<T> cls, long j) {
        return new Extension<>(i, cls, (int) j, false);
    }

    public static <M extends ExtendableMessageNano<M>, T extends MessageNano> Extension<M, T[]> createRepeatedMessageTyped(int i, Class<T[]> cls, long j) {
        return new Extension<>(i, cls, (int) j, true);
    }

    public static <M extends ExtendableMessageNano<M>, T extends MessageNano> Extension<M, T> createMessageTyped(int i, Class<T> cls, int i2) {
        return new Extension<>(i, cls, i2, false);
    }

    public static <M extends ExtendableMessageNano<M>, T> Extension<M, T> createPrimitiveTyped(int i, Class<T> cls, long j) {
        return new PrimitiveExtension(i, cls, (int) j, false, 0, 0);
    }

    public Extension(int i, Class<T> cls, int i2, boolean z) {
        this.type = i;
        this.clazz = cls;
        this.tag = i2;
        this.repeated = z;
    }

    public static <M extends ExtendableMessageNano<M>, T> Extension<M, T> createRepeatedPrimitiveTyped(int i, Class<T> cls, long j, long j2, long j3) {
        return new PrimitiveExtension(i, cls, (int) j, true, (int) j2, (int) j3);
    }
}
