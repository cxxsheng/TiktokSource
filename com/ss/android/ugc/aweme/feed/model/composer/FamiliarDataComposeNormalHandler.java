package com.ss.android.ugc.aweme.feed.model.composer;

import X.C1020750cYo;
import X.C1023340ccz;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FamiliarUnreadCacheAutoLoadMoreSettings;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedUpdateModelDataHandler#composeNormal", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarDataComposeNormalHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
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
        FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "handle normal");
        int listQueryType = interfaceC1020340cY9.LIZIZ().getListQueryType();
        List<FamiliarFeed> items = null;
        if (listQueryType != 1) {
            if (listQueryType == 4) {
                FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
                FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
                if (familiarFeedList2 != null) {
                    items = familiarFeedList2.getItems();
                }
                C1023340ccz.LIZ(interfaceC1020340cY9, familiarFeedList, items);
            }
        } else {
            if (!FamiliarUnreadCacheAutoLoadMoreSettings.LIZ() && C1023340ccz.LIZLLL(interfaceC1020340cY9)) {
                interfaceC1020340cY9.LIZIZ().LJLIL();
            }
            FamiliarFeedList familiarFeedList3 = interfaceC1020340cY9.request().LIZ;
            FamiliarFeedList familiarFeedList4 = interfaceC1020340cY9.request().LIZ;
            if (familiarFeedList4 != null) {
                items = familiarFeedList4.getItems();
            }
            C1023340ccz.LIZIZ(interfaceC1020340cY9, familiarFeedList3, items);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
