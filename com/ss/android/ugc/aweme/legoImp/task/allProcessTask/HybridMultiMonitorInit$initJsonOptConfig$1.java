package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C1GYP;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class HybridMultiMonitorInit$initJsonOptConfig$1 implements C1GYP {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(433));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 192));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 193));

    public final Keva LIZJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.C1GYP
    public final int LIZ() {
        Keva keva = (Keva) this.LIZIZ.getValue();
        if (keva == null) {
            return 0;
        }
        return keva.getInt("duration", 0);
    }

    @Override // X.C1GYP
    public final void clear() {
        LIZJ().clear();
        LIZJ().storeLong(Constants.EXTRA_KEY_APP_VERSION, AppContextManager.INSTANCE.getUpdateVersionCode());
        LIZJ().storeInt("phone_version", ((Number) this.LIZ.getValue()).intValue());
    }

    @Override // X.C1GYP
    public final void LIZIZ(int i) {
        LIZJ().storeInt("duration", i);
    }

    @Override // X.C1GYP
    public final byte[] getBytes(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = (Keva) this.LIZIZ.getValue();
        if (keva == null) {
            return null;
        }
        return keva.getBytes(key, null);
    }

    @Override // X.C1GYP
    public final long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = (Keva) this.LIZIZ.getValue();
        if (keva == null) {
            return 0L;
        }
        return keva.getLong(key, 0L);
    }

    @Override // X.C1GYP
    public final void putLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().storeLong(key, j);
    }

    @Override // X.C1GYP
    public final void putBytes(String key, byte[] value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ().storeBytes(key, value);
    }
}
