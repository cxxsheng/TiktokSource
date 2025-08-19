package com.bytedance.unisus.proto.network;

import androidx.core.view.MotionEventCompat;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class NetworkMetric implements Proto {
    public int connectDuration;
    public long connectEnd;
    public long connectStart;
    public int dnsDuration;
    public long domainLookupEnd;
    public long domainLookupStart;
    public int exeDuration;
    public int metricDuration;
    public int port;
    public int receiveDuration;
    public int receivedBytesCount;
    public long requestEnd;
    public long requestStart;
    public long responseEnd;
    public long responseStart;
    public int rtt;
    public int sendDuration;
    public int sentBytesCount;
    public boolean socketReused;
    public long sslConnectionEnd;
    public long sslConnectionStart;
    public int sslDuration;
    public int throughputKbps;
    public int waitDuration;
    public String estimateNetType = "";
    public String protocol = "";
    public String peerIP = "";
    public HttpClientType httpClientType = HttpClientType.DEFAULT_HTTP_CLIENT;

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        int i = this.dnsDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 13);
        serializer.getBuffer().putInt(i);
        int i2 = this.connectDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 21);
        serializer.getBuffer().putInt(i2);
        int i3 = this.sslDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 29);
        serializer.getBuffer().putInt(i3);
        int i4 = this.sendDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 37);
        serializer.getBuffer().putInt(i4);
        int i5 = this.waitDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 45);
        serializer.getBuffer().putInt(i5);
        int i6 = this.receiveDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 53);
        serializer.getBuffer().putInt(i6);
        int i7 = this.exeDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 61);
        serializer.getBuffer().putInt(i7);
        boolean z = this.socketReused;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 128);
        serializer.getBuffer().put((byte) 1);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        long j = this.requestStart;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 137);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j);
        long j2 = this.requestEnd;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 145);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j2);
        long j3 = this.domainLookupStart;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 153);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j3);
        long j4 = this.domainLookupEnd;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 161);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j4);
        long j5 = this.connectStart;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 169);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j5);
        long j6 = this.connectEnd;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 177);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j6);
        long j7 = this.sslConnectionStart;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 185);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j7);
        long j8 = this.sslConnectionEnd;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 193);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j8);
        long j9 = this.responseStart;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 201);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j9);
        long j10 = this.responseEnd;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 209);
        serializer.getBuffer().put((byte) 1);
        serializer.getBuffer().putLong(j10);
        int i8 = this.sentBytesCount;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 389);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().putInt(i8);
        int i9 = this.receivedBytesCount;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 397);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().putInt(i9);
        serializer.invoke(34, this.estimateNetType);
        serializer.invoke(35, this.protocol);
        serializer.invoke(36, this.peerIP);
        int i10 = this.port;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 429);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().putInt(i10);
        int i11 = this.rtt;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 437);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().putInt(i11);
        int i12 = this.throughputKbps;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 445);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().putInt(i12);
        byte b2 = this.httpClientType.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 448);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().put(b2);
        int i13 = this.metricDuration;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 461);
        serializer.getBuffer().put((byte) 2);
        serializer.getBuffer().putInt(i13);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(34);
        boolean z = false;
        switch (i) {
            case 13:
                this.dnsDuration = byteBuffer.getInt();
                break;
            case 21:
                this.connectDuration = byteBuffer.getInt();
                break;
            case 29:
                this.sslDuration = byteBuffer.getInt();
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                this.sendDuration = byteBuffer.getInt();
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                this.waitDuration = byteBuffer.getInt();
                break;
            case 53:
                this.receiveDuration = byteBuffer.getInt();
                break;
            case 61:
                this.exeDuration = byteBuffer.getInt();
                break;
            case 128:
                if (byteBuffer.get() == ((byte) 1)) {
                    z = true;
                }
                this.socketReused = z;
                break;
            case 137:
                this.requestStart = byteBuffer.getLong();
                break;
            case 145:
                this.requestEnd = byteBuffer.getLong();
                break;
            case 153:
                this.domainLookupStart = byteBuffer.getLong();
                break;
            case 161:
                this.domainLookupEnd = byteBuffer.getLong();
                break;
            case 169:
                this.connectStart = byteBuffer.getLong();
                break;
            case 177:
                this.connectEnd = byteBuffer.getLong();
                break;
            case 185:
                this.sslConnectionStart = byteBuffer.getLong();
                break;
            case 193:
                this.sslConnectionEnd = byteBuffer.getLong();
                break;
            case 201:
                this.responseStart = byteBuffer.getLong();
                break;
            case 209:
                this.responseEnd = byteBuffer.getLong();
                break;
            case 261:
                this.sentBytesCount = byteBuffer.getInt();
                break;
            case 269:
                this.receivedBytesCount = byteBuffer.getInt();
                break;
            case 274:
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.estimateNetType = new String(bArr, Charsets.UTF_8);
                break;
            case 282:
                int iLimit2 = byteBuffer.limit();
                byte[] bArr2 = new byte[iLimit2];
                byteBuffer.get(bArr2, 0, iLimit2);
                this.protocol = new String(bArr2, Charsets.UTF_8);
                break;
            case 290:
                int iLimit3 = byteBuffer.limit();
                byte[] bArr3 = new byte[iLimit3];
                byteBuffer.get(bArr3, 0, iLimit3);
                this.peerIP = new String(bArr3, Charsets.UTF_8);
                break;
            case 301:
                this.port = byteBuffer.getInt();
                break;
            case 309:
                this.rtt = byteBuffer.getInt();
                break;
            case 317:
                this.throughputKbps = byteBuffer.getInt();
                break;
            case 320:
                this.httpClientType = aFLambdaS393S0000000_35.invoke$4(byteBuffer);
                break;
            case 333:
                this.metricDuration = byteBuffer.getInt();
                break;
        }
    }

    public enum HttpClientType {
        DEFAULT_HTTP_CLIENT((byte) 0);

        public final byte id;

        HttpClientType(byte b) {
            this.id = b;
        }
    }
}
