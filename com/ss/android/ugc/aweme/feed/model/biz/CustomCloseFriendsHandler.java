package com.ss.android.ugc.aweme.feed.model.biz;

import X.C1020750cYo;
import X.C1023970ce0;
import X.C1ISK;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import X.InterfaceC1023300ccv;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedCloseFriendsProcessor", imports = {}))
/* loaded from: classes17.dex */
public final class CustomCloseFriendsHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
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
        Object objLJIIIZ = C1ISK.LIZIZ.LJIIIZ();
        Intrinsics.checkNotNull(objLJIIIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.story.model.IFeedDataProcessor");
        InterfaceC1023300ccv interfaceC1023300ccv = (InterfaceC1023300ccv) objLJIIIZ;
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            Iterator<FamiliarFeed> it = items.iterator();
            while (it.hasNext()) {
                interfaceC1023300ccv.LIZ(new C1023970ce0(null, null, true), it.next().getAweme());
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
