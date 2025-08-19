package com.ss.android.ugc.aweme.follow.preload.player;

import X.C13J7;
import X.C13S7;
import X.C13U1;
import Y.ACallableS17S1000000_40;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowAidPreloadPlayDataMgr {
    public static final FollowAidPreloadPlayDataMgr LIZ = new FollowAidPreloadPlayDataMgr();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(497));

    public static Keva LIZJ() {
        return (Keva) LIZIZ.getValue();
    }

    public static void LIZLLL(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Task.callInBackground(new ACallableS17S1000000_40(trigger, 1));
    }

    public static void LIZIZ(String str) {
        FollowFeed item;
        Aweme aweme;
        String nickname;
        FollowColdStartOptManager.LIZ.getClass();
        FollowColdStartOptManager.CacheItem cacheItem = (FollowColdStartOptManager.CacheItem) CollectionsKt___CollectionsKt.firstOrNull(FollowColdStartOptManager.LJII(true));
        if (cacheItem != null && (item = cacheItem.getItem()) != null && (aweme = item.getAweme()) != null) {
            String str2 = "";
            String string = LIZJ().getString("follow_aid_pre_cache_aid", "");
            int iLJJJJZI = C13U1.LIZ().LJJJJZI(C13S7.LIZJ(null, aweme));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            sb.append(aweme.getAid());
            sb.append(", author: ");
            User author = aweme.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            if (!Intrinsics.areEqual(aweme.getAid(), string)) {
                String string2 = LIZJ().getString("follow_aid_pre_cache_url", "");
                Intrinsics.checkNotNull(string2);
                if (string2.length() > 0) {
                    Intrinsics.checkNotNull(string);
                    if (string.length() > 0) {
                        try {
                            LIZ(string, (SimVideoUrlModel) GsonUtil.fromJson(string2, SimVideoUrlModel.class));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre1.pl.fol77", "doprepld", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
            if (iLJJJJZI <= 0 && !Intrinsics.areEqual(aweme.getAid(), string)) {
                SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
                String aid = aweme.getAid();
                if (aid != null) {
                    str2 = aid;
                }
                Intrinsics.checkNotNull(simVideoUrlModelLIZJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("预加载，aid：");
                sb2.append(str2);
                sb2.append(" url:");
                sb2.append(simVideoUrlModelLIZJ.getUri());
                sb2.append(", trigger ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                C13J7.LIZ().LJJLIIIJ(simVideoUrlModelLIZJ, 307200L, new PreloadType() { // from class: X.13SA
                    {
                        ExCacheDir exCacheDir = ExCacheDir.FixedListCache;
                    }
                });
                LIZJ().storeString("follow_aid_pre_cache_aid", str2);
                LIZJ().storeString("follow_aid_pre_cache_url", GsonUtil.toJson(simVideoUrlModelLIZJ));
                LIZJ().storeString("follow_aid_pre_cache_trigger", str);
            }
        }
    }

    public static void LIZ(String str, SimVideoUrlModel simVideoUrlModel) {
        String uri;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("删除上次缓存, aid: ");
        sb.append(str);
        sb.append(" url:");
        if (simVideoUrlModel != null) {
            uri = simVideoUrlModel.getUri();
        } else {
            uri = null;
        }
        sb.append(uri);
        StringBuilderCache.release(sb);
        LIZJ().erase("follow_aid_pre_cache_aid");
        LIZJ().erase("follow_aid_pre_cache_url");
        LIZJ().erase("follow_aid_pre_cache_trigger");
        if (simVideoUrlModel != null) {
            C13J7.LIZ().LJIJJ(simVideoUrlModel);
        }
    }
}
