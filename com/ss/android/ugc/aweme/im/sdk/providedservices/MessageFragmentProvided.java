package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C1754270vdu;
import X.C1865920yXz;
import X.C1866020yY9;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* loaded from: classes31.dex */
public class MessageFragmentProvided {
    public static Class<? extends CommonPageFragment> getMessageFragmentClz() {
        if (!AccountProxyService.userService().isLogin()) {
            IMLog2.LJIIJ(IMModuleTag.SERVICE_CONTAINER, "use MessagesFragment3Wrapper", null);
            return C1865920yXz.class;
        }
        if (C1754270vdu.LJI().LIZ()) {
            return C1866020yY9.class;
        }
        if (C1754270vdu.LJI().LJIILJJIL()) {
            IMLog2.LJIIJ(IMModuleTag.SERVICE_CONTAINER, "use MessagesFragment3Wrapper", null);
            return C1865920yXz.class;
        }
        IMLog2.LJIIJ(IMModuleTag.SERVICE_CONTAINER, "use MessagesFragment3", null);
        return MessagesFragment3.class;
    }
}
