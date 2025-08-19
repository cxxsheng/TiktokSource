package com.ss.android.ugc.aweme.feed.model.composer;

import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedUpdateModelDataHandler#isDataValid", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarDataComposeGroup extends TetrisHandlerGroup<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public FamiliarDataComposeGroup() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        FamiliarFeedList familiarFeedList = chain.request().LIZ;
        boolean z = false;
        if (familiarFeedList != null && familiarFeedList.isEmpty()) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "start compose");
        Object objHandleSelf = super.handleSelf(interfaceC1020340cY9, continuation);
        if (objHandleSelf == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objHandleSelf;
        }
        return Unit.INSTANCE;
    }
}
