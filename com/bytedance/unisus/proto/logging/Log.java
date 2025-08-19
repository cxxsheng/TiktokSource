package com.bytedance.unisus.proto.logging;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class Log implements Proto {
    public LogLevel level;
    public String message;
    public String tag;

    private Object[] getObjects() {
        return new Object[]{this.level, this.tag, this.message};
    }

    public final LogLevel component1() {
        return this.level;
    }

    public final String component2() {
        return this.tag;
    }

    public final String component3() {
        return this.message;
    }

    public final Log copy(LogLevel logLevel, String str, String str2) {
        return new Log(logLevel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Log) {
            return CheckNpe.checkEqual(((Log) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Log:%s,%s,%s", getObjects());
    }

    public Log() {
        this(LogLevel.LOG_DEBUG, "", "");
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b = this.level.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 8);
        serializer.getBuffer().put(b);
        serializer.invoke(2, this.tag);
        serializer.invoke(3, this.message);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = AFLambdaS364S0000000_11.get$arr$(61);
        if (i != 8) {
            if (i != 18) {
                if (i == 26) {
                    int iLimit = byteBuffer.limit();
                    byte[] bArr = new byte[iLimit];
                    byteBuffer.get(bArr, 0, iLimit);
                    this.message = new String(bArr, Charsets.UTF_8);
                    return;
                }
                return;
            }
            int iLimit2 = byteBuffer.limit();
            byte[] bArr2 = new byte[iLimit2];
            byteBuffer.get(bArr2, 0, iLimit2);
            this.tag = new String(bArr2, Charsets.UTF_8);
            return;
        }
        this.level = aFLambdaS364S0000000_11.invoke$0(byteBuffer);
    }

    public enum LogLevel {
        LOG_DEBUG((byte) 0),
        LOG_INFO((byte) 1),
        LOG_WARN((byte) 2),
        LOG_ERROR((byte) 3),
        LOG_FATAL((byte) 4);

        public final byte id;

        LogLevel(byte b) {
            this.id = b;
        }
    }

    public Log(LogLevel logLevel, String str, String str2) {
        this.level = logLevel;
        this.tag = str;
        this.message = str2;
    }
}
