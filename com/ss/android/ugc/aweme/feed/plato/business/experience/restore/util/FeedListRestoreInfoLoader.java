package com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util;

import X.C967030bAA;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiment.FeedRestoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteUsedAidConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedListRestoreInfoLoader {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(428));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(429));

    public static ConcurrentHashSet LIZIZ() {
        return (ConcurrentHashSet) LIZ.getValue();
    }

    public static void LIZLLL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        Lazy lazy = LIZIZ;
        ((ConcurrentHashSet) lazy.getValue()).add(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringSet("used_aweme_id_set", CollectionsKt___CollectionsKt.toHashSet((ConcurrentHashSet) lazy.getValue()));
        LIZIZ().remove(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringSet("restore_aweme_id_set", CollectionsKt___CollectionsKt.toHashSet(LIZIZ()));
    }

    public static void LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore_feed_video_time_of_");
        sb.append(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restore_feed_video_scene_of_");
        sb2.append(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(StringBuilderCache.release(sb2));
        LIZIZ().remove(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringSet("restore_aweme_id_set", CollectionsKt___CollectionsKt.toHashSet(LIZIZ()));
        if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ()) {
            Lazy lazy = LIZIZ;
            ((ConcurrentHashSet) lazy.getValue()).remove(aid);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringSet("used_aweme_id_set", CollectionsKt___CollectionsKt.toHashSet((ConcurrentHashSet) lazy.getValue()));
        }
    }

    public static boolean LIZJ(String aid) {
        String scene;
        Intrinsics.checkNotNullParameter(aid, "aid");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore_feed_video_time_of_");
        sb.append(aid);
        long j = jCurrentTimeMillis - kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong(StringBuilderCache.release(sb), 0L);
        C967030bAA c967030bAA = FeedRestoreConfig.LIZ;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restore_feed_video_scene_of_");
        sb2.append(aid);
        String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString(StringBuilderCache.release(sb2), "");
        RestoreScene[] restoreSceneArrValues = RestoreScene.values();
        int length = restoreSceneArrValues.length;
        int i = 0;
        while (true) {
            scene = null;
            if (i >= length) {
                break;
            }
            RestoreScene restoreScene = restoreSceneArrValues[i];
            if (TextUtils.equals(restoreScene.getScene(), string)) {
                scene = restoreScene.getScene();
                break;
            }
            i++;
        }
        if (j > FeedRestoreConfig.LIZIZ(scene) * 60 * 1000) {
            return true;
        }
        return false;
    }

    public static void LJ(RestoreScene scene, String aid) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore_feed_video_time_of_");
        sb.append(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restore_feed_video_scene_of_");
        sb2.append(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(StringBuilderCache.release(sb2), scene.getScene());
        LIZIZ().add(aid);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringSet("restore_aweme_id_set", CollectionsKt___CollectionsKt.toHashSet(LIZIZ()));
    }
}
