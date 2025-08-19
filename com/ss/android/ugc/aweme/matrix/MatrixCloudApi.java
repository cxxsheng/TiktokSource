package com.ss.android.ugc.aweme.matrix;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class MatrixCloudApi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(320));

    public interface Api {
        @GET("/faas/services/ttxp8i/invoke/getMatrixSo/")
        Observable<MatrixSoInfo> getMatrixSoInfo(@Query("buildAbi") String str);
    }
}
