package com.ss.android.ugc.aweme.feed.model.coordinator;

import X.C1023860cdp;
import X.C19353610gt;
import X.C2254131D4m;
import X.InterfaceC20123613hn;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedLoadDataDelegate {
    public final Lazy familiarFullFeedVM$delegate;
    public final Fragment fragment;
    public volatile boolean isFirstRequest;
    public final IFTFeedLoadCacheProxy loadCacheProxy;
    public final IFTFeedSendRequestProxy sendRequestProxy;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FamiliarFeedStashType.values().length];
            try {
                iArr[FamiliarFeedStashType.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.coordinator.FTFeedLoadDataDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[FamiliarFeedStashType.CACHE_UNREAD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.mo.coordinator.FTFeedLoadDataDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[FamiliarFeedStashType.PRELOAD.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.mo.coordinator.FTFeedLoadDataDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean LIZJ() {
        return this.sendRequestProxy.LJJIJLIJ(4, LIZ(null, false, 4, null));
    }

    public final boolean LIZLLL(FTFeedRefreshParam requestParam) {
        List<FamiliarFeed> items;
        List<FamiliarFeed> items2;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        boolean zLJ = requestParam.LJ();
        FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
        if (familiarFeedPreloadManager.LJJJI(null, zLJ, true)) {
            FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
            FeedDrawStatistics.LJIIIZ();
            FamiliarFeedList familiarFeedListLJ = familiarFeedPreloadManager.LJ(false);
            if (familiarFeedListLJ != null) {
                items2 = familiarFeedListLJ.getItems();
            } else {
                items2 = null;
            }
            FeedDrawStatistics.LJIIJ();
            IFTFeedLoadCacheProxy iFTFeedLoadCacheProxy = this.loadCacheProxy;
            FamiliarFeedStashType familiarFeedStashType = FamiliarFeedStashType.PRELOAD;
            iFTFeedLoadCacheProxy.LJJIJIL(new FTFeedLoadCacheProxyParam(items2, familiarFeedStashType, false, null));
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJFF(familiarFeedStashType, "resume_enter");
            FeedDrawStatistics.LJIIJJI();
            LJ(this, familiarFeedStashType, null, true, 2);
            return true;
        }
        FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
        if (familiarFeedUnreadRecommendManager.LJJIJLIJ(null, zLJ)) {
            FeedDrawStatistics feedDrawStatistics2 = FeedDrawStatistics.LIZ;
            FeedDrawStatistics.LJIIIZ();
            FamiliarFeedList familiarFeedListLJ2 = familiarFeedUnreadRecommendManager.LJ(false);
            if (familiarFeedListLJ2 != null) {
                items = familiarFeedListLJ2.getItems();
            } else {
                items = null;
            }
            FeedDrawStatistics.LJIIJ();
            IFTFeedLoadCacheProxy iFTFeedLoadCacheProxy2 = this.loadCacheProxy;
            FamiliarFeedStashType familiarFeedStashType2 = FamiliarFeedStashType.CACHE_UNREAD;
            iFTFeedLoadCacheProxy2.LJJIJIL(new FTFeedLoadCacheProxyParam(items, familiarFeedStashType2, false, null));
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJFF(familiarFeedStashType2, "resume_enter");
            FeedDrawStatistics.LJIIJJI();
            LJ(this, familiarFeedStashType2, null, false, 6);
            return true;
        }
        C2254131D4m c2254131D4m = C2254131D4m.LIZ;
        FamiliarFeedStashType familiarFeedStashType3 = FamiliarFeedStashType.NONE;
        c2254131D4m.getClass();
        C2254131D4m.LJFF(familiarFeedStashType3, "resume_enter");
        FeedDrawStatistics feedDrawStatistics3 = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIIJJI();
        return LJ(this, familiarFeedStashType3, null, false, 6);
    }

    public FTFeedLoadDataDelegate(FTFeedFlowCoordinator loadCacheProxy, FTFeedFlowCoordinator sendRequestProxy, Fragment fragment) {
        Intrinsics.checkNotNullParameter(loadCacheProxy, "loadCacheProxy");
        Intrinsics.checkNotNullParameter(sendRequestProxy, "sendRequestProxy");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.loadCacheProxy = loadCacheProxy;
        this.sendRequestProxy = sendRequestProxy;
        this.fragment = fragment;
        this.isFirstRequest = true;
        this.familiarFullFeedVM$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS854S0100000_23(this, 369));
    }

    public final void LIZIZ(FamiliarFeedStashType familiarFeedStashType, List<FamiliarFeed> list, String str, int i) {
        int size;
        FamiliarFeedStashType familiarFeedStashType2 = FamiliarFeedStashType.CACHE;
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_familiar");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        interfaceC20123613hnLIZJ.LJIIIZ(size);
        this.loadCacheProxy.LJJIJIL(new FTFeedLoadCacheProxyParam(list, familiarFeedStashType, true, Integer.valueOf(i)));
        C19353610gt.LIZJ("homepage_familiar").LJIIZILJ();
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIIJJI();
        int i2 = WhenMappings.$EnumSwitchMapping$0[familiarFeedStashType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    C1023860cdp c1023860cdpLIZ = LIZ(str, true, 1, familiarFeedStashType);
                    this.isFirstRequest = false;
                    this.sendRequestProxy.LJJIJLIJ(1, c1023860cdpLIZ);
                    return;
                }
                return;
            }
            LJ(this, familiarFeedStashType, str, false, 4);
            return;
        }
        LJ(this, familiarFeedStashType, str, false, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1023860cdp LIZ(java.lang.String r25, boolean r26, int r27, com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType r28) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedLoadDataDelegate.LIZ(java.lang.String, boolean, int, com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType):X.0cdp");
    }

    public static boolean LJ(FTFeedLoadDataDelegate fTFeedLoadDataDelegate, FamiliarFeedStashType familiarFeedStashType, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        C1023860cdp c1023860cdpLIZ = fTFeedLoadDataDelegate.LIZ(str, z, 1, familiarFeedStashType);
        fTFeedLoadDataDelegate.isFirstRequest = false;
        return fTFeedLoadDataDelegate.sendRequestProxy.LJJIJLIJ(1, c1023860cdpLIZ);
    }
}
