package com.ss.android.ugc.aweme.notmaintenance.offline;

import X.C1005600cAN;
import X.C1005610cAO;
import X.C1005620cAP;
import X.C1005650cAS;
import X.C1005700cAX;
import X.C1005710cAY;
import X.C1005750cAc;
import X.C1005810cAi;
import X.InterfaceC1005790cAg;
import X.InterfaceC1005820cAj;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyMallStateManager implements InterfaceC1005820cAj {
    public static final NearbyMallStateManager LIZ;
    public static int LIZIZ;
    public static LifeMallMessageStruct LIZJ;
    public static NearbySyncData LIZLLL;
    public static LifeNoticeStruct LJ;
    public static final CopyOnWriteArrayList<InterfaceC1005790cAg<LifeMallMessageStruct>> LJFF;
    public static PthreadTimer LJI;
    public static Disposable LJII;
    public static C1005750cAc LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final Lazy LJIIJ;

    @Override // X.InterfaceC1005820cAj
    public final String getTag() {
        return "poi_mall";
    }

    public static boolean LJ() {
        int i = LIZIZ;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    static {
        NearbyMallStateManager nearbyMallStateManager = new NearbyMallStateManager();
        LIZ = nearbyMallStateManager;
        LJFF = new CopyOnWriteArrayList<>();
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(765));
        NearbyByteSyncManager nearbyByteSyncManager = NearbyByteSyncManager.LIZ;
        nearbyByteSyncManager.LIZ(1, nearbyMallStateManager);
        nearbyByteSyncManager.LIZ(3, nearbyMallStateManager);
        C1005710cAY.LIZ = System.currentTimeMillis();
    }

    public static int LIZIZ(LifeMallMessageStruct lifeMallMessageStruct) {
        if (lifeMallMessageStruct == null) {
            return 0;
        }
        int action = lifeMallMessageStruct.getAction();
        if (action != 1) {
            if (action != 2) {
                return 0;
            }
            return 3;
        }
        if (lifeMallMessageStruct.getFeedMallCardAweme() != null) {
            return 1;
        }
        if (lifeMallMessageStruct.getNearbyTabBubble() != null) {
            return 2;
        }
        return 4;
    }

    public static boolean LJFF(int i, LifeNoticeStruct lifeNoticeStruct) {
        if (i != 4 || lifeNoticeStruct == null || lifeNoticeStruct.getNoticeType() != 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0cAc] */
    public final void LJII(LifeMallMessageStruct lifeMallMessageStruct, final NearbySyncData nearbySyncData, final LifeNoticeStruct lifeNoticeStruct) {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            CrashlyticsWrapper.log(4, "NearbyMallManager", "tryStartTimeout: is background");
            return;
        }
        C1005750cAc c1005750cAc = LJIIIIZZ;
        if (c1005750cAc != null) {
            c1005750cAc.cancel();
            LJIIIIZZ = null;
        }
        if (lifeMallMessageStruct == null || nearbySyncData == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStartTimeout: state = ");
        sb.append(LIZIZ);
        CrashlyticsWrapper.log(4, "NearbyMallManager", StringBuilderCache.release(sb));
        if (!LJ()) {
            return;
        }
        long expireTimeMs = lifeMallMessageStruct.getExpireTimeMs() - System.currentTimeMillis();
        if (expireTimeMs <= 0) {
            CrashlyticsWrapper.log(4, "NearbyMallManager", "tryStartTimeout: has expire, timeout");
            int i = LIZIZ;
            LIZIZ = 4;
            LIZLLL(i, 4, lifeMallMessageStruct, nearbySyncData, lifeNoticeStruct);
            return;
        }
        LJIIIIZZ = new TransmitTimerTask() { // from class: X.0cAc
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                    final NearbySyncData nearbySyncData2 = nearbySyncData;
                    final LifeNoticeStruct lifeNoticeStruct2 = lifeNoticeStruct;
                    mainThreadExecutor.execute(new Runnable() { // from class: X.0cAV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Timeout task call: state = ");
                            sb2.append(NearbyMallStateManager.LIZIZ);
                            CrashlyticsWrapper.log(4, "NearbyMallManager", StringBuilderCache.release(sb2));
                            LifeMallMessageStruct lifeMallMessageStruct2 = NearbyMallStateManager.LIZJ;
                            if (lifeMallMessageStruct2 != null) {
                                NearbySyncData nearbySyncData3 = nearbySyncData2;
                                LifeNoticeStruct lifeNoticeStruct3 = lifeNoticeStruct2;
                                NearbyMallStateManager nearbyMallStateManager = NearbyMallStateManager.LIZ;
                                if (!NearbyMallStateManager.LJ()) {
                                    return;
                                }
                                if (System.currentTimeMillis() < lifeMallMessageStruct2.getExpireTimeMs()) {
                                    nearbyMallStateManager.LJII(lifeMallMessageStruct2, nearbySyncData3, lifeNoticeStruct3);
                                    return;
                                }
                                NearbyMallStateManager.LJIIIIZZ = null;
                                int i2 = NearbyMallStateManager.LIZIZ;
                                NearbyMallStateManager.LIZIZ = 4;
                                nearbyMallStateManager.LIZLLL(i2, 4, lifeMallMessageStruct2, nearbySyncData3, lifeNoticeStruct3);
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
        CrashlyticsWrapper.log(4, "NearbyMallManager", StringBuilderCache.release(sb2));
        if (LJI == null) {
            LJI = new PthreadTimer("NearbyMallStateManager");
        }
        PthreadTimer pthreadTimer = LJI;
        if (pthreadTimer != null) {
            pthreadTimer.schedule(LJIIIIZZ, expireTimeMs);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0201  */
    @Override // X.InterfaceC1005820cAj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r18, com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r19, com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct r20) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.offline.NearbyMallStateManager.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData, com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct):void");
    }

    public static void LJI(LifeMallMessageStruct lifeMallMessageStruct, NearbySyncData syncData, String str, LifeNoticeStruct lifeNoticeStruct) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        int iLIZIZ = LIZIZ(lifeMallMessageStruct);
        if (!LJFF(iLIZIZ, lifeNoticeStruct)) {
            Integer numValueOf2 = Integer.valueOf(iLIZIZ);
            if (lifeNoticeStruct != null) {
                numValueOf = Integer.valueOf(lifeNoticeStruct.getNoticeType());
            } else {
                numValueOf = null;
            }
            C1005620cAP.LIZLLL(1, numValueOf2, null, C1005620cAP.LIZ(lifeMallMessageStruct, syncData, str, numValueOf));
        }
        if (LIZIZ(lifeMallMessageStruct) == 1) {
            CopyOnWriteArrayList<InterfaceC1005790cAg<LifeMallMessageStruct>> copyOnWriteArrayList = LJFF;
            if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                Iterator<InterfaceC1005790cAg<LifeMallMessageStruct>> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getTag(), "mall_card")) {
                        return;
                    }
                }
            }
            C1005620cAP.LJ(new C1005610cAO("poi_mall_client_card_show_result", 0, "not_register", syncData, null, lifeMallMessageStruct.getPoiId(), null, 80), C1005620cAP.LIZIZ(syncData, str, lifeMallMessageStruct.getPoiId()));
        }
    }

    public static void LIZJ(LifeMallMessageStruct lifeMallMessageStruct, String str, NearbySyncData syncData, int i, LifeNoticeStruct lifeNoticeStruct) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        if (!C1005810cAi.LIZIZ(Integer.valueOf(i)) || !Intrinsics.areEqual(str, "data_invalid: expired")) {
            String strLIZJ = C1005810cAi.LIZJ(Integer.valueOf(i));
            int iLIZIZ = LIZIZ(lifeMallMessageStruct);
            if (!LJFF(iLIZIZ, lifeNoticeStruct)) {
                Integer numValueOf2 = Integer.valueOf(iLIZIZ);
                if (lifeNoticeStruct != null) {
                    numValueOf = Integer.valueOf(lifeNoticeStruct.getNoticeType());
                } else {
                    numValueOf = null;
                }
                C1005620cAP.LIZLLL(0, numValueOf2, str, C1005620cAP.LIZ(lifeMallMessageStruct, syncData, strLIZJ, numValueOf));
            }
        }
        if (C1005810cAi.LIZ(Integer.valueOf(i))) {
            C1005600cAN.LIZ.LJFF();
        }
    }

    public final void LIZLLL(int i, int i2, LifeMallMessageStruct lifeMallMessageStruct, NearbySyncData nearbySyncData, LifeNoticeStruct lifeNoticeStruct) {
        LifeNoticeStruct lifeNoticeStructCopy;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStateChange: oldState = ");
        sb.append(i);
        sb.append(", newState = ");
        sb.append(i2);
        CrashlyticsWrapper.log(4, "NearbyMallManager", StringBuilderCache.release(sb));
        Iterator<InterfaceC1005790cAg<LifeMallMessageStruct>> it = LJFF.iterator();
        while (it.hasNext()) {
            it.next().LJLIIL(i, i2, lifeMallMessageStruct, nearbySyncData, lifeNoticeStruct);
        }
        C1005650cAS c1005650cAS = (C1005650cAS) LJIIJ.getValue();
        if (c1005650cAS != null) {
            CopyOnWriteArrayList<InterfaceC1005790cAg<LifeMallMessageStruct>> copyOnWriteArrayList = LJFF;
            if (lifeNoticeStruct != null && (lifeNoticeStructCopy = lifeNoticeStruct.copy(lifeNoticeStruct.noticeType, lifeNoticeStruct.rawData, lifeNoticeStruct.logId, lifeNoticeStruct.timeStamp, lifeNoticeStruct.bizId, lifeNoticeStruct.actionType, lifeNoticeStruct.templateType, lifeNoticeStruct.deleteCollectCardAid, lifeNoticeStruct.bubbleData, lifeNoticeStruct.linkType, lifeNoticeStruct.leaveCardAid, lifeNoticeStruct.nearbyData)) != null) {
                lifeNoticeStructCopy.setCacheSource(2);
            } else {
                lifeNoticeStructCopy = null;
            }
            c1005650cAS.LIZIZ(copyOnWriteArrayList, new C1005700cAX(i, i2, lifeMallMessageStruct, nearbySyncData, lifeNoticeStructCopy));
        }
    }
}
