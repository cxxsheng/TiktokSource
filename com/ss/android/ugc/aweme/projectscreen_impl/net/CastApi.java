package com.ss.android.ugc.aweme.projectscreen_impl.net;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CastApi {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    /* loaded from: classes36.dex */
    public interface Api {
        @GET("/aweme/v1/cast/screen/black/infos/")
        Observable<String> getCastEnable(@Query("ids") String str);

        @GET("/aweme/v1/long/video/screencast/uisetting")
        Observable<String> getLongVideoCastUiConfig(@Query("album_id") String str, @Query("episode_id") String str2, @Query("episode_aweme_id") String str3, @Query("album_type") int i, @Query("album_label") int i2);

        @GET("/aweme/v1/cast/screen/infos/")
        Observable<String> getVideoInfoList(@Query("vids") String str, @Query("item_ids") String str2, @Query("lvideo_item_map") String str3);
    }

    public interface XSGApi {
        @GET("/video/tv/cast/is_only_cast_on_xsg/v0/")
        Observable<String> getOfficialDeviceOnly(@Query("scene_id") int i, @Query("item_id") long j, @Query("item_type") int i2);

        @GET("/video/tv/cast/ui_config_info/v0/")
        Observable<String> getUiConfig(@Query("mobile_scene_id") int i);
    }

    public static Api LIZ() {
        Api api = (Api) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(api, "<get-feedApi>(...)");
        return api;
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(483));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(484));
    }
}
