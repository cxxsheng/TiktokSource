package com.ss.android.ugc.aweme.feed.cache.unconsumed;

import X.C02E8;
import X.C1240590iHO;
import X.C1240610iHQ;
import X.C13S7;
import X.C1665180tKD;
import X.C20053113Rm;
import X.C20076213a9;
import X.C21629519e6;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedDownloadPhotoCnt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedDownloadRelatedImageConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedFilterChargeContent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder;
import com.ss.android.ugc.aweme.feed.plato.business.experience.filter.FeedFilterServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FirstUnreadCacheService {
    public static final Lazy<FirstUnreadCacheService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(844));
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    public final void LIZ(int i) {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        try {
            LIZIZ(i);
        } finally {
            this.LIZ.set(false);
        }
    }

    public final void LIZIZ(int i) {
        boolean z;
        int size;
        Object obj;
        UrlModel avatarThumb;
        IAwemeService iAwemeServiceLJIJI;
        if (RestoreChooseFirstFeedConfig.LIZ().LIZJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        UrlModel coverThumb = null;
        if (!z) {
            LIZJ("RestoreChooseFirstFeedConfig not enable", null, false);
            return;
        }
        if (!UnConsumedFeedCacheSaveConfig.LIZ(i)) {
            LIZJ("UnConsumedFeedCacheSaveConfig not enable", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(i))), false);
            return;
        }
        C1240610iHQ c1240610iHQLIZ = RestoreChooseFirstFeedConfig.LIZ();
        FeedUnreadIndexHolder feedUnreadIndexHolder = FeedUnreadIndexHolder.LIZ;
        String strLIZIZ = c1240610iHQLIZ.LIZIZ();
        feedUnreadIndexHolder.getClass();
        int iLIZLLL = FeedUnreadIndexHolder.LIZLLL(strLIZIZ);
        if (iLIZLLL < 0) {
            LIZJ("unreadIndex < 0)", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("index", String.valueOf(iLIZLLL))), false);
            return;
        }
        List listLIZIZ = FeedUnreadIndexHolder.LIZIZ(c1240610iHQLIZ.LIZIZ());
        if (listLIZIZ != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(listLIZIZ);
            if (!copyOnWriteArrayList.isEmpty() && iLIZLLL < copyOnWriteArrayList.size()) {
                try {
                    List listSubList = copyOnWriteArrayList.subList(iLIZLLL, copyOnWriteArrayList.size());
                    Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listSubList) {
                        if (((Set) RestoreChooseFirstFeedConfig.LIZJ.getValue()).contains(Integer.valueOf(((Aweme) obj2).getAwemeType()))) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Aweme aweme = (Aweme) next;
                        if (RestoreChooseFirstFeedFilterChargeContent.LIZ() <= 0 || (iAwemeServiceLJIJI = AwemeService.LJIJI()) == null || !iAwemeServiceLJIJI.LJ(aweme)) {
                            arrayList2.add(next);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        Aweme aweme2 = (Aweme) next2;
                        Lazy lazy = FeedFilterServiceImpl.LIZ;
                        String strLJI = c1240610iHQLIZ.LJI();
                        Intrinsics.checkNotNull(aweme2);
                        if (FeedFilterServiceImpl.LIZ(aweme2, strLJI) == null || (!r0.booleanValue())) {
                            arrayList3.add(next2);
                        }
                    }
                    Result.m1866constructorimpl(arrayList3);
                    obj = arrayList3;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.FirstUnreadCacheService", "chooseAndSaveUnreadCacheSerial", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj3 = obj;
                if (zM1872isFailureimpl) {
                    obj3 = null;
                }
                List list = (List) obj3;
                if (list != null && !list.isEmpty()) {
                    Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(list);
                    if (aweme3 == null) {
                        return;
                    }
                    Lazy lazy2 = FirstUnreadFeedHolder.LIZ;
                    Aweme aweme4 = (Aweme) new ALambdaS565S0200000_40(this, aweme3, 9).invoke();
                    if (aweme4 != null && ((C1240590iHO) FirstUnreadFeedHolder.LIZIZ.getValue()).LIZ(aweme4)) {
                        C02E8 c02e8 = (C02E8) FirstUnreadFeedHolder.LIZ.getValue();
                        c02e8.getClass();
                        try {
                            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(c02e8.LIZ, 1);
                            for (Map.Entry<String, Function1<Aweme, Object>> entry : c02e8.LIZIZ.entrySet()) {
                                Object objInvoke = entry.getValue().invoke(aweme4);
                                String strLIZIZ2 = c02e8.LIZIZ(entry.getKey());
                                if (objInvoke instanceof String) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(strLIZIZ2, (String) objInvoke);
                                } else if (objInvoke instanceof Integer) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt(strLIZIZ2, ((Number) objInvoke).intValue());
                                } else if (objInvoke instanceof Long) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(strLIZIZ2, ((Number) objInvoke).longValue());
                                } else if (objInvoke instanceof Boolean) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(strLIZIZ2, ((Boolean) objInvoke).booleanValue());
                                }
                            }
                            Result.m1866constructorimpl(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.exp2.loa.BaseFeedInfoLoader", "sa", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                        LIZJ("", null, true);
                        if (c1240610iHQLIZ.LJFF() > 0) {
                            C13S7.LJIIL(aweme3, c1240610iHQLIZ.LJFF(), C20053113Rm.LIZIZ, null);
                        }
                        if (C21629519e6.LJJJIL(aweme3) && RestoreChooseFirstFeedDownloadPhotoCnt.LIZ()) {
                            RestoreChooseFirstFeedDownloadPhotoCnt.LIZIZ(aweme3, "FirstUnreadCacheService");
                        }
                        if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(1)) {
                            User author = aweme3.getAuthor();
                            if (author != null) {
                                avatarThumb = author.getAvatarThumb();
                            } else {
                                avatarThumb = null;
                            }
                            C1665180tKD.LIZIZ(avatarThumb, "avatar");
                        }
                        if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(2)) {
                            Music music = aweme3.getMusic();
                            if (music != null) {
                                coverThumb = music.getCoverThumb();
                            }
                            C1665180tKD.LIZIZ(coverThumb, "music");
                        }
                        if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(4)) {
                            C20076213a9.LIZ(aweme3);
                        }
                        if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(8)) {
                            C1665180tKD.LIZ(aweme3);
                            return;
                        }
                        return;
                    }
                    LIZJ("save error", null, false);
                    return;
                }
                LIZJ("feedList empty)", null, false);
                return;
            }
            size = copyOnWriteArrayList.size();
        } else {
            size = 0;
        }
        LIZJ("feedListRaw size wrong)", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("size", String.valueOf(size))), false);
    }

    public static void LIZJ(String str, Map map, boolean z) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("success", str2);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("first_unread_cache_save", linkedHashMap, "com.ss.android.ugc.aweme.feed.cache.unconsumed.FirstUnreadCacheService", "com.ss.android.ugc.aweme.feed.cache.unconsumed.FirstUnreadCacheService", "mobFirstUnreadCache", "(ZLjava/lang/String;Ljava/util/Map;)V", "0");
    }
}
