package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C408050FsW;
import X.C551810Ldo;
import X.C551820Ldp;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleDetailResponseParams;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleSetResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes6.dex */
public interface ChatThemeNetApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("aweme/v1/im/bubble/detail_list")
    Observable<ChatBubbleDetailResponseParams> fetchBubbleDetailInfo(@Query("bubble_id") String str, @Query("need_user_current_bubble") boolean z);

    @GET("aweme/v1/im_communication/chat_theme/get/")
    Observable<ChatThemeResponse> fetchTheme(@Query("theme_key") String str);

    @GET("aweme/v1/im_communication/chat_theme/list/")
    Observable<ChatThemeListResponse> fetchThemeList(@Query("conversation_id") String str, @Query("conversation_is_b2c") int i);

    @POST("aweme/v1/im_communication/chat_theme/set/")
    Observable<ChatThemeResponse> postThemeConfig(@Body C551810Ldo c551810Ldo);

    @POST("aweme/v1/im_communication/chat_theme/report/")
    Observable<BaseResponse> reportChatThemeInfo(@Body C551820Ldp c551820Ldp);

    @POST("aweme/v1/im/bubble/set")
    Observable<ChatBubbleSetResponse> setUserBubble(@Body C408050FsW c408050FsW);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<String> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(196));
        public static final Lazy<ChatThemeNetApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(228));

        public static ChatThemeNetApi LIZ() {
            ChatThemeNetApi value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
