package com.ss.android.ugc.aweme.dislike.filter.auto;

import X.C13WP;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManagerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoldHouseFeedFilter implements IFeedAutoFilter {
    public static GoldHouseFeedFilter LIZJ() {
        return new GoldHouseFeedFilter();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final String scene() {
        return "gold_house";
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final List<Aweme> LIZ() {
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) DataManagerV2.LIZJ());
        DataManagerV2.LIZIZ(mutableList);
        ArrayList arrayList = new ArrayList();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((C13WP) it.next()).LIZ;
            if (aweme != null) {
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final void LIZIZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        String str = DataManagerV2.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<? extends Aweme> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C13WP(it.next()));
        }
        DataManagerV2.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }
}
