package com.ss.android.ugc.aweme.im.streak.p029switch;

import X.C1749900vWr;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public interface ConsecutiveChatSwitchApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ConsecutiveChatSwitchApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(729));
    }

    @POST("/aweme/v1/im/growth/consecutive_switch/set/")
    Observable<BaseResponse> setConsecutiveChatSwitch(@Body C1749900vWr c1749900vWr);
}
