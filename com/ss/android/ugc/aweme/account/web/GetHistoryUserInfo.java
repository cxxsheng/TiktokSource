package com.ss.android.ugc.aweme.account.web;

import Y.AComparatorS72S0000000_19;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes13.dex */
public final class GetHistoryUserInfo {
    public static List LIZ(int i) {
        LoginMethodManager.LIZ.getClass();
        Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.sortedWith(CollectionsKt___CollectionsKt.asSequence(LoginMethodManager.LIZ()), new AComparatorS72S0000000_19(25)), AFLambdaS377S0000000_19.get$arr$(267));
        if (i <= 0) {
            i = SequencesKt___SequencesKt.count(map);
        }
        SequencesKt___SequencesKt.take(map, i);
        return SequencesKt___SequencesKt.toList(map);
    }
}
