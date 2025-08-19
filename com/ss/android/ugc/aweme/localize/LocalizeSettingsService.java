package com.ss.android.ugc.aweme.localize;

import X.C376640Eix;
import X.C377320Ek3;
import X.C377740Ekj;
import X.C377870Ekw;
import X.C379050Emq;
import X.InterfaceC376710Ej4;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataLocalModifySettings;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalDataCenterSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalizeConfigDowngradeNewArchSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeSettingsService implements InterfaceC376710Ej4 {
    public static final LocalizeSettingsService LIZ = new LocalizeSettingsService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(252));

    @Override // X.InterfaceC376710Ej4
    public final C379050Emq LJ() {
        return LocalDataCenterSettings.LIZ();
    }

    @Override // X.InterfaceC376710Ej4
    public final C377740Ekj LIZ() {
        Lazy lazy = LocalizeDataLocalModifySettings.LIZ;
        return (C377740Ekj) LocalizeDataLocalModifySettings.LIZ.getValue();
    }

    @Override // X.InterfaceC376710Ej4
    public final boolean LIZIZ() {
        return ABManager.getInstance().getBooleanValue(true, "localize_query_by_read_all", 31744, false);
    }

    @Override // X.InterfaceC376710Ej4
    public final C377870Ekw LIZJ() {
        C377870Ekw c377870Ekw = LocalizeConfigDowngradeNewArchSettings.LIZ;
        return (C377870Ekw) LocalizeConfigDowngradeNewArchSettings.LIZIZ.getValue();
    }

    @Override // X.InterfaceC376710Ej4
    public final String LIZLLL() {
        String strLIZ = C376640Eix.LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC376710Ej4
    public final C377320Ek3 getConfig() {
        return (C377320Ek3) LIZIZ.getValue();
    }

    @Override // X.InterfaceC376710Ej4
    public final String LJFF(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        String strLIZIZ = C376640Eix.LIZIZ(table);
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }
}
