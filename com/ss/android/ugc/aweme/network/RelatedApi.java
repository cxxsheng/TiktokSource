package com.ss.android.ugc.aweme.network;

import X.C1292890jdk;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.model.ProfileVideoModel;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Query;

/* loaded from: classes36.dex */
public interface RelatedApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/long/video/profile/auto/play")
    Observable<ProfileVideoModel> loadProfileVideoCard(@Query("aweme_id") String str, @Query("highlight_id") String str2);

    @GET("/aweme/v2/medium_related/feed/")
    Object recommendRelateItems(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("related_aweme_id") String str, @Query("related_rt") int i2, @Query("inflow_rt") Integer num, @Query("author_sec_uid") String str2, @Query("filter_author_aweme_id") String str3, @Query("entrance_aweme_id") String str4, @Query("related_is_douyin") int i3, @Query("related_extra") String str5, @Query(Scene.SCENE_SERVICE) String str6, @Query("album_type") int i4, @Query("album_id") String str7, @Query("album_aweme_id") String str8, @Query("req_from") int i5, @Query("screen_type") int i6, @Query("related_bar_source") String str9, @ExtraInfo Object obj, Continuation<? super FeedItemList> continuation);

    @GET("/aweme/v2/medium_related/feed/")
    Object recommendRelateItems4Hotspot(@Query("related_aweme_id") String str, @Query("entrance_aweme_id") String str2, @Query("cursor") String str3, @Query("sentence") String str4, @Query("sentence_id") String str5, @Query("hot_list_param") String str6, @Query("integrate_other_biz") String str7, Continuation<? super FeedItemList> continuation);

    @GET("/aweme/v2/medium_related/feed/")
    Object recommendRelateItemsWithBiz(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("related_aweme_id") String str, @Query("related_rt") int i2, @Query("author_sec_uid") String str2, @Query("filter_author_aweme_id") String str3, @Query("entrance_aweme_id") String str4, @Query("related_is_douyin") int i3, @Query("related_extra") String str5, @Query(Scene.SCENE_SERVICE) String str6, @Query("album_type") int i4, @Query("album_id") String str7, @Query("album_aweme_id") String str8, @Query("req_from") int i5, @Query("integrate_other_biz") String str9, @Query("search_keyword") String str10, @ExtraInfo Object obj, Continuation<? super FeedItemList> continuation);

    @GET("/aweme/v2/medium_related/information/related/")
    Object recommendRelateXiGuaItems(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("related_aweme_id") String str, @Query("related_rt") int i2, @Query("author_sec_uid") String str2, @Query("filter_author_aweme_id") String str3, @Query("entrance_aweme_id") String str4, @Query("related_is_douyin") int i3, @Query("related_extra") String str5, @Query(Scene.SCENE_SERVICE) String str6, @Query("album_type") int i4, @Query("album_id") String str7, @Query("album_aweme_id") String str8, @Query("req_from") int i5, @Query("affect_gid") String str9, @Query("category") String str10, @ExtraInfo Object obj, Continuation<? super FeedItemList> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<C1292890jdk> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(679));
        public static final Lazy<RelatedApi> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(678));

        public static C1292890jdk LIZ() {
            return LIZIZ.getValue();
        }

        @JvmStatic
        public static RelatedApi LIZIZ() {
            RelatedApi value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
            return value;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.network.RelatedApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = RelatedApi.LIZ;
        }

        public static /* synthetic */ Object recommendRelateXiGuaItems$default(RelatedApi relatedApi, long j, long j2, int i, String str, int i2, String str2, String str3, String str4, int i3, String str5, String str6, int i4, String str7, String str8, int i5, String str9, String str10, Object obj, Continuation continuation, int i6, Object obj2) {
            String str11 = str10;
            String str12 = str7;
            if (obj2 == null) {
                String str13 = null;
                if ((i6 & 4096) != 0) {
                    str12 = null;
                }
                if ((i6 & 8192) == 0) {
                    str13 = str8;
                }
                if ((i6 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
                    str11 = "aweme_xigua_related_detail";
                }
                return relatedApi.recommendRelateXiGuaItems(j, j2, i, str, i2, str2, str3, str4, i3, str5, str6, i4, str12, str13, i5, str9, str11, obj, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recommendRelateXiGuaItems");
        }
    }
}
