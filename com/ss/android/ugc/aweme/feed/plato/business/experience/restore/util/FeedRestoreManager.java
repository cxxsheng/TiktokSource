package com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util;

import X.C03RG;
import X.C8214032r;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedUpdateAfterDeleteInterval;
import com.ss.android.ugc.aweme.feed.experiment.ChooseFirstFeedRemoveDataOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCachePreloadBestFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedRestoreManager implements C03RG {
    public static Aweme b;
    public static FeedPlayProgressParam c;
    public static boolean d;
    public static Aweme e;
    public static RestoreScene g;
    public static final FeedRestoreManager a = new FeedRestoreManager();
    public static final CopyOnWriteArrayList<Aweme> f = new CopyOnWriteArrayList<>();
    public static boolean h = true;

    @Override // X.C03RG
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public static void LJFF() {
        String aid;
        String aid2;
        String aid3;
        String aid4;
        Aweme aweme = e;
        String aid5 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (StringExtKt.isNotNullOrEmpty(aid) && g == RestoreScene.SCENE_CHOOSE_FIRST_FEED && ((Boolean) ChooseFirstFeedRemoveDataOpt.LIZ.getValue()).booleanValue()) {
            Aweme aweme2 = b;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(aid2)) {
                Aweme aweme3 = b;
                if (aweme3 != null) {
                    aid3 = aweme3.getAid();
                } else {
                    aid3 = null;
                }
                Aweme aweme4 = e;
                if (aweme4 != null) {
                    aid4 = aweme4.getAid();
                } else {
                    aid4 = null;
                }
                if (TextUtils.equals(aid3, aid4)) {
                    d = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SCENE_CHOOSE_FIRST_FEED tryDeleteRestoreData:");
                    Aweme aweme5 = b;
                    if (aweme5 != null) {
                        aid5 = aweme5.getAid();
                    }
                    sb.append(aid5);
                    Logger.d("FeedRestoreManager", StringBuilderCache.release(sb));
                    ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager$tryDeleteRestoreData$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecommendFeedRestoreService.LJII().LIZ();
                            if (UnConsumedFeedCacheSaveConfig.LIZ(8)) {
                                Lazy lazy = UnconsumedUpdateAfterDeleteInterval.LIZ;
                                UnconsumedUpdateAfterDeleteInterval.LIZ(AFLambdaS325S0000000_27.get$arr$(892));
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (!d) {
            d = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryDeleteRestoreData:");
            Aweme aweme6 = b;
            if (aweme6 != null) {
                aid5 = aweme6.getAid();
            }
            sb2.append(aid5);
            Logger.d("FeedRestoreManager", StringBuilderCache.release(sb2));
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager$tryDeleteRestoreData$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FirstUnreadFeedHolder.LIZ();
                    RecommendFeedRestoreService.LJII().LIZ();
                    if (UnConsumedFeedCacheSaveConfig.LIZ(8)) {
                        Lazy lazy = UnconsumedUpdateAfterDeleteInterval.LIZ;
                        UnconsumedUpdateAfterDeleteInterval.LIZ(AFLambdaS325S0000000_27.get$arr$(893));
                    }
                }
            });
        }
    }

    @Override // X.C03RG
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        b = aweme;
        LJFF();
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (aid.length() > 0) {
                LJI(aid);
            }
        }
    }

    @Override // X.C03RG
    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        b = aweme;
        LJFF();
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (aid.length() > 0) {
                LJI(aid);
            }
        }
    }

    public static void LJI(final String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCENE_CHOOSE_FIRST_FEED tryDeleteRestoreDataList:");
        Aweme aweme = b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("FeedRestoreManager", StringBuilderCache.release(sb));
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0iHG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecommendFeedListRestoreService.LJIIIZ().LJII(str);
                if (UnConsumedFeedCacheSaveConfig.LIZ(8)) {
                    CommonFeedServiceImpl.LJJJ().LJIIIZ().LIZ(8);
                }
            }
        });
    }

    @Override // X.C03RG
    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        b = aweme;
        LJFF();
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (aid.length() > 0) {
                LJI(aid);
                if (!h && UnconsumedFeedCachePreloadBestFeedConfig.LIZ()) {
                    h = true;
                    ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0iHL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1240610iHQ c1240610iHQLIZ = RestoreChooseFirstFeedConfig.LIZ();
                            Aweme awemeLJ = C1240580iHN.LJ();
                            if (awemeLJ != null) {
                                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(awemeLJ);
                                C1240580iHN.LJIIIZ(c1240610iHQLIZ.LJ(), c1240610iHQLIZ.LJFF(), listListOf);
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // X.C03RG
    public final void LIZJ(Aweme aweme, FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        C8214032r.LIZ(aweme, param);
        c = param;
    }
}
