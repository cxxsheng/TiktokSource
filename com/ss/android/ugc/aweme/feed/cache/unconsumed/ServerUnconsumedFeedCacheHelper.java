package com.ss.android.ugc.aweme.feed.cache.unconsumed;

import X.C0IQV;
import X.C1240610iHQ;
import X.C13S7;
import X.C1665180tKD;
import X.C20076213a9;
import X.C21629519e6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.cache.experiment.ServerChooseUnConsumedScoreConfig;
import com.ss.android.ugc.aweme.feed.cache.loader.store.ItemInfoSaver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedDownloadPhotoCnt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedDownloadRelatedImageConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ServerUnconsumedFeedCacheHelper {
    public static final ServerUnconsumedFeedCacheHelper LIZ = new ServerUnconsumedFeedCacheHelper();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZ(List list) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Integer numValueOf;
        Object objCreateFailure;
        Object next;
        Aweme aweme;
        UrlModel avatarThumb;
        C1240610iHQ c1240610iHQLIZ = RestoreChooseFirstFeedConfig.LIZ();
        FeedUnreadIndexHolder feedUnreadIndexHolder = FeedUnreadIndexHolder.LIZ;
        String strLIZIZ = c1240610iHQLIZ.LIZIZ();
        feedUnreadIndexHolder.getClass();
        int iLIZLLL = FeedUnreadIndexHolder.LIZLLL(strLIZIZ);
        if (iLIZLLL < 0) {
            return;
        }
        List listLIZIZ = FeedUnreadIndexHolder.LIZIZ(c1240610iHQLIZ.LIZIZ());
        UrlModel coverThumb = null;
        if (listLIZIZ != null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList(listLIZIZ);
        } else {
            copyOnWriteArrayList = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedListRaw:");
        if (copyOnWriteArrayList != null) {
            numValueOf = Integer.valueOf(copyOnWriteArrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" unreadIndex:");
        sb.append(iLIZLLL);
        Logger.d("ServerUnconsumedFeedCacheHelper", StringBuilderCache.release(sb));
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty() && iLIZLLL < copyOnWriteArrayList.size()) {
            List listSubList = copyOnWriteArrayList.subList(iLIZLLL, copyOnWriteArrayList.size());
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            ArrayList arrayList = new ArrayList();
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    arrayList.add(aid);
                }
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = (Aweme) it2.next();
                if (CollectionsKt___CollectionsKt.contains(set, aweme2.getAid())) {
                    arrayList2.add(aweme2);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            C0IQV c0iqv = (C0IQV) ServerChooseUnConsumedScoreConfig.LIZIZ.getValue();
            try {
                ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
                if (iCommonFeedServiceLJJJ != null) {
                    iCommonFeedServiceLJJJ.LJIIL();
                    objCreateFailure = FeedEvaluateServiceImpl.LIZ.LIZIZ(c0iqv.LIZIZ(), arrayList2);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.ServerUnconsumedFeedCacheHelper", "chooseAndSaveUnreadCacheSerial", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List list2 = (List) objCreateFailure;
            if (list2 != null && !list2.isEmpty() && !arrayList2.isEmpty() && list2.size() == arrayList2.size()) {
                Iterator it3 = CollectionsKt___CollectionsKt.withIndex(list2).iterator();
                if (!it3.hasNext()) {
                    next = null;
                } else {
                    next = it3.next();
                    if (it3.hasNext()) {
                        float fFloatValue = ((Number) ((IndexedValue) next).getValue()).floatValue();
                        do {
                            Object next2 = it3.next();
                            float fFloatValue2 = ((Number) ((IndexedValue) next2).getValue()).floatValue();
                            if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                                next = next2;
                                fFloatValue = fFloatValue2;
                            }
                        } while (it3.hasNext());
                    }
                }
                IndexedValue indexedValue = (IndexedValue) next;
                if (indexedValue != null) {
                    int index = indexedValue.getIndex();
                    Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(list2, index);
                    if (f == null || f.floatValue() < c0iqv.LIZJ() || (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(arrayList2, index)) == null || !RecommendFeedRestoreService.LJII().LIZIZ(RestoreScene.SCENE_CHOOSE_FIRST_FEED_REMOTE, new ALambdaS871S0100000_40(aweme, 107))) {
                        return;
                    }
                    ItemInfoSaver.LIZIZ(aweme);
                    CacheEvaluator.LIZ.LIZ(c1240610iHQLIZ.LJII(), CollectionsKt__CollectionsJVMKt.listOf(aweme));
                    if (c1240610iHQLIZ.LJFF() > 0) {
                        C13S7.LJIIJ(c1240610iHQLIZ.LJFF(), aweme);
                    }
                    if (C21629519e6.LJJJIL(aweme) && RestoreChooseFirstFeedDownloadPhotoCnt.LIZ()) {
                        RestoreChooseFirstFeedDownloadPhotoCnt.LIZIZ(aweme, "ServerUnconsumedFeedCacheHelper");
                    }
                    if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(1)) {
                        User author = aweme.getAuthor();
                        if (author != null) {
                            avatarThumb = author.getAvatarThumb();
                        } else {
                            avatarThumb = null;
                        }
                        C1665180tKD.LIZIZ(avatarThumb, "avatar");
                    }
                    if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(2)) {
                        Music music = aweme.getMusic();
                        if (music != null) {
                            coverThumb = music.getCoverThumb();
                        }
                        C1665180tKD.LIZIZ(coverThumb, "music");
                    }
                    if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(4)) {
                        C20076213a9.LIZ(aweme);
                    }
                    if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(8)) {
                        C1665180tKD.LIZ(aweme);
                    }
                }
            }
        }
    }
}
