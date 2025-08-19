package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C376760Ej9;
import X.C378330Elg;
import X.C378490Elw;
import X.C380900Epp;
import X.InterfaceC378950Emg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.imcontact.pack.IMUserPackService;
import com.ss.android.ugc.aweme.common.utils.RelationCoroutineTools;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class SocialContactMemoryCacheUpdater {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(123));

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memory_cache, ");
        sb.append(str);
        C378330Elg.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(C380900Epp provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        LIZ("observeDataChangeAndUpdateIMUserCache");
        for (InterfaceC378950Emg interfaceC378950Emg : IMUserPackService.LIZIZ()) {
            C376760Ej9 c376760Ej9LIZJ = C378490Elw.LIZIZ.LIZIZ().LIZJ(interfaceC378950Emg.LIZLLL());
            if (c376760Ej9LIZJ != null) {
                BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$1(c376760Ej9LIZJ, provider, interfaceC378950Emg, null), 3, null);
            } else {
                BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$2(interfaceC378950Emg, provider, null), 3, null);
            }
        }
        BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$2(provider, null), 3, null);
    }
}
