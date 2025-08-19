package com.ss.android.ugc.aweme.feed.data.processor;

import X.C1023310ccw;
import X.C1023350cd0;
import X.C1023360cd1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public interface IFTFeedProcessor {
    Pair<String, FTFeedRequestInsertAidPriority> LIZ();

    void LIZJ(C1023310ccw c1023310ccw);

    Object LJ(C1023310ccw c1023310ccw, Continuation<? super Pair<? extends List<C1023360cd1>, ? extends Function1<? super Aweme, Boolean>>> continuation);

    void LJFF(C1023310ccw c1023310ccw);

    Map<String, String> LJI(C1023350cd0 c1023350cd0);

    FTFeedProcessorEnum LJII();

    void LJIIIIZZ(C1023350cd0 c1023350cd0);
}
