package com.ss.android.ugc.aweme.ml.video.channel.repository.params;

import X.C0MF4;
import X.C1007530cDU;
import X.C1013680cNP;
import X.C1021060cZJ;
import X.C1B0L;
import X.C1B0M;
import X.C1B45;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DeduplicationOptSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class OutFlowParams extends C1B45 {
    public final Function0<Integer> LJIIJJI;
    public final String LJIIL;
    public final Lazy LJIILIIL;

    public OutFlowParams() {
        this(0);
    }

    @Override // X.C1B45
    public final String LIZLLL() {
        return this.LJIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v53, types: [T, kotlin.Unit] */
    @Override // X.C1B45
    public final Map<String, String> LIZ() {
        CharSequence charSequence;
        String strJoinToString$default;
        LinkedList linkedList;
        Map linkedHashMap;
        C1021060cZJ c1021060cZJ;
        String str;
        Map mapMapOf;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Set<String> set = C1B0L.LIZ;
        int i = 0;
        if (!((Boolean) DeduplicationOptSetting.LIZ.getValue()).booleanValue()) {
            charSequence = null;
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(C1B0L.LJ.LIZIZ), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            Keva keva = C1B0L.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append("_outflow_show_ids");
            Intrinsics.checkNotNullExpressionValue(keva.getStringSet(StringBuilderCache.release(sb), SetsKt__SetsKt.emptySet()), "<get-cacheIds>(...)");
            if ((!r2.isEmpty()) && C1B0L.LJI.compareAndSet(false, true)) {
                C1B0M<String> c1b0m = C1B0L.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(AccountProxyService.userService().getCurUserId());
                sb2.append("_outflow_show_ids");
                Set<String> stringSet = keva.getStringSet(StringBuilderCache.release(sb2), SetsKt__SetsKt.emptySet());
                Intrinsics.checkNotNullExpressionValue(stringSet, "<get-cacheIds>(...)");
                List list = CollectionsKt___CollectionsKt.toMutableList((Collection) stringSet);
                c1b0m.getClass();
                Intrinsics.checkNotNullParameter(list, "list");
                for (Object obj : CollectionsKt___CollectionsKt.reversed(list)) {
                    if (!((LinkedList) c1b0m.LIZIZ).contains(obj)) {
                        if (((LinkedList) c1b0m.LIZIZ).size() == c1b0m.LIZ) {
                            ((LinkedList) c1b0m.LIZIZ).remove();
                        }
                        Queue<String> queue = c1b0m.LIZIZ;
                        if ((queue instanceof LinkedList) && (linkedList = (LinkedList) queue) != null) {
                            linkedList.addFirst(obj);
                        }
                    }
                }
            }
            charSequence = null;
            i = 0;
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(C1B0L.LJ.LIZIZ), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        linkedHashMap2.put("outflow_show_ids", strJoinToString$default);
        String string = "";
        if (MLChannelNewArchExp.LIZ()) {
            Lazy lazy = CacheRepository.LIZ;
            BaseCacheRepository baseCacheRepositoryLIZ = CacheRepository.LIZ();
            if (!baseCacheRepositoryLIZ.LJIIJJI && !BaseCacheRepository.LJIIIIZZ()) {
                baseCacheRepositoryLIZ.LJIIJJI = true;
                string = BaseCacheRepository.LJ().getString("last_response_ids", "");
                Intrinsics.checkNotNull(string);
                baseCacheRepositoryLIZ.LJII = string;
            }
            Intrinsics.checkNotNull(string);
        } else {
            MLVideoChannelCacheManager mLVideoChannelCacheManager = MLVideoChannelCacheManager.LIZ;
            if (!MLVideoChannelCacheManager.LJIILIIL) {
                mLVideoChannelCacheManager.getClass();
                if (!MLVideoChannelCacheManager.LJ()) {
                    MLVideoChannelCacheManager.LJIILIIL = true;
                    string = MLVideoChannelCacheManager.LIZIZ().getString("last_response_ids", "");
                    Intrinsics.checkNotNull(string);
                    MLVideoChannelCacheManager.LIZLLL = string;
                }
            } else {
                mLVideoChannelCacheManager.getClass();
            }
            Intrinsics.checkNotNull(string);
        }
        if (string.length() > 0) {
            linkedHashMap2.put("preload_aweme_ids", string);
        }
        linkedHashMap2.put("aweme_playinfos", RecommendByPlayProgressStrategy.LIZ());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        List listLIZ = C0MF4.LIZ();
        if (!listLIZ.isEmpty()) {
            linkedHashMap2.put("repeat_gids", CollectionsKt___CollectionsKt.joinToString$default(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, charSequence, charSequence, i, charSequence, charSequence, 62, charSequence));
        }
        Keva keva2 = RealTimeBannerUtils.LIZ;
        PullType pullType = this.LJFF;
        int i2 = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        if (((Boolean) RealTimeBannerUtils.LJI(pullType, i2).getFirst()).booleanValue()) {
            Pair[] pairArr = new Pair[1];
            pairArr[i] = TuplesKt.to("banner_show_ids", CollectionsKt___CollectionsKt.joinToString$default(RealTimeBannerUtils.LJ().keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, i, null, null, 62, null));
            linkedHashMap = MapsKt__MapsKt.mutableMapOf(pairArr);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap2.putAll(linkedHashMap);
        String strLIZIZ = C1013680cNP.LIZIZ(true);
        if (strLIZIZ != null) {
            linkedHashMap2.put("medium_video_ug_feature", strLIZIZ);
        }
        PullType pullType2 = this.LJFF;
        Intrinsics.checkNotNullParameter(pullType2, "pullType");
        if ((pullType2 == PullType.FIRST_REQUEST || pullType2 == PullType.REFRESH) && (c1021060cZJ = C1007530cDU.LIZ) != null && (str = c1021060cZJ.LIZJ) != null && (!StringsKt__StringsKt.isBlank(str))) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("red_point_placer_item_info", str));
        } else {
            mapMapOf = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap2.putAll(mapMapOf);
        return linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0274  */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, kotlin.Unit] */
    @Override // X.C1B45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZJ() {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams.LIZJ():java.util.Map");
    }

    public /* synthetic */ OutFlowParams(int i) {
        this(AFLambdaS323S0000000_25.get$arr$(373));
    }

    public OutFlowParams(Function0<Integer> bigCount) {
        Intrinsics.checkNotNullParameter(bigCount, "bigCount");
        this.LJIIJJI = bigCount;
        this.LJIIL = "0";
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(428));
    }
}
