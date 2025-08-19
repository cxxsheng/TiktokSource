package com.ss.android.ugc.aweme.dislike.filter.checker;

import X.C3137013k;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class UserBlockFilter extends ICommonFeedFilter<String> {
    public static final UserBlockFilter LIZJ = new UserBlockFilter();

    @Override // X.InterfaceC8391039m
    public final String name() {
        return "block";
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final boolean LIZJ() {
        Map<String, List<String>> map = C3137013k.LIZ;
        return !C3137013k.LIZIZ.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final String LJII(String str) {
        String uid = str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        return uid;
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final Function1<String, Set<String>> LIZLLL(String filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        if (Intrinsics.areEqual(filterType, "id")) {
            return (UserBlockFilter$getFilterAction$1) new Function1<String, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.UserBlockFilter$getFilterAction$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Set<? extends String> invoke(String str) {
                    String uid = str;
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(uid);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listListOf) {
                        if (!StringsKt__StringsKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt___CollectionsKt.toSet(arrayList);
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final List<String> LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, List<String>> map = C3137013k.LIZ;
        return C3137013k.LIZIZ.get(scene);
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final String LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null) {
            return author.getUid();
        }
        return null;
    }
}
