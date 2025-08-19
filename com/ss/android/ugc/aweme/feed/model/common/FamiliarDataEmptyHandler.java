package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1024040ce7;
import X.C1024120ceF;
import X.C1024130ceG;
import X.C2254131D4m;
import X.C226200nJ;
import X.C3257018a;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedUpdateModelDataHandler#handleEmptyData", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarDataEmptyHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        boolean z;
        Intrinsics.checkNotNullParameter(chain, "chain");
        FamiliarFeedList familiarFeedList = chain.request().LIZ;
        int i = 1;
        if (familiarFeedList != null && familiarFeedList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        C2254131D4m.LIZ.getClass();
        if (!z) {
            C2254131D4m.LJIIIIZZ = true;
            i = 0;
        }
        C2254131D4m.LJIIJ = i;
        return z;
    }

    private final boolean canAutoPull(BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModel, FamiliarFeedList familiarFeedList) {
        FamiliarFeedModel familiarFeedModel;
        if ((baseFamiliarModel instanceof FamiliarFeedModel) && (familiarFeedModel = (FamiliarFeedModel) baseFamiliarModel) != null && familiarFeedModel.LJJJJ() < C3257018a.LIZ) {
            FamiliarFeedModelUtils.INSTANCE.getClass();
            if (FamiliarFeedModelUtils.LIZLLL(familiarFeedModel, familiarFeedList)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void flushDataConfig(FamiliarFeedList familiarFeedList, FamiliarFeedList familiarFeedList2) {
        if (familiarFeedList != null && familiarFeedList2 != null) {
            familiarFeedList.setCursor(familiarFeedList2.getCursor());
            familiarFeedList.setLevel(familiarFeedList2.getLevel());
            familiarFeedList.LJLJJI(familiarFeedList2.LJJZZIII());
            familiarFeedList.setHasMore(familiarFeedList2.getHasMore());
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FamiliarFeedList data;
        FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "data empty");
        GoldInteractionDowngradeImpl.LIZ().handleFamiliarFeedNoVideo();
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            if (!FTTolerateManager.LIZJ(interfaceC1020340cY9.request().LIZ)) {
                C1024130ceG c1024130ceG = C1024130ceG.h;
                c1024130ceG.LJIIL();
                c1024130ceG.LJJIJL(AccountProxyService.userService().getCurUserId());
                if (C226200nJ.LIZ) {
                    C1024120ceF c1024120ceF = C1024120ceF.h;
                    c1024120ceF.LJIIL();
                    c1024120ceF.LJJIJL(AccountProxyService.userService().getCurUserId());
                }
            }
            Set<String> set = C1024040ce7.LIZ;
            if (C1024040ce7.LIZ(interfaceC1020340cY9.LIZIZ().getData()) == 2) {
                flushDataConfig(interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.request().LIZ);
            } else if (canAutoPull(interfaceC1020340cY9.LIZIZ(), interfaceC1020340cY9.request().LIZ)) {
                interfaceC1020340cY9.LIZIZ().LJJLL(interfaceC1020340cY9.request().LIZ);
            }
        } else if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 4) {
            flushDataConfig(interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.request().LIZ);
        }
        if (!canAutoPull(interfaceC1020340cY9.LIZIZ(), interfaceC1020340cY9.request().LIZ) && (data = interfaceC1020340cY9.LIZIZ().getData()) != null) {
            data.setHasMore(0);
        }
        if (interfaceC1020340cY9.LIZIZ().getData() == null) {
            interfaceC1020340cY9.LIZIZ().LJJLL(interfaceC1020340cY9.request().LIZ);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
