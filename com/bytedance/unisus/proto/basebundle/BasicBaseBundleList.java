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
public final class BasicBaseBundleList implements Proto {
    public BasicBaseBundleInfo base;
    public BasicBaseBundleInfo[] bizModels;

    public final BasicBaseBundleInfo component1() {
        return this.base;
    }

    public final BasicBaseBundleInfo[] component2() {
        return this.bizModels;
    }

    public final BasicBaseBundleList copy(BasicBaseBundleInfo basicBaseBundleInfo, BasicBaseBundleInfo[] basicBaseBundleInfoArr) {
        return new BasicBaseBundleList(basicBaseBundleInfo, basicBaseBundleInfoArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicBaseBundleList)) {
            return false;
        }
        BasicBaseBundleList basicBaseBundleList = (BasicBaseBundleList) obj;
        return Intrinsics.areEqual(this.base, basicBaseBundleList.base) && Intrinsics.areEqual(this.bizModels, basicBaseBundleList.bizModels);
    }

    public int hashCode() {
        BasicBaseBundleInfo basicBaseBundleInfo = this.base;
        int iHashCode = (basicBaseBundleInfo != null ? basicBaseBundleInfo.hashCode() : 0) * 31;
        BasicBaseBundleInfo[] basicBaseBundleInfoArr = this.bizModels;
        return iHashCode + (basicBaseBundleInfoArr != null ? Arrays.hashCode(basicBaseBundleInfoArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicBaseBundleList(base=");
        sb.append(this.base);
        sb.append(", bizModels=");
        sb.append(Arrays.toString(this.bizModels));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public BasicBaseBundleList() {
        this(new BasicBaseBundleInfo("", ""), new BasicBaseBundleInfo[0]);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, this.base, 70));
        for (BasicBaseBundleInfo basicBaseBundleInfo : this.bizModels) {
            serializer.invoke(2, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, basicBaseBundleInfo, 70));
        }
    }

    public BasicBaseBundleList(BasicBaseBundleInfo basicBaseBundleInfo, BasicBaseBundleInfo[] basicBaseBundleInfoArr) {
        this.base = basicBaseBundleInfo;
        this.bizModels = basicBaseBundleInfoArr;
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBufferSlice2;
        int i2 = 5;
        if (i != 10) {
            if (i == 18) {
                BasicBaseBundleInfo[] basicBaseBundleInfoArr = this.bizModels;
                BasicBaseBundleInfo basicBaseBundleInfo = new BasicBaseBundleInfo("", "");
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
                                basicBaseBundleInfo._parse(id, byteBufferSlice2);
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
                    basicBaseBundleInfo._parse(id, byteBufferSlice2);
                    buffer.position(iPosition);
                    i2 = 5;
                }
                this.bizModels = (BasicBaseBundleInfo[]) ArraysKt___ArraysJvmKt.plus(basicBaseBundleInfoArr, basicBaseBundleInfo);
                return;
            }
            return;
        }
        BasicBaseBundleInfo basicBaseBundleInfo2 = new BasicBaseBundleInfo("", "");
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
                        basicBaseBundleInfo2._parse(id2, byteBufferSlice);
                        buffer2.position(iPosition3);
                    }
                } else {
                    iPosition3 = iPosition4 + 8;
                }
            } else {
                iPosition3 = iPosition4 + 1;
            }
            byteBufferSlice = buffer2;
            basicBaseBundleInfo2._parse(id2, byteBufferSlice);
            buffer2.position(iPosition3);
        }
        this.base = basicBaseBundleInfo2;
    }
}
