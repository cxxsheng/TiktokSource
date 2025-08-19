package com.ss.android.ugc.aweme.favorites.api;

import X.C0MC7;
import X.C10GE;
import X.C10W6;
import X.C19252810Dr;
import X.C19253010Dt;
import X.C19253310Dw;
import X.C369801Oz;
import X.C562830Lva;
import X.C855730Xaq;
import Y.AActionS598S0100000_38;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public final class FavoritesFolderApi {
    public static final Lazy LIZ = FavoritesExternalKt.LIZLLL(AFLambdaS305S0000000_9.get$arr$(222));
    public static final Lazy LIZIZ = FavoritesExternalKt.LIZLLL(AFLambdaS336S0000000_38.get$arr$(239));

    public interface Protocol {
        @GET("/aweme/v1/collects/cover/cutting/")
        Observable<C19252810Dr> cropFavoritesCover(@Query("url") String str, @Query("width") int i, @Query("height") int i2);

        @GET("/aweme/v1/collects/detail/")
        Observable<C562830Lva> getFavoritesDetail(@Query("collects_ids") String str, @Query("enter_from") int i, @Query("familiar_collects") int i2);

        @GET("/aweme/v1/collects/list/")
        Observable<C19252810Dr> getFavoritesFolders(@Query("count") int i, @Query("cursor") long j, @Query("play_time") Long l, @Query("video_time") Long l2, @Query("item_id") String str, @Query("familiar_collects") int i2, @Query("owner_user_id") String str2, @Query("sec_owner_user_id") String str3, @Query("need_collects_video_list") boolean z, @MaxLength int i3);

        @GET("/aweme/v1/collects/convert/all/")
        Observable<Object> getFavoritesListConvertAllStates(@Query("convert_action") Integer num);

        @GET("/aweme/v1/collects/convert/pop/")
        Observable<Object> getFavoritesListConvertPopStates();

        @GET("/aweme/v1/collects/video/list/")
        Observable<FeedItemList> getFavoritesVideos(@Query("collects_id") long j, @Query("count") int i, @Query("cursor") long j2, @MaxLength int i2);

        @GET("/aweme/v1/collects/follow/")
        Observable<C0MC7> getFollowedFavoritesFolderStates(@Query("action") int i, @Query("collects_id") Long l, @Query("to_user_id") Long l2, @Query("sec_user_id") String str);

        @GET("/aweme/v1/follow/collects/list/")
        Observable<C19252810Dr> getFollowedFavoritesFolders(@Query("count") int i, @Query("cursor") long j, @Query("need_force_top") boolean z, @Query("collects_ids") String str);

        @GET("/aweme/v1/collect/press/")
        Observable<C19253010Dt> longClickForFavoritesVideos(@Query("item_type") int i, @Query("item_id") String str, @Query("is_create") boolean z, @Query("collects_id") Long l, @Query("collects_name") String str2, @Query("update_collects_sort") Boolean bool, @Query("secret") Integer num, @Query("check_collects") Boolean bool2, @Query("channel_id") Integer num2, @Query("channel_obj_id") String str3);

        @GET("/aweme/v1/collects/maintain/")
        Observable<C19252810Dr> maintainFavorites(@Query("action") int i, @Query("collects_topping") boolean z, @Query("collects_name") String str, @Query("collects_id") Long l, @Query("collects_cover_uri") String str2, @Query("item_ids") List<String> list, @Query("secret") Integer num, @Query("disabled_item_ids") List<String> list2, @Query("familiar_collects") int i2, @Query("item_ids_highlight") List<String> list3);

        @GET("/aweme/v1/collects/video/move/")
        Observable<C19252810Dr> organizeFavoritesVideos(@Query("item_ids") List<String> list, @Query("from_collects_id") Long l, @Query("to_collects_id") Long l2, @Query("update_collects_sort") boolean z, @Query("item_ids_highlight") List<String> list2);

        @POST("/aweme/v2/collects/stats/")
        Observable<C369801Oz> reportFavoritesListStat(@Query("stats_type") Integer num, @Query("collects_id") String str);
    }

    public static Protocol LIZIZ() {
        return (Protocol) LIZ.getValue();
    }

    @JvmStatic
    public static final Observable LIZ(String originUrl) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Observable<C19252810Dr> observableDoOnError = LIZIZ().cropFavoritesCover(originUrl, 100, 100).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: X.102A
            @Override // io.reactivex.functions.Action
            public final void run() {
                C19253410Dx.LIZ.getClass();
                MonitorUtils.monitorEvent("collects_cover_cutting", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
            }
        }).doOnError(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(162), 41));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    /* loaded from: classes21.dex */
    public static final class VideoFavoritesInterceptor implements Interceptor {
        public static final VideoFavoritesInterceptor a = new VideoFavoritesInterceptor();

        @Override // com.bytedance.retrofit2.intercept.Interceptor
        public final SsResponse<?> intercept(Interceptor.Chain chain) {
            HttpUrl httpUrlBuild;
            HttpUrl.Builder builderNewBuilder;
            Intrinsics.checkNotNullParameter(chain, "chain");
            String url = chain.request().getUrl();
            if (url == null) {
                url = "";
            }
            HttpUrl httpUrl = HttpUrl.parse(url);
            if (httpUrl != null && (builderNewBuilder = httpUrl.newBuilder()) != null) {
                builderNewBuilder.addQueryParameter("item_type", "2");
                httpUrlBuild = builderNewBuilder.build();
            } else {
                httpUrlBuild = null;
            }
            Request.Builder builderNewBuilder2 = chain.request().newBuilder();
            builderNewBuilder2.url(String.valueOf(httpUrlBuild));
            SsResponse<?> ssResponseProceed = chain.proceed(builderNewBuilder2.build());
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
            return ssResponseProceed;
        }
    }

    @JvmStatic
    public static final Observable LIZLLL(int i, long j, long j2) {
        Observable observableDoOnError = LIZIZ().getFavoritesVideos(j, i, j2, UserPublishActiveness.INVALID_VALUE).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(164), 11)).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: X.102C
            @Override // io.reactivex.functions.Action
            public final void run() {
                C19253410Dx.LIZ.getClass();
                MonitorUtils.monitorEvent("get_favorites_video_list", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
            }
        }).doOnError(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(165), 41));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    @JvmStatic
    public static final Observable<C19252810Dr> LJI(List<String> itemIds, final Long l, final Long l2, boolean z, List<String> list) {
        Intrinsics.checkNotNullParameter(itemIds, "itemIds");
        Observable<C19252810Dr> observableDoOnError = LIZIZ().organizeFavoritesVideos(itemIds, l, l2, z, list).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap((Function) LIZIZ.getValue()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: X.1029
            @Override // io.reactivex.functions.Action
            public final void run() {
                Long l3 = l;
                if (l3 != null) {
                    l3.longValue();
                    C19253410Dx.LIZ.getClass();
                    MonitorUtils.monitorEvent("remove_collects", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
                }
                Long l4 = l2;
                if (l4 != null) {
                    l4.longValue();
                    C19253410Dx.LIZ.getClass();
                    MonitorUtils.monitorEvent("move_collects", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
                }
                EventBusWrapper.post(new C1121390fB8(l2));
            }
        }).doOnError(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(l, l2, 31), 41));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public static Observable LJ(int i, FavoritesMaintainAction action, String collectsName, Long l, String itemId, boolean z, Boolean bool) {
        Integer num;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(collectsName, "collectsName");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Protocol protocolLIZIZ = LIZIZ();
        if (bool == null) {
            num = null;
        } else if (bool.booleanValue()) {
            num = 1;
        } else {
            num = 0;
        }
        Observable<C19253010Dt> observableDoOnError = protocolLIZIZ.longClickForFavoritesVideos(i, itemId, z, l, collectsName, Boolean.FALSE, num, null, 0, "").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS598S0100000_38(action, 0)).doOnError(new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(315), 41));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public static Observable LIZJ(int i, long j, Long l, Long l2, String str, String str2, String str3, int i2) {
        final String str4 = str2;
        Long l3 = l2;
        Long l4 = l;
        final long j2 = j;
        String str5 = str;
        final int i3 = i;
        if ((i2 & 1) != 0) {
            i3 = 8;
        }
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        String str6 = null;
        if ((i2 & 4) != 0) {
            l4 = null;
        }
        if ((i2 & 8) != 0) {
            l3 = null;
        }
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        if ((i2 & 32) != 0) {
            str4 = null;
        }
        if ((i2 & 64) == 0) {
            str6 = str3;
        }
        Observable observableDoOnError = LIZIZ().getFavoritesFolders(i3, j2, l3, l4, str5, 1, str4, str6, false, UserPublishActiveness.INVALID_VALUE).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap((Function) LIZIZ.getValue()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS125S0100000_38((Function1) new Function1<C19252810Dr, Unit>() { // from class: com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi$getFavoritesFolders$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19252810Dr c19252810Dr) {
                String str7;
                C19252810Dr c19252810Dr2 = c19252810Dr;
                if (j2 == 0) {
                    if (C10W6.LJJ(str4) || (str7 = str4) == null || str7.length() == 0) {
                        C10GE c10ge = C19253310Dw.LIZ;
                        List<FavoritesFolderInfo> listLJFF = c19252810Dr2.LJFF();
                        if (listLJFF == null) {
                            listLJFF = CollectionsKt__CollectionsKt.emptyList();
                        }
                        C19253310Dw.LIZ(Integer.valueOf(i3), listLJFF);
                        C19253310Dw.LIZLLL = c19252810Dr2.LJI();
                    }
                    C855730Xaq.LIZJ.LJFF(Boolean.valueOf(!CollectionUtils.isEmpty(c19252810Dr2.LJFF())));
                }
                return Unit.INSTANCE;
            }
        }, 41)).doOnComplete(new Action() { // from class: X.102B
            @Override // io.reactivex.functions.Action
            public final void run() {
                C19253410Dx.LIZ.getClass();
                MonitorUtils.monitorEvent("get_collects_data_list", C19253410Dx.LIZ(null, true), null, C19253410Dx.LIZJ(null));
            }
        }).doOnError(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(163), 41));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Observable LJFF(FavoritesMaintainAction action, String str, Long l, String str2, List list, Boolean bool, List list2, List list3, int i) {
        boolean z;
        List list4 = list3;
        List list5 = list;
        String str3 = str2;
        Long l2 = l;
        List disabledItemIds = list2;
        String str4 = str;
        Integer num = null;
        if ((i & 2) != 0) {
            str4 = null;
        }
        if ((i & 4) != 0) {
            l2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            list5 = null;
        }
        if ((i & 32) != 0) {
            bool = null;
        }
        if ((i & 64) != 0) {
            disabledItemIds = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 128) != 0) {
            list4 = null;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(disabledItemIds, "disabledItemIds");
        if (Intrinsics.areEqual("稍后再看", str4) && FavoritesMaintainAction.CREATE == action) {
            z = true;
        } else {
            z = false;
        }
        Protocol protocolLIZIZ = LIZIZ();
        int value = action.getValue();
        if (bool != null) {
            if (bool.booleanValue()) {
                num = 1;
            } else {
                num = 0;
            }
        }
        Observable observableDoOnError = protocolLIZIZ.maintainFavorites(value, z, str4, l2, str3, list5, num, disabledItemIds, 1, list4).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap((Function) LIZIZ.getValue()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS598S0100000_38(action, 1)).doOnError(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(action, 288), 41));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
