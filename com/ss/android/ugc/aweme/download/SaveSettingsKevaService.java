package com.ss.android.ugc.aweme.download;

import X.C2268221DjV;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveSettingsKevaService {
    public static final Lazy<SaveSettingsKevaService> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS316S0000000_18.get$arr$(69));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS316S0000000_18.get$arr$(70));

    public final Keva LIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final synchronized boolean LIZIZ() {
        boolean z;
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save_settings_key_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        z = false;
        if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) == 2) {
            z = true;
        }
        return z;
    }

    public final synchronized boolean LIZJ() {
        boolean z;
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save_settings_key_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        z = false;
        if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) == 3) {
            z = true;
        }
        return z;
    }

    public final void LIZLLL() {
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save_settings_dialog_key_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        kevaLIZ.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final synchronized void LJ(int i) {
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save_settings_key_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        kevaLIZ.storeInt(StringBuilderCache.release(sb), i);
    }
}
