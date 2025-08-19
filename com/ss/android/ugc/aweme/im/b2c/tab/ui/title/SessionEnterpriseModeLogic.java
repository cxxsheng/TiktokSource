package com.ss.android.ugc.aweme.im.b2c.tab.ui.title;

import X.C1740710vI2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionEnterpriseModeLogic extends SessionEnterpriseModeTitleLogic {
    @Override // com.ss.android.ugc.aweme.im.b2c.tab.ui.title.SessionEnterpriseModeTitleLogic
    public String getNormalTitle() {
        String string;
        if (EnterpriseModeManager.LIZJ()) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113edb);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionEnterpriseModeLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
