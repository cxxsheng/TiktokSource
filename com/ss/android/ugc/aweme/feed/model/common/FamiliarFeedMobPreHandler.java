package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1023330ccy;
import X.C1023910cdu;
import X.C1024450cem;
import X.C700290RSe;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarPreloadV2Experiment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedPreProcessHandler#handleFTFeedMobPre", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarFeedMobPreHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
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
        Integer size;
        int iIntValue;
        Integer size2;
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null) {
            size = familiarFeedList.size();
        } else {
            size = null;
        }
        updateOriginCount(size, interfaceC1020340cY9.request().LIZ, interfaceC1020340cY9.LIZIZ().getListQueryType());
        FeedModelStatisticsHelper.LIZIZ(interfaceC1020340cY9.LIZIZ().getListQueryType(), "homepage_familiar", true);
        Integer numBoxInt = Boxing.boxInt(interfaceC1020340cY9.LIZIZ().getListQueryType());
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null && (size2 = familiarFeedList2.size()) != null) {
            iIntValue = size2.intValue();
        } else {
            iIntValue = 0;
        }
        C1023910cdu.LJ(numBoxInt, Boxing.boxInt(iIntValue));
        if (FamiliarPreloadV2Experiment.LIZ()) {
            FamiliarFeedFilterMobber familiarFeedFilterMobber = FamiliarFeedFilterMobber.INSTANCE;
            FamiliarFeedList familiarFeedList3 = interfaceC1020340cY9.request().LIZ;
            FamiliarFeedList data = interfaceC1020340cY9.LIZIZ().getData();
            familiarFeedFilterMobber.getClass();
            FamiliarFeedFilterMobber.LIZJ(familiarFeedList3, data);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void updateOriginCount(Integer num, FamiliarFeedList familiarFeedList, int i) {
        String imprId;
        LogPbBean logPb;
        LogPbBean logPb2;
        List<FamiliarFeed> items;
        C1023330ccy.LIZJ(i, familiarFeedList);
        if (!C1024450cem.LIZ && num != null) {
            try {
                int iIntValue = num.intValue();
                int i2 = 0;
                if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
                    Iterator<T> it = items.iterator();
                    while (it.hasNext()) {
                        if (((FamiliarFeed) it.next()).LJJLJLI() && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("originAwemeCount = ");
                sb.append(iIntValue);
                sb.append(", originNewAwemeCount = ");
                sb.append(i2);
                sb.append(", logId = ");
                String imprId2 = null;
                if (familiarFeedList == null || (logPb2 = familiarFeedList.getLogPb()) == null) {
                    imprId = null;
                } else {
                    imprId = logPb2.getImprId();
                }
                sb.append(imprId);
                C700290RSe.LIZ(sb.toString(), "updateOriginCount");
                C1024450cem.LIZIZ(iIntValue);
                C1024450cem.LIZJ(i2);
                List<String> list = C1024450cem.LJI;
                if (familiarFeedList != null && (logPb = familiarFeedList.getLogPb()) != null) {
                    imprId2 = logPb.getImprId();
                }
                ((ArrayList) list).add(imprId2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.com.fam46", "uoricou", "java/lang/Throwable", ProfileManager.VERSION);
                C700290RSe.LIZ("exception = " + th, "updateOriginCount");
            }
        }
    }
}
