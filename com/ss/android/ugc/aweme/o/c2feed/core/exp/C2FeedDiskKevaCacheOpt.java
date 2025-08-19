package com.ss.android.ugc.aweme.o.c2feed.core.exp;

import X.C360301Li;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("c2_feed_disk_cache_by_keva")
/* loaded from: classes.dex */
public final class C2FeedDiskKevaCacheOpt {

    @Group(isDefault = true, value = "无优化")
    public static final C360301Li LIZ = new C360301Li(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_square", "homepage_search_home"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((C2FeedDiskKevaCacheOpt$value$2) new Function0<C360301Li>() { // from class: com.ss.android.ugc.aweme.o.c2feed.core.exp.C2FeedDiskKevaCacheOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C360301Li invoke() {
            ABManager aBManager = ABManager.getInstance();
            C360301Li c360301Li = C2FeedDiskKevaCacheOpt.LIZ;
            C360301Li c360301Li2 = (C360301Li) aBManager.getValueSafely(true, "c2_feed_disk_cache_by_keva", 31744, C360301Li.class, c360301Li);
            if (c360301Li2 != null) {
                return c360301Li2;
            }
            return c360301Li;
        }
    });
}
