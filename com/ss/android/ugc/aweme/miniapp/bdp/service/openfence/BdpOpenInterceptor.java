package com.ss.android.ugc.aweme.miniapp.bdp.service.openfence;

import android.content.Context;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;

/* loaded from: classes30.dex */
public interface BdpOpenInterceptor {

    public interface InterceptorChain {
        BdpStartUpParam LIZ();

        BdpAppStatusListener LIZIZ();

        boolean LIZJ(boolean z);

        Context getContext();
    }

    boolean LIZ(BdpOpenInterceptorChain bdpOpenInterceptorChain);
}
