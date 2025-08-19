package com.ss.android.ugc.aweme.profile.tab2.post_tab;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PostAwemeAdapter$mobDraftEntranceActuallyShow$1<V> implements Callable {
    public static final PostAwemeAdapter$mobDraftEntranceActuallyShow$1<V> a = new PostAwemeAdapter$mobDraftEntranceActuallyShow$1<>();

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Hive.INSTANCE.loadServiceByUser(IExternalService.class, "mobDraftEntranceActuallyShow", AFLambdaS425S0000000_12.get$arr$(22));
            callResult.value = Unit.INSTANCE;
        }
        return callScope.getCallResult().value;
    }

    public static final void LIZ(IAVDraftService iAVDraftService) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0 && iAVDraftService.getCheckDraftEntranceActuallyShowUid().length() == 0 && Intrinsics.areEqual(curUserId, iAVDraftService.getCheckDraftEntranceNeedShowUid())) {
            iAVDraftService.setCheckDraftEntranceActuallyShowUid(curUserId);
            iAVDraftService.checkDraftEntranceActuallyShow();
        }
    }
}
