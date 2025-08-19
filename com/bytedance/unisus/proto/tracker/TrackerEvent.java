package com.bytedance.unisus.proto.tracker;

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
public final class TrackerEvent implements Proto {
    public String name;
    public Map<String, String> params;

    private Object[] getObjects() {
        return new Object[]{this.name, this.params};
    }

    public final String component1() {
        return this.name;
    }

    public final Map<String, String> component2() {
        return this.params;
    }

    public final TrackerEvent copy(String str, Map<String, String> map) {
        return new TrackerEvent(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrackerEvent) {
            return CheckNpe.checkEqual(((TrackerEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TrackerEvent:%s,%s", getObjects());
    }

    public TrackerEvent() {
        this("", MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.name);
        Iterator<Map.Entry<String, String>> it = this.params.entrySet().iterator();
        while (it.hasNext()) {
            serializer.invoke(2, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, it.next(), 75));
        }
    }

    public TrackerEvent(String str, Map<String, String> map) {
        this.name = str;
        this.params = map;
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 10) {
            if (i == 18) {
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
                        this.params = MapsKt__MapsKt.plus(this.params, new Pair(str, str2));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int iLimit3 = byteBuffer.limit();
        byte[] bArr3 = new byte[iLimit3];
        byteBuffer.get(bArr3, 0, iLimit3);
        this.name = new String(bArr3, Charsets.UTF_8);
    }
}
