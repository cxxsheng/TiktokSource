package com.ss.android.ugc.aweme.search.model;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_run_info_cache")
/* loaded from: classes.dex */
public final class SearchRunInfoCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchRunInfoCache$expValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.model.SearchRunInfoCache$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = SearchRunInfoCache.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "search_run_info_cache", "com/ss/android/ugc/aweme/search/model/SearchRunInfoCache", "ExpGroup2"));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchRunInfoCache$enableParam$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.model.SearchRunInfoCache$enableParam$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (SearchRunInfoCache.LIZJ() != 1 && SearchRunInfoCache.LIZJ() != 3) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SearchRunInfoCache$enableService$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.model.SearchRunInfoCache$enableService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (SearchRunInfoCache.LIZJ() != 2 && SearchRunInfoCache.LIZJ() != 3) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
