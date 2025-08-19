package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net;

import X.C2326408xH;
import X.C2326508xI;
import X.C2326608xJ;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface WechatWorkApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<WechatWorkApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(507));
    }

    @POST("im/service/guest_e_wechat_panel")
    Object getGuestWechatPanel(@Body C2326608xJ c2326608xJ, Continuation<? super GetGuestEWechatPanelResponse> continuation);

    @POST("im/service/master_e_wechat_panel")
    Object getMasterWechatPanel(@Body C2326508xI c2326508xI, Continuation<? super GetMasterEWechatPanelResponse> continuation);

    @POST("im/service/send_e_wechat_card_msg")
    Object sendWechatCard(@Body C2326408xH c2326408xH, Continuation<? super BaseResponse> continuation);
}
