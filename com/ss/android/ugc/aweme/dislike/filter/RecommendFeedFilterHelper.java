package com.ss.android.ugc.aweme.dislike.filter;

import X.C03AP;
import X.InterfaceC8391039m;
import Y.AConsumerS89S0100000_1;
import com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter;
import com.ss.android.ugc.aweme.dislike.filter.checker.FeedDislikeFilter;
import com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter;
import com.ss.android.ugc.aweme.dislike.filter.checker.NotSeeHimFilter;
import com.ss.android.ugc.aweme.dislike.filter.checker.UserBlockFilter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFeedFilterHelper {
    public static final RecommendFeedFilterHelper LIZ = new RecommendFeedFilterHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(192));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(191));
    public static final List<ICommonFeedFilter<? extends Serializable>> LIZLLL;

    public final void LIZIZ() {
        Iterator<T> it = LIZLLL.iterator();
        while (it.hasNext()) {
            ((ConcurrentHashSet) ((ICommonFeedFilter) it.next()).LIZ.getValue()).clear();
        }
    }

    static {
        List<ICommonFeedFilter<? extends Serializable>> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ICommonFeedFilter[]{FeedDislikeFilter.LIZJ, UserBlockFilter.LIZJ, NotSeeHimFilter.LIZJ});
        LIZLLL = listListOf;
        Iterator<T> it = listListOf.iterator();
        while (it.hasNext()) {
            ((Observable) ((ICommonFeedFilter) it.next()).LIZIZ.getValue()).observeOn(Schedulers.io()).subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(151), 8));
        }
    }

    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedDislikeFilter.LIZJ.LJI(aweme);
    }

    public final void LIZ(C03AP listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ConcurrentHashSet) LIZIZ.getValue()).add(listener);
    }

    public final void LJI(C03AP listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ConcurrentHashSet) LIZIZ.getValue()).remove(listener);
    }

    public static void LIZLLL(InterfaceC8391039m interfaceC8391039m) {
        Iterator it = ((ConcurrentHashSet) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((C03AP) it.next()).LJJJLIIL(interfaceC8391039m);
        }
        Set<IFeedAutoFilter> set = (Set) LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(set, "<get-feedNeedFilters>(...)");
        for (IFeedAutoFilter iFeedAutoFilter : set) {
            String strScene = iFeedAutoFilter.scene();
            if (interfaceC8391039m.LIZ(strScene)) {
                List<Aweme> listLIZ = iFeedAutoFilter.LIZ();
                ArrayList arrayList = new ArrayList();
                if (listLIZ != null) {
                    for (Aweme aweme : listLIZ) {
                        if (interfaceC8391039m.LIZIZ(aweme, strScene)) {
                            arrayList.add(aweme);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    iFeedAutoFilter.LIZIZ(arrayList);
                }
            }
        }
    }

    public final void LJFF(Aweme aweme, String dimension) {
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJ(aweme);
    }

    public final boolean LIZJ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Iterator<T> it = LIZLLL.iterator();
        while (it.hasNext()) {
            ICommonFeedFilter iCommonFeedFilter = (ICommonFeedFilter) it.next();
            if (!iCommonFeedFilter.LIZ(scene)) {
                return false;
            }
            if (iCommonFeedFilter.LIZIZ(aweme, scene)) {
                return true;
            }
        }
        return false;
    }
}
