package com.ss.android.ugc.aweme.task.tribute.init;

import X.C1127400fKp;
import X.C1127440fKt;
import X.CallableC1139600feV;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.task.tribute.IPayTributeTaskInit;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes19.dex */
public final class PayTributeTaskInitManager implements IPayTributeTaskInit {
    public static volatile PayTributeTaskInitManager LIZ;

    public static PayTributeTaskInitManager LIZIZ() {
        if (LIZ == null) {
            synchronized (PayTributeTaskInitManager.class) {
                if (LIZ == null) {
                    LIZ = new PayTributeTaskInitManager();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.task.tribute.IPayTributeTaskInit
    public final void LIZ() {
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init task ");
        sb.append(ThreadMethodProxy.currentThread());
        c1127440fKt.LIZIZ("PayTributeTaskInitManager", StringBuilderCache.release(sb));
        if (!C1127400fKp.LIZ()) {
            c1127440fKt.LIZIZ("PayTributeTaskManager", "coldLaunchStart but not enable pay tribute, return");
        } else if (!AccountProxyService.userService().isLogin()) {
            c1127440fKt.LIZIZ("PayTributeTaskManager", "coldLaunchStart but not login ,return");
        } else {
            c1127440fKt.LIZIZ("PayTributeTaskManager", "coldLaunchStart");
            Task.callInBackground(new CallableC1139600feV(true));
        }
    }
}
