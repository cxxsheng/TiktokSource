package com.ss.android.ugc.aweme.common.frequency;

import X.C1D6O;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class KevaStorageImpl implements C1D6O {
    public final Lazy LIZ;

    @Override // X.C1D6O
    public final void clear() {
        LIZJ().clear();
    }

    public final Keva LIZJ() {
        return (Keva) this.LIZ.getValue();
    }

    @Override // X.C1D6O
    public final int getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZJ().getInt(key, 0);
    }

    @Override // X.C1D6O
    public final long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZJ().getLong(key, 0L);
    }

    @Override // X.C1D6O
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().erase(key);
    }

    public KevaStorageImpl(final String repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.common.frequency.KevaStorageImpl$kv$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repo, 1);
            }
        });
    }

    @Override // X.C1D6O
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LIZJ().getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C1D6O
    public final void LIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().storeInt(key, i);
    }

    @Override // X.C1D6O
    public final void LIZIZ(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().storeLong(key, j);
    }

    @Override // X.C1D6O
    public final void storeString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ().storeString(key, value);
    }
}
