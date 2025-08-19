package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("cachalot_chunk_2_clear_before_bind")
/* loaded from: classes33.dex */
public final class SearchVideoChunkClearExp {
    public static final SearchVideoChunkClearExp LIZ = new SearchVideoChunkClearExp();

    @Group("生效")
    public static final int LIZIZ = 1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(653));

    public static final boolean isEnable() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
