package com.ss.android.ugc.aweme.prefetch;

import Y.ACallableS10S1000000_25;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class TaskPagePrefetch implements IAccountService.ILoginOrLogoutListener {
    public static final Lazy a;
    public static boolean b;
    public static String c;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "TaskPagePrefetch";
    }

    static {
        TaskPagePrefetch taskPagePrefetch = new TaskPagePrefetch();
        a = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(398));
        AccountProxyService.get().addLoginOrLogoutListener(taskPagePrefetch);
        c = "";
    }

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doPrefetchInternal() called; from = ");
        sb.append(str);
        ALog.i("TaskPagePrefetch", StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS10S1000000_25(str, 1));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (z) {
            ALog.i("TaskPagePrefetch", "onAccountResult() success");
            if (i != 1 && i != 2) {
                if (i == 3) {
                    LIZ("logout_prefetch");
                    return;
                }
                return;
            }
            LIZ("login_prefetch");
            return;
        }
        ALog.i("TaskPagePrefetch", "onAccountResult() failed");
    }
}
