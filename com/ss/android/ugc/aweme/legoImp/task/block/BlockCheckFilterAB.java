package com.ss.android.ugc.aweme.legoImp.task.block;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("block_check_filter_opt")
/* loaded from: classes.dex */
public final class BlockCheckFilterAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BlockCheckFilterAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckFilterAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BlockCheckFilterAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("block_check_filter_opt", "com/ss/android/ugc/aweme/legoImp/task/block/BlockCheckFilterAB", "default", false));
        }
    });
}
