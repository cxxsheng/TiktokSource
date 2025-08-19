package com.bytedance.ies.beat.data.storage;

import X.C1D6O;
import android.content.SharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SpStorage implements C1D6O {
    public final Lazy LIZ;
    public final String LIZIZ;

    public final SharedPreferences LIZJ() {
        return (SharedPreferences) this.LIZ.getValue();
    }

    @Override // X.C1D6O
    public final void clear() {
        LIZJ().edit().clear().commit();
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

    public SpStorage(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ = name;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 25));
    }

    @Override // X.C1D6O
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LIZJ().getString(key, "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // X.C1D6O
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().edit().remove(key).commit();
    }

    @Override // X.C1D6O
    public final void LIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().edit().putInt(key, i).commit();
    }

    @Override // X.C1D6O
    public final void LIZIZ(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ().edit().putLong(key, j).commit();
    }

    @Override // X.C1D6O
    public final void storeString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ().edit().putString(key, value).commit();
    }
}
