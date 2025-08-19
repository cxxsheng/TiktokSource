package com.ss.android.ugc.aweme.live.livehostimpl.im;

import X.C1420730mxw;
import X.C20454614u5;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveIMManager {
    public static final Lazy<LiveIMManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS339S0000000_41.get$arr$(460));
    public boolean LIZ;

    public final void LIZ() {
        if (this.LIZ) {
            return;
        }
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && iIMServiceCreateIIMServicebyMonsterPlugin.getConsultMsgService() != null) {
            C20454614u5 proxy = C20454614u5.a;
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            IMConsultMsgManager.LIZIZ = proxy;
            IMConsultMsgManager.LIZIZ();
            this.LIZ = true;
            return;
        }
        C1420730mxw.LIZ("error imService null");
    }
}
