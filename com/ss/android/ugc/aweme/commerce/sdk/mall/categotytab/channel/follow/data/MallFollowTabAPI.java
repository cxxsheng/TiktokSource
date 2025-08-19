package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import X.C348001Gp;
import X.C409740FvF;
import X.C592700N6j;
import X.C592810N6u;
import X.InterfaceC592740N6n;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface MallFollowTabAPI {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v2/commerce/bff/homepage/favorite/feed")
    Observable<FollowTabModel> getFollowTabData(@Query("cursor") Integer num, @Query("count") int i, @Query("filters") String str, @Query("follow_tab_shop_filters") String str2, @Query("page_name") String str3, @Query("page_num") String str4, @Query("tab_id") int i2, @Query("ecom_scene_id") String str5, @Query("post_back") String str6, @Query("wysiwyg_items") String str7, @Query("wysiwyg_position") Integer num2, @Query("wysiwyg_scene_id") String str8, @Query("wysiwyg_block_name") String str9, @Query("enter_from") String str10, @Query("follow_tab_load_module") String str11, @Query("follow_tab_refresh_cards") String str12, @Query("mall_category_follow_before_has_follow") String str13, @Query("is_mall_category_tab") boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static void LIZ(C592810N6u request, InterfaceC592740N6n callback) {
            Observable<FollowTabModel> observableObserveOn;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Observable<FollowTabModel> observableSubscribeOn = ((MallFollowTabAPI) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", MallFollowTabAPI.class)).getFollowTabData(request.LIZ, request.LIZIZ, request.LIZJ, request.LIZLLL, request.LJ, request.LJFF, request.LJI, request.LJII, request.LJIIIIZZ, request.LJIIIZ, request.LJIIJ, request.LJIIJJI, request.LJIIL, request.LJIILIIL, request.LJIILJJIL, request.LJIILL, request.LJIILLIIL, true).subscribeOn(Schedulers.io());
            if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (InterfaceC592740N6n<C592700N6j, C409740FvF>) 536), 114), new AConsumerS101S0100000_14((Function1) new ALambdaS893S0100000_9(callback, (InterfaceC592740N6n<C348001Gp, C409740FvF>) 137), 114));
            }
        }
    }
}
