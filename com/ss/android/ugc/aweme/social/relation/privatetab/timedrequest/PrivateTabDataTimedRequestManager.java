package com.ss.android.ugc.aweme.social.relation.privatetab.timedrequest;

import X.C1D5L;
import X.C2244551CmQ;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class PrivateTabDataTimedRequestManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(612));

    public static void LIZ() {
        if (SettingsManager.getInstance().getIntValue("private_tab_data_cache_expired", 0) <= 0) {
            RelationLog.i("PrivateTabDataTimedRequestManager", "isTimeToRequest: setting 字段 <= 0");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            RelationLog.i("PrivateTabDataTimedRequestManager", "isTimeToRequest: 用户未登录");
            return;
        }
        if (!PrivateTabDataTimedRequestBeat.LJ.LIZIZ()) {
            RelationLog.i("PrivateTabDataTimedRequestManager", "isTimeToRequest: 还未到时间");
            return;
        }
        Lazy lazy = LIZ;
        if (((C2244551CmQ) lazy.getValue()).isLoading()) {
            RelationLog.i("PrivateTabDataTimedRequestManager", "tryRequest: 前序请求正在执行中，放弃这次请求");
            return;
        }
        ((C2244551CmQ) lazy.getValue()).sendRequest(1);
        PrivateTabDataTimedRequestBeat.LJ.getClass();
        if (SettingsManager.getInstance().getIntValue("private_tab_data_cache_expired", 0) > 0) {
            ((C1D5L) PrivateTabDataTimedRequestBeat.LJI.getValue()).trigger();
            RelationLog.i("PrivateTabDataTimedRequestBeat", "tryTrigger: trigger succeed");
        }
        RelationLog.i("PrivateTabDataTimedRequestManager", "tryRequest: 已请求");
    }
}
