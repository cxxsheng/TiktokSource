package com.ss.android.ugc.aweme.feed.skylight.biz.live;

import X.C1125370fHY;
import X.C141A;
import X.C141G;
import X.C141J;
import X.C141T;
import X.C141Y;
import X.C142W;
import X.C142X;
import X.C142Y;
import X.C142Z;
import X.C202417142a;
import X.C776410UQy;
import X.C902900ZNl;
import X.C939740aS9;
import X.InterfaceC202422142f;
import X.InterfaceC902890ZNk;
import Y.AFunctionS472S0100000_40;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedApi;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowSkyLightLivePagingManager implements InterfaceC202422142f {
    public FollowSkyLightLiveBiz LIZ;
    public boolean LIZIZ;
    public long LIZJ;

    @Override // X.InterfaceC202422142f
    public final boolean hasMore() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC202422142f
    public final boolean LIZIZ() {
        C141J.LIZ.getClass();
        return C141J.LIZ();
    }

    @Override // X.InterfaceC202422142f
    public final void LIZLLL() {
        this.LIZIZ = false;
        this.LIZJ = 0L;
        this.LIZ = null;
    }

    @Override // X.InterfaceC202422142f
    public final C141Y LJFF() {
        C141Y c141y = new C141Y();
        c141y.LIZ = 16;
        return c141y;
    }

    public FollowSkyLightLivePagingManager(FollowSkyLightLiveBiz followSkyLightLiveBiz) {
        this.LIZ = followSkyLightLiveBiz;
    }

    @Override // X.InterfaceC202422142f
    public final void LJ(C776410UQy status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZIZ = status.LIZ;
        this.LIZJ = status.LIZIZ;
    }

    public static void LJI(List list) {
        try {
            if (((C141Y) CollectionsKt___CollectionsKt.last(list)).LIZ == 16) {
                CollectionsKt__MutableCollectionsKt.removeLast(list);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.biz.l.fol31", "trremlomorit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC202422142f
    public final Observable<C141T> LIZ(C141A params) {
        Observable<C142W> observableFetchLiveFeed;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = C202417142a.LIZ(params.LIZIZ, Integer.valueOf(params.LIZ.LIZ()), params.LJFF, this.LIZJ, "", 0L);
        C141G.LIZ("live load more invoked!");
        C142Y.LIZ.getClass();
        boolean z = true;
        if (C142Y.LIZIZ != 0) {
            C142Z.LIZ.getClass();
            if (C142Z.LIZIZ == 0) {
                z = false;
            }
            String realtimeSequenceJson$default = null;
            if (z) {
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (featureOuterService = liveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null) {
                    realtimeSequenceJson$default = IFeatureService.DefaultImpls.getRealtimeSequenceJson$default(iFeatureServiceLIZ, 3, null, 2, null);
                }
                LiveFeedApi.LIZ.getClass();
                observableFetchLiveFeed = C1125370fHY.LIZ().fetchLiveFeedPost(strLIZ, realtimeSequenceJson$default);
            } else {
                LiveFeedApi.LIZ.getClass();
                observableFetchLiveFeed = C1125370fHY.LIZ().fetchLiveFeedPost(strLIZ, null);
            }
        } else {
            LiveFeedApi.LIZ.getClass();
            observableFetchLiveFeed = C1125370fHY.LIZ().fetchLiveFeed(strLIZ);
        }
        return observableFetchLiveFeed.subscribeOn(Schedulers.io()).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(60), 12));
    }

    @Override // X.InterfaceC202422142f
    public final void LIZJ(Object response, C141A params) {
        Integer numValueOf;
        ArrayList arrayList;
        Room roomLIZJ;
        Room roomLIZJ2;
        Long lValueOf;
        Room roomLIZJ3;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(params, "params");
        C141G.LIZ("start handle more data!");
        if (response instanceof C142W) {
            C142W c142w = (C142W) response;
            if (c142w.LIZ == null && this.LIZ != null) {
                C142X c142xLIZ = c142w.LIZ();
                if (c142xLIZ != null) {
                    LJ(new C776410UQy(c142xLIZ.LIZ(), c142xLIZ.LIZLLL()));
                }
                ArrayList arrayList2 = new ArrayList();
                List<C939740aS9> listLIZIZ = c142w.LIZIZ();
                LogPbBean logPbBeanLIZIZ = null;
                if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listLIZIZ) {
                        if (((C939740aS9) obj).LJIIIIZZ()) {
                            arrayList3.add(obj);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        C939740aS9 room = (C939740aS9) it.next();
                        C141Y.LJ.getClass();
                        Intrinsics.checkNotNullParameter(room, "room");
                        C141Y c141y = new C141Y();
                        c141y.LIZIZ = room;
                        arrayList4.add(c141y);
                    }
                    arrayList2.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("raw room size: ");
                List<C939740aS9> listLIZIZ2 = c142w.LIZIZ();
                if (listLIZIZ2 != null) {
                    numValueOf = Integer.valueOf(listLIZIZ2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" --- final room size: ");
                sb.append(arrayList2.size());
                C141G.LIZ(StringBuilderCache.release(sb));
                FollowSkyLightLiveBiz followSkyLightLiveBiz = this.LIZ;
                if (followSkyLightLiveBiz != null) {
                    arrayList = new ArrayList();
                    arrayList.addAll(followSkyLightLiveBiz.LIZIZ);
                } else {
                    arrayList = new ArrayList();
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C939740aS9 c939740aS9 = ((C141Y) it2.next()).LIZIZ;
                    if (c939740aS9 != null && (roomLIZJ3 = c939740aS9.LIZJ()) != null && (lValueOf2 = Long.valueOf(roomLIZJ3.getId())) != null) {
                        arrayList5.add(lValueOf2);
                    }
                }
                HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList5);
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C939740aS9 c939740aS92 = ((C141Y) it3.next()).LIZIZ;
                    if (c939740aS92 != null && (roomLIZJ2 = c939740aS92.LIZJ()) != null && (lValueOf = Long.valueOf(roomLIZJ2.getId())) != null && hashSet.contains(lValueOf)) {
                        it3.remove();
                    }
                }
                if (arrayList2.isEmpty()) {
                    C141G.LIZ("分页消重后数据没有发生变化！！！");
                    if (!this.LIZIZ) {
                        LJI(arrayList);
                        C141G.LIZ("bad case, 分页结束 & 最后一页数据消重后没有发生变化！！！");
                        return;
                    }
                    return;
                }
                LJI(arrayList);
                arrayList.addAll(arrayList2);
                if ((!arrayList.isEmpty()) && this.LIZIZ) {
                    arrayList.add(LJFF());
                }
                FollowSkyLightLiveBiz followSkyLightLiveBiz2 = this.LIZ;
                if (followSkyLightLiveBiz2 != null) {
                    followSkyLightLiveBiz2.LIZIZ = arrayList;
                }
                Gson gson = GsonHelper.get();
                C142X c142xLIZ2 = c142w.LIZ();
                if (c142xLIZ2 != null) {
                    logPbBeanLIZIZ = c142xLIZ2.LIZIZ();
                }
                String json = GsonProtectorUtils.toJson(gson, logPbBeanLIZIZ);
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    C939740aS9 c939740aS93 = ((C141Y) it4.next()).LIZIZ;
                    if (c939740aS93 != null && (roomLIZJ = c939740aS93.LIZJ()) != null) {
                        roomLIZJ.setLog_pb(json);
                    }
                }
            }
        }
    }
}
