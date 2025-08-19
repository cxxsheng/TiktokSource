package com.bytedance.unisus.proto.slardar;

import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class SlardarRequest implements Proto {
    public Map<String, String> category;
    public Map<String, String> extra;
    public Map<String, Double> metric;
    public String name;

    private Object[] getObjects() {
        return new Object[]{this.name, this.metric, this.category, this.extra};
    }

    public final String component1() {
        return this.name;
    }

    public final Map<String, Double> component2() {
        return this.metric;
    }

    public final Map<String, String> component3() {
        return this.category;
    }

    public final Map<String, String> component4() {
        return this.extra;
    }

    public final SlardarRequest copy(String str, Map<String, Double> map, Map<String, String> map2, Map<String, String> map3) {
        return new SlardarRequest(str, map, map2, map3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlardarRequest) {
            return CheckNpe.checkEqual(((SlardarRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlardarRequest:%s,%s,%s,%s", getObjects());
    }

    public SlardarRequest() {
        this("", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.name);
        Iterator<Map.Entry<String, Double>> it = this.metric.entrySet().iterator();
        while (it.hasNext()) {
            serializer.invoke(2, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, it.next(), 72));
        }
        Iterator<Map.Entry<String, String>> it2 = this.category.entrySet().iterator();
        while (it2.hasNext()) {
            serializer.invoke(3, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, it2.next(), 73));
        }
        Iterator<Map.Entry<String, String>> it3 = this.extra.entrySet().iterator();
        while (it3.hasNext()) {
            serializer.invoke(4, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, it3.next(), 74));
        }
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 10) {
            if (i != 18) {
                if (i != 26) {
                    if (i == 34) {
                        Deserializer deserializer = new Deserializer(byteBuffer);
                        ByteBuffer buffer = deserializer.getBuffer();
                        if (buffer.position() < buffer.limit() && deserializer.readId() == 10) {
                            buffer.position();
                            int varLen = deserializer.readVarLen();
                            int iPosition = buffer.position() + varLen;
                            ByteBuffer byteBufferSlice = buffer.slice();
                            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferSlice.limit(varLen);
                            int iLimit = byteBufferSlice.limit();
                            byte[] bArr = new byte[iLimit];
                            byteBufferSlice.get(bArr, 0, iLimit);
                            String str = new String(bArr, Charsets.UTF_8);
                            buffer.position(iPosition);
                            ByteBuffer buffer2 = deserializer.getBuffer();
                            if (buffer2.position() < buffer2.limit() && deserializer.readId() == 18) {
                                buffer2.position();
                                int varLen2 = deserializer.readVarLen();
                                int iPosition2 = buffer2.position() + varLen2;
                                ByteBuffer byteBufferSlice2 = buffer2.slice();
                                byteBufferSlice2.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice2.limit(varLen2);
                                int iLimit2 = byteBufferSlice2.limit();
                                byte[] bArr2 = new byte[iLimit2];
                                byteBufferSlice2.get(bArr2, 0, iLimit2);
                                String str2 = new String(bArr2, Charsets.UTF_8);
                                buffer2.position(iPosition2);
                                this.extra = MapsKt__MapsKt.plus(this.extra, new Pair(str, str2));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Deserializer deserializer2 = new Deserializer(byteBuffer);
                ByteBuffer buffer3 = deserializer2.getBuffer();
                if (buffer3.position() < buffer3.limit() && deserializer2.readId() == 10) {
                    buffer3.position();
                    int varLen3 = deserializer2.readVarLen();
                    int iPosition3 = buffer3.position() + varLen3;
                    ByteBuffer byteBufferSlice3 = buffer3.slice();
                    byteBufferSlice3.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice3.limit(varLen3);
                    int iLimit3 = byteBufferSlice3.limit();
                    byte[] bArr3 = new byte[iLimit3];
                    byteBufferSlice3.get(bArr3, 0, iLimit3);
                    String str3 = new String(bArr3, Charsets.UTF_8);
                    buffer3.position(iPosition3);
                    ByteBuffer buffer4 = deserializer2.getBuffer();
                    if (buffer4.position() < buffer4.limit() && deserializer2.readId() == 18) {
                        buffer4.position();
                        int varLen4 = deserializer2.readVarLen();
                        int iPosition4 = buffer4.position() + varLen4;
                        ByteBuffer byteBufferSlice4 = buffer4.slice();
                        byteBufferSlice4.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice4.limit(varLen4);
                        int iLimit4 = byteBufferSlice4.limit();
                        byte[] bArr4 = new byte[iLimit4];
                        byteBufferSlice4.get(bArr4, 0, iLimit4);
                        String str4 = new String(bArr4, Charsets.UTF_8);
                        buffer4.position(iPosition4);
                        this.category = MapsKt__MapsKt.plus(this.category, new Pair(str3, str4));
                        return;
                    }
                    return;
                }
                return;
            }
            Deserializer deserializer3 = new Deserializer(byteBuffer);
            ByteBuffer buffer5 = deserializer3.getBuffer();
            if (buffer5.position() < buffer5.limit() && deserializer3.readId() == 10) {
                buffer5.position();
                int varLen5 = deserializer3.readVarLen();
                int iPosition5 = buffer5.position() + varLen5;
                ByteBuffer byteBufferSlice5 = buffer5.slice();
                byteBufferSlice5.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferSlice5.limit(varLen5);
                int iLimit5 = byteBufferSlice5.limit();
                byte[] bArr5 = new byte[iLimit5];
                byteBufferSlice5.get(bArr5, 0, iLimit5);
                String str5 = new String(bArr5, Charsets.UTF_8);
                buffer5.position(iPosition5);
                ByteBuffer buffer6 = deserializer3.getBuffer();
                if (buffer6.position() < buffer6.limit() && deserializer3.readId() == 17) {
                    int iPosition6 = buffer6.position() + 8;
                    Double dValueOf = Double.valueOf(buffer6.getDouble());
                    buffer6.position(iPosition6);
                    if (dValueOf != null) {
                        this.metric = MapsKt__MapsKt.plus(this.metric, new Pair(str5, Double.valueOf(dValueOf.doubleValue())));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int iLimit6 = byteBuffer.limit();
        byte[] bArr6 = new byte[iLimit6];
        byteBuffer.get(bArr6, 0, iLimit6);
        this.name = new String(bArr6, Charsets.UTF_8);
    }

    public SlardarRequest(String str, Map<String, Double> map, Map<String, String> map2, Map<String, String> map3) {
        this.name = str;
        this.metric = map;
        this.category = map2;
        this.extra = map3;
    }
}
