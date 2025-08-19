package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020740cYn;
import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedPreProcessHandler#logResponseSuccess", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarFeedHandlerGroup extends TetrisHandlerGroup<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public FamiliarFeedHandlerGroup() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Integer numBoxInt;
        Integer numBoxInt2;
        Long lBoxLong;
        Integer numBoxInt3;
        String imprId;
        List<FamiliarFeed> items;
        String aid;
        LogPbBean logPb;
        List<FamiliarFeed> items2;
        FamiliarRefactor familiarRefactor = FamiliarRefactor.INSTANCE;
        FamiliarRefactor.LIZ(familiarRefactor, this, "Group handleSelf()");
        C1020750cYo<FamiliarFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        if (C1020740cYn.LIZJ(c1020750cYoRequest)) {
            FamiliarFeedList familiarFeedList = c1020750cYoRequest.LIZ;
            StringBuilder sb = new StringBuilder("request success, listQueryType:");
            sb.append(interfaceC1020340cY9.LIZIZ().getListQueryType());
            sb.append(", response: item.size=");
            ArrayList arrayList = null;
            if (familiarFeedList != null && (items2 = familiarFeedList.getItems()) != null) {
                numBoxInt = Boxing.boxInt(items2.size());
            } else {
                numBoxInt = null;
            }
            sb.append(numBoxInt);
            sb.append(", level=");
            if (familiarFeedList != null) {
                numBoxInt2 = Boxing.boxInt(familiarFeedList.getLevel());
            } else {
                numBoxInt2 = null;
            }
            sb.append(numBoxInt2);
            sb.append(", cursor=");
            if (familiarFeedList != null) {
                lBoxLong = Boxing.boxLong(familiarFeedList.getCursor());
            } else {
                lBoxLong = null;
            }
            sb.append(lBoxLong);
            sb.append(", hasMore=");
            if (familiarFeedList != null) {
                numBoxInt3 = Boxing.boxInt(familiarFeedList.getHasMore());
            } else {
                numBoxInt3 = null;
            }
            sb.append(numBoxInt3);
            sb.append(", logId=");
            if (familiarFeedList != null && (logPb = familiarFeedList.getLogPb()) != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            sb.append(imprId);
            sb.append(", items=");
            if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    arrayList2.add(aid);
                }
                arrayList = arrayList2;
            }
            sb.append(arrayList);
            FamiliarRefactor.LIZ(familiarRefactor, this, sb.toString());
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request error, listQueryType:");
            sb2.append(interfaceC1020340cY9.LIZIZ().getListQueryType());
            FamiliarRefactor.LIZ(familiarRefactor, this, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
