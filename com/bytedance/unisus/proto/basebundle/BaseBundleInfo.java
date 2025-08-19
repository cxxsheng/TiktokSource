package com.bytedance.unisus.proto.basebundle;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class BaseBundleInfo implements Proto {
    public long downloadFinishTime;
    public long downloadStartTime;
    public boolean isUrgent;
    public long version;
    public String bizName = "";
    public String dir = "";
    public String versionStr = "";
    public String externalVersionStr = "";
    public String annieVersionStr = "";

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        serializer.invoke(1, this.bizName);
        serializer.invoke(2, this.dir);
        long j = this.version;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 25);
        serializer.getBuffer().putLong(j);
        serializer.invoke(4, this.versionStr);
        serializer.invoke(5, this.externalVersionStr);
        serializer.invoke(6, this.annieVersionStr);
        long j2 = this.downloadStartTime;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 57);
        serializer.getBuffer().putLong(j2);
        long j3 = this.downloadFinishTime;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 65);
        serializer.getBuffer().putLong(j3);
        boolean z = this.isUrgent;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 72);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        boolean z = false;
        if (i != 10) {
            if (i != 18) {
                if (i != 25) {
                    if (i != 34) {
                        if (i != 42) {
                            if (i != 50) {
                                if (i != 57) {
                                    if (i != 65) {
                                        if (i == 72) {
                                            if (byteBuffer.get() == ((byte) 1)) {
                                                z = true;
                                            }
                                            this.isUrgent = z;
                                            return;
                                        }
                                        return;
                                    }
                                    this.downloadFinishTime = byteBuffer.getLong();
                                    return;
                                }
                                this.downloadStartTime = byteBuffer.getLong();
                                return;
                            }
                            int iLimit = byteBuffer.limit();
                            byte[] bArr = new byte[iLimit];
                            byteBuffer.get(bArr, 0, iLimit);
                            this.annieVersionStr = new String(bArr, Charsets.UTF_8);
                            return;
                        }
                        int iLimit2 = byteBuffer.limit();
                        byte[] bArr2 = new byte[iLimit2];
                        byteBuffer.get(bArr2, 0, iLimit2);
                        this.externalVersionStr = new String(bArr2, Charsets.UTF_8);
                        return;
                    }
                    int iLimit3 = byteBuffer.limit();
                    byte[] bArr3 = new byte[iLimit3];
                    byteBuffer.get(bArr3, 0, iLimit3);
                    this.versionStr = new String(bArr3, Charsets.UTF_8);
                    return;
                }
                this.version = byteBuffer.getLong();
                return;
            }
            int iLimit4 = byteBuffer.limit();
            byte[] bArr4 = new byte[iLimit4];
            byteBuffer.get(bArr4, 0, iLimit4);
            this.dir = new String(bArr4, Charsets.UTF_8);
            return;
        }
        int iLimit5 = byteBuffer.limit();
        byte[] bArr5 = new byte[iLimit5];
        byteBuffer.get(bArr5, 0, iLimit5);
        this.bizName = new String(bArr5, Charsets.UTF_8);
    }
}
