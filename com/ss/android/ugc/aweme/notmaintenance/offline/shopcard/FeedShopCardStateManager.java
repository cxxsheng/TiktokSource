package com.ss.android.ugc.aweme.notmaintenance.offline.shopcard;

import X.C1005600cAN;
import X.C1005610cAO;
import X.C1005630cAQ;
import X.C1005650cAS;
import X.C1005700cAX;
import X.C1005760cAd;
import X.C1005810cAi;
import X.C547560LSt;
import X.InterfaceC1005790cAg;
import X.InterfaceC1005820cAj;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.FeedShopPoiMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.offline.shopcard.FeedShopCardStateManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopCardStateManager implements InterfaceC1005820cAj {
    public static final FeedShopCardStateManager LIZ;
    public static int LIZIZ;
    public static FeedShopPoiMessageStruct LIZJ;
    public static LifeNoticeStruct LIZLLL;
    public static NearbySyncData LJ;
    public static final CopyOnWriteArrayList<InterfaceC1005790cAg<FeedShopPoiMessageStruct>> LJFF;
    public static PthreadTimer LJI;
    public static Disposable LJII;
    public static C1005760cAd LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final Lazy LJIIJ;

    @Override // X.InterfaceC1005820cAj
    public final String getTag() {
        return "feed_shop";
    }

    static {
        FeedShopCardStateManager feedShopCardStateManager = new FeedShopCardStateManager();
        LIZ = feedShopCardStateManager;
        LJFF = new CopyOnWriteArrayList<>();
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(766));
        NearbyByteSyncManager.LIZ.LIZ(3, feedShopCardStateManager);
        System.currentTimeMillis();
    }

    public static void LIZLLL(FeedShopPoiMessageStruct feedShopPoiMessageStruct, NearbySyncData syncData, String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        int iLIZIZ = C547560LSt.LIZIZ(0, Integer.valueOf(feedShopPoiMessageStruct.getAction()));
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                num = null;
            } else {
                num = 4;
            }
        } else {
            num = 3;
        }
        C1005630cAQ.LIZLLL(1, num, null, C1005630cAQ.LIZIZ(feedShopPoiMessageStruct, syncData, str));
        if (C547560LSt.LIZIZ(0, Integer.valueOf(feedShopPoiMessageStruct.getAction())) == 1) {
            CopyOnWriteArrayList<InterfaceC1005790cAg<FeedShopPoiMessageStruct>> copyOnWriteArrayList = LJFF;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
                C1005630cAQ.LJ(new C1005610cAO("poi_shop_card_show_result", 0, "not_register", syncData, null, feedShopPoiMessageStruct.getPoiId(), null, 80), C1005630cAQ.LIZJ(syncData, feedShopPoiMessageStruct.getPoiId(), str));
                feedShopPoiMessageStruct.getPoiId();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0cAd] */
    public final void LJ(FeedShopPoiMessageStruct feedShopPoiMessageStruct, final NearbySyncData nearbySyncData, final LifeNoticeStruct lifeNoticeStruct) {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            CrashlyticsWrapper.log(4, "FeedShopCardStateManager", "tryStartTimeout: is background");
            return;
        }
        C1005760cAd c1005760cAd = LJIIIIZZ;
        if (c1005760cAd != null) {
            c1005760cAd.cancel();
            LJIIIIZZ = null;
        }
        if (feedShopPoiMessageStruct != null && nearbySyncData != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStartTimeout: state = ");
            sb.append(LIZIZ);
            CrashlyticsWrapper.log(4, "FeedShopCardStateManager", StringBuilderCache.release(sb));
            int i = LIZIZ;
            if (i != 1 && i != 2) {
                return;
            }
            long expireTimeMs = feedShopPoiMessageStruct.getExpireTimeMs() - System.currentTimeMillis();
            if (expireTimeMs <= 0) {
                CrashlyticsWrapper.log(4, "FeedShopCardStateManager", "tryStartTimeout: has expire, timeout");
                int i2 = LIZIZ;
                LIZIZ = 4;
                LIZJ(i2, 4, feedShopPoiMessageStruct, nearbySyncData, lifeNoticeStruct);
                return;
            }
            LJIIIIZZ = new TransmitTimerTask() { // from class: X.0cAd
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                        final NearbySyncData nearbySyncData2 = nearbySyncData;
                        final LifeNoticeStruct lifeNoticeStruct2 = lifeNoticeStruct;
                        mainThreadExecutor.execute(new Runnable() { // from class: X.0cAW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Timeout task call: state = ");
                                sb2.append(FeedShopCardStateManager.LIZIZ);
                                CrashlyticsWrapper.log(4, "FeedShopCardStateManager", StringBuilderCache.release(sb2));
                                FeedShopPoiMessageStruct feedShopPoiMessageStruct2 = FeedShopCardStateManager.LIZJ;
                                if (feedShopPoiMessageStruct2 != null) {
                                    NearbySyncData nearbySyncData3 = nearbySyncData2;
                                    LifeNoticeStruct lifeNoticeStruct3 = lifeNoticeStruct2;
                                    FeedShopCardStateManager feedShopCardStateManager = FeedShopCardStateManager.LIZ;
                                    int i3 = FeedShopCardStateManager.LIZIZ;
                                    if (i3 != 1 && i3 != 2) {
                                        return;
                                    }
                                    if (System.currentTimeMillis() < feedShopPoiMessageStruct2.getExpireTimeMs()) {
                                        feedShopCardStateManager.LJ(feedShopPoiMessageStruct2, nearbySyncData3, lifeNoticeStruct3);
                                        return;
                                    }
                                    FeedShopCardStateManager.LJIIIIZZ = null;
                                    int i4 = FeedShopCardStateManager.LIZIZ;
                                    FeedShopCardStateManager.LIZIZ = 4;
                                    feedShopCardStateManager.LIZJ(i4, 4, feedShopPoiMessageStruct2, nearbySyncData3, lifeNoticeStruct3);
                                }
                            }
                        });
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryStartTimeout: start timeout, remain time = ");
            sb2.append(expireTimeMs);
            CrashlyticsWrapper.log(4, "FeedShopCardStateManager", StringBuilderCache.release(sb2));
            if (LJI == null) {
                LJI = new PthreadTimer("FeedShopCardStateManager");
            }
            PthreadTimer pthreadTimer = LJI;
            if (pthreadTimer != null) {
                pthreadTimer.schedule(LJIIIIZZ, expireTimeMs);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    @Override // X.InterfaceC1005820cAj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r21, com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r22, com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct r23) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.offline.shopcard.FeedShopCardStateManager.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData, com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct):void");
    }

    public static void LIZIZ(FeedShopPoiMessageStruct feedShopPoiMessageStruct, String str, NearbySyncData syncData, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        if (!C1005810cAi.LIZIZ(Integer.valueOf(i)) || !Intrinsics.areEqual(str, "data_invalid_expired")) {
            String strLIZJ = C1005810cAi.LIZJ(Integer.valueOf(i));
            Integer num = null;
            if (feedShopPoiMessageStruct != null) {
                numValueOf = Integer.valueOf(feedShopPoiMessageStruct.getAction());
            } else {
                numValueOf = null;
            }
            int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
            if (iLIZIZ != 1) {
                if (iLIZIZ == 2) {
                    num = 4;
                }
            } else {
                num = 3;
            }
            C1005630cAQ.LIZLLL(0, num, str, C1005630cAQ.LIZIZ(feedShopPoiMessageStruct, syncData, strLIZJ));
        }
        if (C1005810cAi.LIZ(Integer.valueOf(i))) {
            C1005600cAN.LIZ.LIZ();
        }
    }

    public final void LIZJ(int i, int i2, FeedShopPoiMessageStruct feedShopPoiMessageStruct, NearbySyncData nearbySyncData, LifeNoticeStruct lifeNoticeStruct) {
        LifeNoticeStruct lifeNoticeStructCopy;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStateChange: oldState = ");
        sb.append(i);
        sb.append(", newState = ");
        sb.append(i2);
        CrashlyticsWrapper.log(4, "FeedShopCardStateManager", StringBuilderCache.release(sb));
        Iterator<InterfaceC1005790cAg<FeedShopPoiMessageStruct>> it = LJFF.iterator();
        while (it.hasNext()) {
            it.next().LJLIIL(i, i2, feedShopPoiMessageStruct, nearbySyncData, lifeNoticeStruct);
        }
        C1005650cAS c1005650cAS = (C1005650cAS) LJIIJ.getValue();
        if (c1005650cAS != null) {
            CopyOnWriteArrayList<InterfaceC1005790cAg<FeedShopPoiMessageStruct>> copyOnWriteArrayList = LJFF;
            if (lifeNoticeStruct != null && (lifeNoticeStructCopy = lifeNoticeStruct.copy(lifeNoticeStruct.noticeType, lifeNoticeStruct.rawData, lifeNoticeStruct.logId, lifeNoticeStruct.timeStamp, lifeNoticeStruct.bizId, lifeNoticeStruct.actionType, lifeNoticeStruct.templateType, lifeNoticeStruct.deleteCollectCardAid, lifeNoticeStruct.bubbleData, lifeNoticeStruct.linkType, lifeNoticeStruct.leaveCardAid, lifeNoticeStruct.nearbyData)) != null) {
                lifeNoticeStructCopy.setCacheSource(2);
            } else {
                lifeNoticeStructCopy = null;
            }
            c1005650cAS.LIZIZ(copyOnWriteArrayList, new C1005700cAX(i, i2, feedShopPoiMessageStruct, nearbySyncData, lifeNoticeStructCopy));
        }
    }
}
