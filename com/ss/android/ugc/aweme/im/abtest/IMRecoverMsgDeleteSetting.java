package com.ss.android.ugc.aweme.im.abtest;

import X.C1IVN;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@SettingsKey("im_recover_recent_delete_config")
/* loaded from: classes50.dex */
public final class IMRecoverMsgDeleteSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1IVN LIZ;
    public static final Lazy LIZIZ;

    public static C1IVN LIZ() {
        return (C1IVN) LIZIZ.getValue();
    }

    static {
        C1IVN c1ivn = new C1IVN();
        c1ivn.LJIIL();
        c1ivn.LJIILL();
        c1ivn.LJIIJ();
        c1ivn.LJIIIZ();
        c1ivn.LJIILJJIL();
        c1ivn.LJIILIIL();
        c1ivn.LJIIIIZZ();
        c1ivn.LJIIJJI();
        LIZ = c1ivn;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(295));
    }
}
