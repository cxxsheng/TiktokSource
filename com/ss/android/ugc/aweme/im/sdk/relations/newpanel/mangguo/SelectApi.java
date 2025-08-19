package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C408180Fsj;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public interface SelectApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SelectApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(664));
    }

    @POST("/aweme/v1/im/growth/select/panel/click/")
    Observable<BaseResponse> selectPanelClick(@Body C408180Fsj c408180Fsj);
}
