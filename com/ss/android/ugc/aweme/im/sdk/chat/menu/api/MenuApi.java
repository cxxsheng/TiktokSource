package com.ss.android.ugc.aweme.im.sdk.chat.menu.api;

import X.C1726410uuy;
import X.C1726510uv8;
import X.C319440CXj;
import X.C778030UXe;
import bolts.Task;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface MenuApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<MenuApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(615));
    }

    @GET("im/platform/menu/get/")
    ListenableFuture<C1726410uuy> getMenuList();

    @GET("im/platform/menu/click/")
    Task<C778030UXe> pushMenuClick(@Query("menu_id") String str, @Query("to_sec_uid") String str2);

    @POST("im/platform/menu/save/")
    ListenableFuture<C1726510uv8> pushMenuList(@Body C319440CXj c319440CXj);

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.menu.api.MenuApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = MenuApi.LIZ;
        }

        public static MenuApi getAPI() {
            MenuApi.LIZ.getClass();
            MenuApi value = Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
