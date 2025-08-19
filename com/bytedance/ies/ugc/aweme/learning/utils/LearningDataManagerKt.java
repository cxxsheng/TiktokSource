package com.bytedance.ies.ugc.aweme.learning.utils;

import X.C1972707hK;
import X.C414000G5b;
import Y.ACallableS0S2102000_9;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class LearningDataManagerKt {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static final void LIZIZ(C414000G5b c414000G5b) {
        Integer numValueOf;
        if (c414000G5b != null) {
            numValueOf = Integer.valueOf(c414000G5b.LJFF());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            Aweme awemeLIZIZ = c414000G5b.LIZIZ();
            if (awemeLIZIZ != null) {
                awemeLIZIZ.learningCardType = 2;
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            Aweme awemeLIZIZ2 = c414000G5b.LIZIZ();
            if (awemeLIZIZ2 == null) {
                return;
            }
            awemeLIZIZ2.learningCardType = 1;
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            Aweme awemeLIZIZ3 = c414000G5b.LIZIZ();
            if (awemeLIZIZ3 == null) {
                return;
            }
            awemeLIZIZ3.learningCardType = 0;
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            Aweme awemeLIZIZ4 = c414000G5b.LIZIZ();
            if (awemeLIZIZ4 == null) {
                return;
            }
            awemeLIZIZ4.learningCardType = 3;
            return;
        }
        throw new RuntimeException("unknown learning card type");
    }

    public static final List<Aweme> LIZ(final FeedLearningResponse feedLearningResponse, final int i) {
        String aid;
        String imprId;
        Intrinsics.checkNotNullParameter(feedLearningResponse, "<this>");
        int i2 = 0;
        if (feedLearningResponse.getRequestId().length() == 0) {
            LogPbBean logPB = feedLearningResponse.getLogPB();
            if (logPB == null || (imprId = logPB.getImprId()) == null) {
                imprId = "";
            }
            feedLearningResponse.c = imprId;
        }
        List<C414000G5b> listLJJLJ = feedLearningResponse.LJJLJ();
        String requestId = feedLearningResponse.getRequestId();
        Function2<Integer, Aweme, Aweme> function2 = new Function2<Integer, Aweme, Aweme>() { // from class: com.bytedance.ies.ugc.aweme.learning.utils.LearningDataManagerKt$catchAndFilter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Aweme invoke(Integer num, Aweme aweme) {
                int iIntValue = num.intValue();
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                aweme2.setRequestId(feedLearningResponse.getRequestId());
                if (!StringsKt__StringsKt.isBlank(feedLearningResponse.getRequestId())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme2.getAid());
                    sb.append(i);
                    RequestIdService.LJ().LIZJ(iIntValue, StringBuilderCache.release(sb), feedLearningResponse.getRequestId());
                }
                return AwemeService.LJIJI().LLIIIZ(aweme2);
            }
        };
        ArrayList arrayList = new ArrayList();
        if (listLJJLJ != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : listLJJLJ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme awemeLIZIZ = ((C414000G5b) obj).LIZIZ();
                if (awemeLIZIZ != null && (aid = awemeLIZIZ.getAid()) != null) {
                    Set<String> set = LIZ;
                    if (set.contains(aid)) {
                        linkedHashSet.add(aid);
                    } else {
                        Object objInvoke = function2.invoke(Integer.valueOf(i2), awemeLIZIZ);
                        if (objInvoke != null) {
                            arrayList.add(objInvoke);
                            set.add(aid);
                        }
                    }
                }
                i2 = i3;
            }
            Task.callInBackground(new ACallableS0S2102000_9(listLJJLJ.size(), "homepage_learn", requestId, linkedHashSet, 1));
        }
        C1972707hK.LIZ.LJII(feedLearningResponse.getLogPB(), feedLearningResponse.getRequestId());
        return arrayList;
    }
}
