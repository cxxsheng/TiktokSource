package com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus;

import X.C1754270vdu;
import X.InterfaceC2247141Cqb;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public final class UserChatStateManager implements InterfaceC2247141Cqb {
    public static int a;
    public static List<String> b;
    public static List<String> c;
    public static final Lazy d;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    static {
        UserChatStateManager userChatStateManager = new UserChatStateManager();
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(133));
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(userChatStateManager);
        }
    }

    public static void LIZ() {
        UserChatActionStatusReport userChatActionStatusReport = (UserChatActionStatusReport) d.getValue();
        userChatActionStatusReport.LIZIZ = "";
        userChatActionStatusReport.LIZJ = false;
        userChatActionStatusReport.LIZLLL = 0;
        if (QmiHandler.hasMessages2((Handler) userChatActionStatusReport.LJ.getValue(), userChatActionStatusReport.LIZ)) {
            QmiHandler.removeMessages2((Handler) userChatActionStatusReport.LJ.getValue(), userChatActionStatusReport.LIZ);
        }
    }
}
