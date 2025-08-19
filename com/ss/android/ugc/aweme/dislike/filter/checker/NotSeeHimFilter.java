package com.ss.android.ugc.aweme.dislike.filter.checker;

import X.C3136013j;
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
public final class NotSeeHimFilter extends ICommonFeedFilter<User> {
    public static final NotSeeHimFilter LIZJ = new NotSeeHimFilter();

    @Override // X.InterfaceC8391039m
    public final String name() {
        return "not_see_him";
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final boolean LIZJ() {
        Map<String, List<String>> map = C3136013j.LIZ;
        return !C3136013j.LIZIZ.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final User LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return aweme.getAuthor();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final String LJII(User user) {
        User user2 = user;
        Intrinsics.checkNotNullParameter(user2, "user");
        return user2.getUid();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.checker.ICommonFeedFilter
    public final Function1<User, Set<String>> LIZLLL(String filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        if (Intrinsics.areEqual(filterType, "uid")) {
            return (NotSeeHimFilter$getFilterAction$1) new Function1<User, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.dislike.filter.checker.NotSeeHimFilter$getFilterAction$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Set<? extends String> invoke(User user) {
                    User user2 = user;
                    Intrinsics.checkNotNullParameter(user2, "user");
                    String uid = user2.getUid();
                    if (uid == null) {
                        uid = "";
                    }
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
}
