package com.ss.android.ugc.aweme.miniapp.bdp.service.openfence;

import android.content.Context;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpOpenInterceptorChain implements BdpOpenInterceptor.InterceptorChain {
    public final List<BdpOpenInterceptor> LIZ;
    public final int LIZIZ;
    public final Context LIZJ;
    public final SchemaInfo LIZLLL;
    public final BdpStartUpParam LJ;
    public final BdpAppStatusListener LJFF;
    public final Runnable LJI;

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain
    public final BdpStartUpParam LIZ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain
    public final BdpAppStatusListener LIZIZ() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain
    public final Context getContext() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor.InterceptorChain
    public final boolean LIZJ(boolean z) {
        if (this.LIZIZ >= this.LIZ.size()) {
            if (z) {
                this.LJI.run();
                return false;
            }
            return false;
        }
        BdpOpenInterceptor bdpOpenInterceptor = this.LIZ.get(this.LIZIZ);
        BdpOpenInterceptorChain bdpOpenInterceptorChain = new BdpOpenInterceptorChain(this.LIZ, this.LIZIZ + 1, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
        if (bdpOpenInterceptor.LIZ(bdpOpenInterceptorChain)) {
            return true;
        }
        return bdpOpenInterceptorChain.LIZJ(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BdpOpenInterceptorChain(List<? extends BdpOpenInterceptor> interceptorLists, int i, Context context, SchemaInfo schemaInfo, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener, Runnable interceptFallback) {
        Intrinsics.checkNotNullParameter(interceptorLists, "interceptorLists");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(interceptFallback, "interceptFallback");
        this.LIZ = interceptorLists;
        this.LIZIZ = i;
        this.LIZJ = context;
        this.LIZLLL = schemaInfo;
        this.LJ = bdpStartUpParam;
        this.LJFF = bdpAppStatusListener;
        this.LJI = interceptFallback;
    }
}
