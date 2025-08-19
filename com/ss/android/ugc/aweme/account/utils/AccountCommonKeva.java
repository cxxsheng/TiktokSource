package com.ss.android.ugc.aweme.account.utils;

import com.ss.android.ugc.aweme.account.bean.KevaDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountCommonKeva {
    public static final AccountCommonKeva LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Lazy LIZJ;
    public static final KevaDelegate LIZLLL;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AccountCommonKeva.class, "hasFetchedVCDFromLogin", "getHasFetchedVCDFromLogin()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new AccountCommonKeva();
        LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(338));
        LIZLLL = new KevaDelegate("file_account_common_data", "has_fetched_vcd_from_login", Boolean.FALSE);
    }
}
