package com.ss.android.ugc.aweme.account.bean;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class KevaDelegate<T> {
    public final String LIZ;
    public final String LIZIZ;
    public final T LIZJ;
    public final Lazy LIZLLL;

    public final Keva LIZ() {
        return (Keva) this.LIZLLL.getValue();
    }

    public final Object LIZIZ(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        T t2 = this.LIZJ;
        if (t2 instanceof Boolean) {
            return Boolean.valueOf(LIZ().getBoolean(this.LIZIZ, ((Boolean) this.LIZJ).booleanValue()));
        }
        if (t2 instanceof String) {
            return LIZ().getString(this.LIZIZ, (String) this.LIZJ);
        }
        if (t2 instanceof Integer) {
            return Integer.valueOf(LIZ().getInt(this.LIZIZ, ((Number) this.LIZJ).intValue()));
        }
        if (t2 instanceof Long) {
            return Long.valueOf(LIZ().getLong(this.LIZIZ, ((Number) this.LIZJ).longValue()));
        }
        if (t2 instanceof Float) {
            return Float.valueOf(LIZ().getFloat(this.LIZIZ, ((Number) this.LIZJ).floatValue()));
        }
        if (!(t2 instanceof Double)) {
            return t2;
        }
        return Double.valueOf(LIZ().getDouble(this.LIZIZ, ((Number) this.LIZJ).doubleValue()));
    }

    public final void LIZJ(KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (obj instanceof Boolean) {
            LIZ().storeBoolean(this.LIZIZ, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            LIZ().storeString(this.LIZIZ, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            LIZ().storeInt(this.LIZIZ, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            LIZ().storeLong(this.LIZIZ, ((Number) obj).longValue());
        } else if (obj instanceof Float) {
            LIZ().storeFloat(this.LIZIZ, ((Number) obj).floatValue());
        } else {
            if (!(obj instanceof Double)) {
                return;
            }
            LIZ().storeDouble(this.LIZIZ, ((Number) obj).doubleValue());
        }
    }

    public KevaDelegate(String repoName, String key, T t2) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = repoName;
        this.LIZIZ = key;
        this.LIZJ = t2;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Keva>(this) { // from class: com.ss.android.ugc.aweme.account.bean.KevaDelegate$keva$2
            public final /* synthetic */ KevaDelegate<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.this$0.LIZ, 1);
            }
        });
    }
}
