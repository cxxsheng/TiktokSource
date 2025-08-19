package com.bytedance.sonic.base.utils;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class Log {
    public LogLevel LIZ;
    public String LIZIZ;
    public String LIZJ;

    public Log() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Log) {
            return CheckNpe.checkEqual(((Log) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Log:%s,%s,%s", LIZIZ());
    }

    public Log(int i) {
        LogLevel level = LogLevel.LOG_DEBUG;
        Intrinsics.checkNotNullParameter(level, "level");
        this.LIZ = level;
        this.LIZIZ = "";
        this.LIZJ = "";
    }

    public final void LIZ(int i, ByteBuffer _buf) {
        Intrinsics.checkNotNullParameter(_buf, "_buf");
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(30);
        if (i != 8) {
            if (i != 18) {
                if (i == 26) {
                    int iLimit = _buf.limit();
                    byte[] bArr = new byte[iLimit];
                    _buf.get(bArr, 0, iLimit);
                    this.LIZJ = new String(bArr, Charsets.UTF_8);
                    return;
                }
                return;
            }
            int iLimit2 = _buf.limit();
            byte[] bArr2 = new byte[iLimit2];
            _buf.get(bArr2, 0, iLimit2);
            this.LIZIZ = new String(bArr2, Charsets.UTF_8);
            return;
        }
        this.LIZ = aFLambdaS393S0000000_35.invoke$0(_buf);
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
}
