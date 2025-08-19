package com.bytedance.unisus.proto.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.bytedance.unisus.proto.network.NetworkError;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class NetworkResponse implements Proto {
    public long contentLength;
    public NetworkError error;
    public Map<String, String> headers;
    public NetworkMetric metric;
    public byte[] rawData;
    public int statusCode;

    public final int component1() {
        return this.statusCode;
    }

    public final long component2() {
        return this.contentLength;
    }

    public final byte[] component3() {
        return this.rawData;
    }

    public final NetworkMetric component4() {
        return this.metric;
    }

    public final Map<String, String> component5() {
        return this.headers;
    }

    public final NetworkError component6() {
        return this.error;
    }

    public final NetworkResponse copy(int i, long j, byte[] bArr, NetworkMetric networkMetric, Map<String, String> map, NetworkError networkError) {
        return new NetworkResponse(i, j, bArr, networkMetric, map, networkError);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkResponse)) {
            return false;
        }
        NetworkResponse networkResponse = (NetworkResponse) obj;
        return this.statusCode == networkResponse.statusCode && this.contentLength == networkResponse.contentLength && Intrinsics.areEqual(this.rawData, networkResponse.rawData) && Intrinsics.areEqual(this.metric, networkResponse.metric) && Intrinsics.areEqual(this.headers, networkResponse.headers) && Intrinsics.areEqual(this.error, networkResponse.error);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        long j = this.contentLength;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        byte[] bArr = this.rawData;
        int iHashCode = (i2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        NetworkMetric networkMetric = this.metric;
        int iHashCode2 = (iHashCode + (networkMetric != null ? networkMetric.hashCode() : 0)) * 31;
        Map<String, String> map = this.headers;
        int iHashCode3 = (iHashCode2 + (map != null ? map.hashCode() : 0)) * 31;
        NetworkError networkError = this.error;
        return iHashCode3 + (networkError != null ? networkError.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", contentLength=");
        sb.append(this.contentLength);
        sb.append(", rawData=");
        sb.append(Arrays.toString(this.rawData));
        sb.append(", metric=");
        sb.append(this.metric);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public NetworkResponse() {
        this(0, 0L, null, new NetworkMetric(), MapsKt__MapsKt.emptyMap(), null);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        int i = this.statusCode;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 13);
        serializer.getBuffer().putInt(i);
        long j = this.contentLength;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 17);
        serializer.getBuffer().putLong(j);
        byte[] bArr = this.rawData;
        if (bArr != null) {
            int length = bArr.length;
            serializer.ensureCapacity(length + 6);
            serializer.getBuffer().put((byte) 26);
            serializer.writeVarLen(length);
            serializer.getBuffer().put(bArr, 0, bArr.length);
        }
        serializer.invoke(4, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, this.metric, 70));
        Iterator<Map.Entry<String, String>> it = this.headers.entrySet().iterator();
        while (it.hasNext()) {
            serializer.invoke(5, (Function0<Unit>) new ALambdaS560S0200000_35(serializer, it.next(), 35));
        }
        NetworkError networkError = this.error;
        if (networkError != null) {
            serializer.invoke(6, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, networkError, 70));
        }
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBufferSlice2;
        if (i != 13) {
            if (i != 17) {
                if (i != 26) {
                    if (i != 34) {
                        if (i != 42) {
                            if (i == 50) {
                                NetworkError networkError = new NetworkError(NetworkError.ErrorType.NO_ERROR, 0, "");
                                Deserializer deserializer = new Deserializer(byteBuffer);
                                ByteBuffer buffer = deserializer.getBuffer();
                                int iLimit = buffer.limit();
                                int iPosition = buffer.position();
                                while (iPosition < iLimit) {
                                    int id = deserializer.readId();
                                    int iPosition2 = buffer.position();
                                    int i2 = id & 7;
                                    if (i2 != 0) {
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                if (i2 == 5) {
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
                                                networkError._parse(id, byteBufferSlice2);
                                                buffer.position(iPosition);
                                            }
                                        } else {
                                            iPosition = iPosition2 + 8;
                                        }
                                    } else {
                                        iPosition = iPosition2 + 1;
                                    }
                                    byteBufferSlice2 = buffer;
                                    networkError._parse(id, byteBufferSlice2);
                                    buffer.position(iPosition);
                                }
                                this.error = networkError;
                                return;
                            }
                            return;
                        }
                        Deserializer deserializer2 = new Deserializer(byteBuffer);
                        ByteBuffer buffer2 = deserializer2.getBuffer();
                        if (buffer2.position() < buffer2.limit() && deserializer2.readId() == 10) {
                            buffer2.position();
                            int varLen2 = deserializer2.readVarLen();
                            int iPosition3 = buffer2.position() + varLen2;
                            ByteBuffer byteBufferSlice3 = buffer2.slice();
                            byteBufferSlice3.order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferSlice3.limit(varLen2);
                            int iLimit2 = byteBufferSlice3.limit();
                            byte[] bArr = new byte[iLimit2];
                            byteBufferSlice3.get(bArr, 0, iLimit2);
                            String str = new String(bArr, Charsets.UTF_8);
                            buffer2.position(iPosition3);
                            ByteBuffer buffer3 = deserializer2.getBuffer();
                            if (buffer3.position() < buffer3.limit() && deserializer2.readId() == 18) {
                                buffer3.position();
                                int varLen3 = deserializer2.readVarLen();
                                int iPosition4 = buffer3.position() + varLen3;
                                ByteBuffer byteBufferSlice4 = buffer3.slice();
                                byteBufferSlice4.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice4.limit(varLen3);
                                int iLimit3 = byteBufferSlice4.limit();
                                byte[] bArr2 = new byte[iLimit3];
                                byteBufferSlice4.get(bArr2, 0, iLimit3);
                                String str2 = new String(bArr2, Charsets.UTF_8);
                                buffer3.position(iPosition4);
                                this.headers = MapsKt__MapsKt.plus(this.headers, new Pair(str, str2));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    NetworkMetric networkMetric = new NetworkMetric();
                    Deserializer deserializer3 = new Deserializer(byteBuffer);
                    ByteBuffer buffer4 = deserializer3.getBuffer();
                    int iLimit4 = buffer4.limit();
                    int iPosition5 = buffer4.position();
                    while (iPosition5 < iLimit4) {
                        int id2 = deserializer3.readId();
                        int iPosition6 = buffer4.position();
                        int i3 = id2 & 7;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 == 5) {
                                        iPosition5 = iPosition6 + 4;
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("An operation is not implemented: ");
                                        sb2.append("unreachable");
                                        throw new NotImplementedError(StringBuilderCache.release(sb2));
                                    }
                                } else {
                                    int varLen4 = deserializer3.readVarLen();
                                    iPosition5 = buffer4.position() + varLen4;
                                    byteBufferSlice = buffer4.slice();
                                    byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                                    byteBufferSlice.limit(varLen4);
                                    networkMetric._parse(id2, byteBufferSlice);
                                    buffer4.position(iPosition5);
                                }
                            } else {
                                iPosition5 = iPosition6 + 8;
                            }
                        } else {
                            iPosition5 = iPosition6 + 1;
                        }
                        byteBufferSlice = buffer4;
                        networkMetric._parse(id2, byteBufferSlice);
                        buffer4.position(iPosition5);
                    }
                    this.metric = networkMetric;
                    return;
                }
                int iLimit5 = byteBuffer.limit();
                byte[] bArr3 = new byte[iLimit5];
                byteBuffer.get(bArr3, 0, iLimit5);
                this.rawData = bArr3;
                return;
            }
            this.contentLength = byteBuffer.getLong();
            return;
        }
        this.statusCode = byteBuffer.getInt();
    }

    public NetworkResponse(int i, long j, byte[] bArr, NetworkMetric networkMetric, Map<String, String> map, NetworkError networkError) {
        this.statusCode = i;
        this.contentLength = j;
        this.rawData = bArr;
        this.metric = networkMetric;
        this.headers = map;
        this.error = networkError;
    }
}
