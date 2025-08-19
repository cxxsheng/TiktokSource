package com.ss.android.ugc.aweme.mix.api;

import X.C08E1;
import X.C382410EsG;
import com.bytedance.retrofit2.http.GET;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface CompilationCreationTipApi {
    public static final C382410EsG LIZ = C382410EsG.LIZ;

    @GET("/aweme/v1/mix/create/recommend/tips/")
    Object getCreationTip(Continuation<? super C08E1> continuation);
}
