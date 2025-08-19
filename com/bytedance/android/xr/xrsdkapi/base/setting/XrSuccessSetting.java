package com.bytedance.android.xr.xrsdkapi.base.setting;

import X.C1817350xHe;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("xr_success_setting")
/* loaded from: classes31.dex */
public final class XrSuccessSetting {

    @Group(isDefault = true)
    public static final C1817350xHe LIZ = new C1817350xHe();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(207));

    public static C1817350xHe LIZ() {
        return (C1817350xHe) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LJFF() == 1) {
            return true;
        }
        return false;
    }
}
