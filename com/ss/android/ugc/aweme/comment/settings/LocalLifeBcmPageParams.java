package com.ss.android.ugc.aweme.comment.settings;

import X.C791402wH;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("local_life_bcm_config")
/* loaded from: classes12.dex */
public final class LocalLifeBcmPageParams {
    public static final List<String> LIZ;

    @Group(english = "default", isDefault = true, value = "default")
    public static final C791402wH LIZIZ;
    public static final Lazy LIZJ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow"});
        LIZ = listListOf;
        LIZIZ = new C791402wH(listListOf);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(154));
    }
}
