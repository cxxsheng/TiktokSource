package com.bytedance.unisus.proto.demo;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.ProtoKt;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class DemoRequest implements Proto {
    public Object any1;
    public Object any2;
    public Map<String, ? extends Object> any3;
    public boolean b;
    public float f;
    public int id;
    public Integer id2;
    public String name2;
    public Header single_header;
    public State2 state2;
    public String name = "";
    public long[] uuid = new long[0];
    public byte[] buf = new byte[0];
    public double[] d = new double[0];
    public Header[] headers = new Header[0];
    public String[] strings = new String[0];
    public String u16 = "";
    public State state = State.INIT;
    public State[] states = new State[0];
    public Map<String, File> files = MapsKt__MapsKt.emptyMap();

    public DemoRequest() {
        Unit unit = Unit.INSTANCE;
        this.any1 = unit;
        this.any2 = unit;
        this.any3 = MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        int i = this.id;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 13);
        serializer.getBuffer().putInt(i);
        serializer.invoke(2, this.name);
        String str = this.name2;
        if (str != null) {
            serializer.invoke(3, str);
        }
        Integer num = this.id2;
        if (num != null) {
            int iIntValue = num.intValue();
            serializer.ensureCapacity(6);
            serializer.getBuffer().put((byte) 37);
            serializer.getBuffer().putInt(iIntValue);
        }
        long[] jArr = this.uuid;
        int length = jArr.length * 8;
        serializer.ensureCapacity(length + 6);
        serializer.getBuffer().put((byte) 42);
        serializer.writeVarLen(length);
        serializer.getBuffer().asLongBuffer().put(jArr, 0, jArr.length);
        serializer.getBuffer().position(serializer.getBuffer().position() + length);
        boolean z = this.b;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 48);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        byte[] bArr = this.buf;
        int length2 = bArr.length;
        serializer.ensureCapacity(length2 + 6);
        serializer.getBuffer().put((byte) 58);
        serializer.writeVarLen(length2);
        serializer.getBuffer().put(bArr, 0, bArr.length);
        double[] dArr = this.d;
        int length3 = dArr.length * 8;
        serializer.ensureCapacity(length3 + 6);
        serializer.getBuffer().put((byte) 66);
        serializer.writeVarLen(length3);
        serializer.getBuffer().asDoubleBuffer().put(dArr, 0, dArr.length);
        serializer.getBuffer().position(serializer.getBuffer().position() + length3);
        float f = this.f;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 77);
        serializer.getBuffer().putFloat(f);
        for (Header header : this.headers) {
            serializer.invoke(10, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, header, 70));
        }
        Header header2 = this.single_header;
        if (header2 != null) {
            serializer.invoke(11, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, header2, 70));
        }
        for (String str2 : this.strings) {
            serializer.invoke(12, str2);
        }
        serializer.u16(13, this.u16);
        byte b2 = this.state.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 112);
        serializer.getBuffer().put(b2);
        State[] stateArr = this.states;
        serializer.ensureCapacity(stateArr.length + 6);
        serializer.getBuffer().put((byte) 122);
        serializer.writeVarLen(stateArr.length);
        for (State state : stateArr) {
            serializer.getBuffer().put(state.id);
        }
        State2 state2 = this.state2;
        if (state2 != null) {
            byte b3 = state2.id;
            serializer.ensureCapacity(3);
            serializer.getBuffer().put((byte) 128);
            serializer.getBuffer().put((byte) 1);
            serializer.getBuffer().put(b3);
        }
        Iterator<Map.Entry<String, File>> it = this.files.entrySet().iterator();
        while (it.hasNext()) {
            serializer.invoke(17, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, it.next(), 71));
        }
        serializer.invoke(18, this.any1);
        serializer.invoke(19, this.any2);
        Iterator<Map.Entry<String, ? extends Object>> it2 = this.any3.entrySet().iterator();
        while (it2.hasNext()) {
            serializer.invoke(20, (Function0<Unit>) new ALambdaS560S0200000_35(serializer, it2.next(), 32));
        }
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBufferSlice2;
        ByteBuffer byteBufferSlice3;
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(31);
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_352 = AFLambdaS393S0000000_35.get$arr$(32);
        int i2 = 5;
        boolean z = false;
        int i3 = 1;
        switch (i) {
            case 13:
                this.id = byteBuffer.getInt();
                return;
            case 18:
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.name = new String(bArr, Charsets.UTF_8);
                return;
            case 26:
                int iLimit2 = byteBuffer.limit();
                byte[] bArr2 = new byte[iLimit2];
                byteBuffer.get(bArr2, 0, iLimit2);
                this.name2 = new String(bArr2, Charsets.UTF_8);
                return;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                this.id2 = Integer.valueOf(byteBuffer.getInt());
                return;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                int iLimit3 = byteBuffer.limit() / 8;
                long[] jArr = new long[iLimit3];
                byteBuffer.asLongBuffer().get(jArr, 0, iLimit3);
                this.uuid = jArr;
                return;
            case 48:
                if (byteBuffer.get() == ((byte) 1)) {
                    z = true;
                }
                this.b = z;
                return;
            case 58:
                int iLimit4 = byteBuffer.limit();
                byte[] bArr3 = new byte[iLimit4];
                byteBuffer.get(bArr3, 0, iLimit4);
                this.buf = bArr3;
                return;
            case 66:
                int iLimit5 = byteBuffer.limit() / 8;
                double[] dArr = new double[iLimit5];
                byteBuffer.asDoubleBuffer().get(dArr, 0, iLimit5);
                this.d = dArr;
                return;
            case 77:
                this.f = byteBuffer.getFloat();
                return;
            case 82:
                Header[] headerArr = this.headers;
                Header header = new Header("", "");
                Deserializer deserializer = new Deserializer(byteBuffer);
                ByteBuffer buffer = deserializer.getBuffer();
                int iLimit6 = buffer.limit();
                int iPosition = buffer.position();
                while (iPosition < iLimit6) {
                    int id = deserializer.readId();
                    int iPosition2 = buffer.position();
                    int i4 = id & 7;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 == 5) {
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
                                byteBufferSlice = buffer.slice();
                                byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice.limit(varLen);
                                header._parse(id, byteBufferSlice);
                                buffer.position(iPosition);
                            }
                        } else {
                            iPosition = iPosition2 + 8;
                        }
                    } else {
                        iPosition = iPosition2 + 1;
                    }
                    byteBufferSlice = buffer;
                    header._parse(id, byteBufferSlice);
                    buffer.position(iPosition);
                }
                this.headers = (Header[]) ArraysKt___ArraysJvmKt.plus(headerArr, header);
                return;
            case 90:
                Header header2 = new Header("", "");
                Deserializer deserializer2 = new Deserializer(byteBuffer);
                ByteBuffer buffer2 = deserializer2.getBuffer();
                int iLimit7 = buffer2.limit();
                int iPosition3 = buffer2.position();
                while (iPosition3 < iLimit7) {
                    int id2 = deserializer2.readId();
                    int iPosition4 = buffer2.position();
                    int i5 = id2 & 7;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 == 5) {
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
                                byteBufferSlice2 = buffer2.slice();
                                byteBufferSlice2.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice2.limit(varLen2);
                                header2._parse(id2, byteBufferSlice2);
                                buffer2.position(iPosition3);
                            }
                        } else {
                            iPosition3 = iPosition4 + 8;
                        }
                    } else {
                        iPosition3 = iPosition4 + 1;
                    }
                    byteBufferSlice2 = buffer2;
                    header2._parse(id2, byteBufferSlice2);
                    buffer2.position(iPosition3);
                }
                this.single_header = header2;
                return;
            case 98:
                String[] strArr = this.strings;
                int iLimit8 = byteBuffer.limit();
                byte[] bArr4 = new byte[iLimit8];
                byteBuffer.get(bArr4, 0, iLimit8);
                this.strings = (String[]) ArraysKt___ArraysJvmKt.plus(strArr, new String(bArr4, Charsets.UTF_8));
                return;
            case 106:
                int iLimit9 = byteBuffer.limit() / 2;
                char[] cArr = new char[iLimit9];
                byteBuffer.asCharBuffer().get(cArr, 0, iLimit9);
                this.u16 = new String(cArr);
                return;
            case 112:
                this.state = aFLambdaS393S0000000_35.invoke$1(byteBuffer);
                return;
            case 122:
                int iLimit10 = byteBuffer.limit();
                State[] stateArr = new State[iLimit10];
                for (int i6 = 0; i6 < iLimit10; i6++) {
                    stateArr[i6] = AFLambdaS393S0000000_35.get$arr$(31).invoke$1(byteBuffer);
                }
                this.states = stateArr;
                return;
            case 128:
                this.state2 = aFLambdaS393S0000000_352.invoke$2(byteBuffer);
                return;
            case 138:
                Deserializer deserializer3 = new Deserializer(byteBuffer);
                ByteBuffer buffer3 = deserializer3.getBuffer();
                if (buffer3.position() < buffer3.limit() && deserializer3.readId() == 10) {
                    buffer3.position();
                    int varLen3 = deserializer3.readVarLen();
                    int iPosition5 = buffer3.position() + varLen3;
                    ByteBuffer byteBufferSlice4 = buffer3.slice();
                    byteBufferSlice4.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice4.limit(varLen3);
                    int iLimit11 = byteBufferSlice4.limit();
                    byte[] bArr5 = new byte[iLimit11];
                    byteBufferSlice4.get(bArr5, 0, iLimit11);
                    String str = new String(bArr5, Charsets.UTF_8);
                    buffer3.position(iPosition5);
                    ByteBuffer buffer4 = deserializer3.getBuffer();
                    if (buffer4.position() < buffer4.limit() && deserializer3.readId() == 18) {
                        buffer4.position();
                        int varLen4 = deserializer3.readVarLen();
                        int iPosition6 = buffer4.position() + varLen4;
                        ByteBuffer byteBufferSlice5 = buffer4.slice();
                        byteBufferSlice5.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice5.limit(varLen4);
                        File file = new File("", 0L);
                        Deserializer deserializer4 = new Deserializer(byteBufferSlice5);
                        ByteBuffer buffer5 = deserializer4.getBuffer();
                        int iLimit12 = buffer5.limit();
                        int iPosition7 = buffer5.position();
                        while (iPosition7 < iLimit12) {
                            int id3 = deserializer4.readId();
                            int iPosition8 = buffer5.position();
                            int i7 = id3 & 7;
                            if (i7 != 0) {
                                if (i7 != i3) {
                                    if (i7 != 2) {
                                        if (i7 == i2) {
                                            iPosition7 = iPosition8 + 4;
                                        } else {
                                            throw new NotImplementedError("An operation is not implemented: unreachable");
                                        }
                                    } else {
                                        int varLen5 = deserializer4.readVarLen();
                                        iPosition7 = buffer5.position() + varLen5;
                                        byteBufferSlice3 = buffer5.slice();
                                        byteBufferSlice3.order(ByteOrder.LITTLE_ENDIAN);
                                        byteBufferSlice3.limit(varLen5);
                                        file._parse(id3, byteBufferSlice3);
                                        buffer5.position(iPosition7);
                                        i2 = 5;
                                        i3 = 1;
                                    }
                                } else {
                                    iPosition7 = iPosition8 + 8;
                                }
                            } else {
                                iPosition7 = iPosition8 + 1;
                            }
                            byteBufferSlice3 = buffer5;
                            file._parse(id3, byteBufferSlice3);
                            buffer5.position(iPosition7);
                            i2 = 5;
                            i3 = 1;
                        }
                        buffer4.position(iPosition6);
                        this.files = MapsKt__MapsKt.plus(this.files, new Pair(str, file));
                        return;
                    }
                    return;
                }
                return;
            case 146:
                this.any1 = ProtoKt.readAny(byteBuffer);
                return;
            case 154:
                this.any2 = ProtoKt.readAny(byteBuffer);
                return;
            case 162:
                Deserializer deserializer5 = new Deserializer(byteBuffer);
                ByteBuffer buffer6 = deserializer5.getBuffer();
                if (buffer6.position() < buffer6.limit() && deserializer5.readId() == 10) {
                    buffer6.position();
                    int varLen6 = deserializer5.readVarLen();
                    int iPosition9 = buffer6.position() + varLen6;
                    ByteBuffer byteBufferSlice6 = buffer6.slice();
                    byteBufferSlice6.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice6.limit(varLen6);
                    int iLimit13 = byteBufferSlice6.limit();
                    byte[] bArr6 = new byte[iLimit13];
                    byteBufferSlice6.get(bArr6, 0, iLimit13);
                    String str2 = new String(bArr6, Charsets.UTF_8);
                    buffer6.position(iPosition9);
                    ByteBuffer buffer7 = deserializer5.getBuffer();
                    if (buffer7.position() < buffer7.limit() && deserializer5.readId() == 18) {
                        buffer7.position();
                        int varLen7 = deserializer5.readVarLen();
                        int iPosition10 = buffer7.position() + varLen7;
                        ByteBuffer byteBufferSlice7 = buffer7.slice();
                        byteBufferSlice7.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice7.limit(varLen7);
                        Object any = ProtoKt.readAny(byteBufferSlice7);
                        buffer7.position(iPosition10);
                        if (any != null) {
                            this.any3 = MapsKt__MapsKt.plus(this.any3, new Pair(str2, any));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public enum State {
        INIT((byte) 0),
        PLAY((byte) 1),
        PAUSE((byte) 2),
        STOP((byte) 3);

        public final byte id;

        State(byte b) {
            this.id = b;
        }
    }

    public enum State2 {
        INIT((byte) 0),
        PLAY((byte) 1),
        STOP((byte) 3);

        public final byte id;

        State2(byte b) {
            this.id = b;
        }
    }
}
