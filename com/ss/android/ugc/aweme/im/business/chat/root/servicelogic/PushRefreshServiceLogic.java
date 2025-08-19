package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1866320yYd;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge;
import com.ss.android.ugc.aweme.im.setting.IMB2CPushRefreshEnable;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PushRefreshServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        if (IMB2CPushRefreshEnable.LIZ()) {
            AtomicBoolean atomicBoolean = IMPushRefreshWsBridge.a;
            C1866320yYd.LIZ("EnterChat");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushRefreshServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
