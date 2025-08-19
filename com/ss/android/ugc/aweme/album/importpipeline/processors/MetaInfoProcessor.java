package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1879660yu9;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C1880570yvc;
import X.C756160Ted;
import X.InterfaceC1880350yvG;
import X.InterfaceC376400EiZ;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskInstrumentation;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class MetaInfoProcessor extends SyncProcessor<C1879630yu6> {
    public static final Lazy<CoroutineContext> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(164));
    public final RenamedLruCache<Uri, C756160Ted> LJ;
    public final String LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.MetaInfoProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor
    public final TaskInstrumentation LIZIZ() {
        return (TaskInstrumentation) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(C1880290yvA c1880290yvA) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaInfoProcessor(CoroutineScope scope, RenamedLruCache<Uri, C756160Ted> memoryCache) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(memoryCache, "memoryCache");
        this.LJ = memoryCache;
        this.LJFF = "MetaInfoTask";
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 284));
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Object LIZLLL(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, InterfaceC376400EiZ<C1879630yu6> interfaceC376400EiZ, Continuation<? super C1879630yu6> continuation) {
        C1880570yvc c1880570yvc = c1880290yvA.LIZ;
        C756160Ted c756160Ted = this.LJ.get(c1880570yvc.LIZ);
        if (c756160Ted != null) {
            C1879660yu9.LIZ("MetaInfoTask", "hit cache, skip");
            C1879630yu6 c1879630yu62 = (C1879630yu6) c1880290yvA.LIZLLL;
            if (c1879630yu62 == null) {
                c1879630yu62 = new C1879630yu6(c1880570yvc, c756160Ted, 2040);
            }
            c1879630yu62.LIZIZ = c756160Ted;
            c1880290yvA.LIZLLL = c1879630yu62;
            InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
            if (interfaceC1880350yvG != null) {
                interfaceC1880350yvG.LIZIZ(c1880220yv3, this.LJFF);
            }
            return c1879630yu62;
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MetaInfoProcessor$doSyncAfter$2(this, c1880290yvA, c1880220yv3, c1880570yvc, null), continuation);
    }
}
