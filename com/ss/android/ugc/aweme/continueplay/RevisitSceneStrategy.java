package com.ss.android.ugc.aweme.continueplay;

import X.C1681630tkk;
import X.C1693320u3b;
import X.C526070KdO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RevisitSceneStrategy {
    public static final RevisitSceneStrategy LIZ = new RevisitSceneStrategy();
    public static final Map<String, HashSet<String>> LIZIZ = new LinkedHashMap();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Set<String> LIZLLL = new LinkedHashSet();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(120));

    public static Long LIZ(Aweme aweme, String str) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            if (Intrinsics.areEqual(str, "media_history") || Intrinsics.areEqual(str, "personal_center")) {
                Object value = LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Aweme awemeById = ((IAwemeService) value).getAwemeById(aid);
                if (awemeById != null) {
                    aweme = awemeById;
                }
            }
            ContinuePlayCacheHelper.LIZIZ(aweme);
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct != null) {
                return Long.valueOf(playProgressStruct.playProgress);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    public static void LIZJ(Aweme aweme, String str) {
        String aid;
        String strLJI;
        C526070KdO c526070KdO;
        if (str != null && aweme != null && (aid = aweme.getAid()) != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
                Object hashSet = linkedHashMap.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    linkedHashMap.put(str, hashSet);
                }
                callResult.value = Boolean.valueOf(((HashSet) hashSet).add(aid));
            }
            callScope.getCallResult();
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct != null && playProgressStruct.playProgress > 0) {
                Lazy lazy = ContinuePlayCacheHelper.LIZ;
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                if (ContinuePlayCacheHelper.LJFF(aid2)) {
                    ContinuePlayCacheHelper.LJ();
                    String aid3 = aweme.getAid();
                    if (aid3 != null && (c526070KdO = ContinuePlayCacheHelper.LIZJ().get((strLJI = ContinuePlayCacheHelper.LJI(aid3)))) != null) {
                        ContinuePlayCacheHelper.LJIIJ(strLJI, c526070KdO);
                    }
                }
            }
        }
    }

    public static long LIZIZ(Aweme aweme, String str) {
        String aid;
        long jLongValue;
        long jIntValue;
        long j = -1;
        if (str == null) {
            return -1L;
        }
        if (aweme != null && (aid = aweme.getAid()) != null) {
            HashSet hashSet = (HashSet) ((LinkedHashMap) LIZIZ).get(str);
            if (hashSet != null && hashSet.contains(aid)) {
                return -1L;
            }
            C1681630tkk c1681630tkkLIZ = C1693320u3b.LIZ.LIZ(str);
            if (c1681630tkkLIZ.LIZ(aweme) && aweme.getAwemeType() != 68 && !aweme.isStory() && aweme.getAwemeType() != 163) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
                    return -1L;
                }
                Long lLIZ = LIZ(aweme, str);
                j = 0;
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                Integer num = aweme.duration;
                if (num != null) {
                    jIntValue = num.intValue();
                } else {
                    jIntValue = 0;
                }
                if (c1681630tkkLIZ.LIZLLL(jIntValue, jLongValue)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("复访续播, time: ");
                    sb.append(jLongValue);
                    sb.append(", ");
                    sb.append(aweme.playProgress);
                    ALog.i("ContinuePlayHelper", StringBuilderCache.release(sb));
                    LIZJ.add(aid);
                    return jLongValue;
                }
            }
        }
        return j;
    }

    public static void LIZLLL(Aweme aweme, long j, String str) {
        String aid;
        Aweme awemeById;
        int iHashCode;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            if (str == null || ((iHashCode = str.hashCode()) == -468527303 ? !str.equals("media_history") : iHashCode == -278062284 ? !str.equals("personal_center") : !(iHashCode == 998835423 && str.equals("general_search")))) {
                awemeById = aweme;
            } else {
                Lazy lazy = LJ;
                Object value = lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                awemeById = ((IAwemeService) value).getAwemeById(aid);
                if (awemeById == null) {
                    Object value2 = lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((IAwemeService) value2).LLIIIZ(aweme);
                    awemeById = aweme;
                }
            }
            if (awemeById.playProgress == null) {
                awemeById.playProgress = new PlayProgressStruct(0L, Long.valueOf(System.currentTimeMillis() / 1000), "", 0);
            }
            PlayProgressStruct playProgressStruct = awemeById.playProgress;
            if (playProgressStruct != null) {
                playProgressStruct.playProgress = j;
            }
            Lazy lazy2 = ContinuePlayCacheHelper.LIZ;
            ContinuePlayCacheHelper.LJIIIZ(j, aweme, false);
        }
    }
}
