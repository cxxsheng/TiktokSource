package com.ss.android.ugc.aweme.profile.tab2.collect_tab;

import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class FollowCollectFoldersDataCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(596));

    public static void LIZ(List list) {
        if (list == null) {
            return;
        }
        Lazy lazy = LIZ;
        ((Set) lazy.getValue()).clear();
        ((Set) lazy.getValue()).addAll(list);
    }
}
