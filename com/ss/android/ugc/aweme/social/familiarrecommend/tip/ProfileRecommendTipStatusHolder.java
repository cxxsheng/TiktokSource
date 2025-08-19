package com.ss.android.ugc.aweme.social.familiarrecommend.tip;

import X.C1758670vl0;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

/* loaded from: classes30.dex */
public final class ProfileRecommendTipStatusHolder {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(246));

    public static C1758670vl0 LIZ() {
        Map map = (Map) LIZ.getValue();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Object c1758670vl0 = map.get(curUserId);
        if (c1758670vl0 == null) {
            c1758670vl0 = new C1758670vl0();
            map.put(curUserId, c1758670vl0);
        }
        return (C1758670vl0) c1758670vl0;
    }
}
