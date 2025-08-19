package com.ss.android.ugc.aweme.album.als.search.authority;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes9.dex */
public final class AlbumAuthorityDataCenter {
    public static final MutableSharedFlow<Boolean> LIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 6, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(62));

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (!((Keva) lazy.getValue()).contains("local_authority_granted")) {
            return AlbumSearchConfig.LIZ().LJIIIIZZ();
        }
        return ((Keva) lazy.getValue()).getBoolean("local_authority_granted", AlbumSearchConfig.LIZ().LJIIIIZZ());
    }
}
