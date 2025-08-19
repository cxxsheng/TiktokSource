package com.ss.android.ugc.aweme.im.service.wcdb;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_wcdb_so_preload_expr")
/* loaded from: classes.dex */
public final class ABEnablePreloadWCDBSo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABEnablePreloadWCDBSo$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.service.wcdb.ABEnablePreloadWCDBSo$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ABEnablePreloadWCDBSo.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "im_wcdb_so_preload_expr", "com/ss/android/ugc/aweme/im/service/wcdb/ABEnablePreloadWCDBSo", "default"));
        }
    });
}
