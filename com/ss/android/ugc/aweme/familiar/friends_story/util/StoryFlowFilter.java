package com.ss.android.ugc.aweme.familiar.friends_story.util;

import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryFlowFilter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(262));

    public static List LIZ(List originList) {
        Intrinsics.checkNotNullParameter(originList, "originList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : originList) {
            FamiliarFeed familiarFeed = (FamiliarFeed) obj;
            Iterator it = ((List) LIZ.getValue()).iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (((IStoryHolderFactory) it.next()).LIZIZ(familiarFeed)) {
                    z = true;
                }
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
