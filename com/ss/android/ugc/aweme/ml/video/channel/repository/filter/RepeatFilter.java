package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import X.C1B47;
import X.C2131408Gn;
import X.C21331418Td;
import X.C552300Leb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class RepeatFilter implements IDataFilter {
    public static final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();
    public static volatile RepeatFilter LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(723));

    public static RepeatFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (RepeatFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new RepeatFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION});
    }

    public final void LJ(Aweme aweme) {
        String requestId;
        if (!((Boolean) this.LIZ.getValue()).booleanValue() || (requestId = aweme.getRequestId()) == null || requestId.length() == 0) {
            ConcurrentHashMap<String, Long> concurrentHashMap = LIZIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            concurrentHashMap.put(aid, Long.valueOf(C552300Leb.LIZIZ(aweme)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean LIZ(Aweme source) {
        boolean z;
        Pair pair;
        long jLongValue;
        long jLongValue2;
        String smallCardMockAwemeString;
        String bigCardMockAwemeString;
        Intrinsics.checkNotNullParameter(source, "source");
        IMLChannelDebugService mLChannelDebugService = LocalTest.get().getMLChannelDebugService();
        boolean z2 = true;
        if (mLChannelDebugService != null && mLChannelDebugService.isMockAweme()) {
            z = true;
        } else {
            z = false;
        }
        NoFilterReason noFilterReason = null;
        if (z) {
            IMLChannelDebugService mLChannelDebugService2 = LocalTest.get().getMLChannelDebugService();
            String str = "";
            if (mLChannelDebugService2 == null || (smallCardMockAwemeString = mLChannelDebugService2.getSmallCardMockAwemeString()) == null) {
                smallCardMockAwemeString = "";
            }
            IMLChannelDebugService mLChannelDebugService3 = LocalTest.get().getMLChannelDebugService();
            if (mLChannelDebugService3 == null || (bigCardMockAwemeString = mLChannelDebugService3.getBigCardMockAwemeString()) == null) {
                bigCardMockAwemeString = "";
            }
            String aid = source.getAid();
            if (aid != null) {
                str = aid;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) smallCardMockAwemeString, (CharSequence) str, false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) bigCardMockAwemeString, (CharSequence) str, false, 2, (Object) null)) {
                LIZLLL(source, NoFilterReason.MOCK_INSERT);
                return false;
            }
        }
        IMLChannelDebugService mLChannelDebugService4 = LocalTest.get().getMLChannelDebugService();
        if (mLChannelDebugService4 != null && mLChannelDebugService4.isMissFilter()) {
            LIZLLL(source, NoFilterReason.DEBUG_FILTER_OFF);
            return false;
        }
        if (MLChannelFirstBannerUtils.LJIIJ(source)) {
            LIZLLL(source, NoFilterReason.BANNER);
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZIZ;
        Set<String> setKeySet = concurrentHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        if (CollectionsKt___CollectionsKt.contains(setKeySet, source.getAid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DataFilterManager: repeat filter , ");
            sb.append(source.getAid());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            C1B47.LIZ(4, null, source.getAid());
            if (MLChannelRepeatFilterStrategy.LIZ() == 1) {
                pair = new Pair(Boolean.TRUE, null);
            } else if (MLChannelRepeatFilterStrategy.LIZ() == 2) {
                if (MLChannelRepeatFilterTTL.LIZ() > 0) {
                    long jLIZIZ = C552300Leb.LIZIZ(source);
                    Long l = concurrentHashMap.get(source.getAid());
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLIZIZ - jLongValue >= MLChannelRepeatFilterTTL.LIZ()) {
                        z2 = false;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (!z2) {
                    noFilterReason = NoFilterReason.OUT_TTL;
                }
                pair = new Pair(boolValueOf, noFilterReason);
            } else {
                pair = new Pair(Boolean.FALSE, NoFilterReason.DEFAULT);
            }
            int iLIZ = MLChannelRepeatFilterStrategy.LIZ();
            int iLIZ2 = MLChannelRepeatFilterTTL.LIZ();
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            Long l2 = concurrentHashMap.get(source.getAid());
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            C2131408Gn.LIZ(source, iLIZ, iLIZ2, zBooleanValue, jLongValue2, C552300Leb.LIZIZ(source), (NoFilterReason) pair.getSecond());
            LJ(source);
            return ((Boolean) pair.getFirst()).booleanValue();
        }
        LJ(source);
        return false;
    }

    public final void LIZLLL(Aweme aweme, NoFilterReason noFilterReason) {
        long jLongValue;
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZIZ;
        Set<String> setKeySet = concurrentHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        if (CollectionsKt___CollectionsKt.contains(setKeySet, aweme.getAid())) {
            int iLIZ = MLChannelRepeatFilterStrategy.LIZ();
            int iLIZ2 = MLChannelRepeatFilterTTL.LIZ();
            Long l = concurrentHashMap.get(aweme.getAid());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C2131408Gn.LIZ(aweme, iLIZ, iLIZ2, false, jLongValue, C552300Leb.LIZIZ(aweme), noFilterReason);
        }
        LJ(aweme);
    }
}
