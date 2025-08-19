package com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public interface EnterpriseMarketingToolsAuthorityApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<EnterpriseMarketingToolsAuthorityApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(BalanceExecutionNormalLow.ID));
    }

    @GET("/aweme/v1/saiyan/menu/detail/")
    Observable<EnterpriseMarketingToolsAuthorityResponse> getEnterpriseMarketingToolsUrl(@Query(Constants.APP_ID) long j, @Query("menu_key") String str, @Query(Scene.SCENE_SERVICE) String str2);
}
