package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1023330ccy;
import X.C1023550cdK;
import X.C1024940cfZ;
import X.C2396831IlS;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedSuccessHandler#handleDataReset", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarDataResetHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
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
        ArrayList arrayList;
        FamiliarFeedList data;
        LogPbBean logPb;
        FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "data reset");
        C1023550cdK.LIZ();
        FeedModelStatisticsHelper.LIZ(interfaceC1020340cY9.LIZIZ().getListQueryType(), "homepage_familiar");
        C2396831IlS c2396831IlS = C2396831IlS.LIZIZ;
        List<FamiliarFeed> items = interfaceC1020340cY9.LIZIZ().getData().getItems();
        String imprId = null;
        if (items != null) {
            arrayList = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
        } else {
            arrayList = null;
        }
        c2396831IlS.LJIIIZ("familiar_feed", arrayList);
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        Integer numBoxInt = Boxing.boxInt(interfaceC1020340cY9.LIZIZ().getListQueryType());
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null && (logPb = familiarFeedList2.getLogPb()) != null) {
            imprId = logPb.getImprId();
        }
        int level = 1;
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() != 1 && (data = interfaceC1020340cY9.LIZIZ().getData()) != null) {
            level = data.getLevel();
        }
        C1024940cfZ.LIZLLL(familiarFeedList, numBoxInt, imprId, level);
        C1023330ccy.LIZIZ();
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
