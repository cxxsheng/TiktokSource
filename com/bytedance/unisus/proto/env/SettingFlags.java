package com.bytedance.unisus.proto.env;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class SettingFlags implements Proto {
    public int codeCacheCount;
    public String codeCacheDir;
    public int codeCacheSize;
    public boolean enableBackgroundMessage;
    public boolean enableTmgCoreCodeCache;
    public boolean enableUnityJsCoreCodeCache;
    public int workerStackSize;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.workerStackSize), Boolean.valueOf(this.enableBackgroundMessage), Boolean.valueOf(this.enableTmgCoreCodeCache), this.codeCacheDir, Integer.valueOf(this.codeCacheSize), Integer.valueOf(this.codeCacheCount), Boolean.valueOf(this.enableUnityJsCoreCodeCache)};
    }

    public final int component1() {
        return this.workerStackSize;
    }

    public final boolean component2() {
        return this.enableBackgroundMessage;
    }

    public final boolean component3() {
        return this.enableTmgCoreCodeCache;
    }

    public final String component4() {
        return this.codeCacheDir;
    }

    public final int component5() {
        return this.codeCacheSize;
    }

    public final int component6() {
        return this.codeCacheCount;
    }

    public final boolean component7() {
        return this.enableUnityJsCoreCodeCache;
    }

    public final SettingFlags copy(int i, boolean z, boolean z2, String str, int i2, int i3, boolean z3) {
        return new SettingFlags(i, z, z2, str, i2, i3, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SettingFlags) {
            return CheckNpe.checkEqual(((SettingFlags) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SettingFlags:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public SettingFlags() {
        this(0, false, false, "", 0, 0, false);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        byte b2;
        byte b3;
        int i = this.workerStackSize;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 13);
        serializer.getBuffer().putInt(i);
        boolean z = this.enableBackgroundMessage;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 16);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        boolean z2 = this.enableTmgCoreCodeCache;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 24);
        ByteBuffer buffer2 = serializer.getBuffer();
        if (z2) {
            b2 = (byte) 1;
        } else {
            b2 = (byte) 0;
        }
        buffer2.put(b2);
        serializer.invoke(4, this.codeCacheDir);
        int i2 = this.codeCacheSize;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 45);
        serializer.getBuffer().putInt(i2);
        int i3 = this.codeCacheCount;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 53);
        serializer.getBuffer().putInt(i3);
        boolean z3 = this.enableUnityJsCoreCodeCache;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 56);
        ByteBuffer buffer3 = serializer.getBuffer();
        if (z3) {
            b3 = (byte) 1;
        } else {
            b3 = (byte) 0;
        }
        buffer3.put(b3);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 13) {
            boolean z = false;
            if (i != 16) {
                if (i != 24) {
                    if (i != 34) {
                        if (i != 45) {
                            if (i != 53) {
                                if (i == 56) {
                                    if (byteBuffer.get() == ((byte) 1)) {
                                        z = true;
                                    }
                                    this.enableUnityJsCoreCodeCache = z;
                                    return;
                                }
                                return;
                            }
                            this.codeCacheCount = byteBuffer.getInt();
                            return;
                        }
                        this.codeCacheSize = byteBuffer.getInt();
                        return;
                    }
                    int iLimit = byteBuffer.limit();
                    byte[] bArr = new byte[iLimit];
                    byteBuffer.get(bArr, 0, iLimit);
                    this.codeCacheDir = new String(bArr, Charsets.UTF_8);
                    return;
                }
                if (byteBuffer.get() == ((byte) 1)) {
                    z = true;
                }
                this.enableTmgCoreCodeCache = z;
                return;
            }
            if (byteBuffer.get() == ((byte) 1)) {
                z = true;
            }
            this.enableBackgroundMessage = z;
            return;
        }
        this.workerStackSize = byteBuffer.getInt();
    }

    public SettingFlags(int i, boolean z, boolean z2, String str, int i2, int i3, boolean z3) {
        this.workerStackSize = i;
        this.enableBackgroundMessage = z;
        this.enableTmgCoreCodeCache = z2;
        this.codeCacheDir = str;
        this.codeCacheSize = i2;
        this.codeCacheCount = i3;
        this.enableUnityJsCoreCodeCache = z3;
    }
}
