package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("account_passport_user_replace")
/* loaded from: classes13.dex */
public final class AccountPassportUserReplaceSettings {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(289));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
