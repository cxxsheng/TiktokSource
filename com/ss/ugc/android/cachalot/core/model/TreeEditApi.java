package com.ss.ugc.android.cachalot.core.model;

import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public interface TreeEditApi {
    FlatFeedModelToListHelper$makeNodeEditTransaction$1 LIZ(FeedStructModel feedStructModel);

    NodeEditTransaction LIZLLL(Function1<? super FeedStructModel, Boolean> function1);

    NodeEditTransaction LJ(String str);

    String findFpByDataId(String str);

    NodeEditTransaction locateByDataId(String str);

    NodeEditTransaction locateByFp(String str);
}
