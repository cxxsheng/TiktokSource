package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdV2ShoppingResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface ShoppingDrawFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/api/incentive/material/queryByDraw")
    Object getAdFeedInternal(@Query("query_infos") String str, @Query(Scene.SCENE_SERVICE) String str2, Continuation<? super SsResponse<DrawAdV2ShoppingResponse>> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final ShoppingDrawFeedApi LIZIZ;

        static {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ShoppingDrawFeedApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            LIZIZ = (ShoppingDrawFeedApi) objCreate;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(int r16, java.lang.Integer r17, int r18, int r19, java.lang.String r20, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdV2ShoppingResponse> r21) {
            /*
                r15 = this;
                r3 = r21
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi$Companion$getAdFeed$1
                if (r0 == 0) goto L77
                r5 = r3
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi$Companion$getAdFeed$1 r5 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi$Companion$getAdFeed$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L77
                int r2 = r2 - r1
                r5.label = r2
            L14:
                java.lang.Object r1 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r6 = 1
                if (r0 == 0) goto L38
                if (r0 != r6) goto L7d
                java.lang.Object r2 = r5.L$0
                kotlin.ResultKt.throwOnFailure(r1)
            L26:
                com.bytedance.retrofit2.SsResponse r1 = (com.bytedance.retrofit2.SsResponse) r1
                r0 = 153(0x99, float:2.14E-43)
                kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = kotlin.jvm.internal.AFLambdaS342S0000000_44.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = (kotlin.jvm.internal.AFLambdaS342S0000000_44) r0
                r2.getClass()
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse r0 = X.C19D5.LIZ(r1, r0)
                return r0
            L38:
                kotlin.ResultKt.throwOnFailure(r1)
                com.google.gson.Gson r2 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
                X.19O4 r1 = new X.19O4
                if (r17 == 0) goto L75
                int r10 = r17.intValue()
            L47:
                X.19O3 r7 = new X.19O3
                r8 = 28051(0x6d93, float:3.9308E-41)
                r12 = 142(0x8e, double:7.0E-322)
                r14 = r20
                r11 = r19
                r9 = r18
                r7.<init>(r8, r9, r10, r11, r12, r14)
                r0 = 4
                r3 = r16
                r1.<init>(r0, r3, r7)
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                java.lang.String r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r2, r0)
                X.19D5 r2 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse.Companion
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi r1 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi.Companion.LIZIZ
                r5.L$0 = r2
                r5.label = r6
                java.lang.String r0 = "ad_award_draw"
                java.lang.Object r1 = r1.getAdFeedInternal(r3, r0, r5)
                if (r1 != r4) goto L26
                return r4
            L75:
                r10 = 4
                goto L47
            L77:
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi$Companion$getAdFeed$1 r5 = new com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi$Companion$getAdFeed$1
                r5.<init>(r15, r3)
                goto L14
            L7d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.ShoppingDrawFeedApi.Companion.LIZ(int, java.lang.Integer, int, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
