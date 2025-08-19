package com.ss.android.ecom.pigeon.base.core;

import X.InterfaceC1100100ecn;
import X.InterfaceC376380EiX;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes19.dex */
public final class IMConversationTrimHandlerImpl implements InterfaceC376380EiX {
    public final IMProxyClient LIZ;
    public final InterfaceC1100100ecn LIZIZ;
    public final PigeonOptions LIZJ;
    public final Function0<PigeonSessionInfo> LIZLLL;
    public int LJ;
    public volatile Job LJFF;
    public final Object LJI;

    @Override // X.InterfaceC376380EiX
    public final void LIZ() {
        LIZLLL(30);
    }

    @Override // X.InterfaceC376380EiX
    public final void LIZJ() {
        LIZLLL(0L);
    }

    @Override // X.InterfaceC376380EiX
    public final void LIZIZ() {
        synchronized (this.LJI) {
            if (this.LJ == 2) {
                return;
            }
            Job job = this.LJFF;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    public final void LIZLLL(long j) {
        synchronized (this.LJI) {
            if (this.LJ == 0) {
                LJ(1);
                this.LJFF = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new IMConversationTrimHandlerImpl$launchTask$2(j, this, null), 3, null);
            }
        }
    }

    public final void LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executePhase ");
        sb.append(this.LJ);
        sb.append(" -> ");
        sb.append(i);
        PigeonLogger.ii("phase changed", StringBuilderCache.release(sb));
        this.LJ = i;
    }

    public IMConversationTrimHandlerImpl(InterfaceC1100100ecn depContext, PigeonOptions pigeonOptions, IMProxyClient proxyClient, Function0 sessionInfoGetter) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        this.LIZ = proxyClient;
        this.LIZIZ = depContext;
        this.LIZJ = pigeonOptions;
        this.LIZLLL = sessionInfoGetter;
        this.LJI = new Object();
    }
}
