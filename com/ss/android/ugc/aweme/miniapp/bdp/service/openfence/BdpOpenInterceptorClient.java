package com.ss.android.ugc.aweme.miniapp.bdp.service.openfence;

import android.content.Context;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpOpenInterceptorClient {
    public static final BdpOpenInterceptorClient LIZ = new BdpOpenInterceptorClient();
    public static final List<BdpOpenInterceptor> LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        arrayList.add(new BdpDevelopInterceptor());
        arrayList.add(new BdpTrustInterceptor());
        arrayList.add(new BdpSpecificVersionInterceptor());
    }

    public static boolean LIZ(Context context, SchemaInfo schemaInfo, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener, Runnable interceptFallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(interceptFallback, "interceptFallback");
        return new BdpOpenInterceptorChain(LIZIZ, 0, context, schemaInfo, bdpStartUpParam, bdpAppStatusListener, interceptFallback).LIZJ(false);
    }
}
