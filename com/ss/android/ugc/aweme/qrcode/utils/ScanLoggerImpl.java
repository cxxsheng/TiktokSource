package com.ss.android.ugc.aweme.qrcode.utils;

import X.C2360461HLl;
import X.C2360491HLo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ScanLoggerImpl {
    public final String LIZ;

    public ScanLoggerImpl(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LIZ = prefix;
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ(msg);
        LIZIZ(msg);
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.LIZ.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(", ");
            sb.append(msg);
            msg = StringBuilderCache.release(sb);
        }
        ALog.i("scan_log", msg);
    }

    public final void LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "msg");
        if (this.LIZ.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(", ");
            sb.append(text);
            text = StringBuilderCache.release(sb);
        }
        AFLambdaS411S0000000_51 block = AFLambdaS411S0000000_51.get$arr$(111);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(block, "block");
        C2360491HLo c2360491HLo = new C2360491HLo();
        c2360491HLo.LIZIZ = text;
        block.invoke(c2360491HLo);
        new C2360461HLl(c2360491HLo).LIZ();
    }
}
