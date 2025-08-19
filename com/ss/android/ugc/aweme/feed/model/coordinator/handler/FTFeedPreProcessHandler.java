package com.ss.android.ugc.aweme.feed.model.coordinator.handler;

import X.C1020740cYn;
import X.C1020750cYo;
import X.C1023310ccw;
import X.C1023330ccy;
import X.C1023340ccz;
import X.C1023910cdu;
import X.C1024450cem;
import X.C700290RSe;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarPreloadV2Experiment;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FTFeedPreProcessHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public final FTFeedFlowCoordinator feedFlowCoordinator;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public FTFeedPreProcessHandler(FTFeedFlowCoordinator feedFlowCoordinator) {
        Intrinsics.checkNotNullParameter(feedFlowCoordinator, "feedFlowCoordinator");
        this.feedFlowCoordinator = feedFlowCoordinator;
    }

    private final void handleFTFeedDataGlobal(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        List<FamiliarFeed> items;
        String authorUid;
        C1023340ccz.LJFF(this, "update global data");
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
    }

    private final void handleFTFeedMobPre(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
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
        Integer numValueOf = Integer.valueOf(interfaceC1020340cY9.LIZIZ().getListQueryType());
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null && (size2 = familiarFeedList2.size()) != null) {
            iIntValue = size2.intValue();
        } else {
            iIntValue = 0;
        }
        C1023910cdu.LJ(numValueOf, Integer.valueOf(iIntValue));
        if (FamiliarPreloadV2Experiment.LIZ()) {
            FamiliarFeedFilterMobber familiarFeedFilterMobber = FamiliarFeedFilterMobber.INSTANCE;
            FamiliarFeedList familiarFeedList3 = interfaceC1020340cY9.request().LIZ;
            FamiliarFeedList data = interfaceC1020340cY9.LIZIZ().getData();
            familiarFeedFilterMobber.getClass();
            FamiliarFeedFilterMobber.LIZJ(familiarFeedList3, data);
        }
    }

    private final void logResponseSuccess(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        Integer numValueOf3;
        String imprId;
        List<FamiliarFeed> items;
        String aid;
        LogPbBean logPb;
        List<FamiliarFeed> items2;
        C1020750cYo<FamiliarFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        if (C1020740cYn.LIZJ(c1020750cYoRequest)) {
            FamiliarFeedList familiarFeedList = c1020750cYoRequest.LIZ;
            StringBuilder sb = new StringBuilder("request success, listQueryType:");
            sb.append(interfaceC1020340cY9.LIZIZ().getListQueryType());
            sb.append(", response: item.size=");
            ArrayList arrayList = null;
            if (familiarFeedList != null && (items2 = familiarFeedList.getItems()) != null) {
                numValueOf = Integer.valueOf(items2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", level=");
            if (familiarFeedList != null) {
                numValueOf2 = Integer.valueOf(familiarFeedList.getLevel());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(", cursor=");
            if (familiarFeedList != null) {
                lValueOf = Long.valueOf(familiarFeedList.getCursor());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", hasMore=");
            if (familiarFeedList != null) {
                numValueOf3 = Integer.valueOf(familiarFeedList.getHasMore());
            } else {
                numValueOf3 = null;
            }
            sb.append(numValueOf3);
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
            C1023340ccz.LJ(this, sb.toString());
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1023340ccz.LJFF(this, "handle pre process");
        logResponseSuccess(interfaceC1020340cY9);
        handleFTFeedMobPre(interfaceC1020340cY9);
        handleFTFeedDataGlobal(interfaceC1020340cY9);
        FTFeedFlowCoordinator fTFeedFlowCoordinator = this.feedFlowCoordinator;
        int listQueryType = interfaceC1020340cY9.LIZIZ().getListQueryType();
        C1023310ccw c1023310ccw = new C1023310ccw(listQueryType, true, interfaceC1020340cY9.LIZIZ().LJJJJJ(), interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.request().LIZ);
        fTFeedFlowCoordinator.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preProcessResponseData, listQueryType: ");
        sb.append(listQueryType);
        C1023340ccz.LJ(fTFeedFlowCoordinator, StringBuilderCache.release(sb));
        Set<IFTFeedProcessor> setLJ = fTFeedFlowCoordinator.LJ();
        if (setLJ != null) {
            Iterator<T> it = setLJ.iterator();
            while (it.hasNext()) {
                ((IFTFeedProcessor) it.next()).LIZJ(c1023310ccw);
            }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.coordinator.ha.FTFeedPreProcessHandler", "uoricou", "java/lang/Throwable", ProfileManager.VERSION);
                C700290RSe.LIZ("exception = " + th, "updateOriginCount");
            }
        }
    }
}
