package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedPreProcessHandler#handleFTFeedDataGlobal", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarFeedDataGlobalHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FamiliarFeed> items;
        String authorUid;
        FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "update global data");
        boolean z = true;
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            UnreadTipsManager.LIZJ();
        }
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null) {
            Boolean boolLJJJJJL = interfaceC1020340cY9.LIZIZ().LJJJJJL();
            if ((boolLJJJJJL == null || boolLJJJJJL.booleanValue()) && (items = familiarFeedList.getItems()) != null) {
                if (!(items instanceof Collection) || !items.isEmpty()) {
                    for (BaseFlowFeed baseFlowFeed : items) {
                        Aweme aweme = baseFlowFeed.getAweme();
                        if (aweme != null && aweme.getFollowStatus() == 0) {
                            Aweme aweme2 = baseFlowFeed.getAweme();
                            if (aweme2 != null) {
                                authorUid = aweme2.getAuthorUid();
                            } else {
                                authorUid = null;
                            }
                            if (!Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId())) {
                            }
                        }
                        z = false;
                    }
                }
                interfaceC1020340cY9.LIZIZ().LJL(z);
            } else {
                z = false;
                interfaceC1020340cY9.LIZIZ().LJL(z);
            }
        }
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null) {
            UnreadTipsManager.LIZIZ(familiarFeedList2);
        }
        interfaceC1020340cY9.LIZIZ().LJJJIL();
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
