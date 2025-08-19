package com.bytedance.unisus.proto.plugin;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class LoadMetric implements Proto {
    public boolean async;
    public boolean complete;
    public long endUs;
    public int errCode;
    public String errMsg;
    public int errSubCode;
    public long readEndUs;
    public long startUs;
    public String id = "";
    public String version = "";

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        byte b2;
        serializer.invoke(1, this.id);
        serializer.invoke(2, this.version);
        long j = this.startUs;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 25);
        serializer.getBuffer().putLong(j);
        long j2 = this.readEndUs;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 33);
        serializer.getBuffer().putLong(j2);
        long j3 = this.endUs;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 41);
        serializer.getBuffer().putLong(j3);
        boolean z = this.complete;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 48);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        int i = this.errCode;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 61);
        serializer.getBuffer().putInt(i);
        int i2 = this.errSubCode;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 69);
        serializer.getBuffer().putInt(i2);
        String str = this.errMsg;
        if (str != null) {
            serializer.invoke(9, str);
        }
        boolean z2 = this.async;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 80);
        ByteBuffer buffer2 = serializer.getBuffer();
        if (z2) {
            b2 = (byte) 1;
        } else {
            b2 = (byte) 0;
        }
        buffer2.put(b2);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        boolean z = false;
        if (i != 10) {
            if (i != 18) {
                if (i != 25) {
                    if (i != 33) {
                        if (i != 41) {
                            if (i != 48) {
                                if (i != 61) {
                                    if (i != 69) {
                                        if (i != 74) {
                                            if (i == 80) {
                                                if (byteBuffer.get() == ((byte) 1)) {
                                                    z = true;
                                                }
                                                this.async = z;
                                                return;
                                            }
                                            return;
                                        }
                                        int iLimit = byteBuffer.limit();
                                        byte[] bArr = new byte[iLimit];
                                        byteBuffer.get(bArr, 0, iLimit);
                                        this.errMsg = new String(bArr, Charsets.UTF_8);
                                        return;
                                    }
                                    this.errSubCode = byteBuffer.getInt();
                                    return;
                                }
                                this.errCode = byteBuffer.getInt();
                                return;
                            }
                            if (byteBuffer.get() == ((byte) 1)) {
                                z = true;
                            }
                            this.complete = z;
                            return;
                        }
                        this.endUs = byteBuffer.getLong();
                        return;
                    }
                    this.readEndUs = byteBuffer.getLong();
                    return;
                }
                this.startUs = byteBuffer.getLong();
                return;
            }
            int iLimit2 = byteBuffer.limit();
            byte[] bArr2 = new byte[iLimit2];
            byteBuffer.get(bArr2, 0, iLimit2);
            this.version = new String(bArr2, Charsets.UTF_8);
            return;
        }
        int iLimit3 = byteBuffer.limit();
        byte[] bArr3 = new byte[iLimit3];
        byteBuffer.get(bArr3, 0, iLimit3);
        this.id = new String(bArr3, Charsets.UTF_8);
    }
}
