package com.bytedance.unisus.proto.network;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public class NetworkRequest implements Proto {
    public byte[] body;
    public boolean enableCache;
    public int id;
    public long timeout;
    public EngineType engineType = EngineType.DEFAULT;
    public MethodType methodType = MethodType.GET;
    public String url = "";
    public NetworkRequestOptions requestOptions = new NetworkRequestOptions(false, false, false);
    public Map<String, String> headers = MapsKt__MapsKt.emptyMap();
    public Map<String, String> query = MapsKt__MapsKt.emptyMap();
    public String from = "";
    public TagType tagType = TagType.NONE;

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        byte b2 = this.engineType.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 8);
        serializer.getBuffer().put(b2);
        byte b3 = this.methodType.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 16);
        serializer.getBuffer().put(b3);
        serializer.invoke(3, this.url);
        byte[] bArr = this.body;
        if (bArr != null) {
            int length = bArr.length;
            serializer.ensureCapacity(length + 6);
            serializer.getBuffer().put((byte) 34);
            serializer.writeVarLen(length);
            serializer.getBuffer().put(bArr, 0, bArr.length);
        }
        boolean z = this.enableCache;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 40);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        serializer.invoke(6, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, this.requestOptions, 70));
        long j = this.timeout;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 57);
        serializer.getBuffer().putLong(j);
        Iterator<Map.Entry<String, String>> it = this.headers.entrySet().iterator();
        while (it.hasNext()) {
            serializer.invoke(8, (Function0<Unit>) new ALambdaS560S0200000_35(serializer, it.next(), 33));
        }
        Iterator<Map.Entry<String, String>> it2 = this.query.entrySet().iterator();
        while (it2.hasNext()) {
            serializer.invoke(9, (Function0<Unit>) new ALambdaS560S0200000_35(serializer, it2.next(), 34));
        }
        int i = this.id;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 133);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putInt(i);
        serializer.invoke(19, this.from);
        byte b4 = this.tagType.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) BalanceExecutionNormalLow.ID);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().put(b4);
    }

    public void _parse(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(35);
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_352 = AFLambdaS393S0000000_35.get$arr$(36);
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_353 = AFLambdaS393S0000000_35.get$arr$(37);
        boolean z = false;
        switch (i) {
            case 8:
                this.engineType = aFLambdaS393S0000000_352.invoke$6(byteBuffer);
                return;
            case 16:
                this.methodType = aFLambdaS393S0000000_35.invoke$5(byteBuffer);
                return;
            case 26:
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.url = new String(bArr, Charsets.UTF_8);
                return;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                int iLimit2 = byteBuffer.limit();
                byte[] bArr2 = new byte[iLimit2];
                byteBuffer.get(bArr2, 0, iLimit2);
                this.body = bArr2;
                return;
            case 40:
                if (byteBuffer.get() == ((byte) 1)) {
                    z = true;
                }
                this.enableCache = z;
                return;
            case 50:
                NetworkRequestOptions networkRequestOptions = new NetworkRequestOptions(false, false, false);
                Deserializer deserializer = new Deserializer(byteBuffer);
                ByteBuffer buffer = deserializer.getBuffer();
                int iLimit3 = buffer.limit();
                int iPosition = buffer.position();
                while (iPosition < iLimit3) {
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
                                byteBufferSlice = buffer.slice();
                                byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice.limit(varLen);
                                networkRequestOptions._parse(id, byteBufferSlice);
                                buffer.position(iPosition);
                            }
                        } else {
                            iPosition = iPosition2 + 8;
                        }
                    } else {
                        iPosition = iPosition2 + 1;
                    }
                    byteBufferSlice = buffer;
                    networkRequestOptions._parse(id, byteBufferSlice);
                    buffer.position(iPosition);
                }
                this.requestOptions = networkRequestOptions;
                return;
            case 57:
                this.timeout = byteBuffer.getLong();
                return;
            case 66:
                Deserializer deserializer2 = new Deserializer(byteBuffer);
                ByteBuffer buffer2 = deserializer2.getBuffer();
                if (buffer2.position() < buffer2.limit() && deserializer2.readId() == 10) {
                    buffer2.position();
                    int varLen2 = deserializer2.readVarLen();
                    int iPosition3 = buffer2.position() + varLen2;
                    ByteBuffer byteBufferSlice2 = buffer2.slice();
                    byteBufferSlice2.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice2.limit(varLen2);
                    int iLimit4 = byteBufferSlice2.limit();
                    byte[] bArr3 = new byte[iLimit4];
                    byteBufferSlice2.get(bArr3, 0, iLimit4);
                    String str = new String(bArr3, Charsets.UTF_8);
                    buffer2.position(iPosition3);
                    ByteBuffer buffer3 = deserializer2.getBuffer();
                    if (buffer3.position() < buffer3.limit() && deserializer2.readId() == 18) {
                        buffer3.position();
                        int varLen3 = deserializer2.readVarLen();
                        int iPosition4 = buffer3.position() + varLen3;
                        ByteBuffer byteBufferSlice3 = buffer3.slice();
                        byteBufferSlice3.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice3.limit(varLen3);
                        int iLimit5 = byteBufferSlice3.limit();
                        byte[] bArr4 = new byte[iLimit5];
                        byteBufferSlice3.get(bArr4, 0, iLimit5);
                        String str2 = new String(bArr4, Charsets.UTF_8);
                        buffer3.position(iPosition4);
                        this.headers = MapsKt__MapsKt.plus(this.headers, new Pair(str, str2));
                        return;
                    }
                    return;
                }
                return;
            case 74:
                Deserializer deserializer3 = new Deserializer(byteBuffer);
                ByteBuffer buffer4 = deserializer3.getBuffer();
                if (buffer4.position() < buffer4.limit() && deserializer3.readId() == 10) {
                    buffer4.position();
                    int varLen4 = deserializer3.readVarLen();
                    int iPosition5 = buffer4.position() + varLen4;
                    ByteBuffer byteBufferSlice4 = buffer4.slice();
                    byteBufferSlice4.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice4.limit(varLen4);
                    int iLimit6 = byteBufferSlice4.limit();
                    byte[] bArr5 = new byte[iLimit6];
                    byteBufferSlice4.get(bArr5, 0, iLimit6);
                    String str3 = new String(bArr5, Charsets.UTF_8);
                    buffer4.position(iPosition5);
                    ByteBuffer buffer5 = deserializer3.getBuffer();
                    if (buffer5.position() < buffer5.limit() && deserializer3.readId() == 18) {
                        buffer5.position();
                        int varLen5 = deserializer3.readVarLen();
                        int iPosition6 = buffer5.position() + varLen5;
                        ByteBuffer byteBufferSlice5 = buffer5.slice();
                        byteBufferSlice5.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice5.limit(varLen5);
                        int iLimit7 = byteBufferSlice5.limit();
                        byte[] bArr6 = new byte[iLimit7];
                        byteBufferSlice5.get(bArr6, 0, iLimit7);
                        String str4 = new String(bArr6, Charsets.UTF_8);
                        buffer5.position(iPosition6);
                        this.query = MapsKt__MapsKt.plus(this.query, new Pair(str3, str4));
                        return;
                    }
                    return;
                }
                return;
            case 133:
                this.id = byteBuffer.getInt();
                return;
            case 154:
                int iLimit8 = byteBuffer.limit();
                byte[] bArr7 = new byte[iLimit8];
                byteBuffer.get(bArr7, 0, iLimit8);
                this.from = new String(bArr7, Charsets.UTF_8);
                return;
            case BalanceExecutionNormalLow.ID /* 160 */:
                this.tagType = aFLambdaS393S0000000_353.invoke$7(byteBuffer);
                return;
            default:
                return;
        }
    }

    public enum EngineType {
        DEFAULT((byte) 0),
        TTNET((byte) 1);

        public final byte id;

        EngineType(byte b) {
            this.id = b;
        }
    }

    public enum MethodType {
        GET((byte) 0),
        POST((byte) 1),
        PUT((byte) 2),
        DELETE((byte) 3),
        OPTIONS((byte) 4),
        HEAD((byte) 5);

        public final byte id;

        MethodType(byte b) {
            this.id = b;
        }
    }

    public enum TagType {
        NONE((byte) 0),
        AUTO((byte) 1),
        MANUAL((byte) 2);

        public final byte id;

        TagType(byte b) {
            this.id = b;
        }
    }
}
