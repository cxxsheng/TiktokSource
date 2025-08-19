package com.bytedance.unisus.proto.env;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class EnvParams implements Proto {
    public long fullSdkVersionCode;
    public long sdkVersionCode;
    public String hostVersion = "";
    public String sdkVersion = "";
    public String devicePlatform = "";
    public String osVersion = "";
    public String aid = "";
    public String channel = "";
    public String hostAbi = "";
    public String hdtDebugOption = "";
    public SettingFlags settingFlags = new SettingFlags(0, false, false, "", 0, 0, false);

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.hostVersion);
        serializer.invoke(2, this.sdkVersion);
        serializer.invoke(3, this.devicePlatform);
        serializer.invoke(4, this.osVersion);
        serializer.invoke(5, this.aid);
        serializer.invoke(6, this.channel);
        serializer.invoke(7, this.hostAbi);
        long j = this.sdkVersionCode;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 65);
        serializer.getBuffer().putLong(j);
        long j2 = this.fullSdkVersionCode;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 73);
        serializer.getBuffer().putLong(j2);
        serializer.invoke(10, this.hdtDebugOption);
        serializer.invoke(15, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, this.settingFlags, 70));
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        switch (i) {
            case 10:
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.hostVersion = new String(bArr, Charsets.UTF_8);
                return;
            case 18:
                int iLimit2 = byteBuffer.limit();
                byte[] bArr2 = new byte[iLimit2];
                byteBuffer.get(bArr2, 0, iLimit2);
                this.sdkVersion = new String(bArr2, Charsets.UTF_8);
                return;
            case 26:
                int iLimit3 = byteBuffer.limit();
                byte[] bArr3 = new byte[iLimit3];
                byteBuffer.get(bArr3, 0, iLimit3);
                this.devicePlatform = new String(bArr3, Charsets.UTF_8);
                return;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                int iLimit4 = byteBuffer.limit();
                byte[] bArr4 = new byte[iLimit4];
                byteBuffer.get(bArr4, 0, iLimit4);
                this.osVersion = new String(bArr4, Charsets.UTF_8);
                return;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                int iLimit5 = byteBuffer.limit();
                byte[] bArr5 = new byte[iLimit5];
                byteBuffer.get(bArr5, 0, iLimit5);
                this.aid = new String(bArr5, Charsets.UTF_8);
                return;
            case 50:
                int iLimit6 = byteBuffer.limit();
                byte[] bArr6 = new byte[iLimit6];
                byteBuffer.get(bArr6, 0, iLimit6);
                this.channel = new String(bArr6, Charsets.UTF_8);
                return;
            case 58:
                int iLimit7 = byteBuffer.limit();
                byte[] bArr7 = new byte[iLimit7];
                byteBuffer.get(bArr7, 0, iLimit7);
                this.hostAbi = new String(bArr7, Charsets.UTF_8);
                return;
            case 65:
                this.sdkVersionCode = byteBuffer.getLong();
                return;
            case 73:
                this.fullSdkVersionCode = byteBuffer.getLong();
                return;
            case 82:
                int iLimit8 = byteBuffer.limit();
                byte[] bArr8 = new byte[iLimit8];
                byteBuffer.get(bArr8, 0, iLimit8);
                this.hdtDebugOption = new String(bArr8, Charsets.UTF_8);
                return;
            case 122:
                SettingFlags settingFlags = new SettingFlags(0, false, false, "", 0, 0, false);
                Deserializer deserializer = new Deserializer(byteBuffer);
                ByteBuffer buffer = deserializer.getBuffer();
                int iLimit9 = buffer.limit();
                int iPosition = buffer.position();
                while (iPosition < iLimit9) {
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
                                settingFlags._parse(id, byteBufferSlice);
                                buffer.position(iPosition);
                            }
                        } else {
                            iPosition = iPosition2 + 8;
                        }
                    } else {
                        iPosition = iPosition2 + 1;
                    }
                    byteBufferSlice = buffer;
                    settingFlags._parse(id, byteBufferSlice);
                    buffer.position(iPosition);
                }
                this.settingFlags = settingFlags;
                return;
            default:
                return;
        }
    }
}
