package com.ss.android.ugc.tools.large.transaction;

import X.C1898460zOT;
import X.InterfaceC1898450zOS;
import android.os.SystemClock;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class KevaDiskCache implements InterfaceC1898450zOS {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(777));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(776));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(778));

    public final Keva LIZJ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final byte[] LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        byte[] bytesJustDisk = ((Keva) this.LIZ.getValue()).getBytesJustDisk(key, new byte[0]);
        Intrinsics.checkNotNullExpressionValue(bytesJustDisk, "getBytesJustDisk(...)");
        return bytesJustDisk;
    }

    public final void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Keva) this.LIZ.getValue()).erase(key);
        LIZJ().erase(key);
        ((Keva) this.LIZJ.getValue()).erase(key);
    }

    public final void LJ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Keva) this.LIZ.getValue()).storeBoolean(key, z);
        ((Keva) this.LIZJ.getValue()).storeLong(key, SystemClock.uptimeMillis());
        C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LargeTransaction save bundle uuid: ");
        sb.append(key);
        sb.append(" recycle policy timestamp");
        ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1898450zOS
    public final void LIZ(String key, boolean z, byte[] bytes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ((Keva) this.LIZ.getValue()).storeBytesJustDisk(key, bytes);
        if (z) {
            ((Keva) this.LIZJ.getValue()).storeLong(key, SystemClock.uptimeMillis());
            C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LargeTransaction save bundle uuid: ");
            sb.append(key);
            sb.append(" recycle policy timestamp");
            ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
            return;
        }
        LIZJ().storeInt(key, 1);
        C1898460zOT c1898460zOT2 = C1898460zOT.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LargeTransaction save bundle uuid: ");
        sb2.append(key);
        sb2.append(" recycle policy count ref");
        ToolsLogUtil.i(c1898460zOT2, StringBuilderCache.release(sb2));
    }
}
