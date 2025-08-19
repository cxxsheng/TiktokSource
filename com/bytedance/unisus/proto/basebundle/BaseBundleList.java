package com.bytedance.unisus.proto.basebundle;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BaseBundleList implements Proto {
    public BaseBundleInfo base;
    public BaseBundleInfo[] bizModels;

    public final BaseBundleInfo component1() {
        return this.base;
    }

    public final BaseBundleInfo[] component2() {
        return this.bizModels;
    }

    public final BaseBundleList copy(BaseBundleInfo baseBundleInfo, BaseBundleInfo[] baseBundleInfoArr) {
        return new BaseBundleList(baseBundleInfo, baseBundleInfoArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseBundleList)) {
            return false;
        }
        BaseBundleList baseBundleList = (BaseBundleList) obj;
        return Intrinsics.areEqual(this.base, baseBundleList.base) && Intrinsics.areEqual(this.bizModels, baseBundleList.bizModels);
    }

    public int hashCode() {
        BaseBundleInfo baseBundleInfo = this.base;
        int iHashCode = (baseBundleInfo != null ? baseBundleInfo.hashCode() : 0) * 31;
        BaseBundleInfo[] baseBundleInfoArr = this.bizModels;
        return iHashCode + (baseBundleInfoArr != null ? Arrays.hashCode(baseBundleInfoArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBundleList(base=");
        sb.append(this.base);
        sb.append(", bizModels=");
        sb.append(Arrays.toString(this.bizModels));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public BaseBundleList() {
        this(new BaseBundleInfo(), new BaseBundleInfo[0]);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, this.base, 70));
        for (BaseBundleInfo baseBundleInfo : this.bizModels) {
            serializer.invoke(2, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, baseBundleInfo, 70));
        }
    }

    public BaseBundleList(BaseBundleInfo baseBundleInfo, BaseBundleInfo[] baseBundleInfoArr) {
        this.base = baseBundleInfo;
        this.bizModels = baseBundleInfoArr;
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBufferSlice2;
        int i2 = 5;
        if (i != 10) {
            if (i == 18) {
                BaseBundleInfo[] baseBundleInfoArr = this.bizModels;
                BaseBundleInfo baseBundleInfo = new BaseBundleInfo();
                Deserializer deserializer = new Deserializer(byteBuffer);
                ByteBuffer buffer = deserializer.getBuffer();
                int iLimit = buffer.limit();
                int iPosition = buffer.position();
                while (iPosition < iLimit) {
                    int id = deserializer.readId();
                    int iPosition2 = buffer.position();
                    int i3 = id & 7;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == i2) {
                                    iPosition = iPosition2 + 4;
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("An operation is not implemented: ");
                                    sb.append("unreachable");
                                    throw new NotImplementedError(StringBuilderCache.release(sb));
                                }
                            } else {
                                int varLen = deserializer.readVarLen();
                                iPosition = buffer.position() + varLen;
                                byteBufferSlice2 = buffer.slice();
                                byteBufferSlice2.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice2.limit(varLen);
                                baseBundleInfo._parse(id, byteBufferSlice2);
                                buffer.position(iPosition);
                                i2 = 5;
                            }
                        } else {
                            iPosition = iPosition2 + 8;
                        }
                    } else {
                        iPosition = iPosition2 + 1;
                    }
                    byteBufferSlice2 = buffer;
                    baseBundleInfo._parse(id, byteBufferSlice2);
                    buffer.position(iPosition);
                    i2 = 5;
                }
                this.bizModels = (BaseBundleInfo[]) ArraysKt___ArraysJvmKt.plus(baseBundleInfoArr, baseBundleInfo);
                return;
            }
            return;
        }
        BaseBundleInfo baseBundleInfo2 = new BaseBundleInfo();
        Deserializer deserializer2 = new Deserializer(byteBuffer);
        ByteBuffer buffer2 = deserializer2.getBuffer();
        int iLimit2 = buffer2.limit();
        int iPosition3 = buffer2.position();
        while (iPosition3 < iLimit2) {
            int id2 = deserializer2.readId();
            int iPosition4 = buffer2.position();
            int i4 = id2 & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 5) {
                            iPosition3 = iPosition4 + 4;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("An operation is not implemented: ");
                            sb2.append("unreachable");
                            throw new NotImplementedError(StringBuilderCache.release(sb2));
                        }
                    } else {
                        int varLen2 = deserializer2.readVarLen();
                        iPosition3 = buffer2.position() + varLen2;
                        byteBufferSlice = buffer2.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen2);
                        baseBundleInfo2._parse(id2, byteBufferSlice);
                        buffer2.position(iPosition3);
                    }
                } else {
                    iPosition3 = iPosition4 + 8;
                }
            } else {
                iPosition3 = iPosition4 + 1;
            }
            byteBufferSlice = buffer2;
            baseBundleInfo2._parse(id2, byteBufferSlice);
            buffer2.position(iPosition3);
        }
        this.base = baseBundleInfo2;
    }
}
