package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedPrivacyProcessor", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarFilterPrivacyHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        ?? EmptyList;
        List<FamiliarFeed> items;
        String aid;
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        String strLJJLJ = null;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                EmptyList.add(aid);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        FamiliarFeedModelUtils.INSTANCE.getClass();
        FamiliarFeedModelUtils.LJIILIIL(familiarFeedList);
        FamiliarRefactor familiarRefactor = FamiliarRefactor.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tempDataList0 = ");
        if (familiarFeedList != null) {
            strLJJLJ = familiarFeedList.LJJLJ();
        }
        sb.append(strLJJLJ);
        FamiliarRefactor.LIZ(familiarRefactor, this, StringBuilderCache.release(sb));
        FamiliarFeedFilterMobber.INSTANCE.getClass();
        FamiliarFeedFilterMobber.LIZLLL(familiarFeedList, EmptyList);
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
