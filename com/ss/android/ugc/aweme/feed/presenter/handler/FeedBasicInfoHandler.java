package com.ss.android.ugc.aweme.feed.presenter.handler;

import X.AbstractC1020580cYX;
import X.C1020450cYK;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedCheckUidOpt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes17.dex */
public final class FeedBasicInfoHandler extends RecommendFeedFetchHandler {
    public static final C1020450cYK Companion = new Object() { // from class: X.0cYK
    };

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        String str = interfaceC1020340cY9.LIZIZ().getmUid();
        if ((str == null || str.length() == 0) && ((Boolean) FeedCheckUidOpt.LIZ.getValue()).booleanValue()) {
            interfaceC1020340cY9.LIZIZ().setUid(AccountProxyService.userService().getCurUserId());
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
