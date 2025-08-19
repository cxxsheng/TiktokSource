package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface GameDrawAdFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/api/incentive/material/queryByDraw")
    Object getAdFeedInternal(@Query("query_infos") String str, @Query(Scene.SCENE_SERVICE) String str2, Continuation<? super SsResponse<DrawAdBaseResponse>> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final GameDrawAdFeedApi LIZIZ;

        static {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(GameDrawAdFeedApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            LIZIZ = (GameDrawAdFeedApi) objCreate;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(java.lang.Integer r16, java.lang.String r17, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse> r18) {
            /*
                r15 = this;
                r3 = r18
                r6 = r17
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi$Companion$getAdFeed$1
                if (r0 == 0) goto L7b
                r5 = r3
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi$Companion$getAdFeed$1 r5 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi$Companion$getAdFeed$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L7b
                int r2 = r2 - r1
                r5.label = r2
            L16:
                java.lang.Object r2 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 1
                if (r0 == 0) goto L3a
                if (r0 != r3) goto L81
                java.lang.Object r1 = r5.L$0
                kotlin.ResultKt.throwOnFailure(r2)
            L28:
                com.bytedance.retrofit2.SsResponse r2 = (com.bytedance.retrofit2.SsResponse) r2
                r0 = 152(0x98, float:2.13E-43)
                kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = kotlin.jvm.internal.AFLambdaS342S0000000_44.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = (kotlin.jvm.internal.AFLambdaS342S0000000_44) r0
                r1.getClass()
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse r0 = X.C19D5.LIZ(r2, r0)
                return r0
            L3a:
                kotlin.ResultKt.throwOnFailure(r2)
                com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
                X.19Nz r2 = new X.19Nz
                X.19O2 r7 = new X.19O2
                r9 = 0
                if (r16 == 0) goto L79
                int r10 = r16.intValue()
            L4c:
                r7 = r7
                r8 = 28069(0x6da5, float:3.9333E-41)
                r12 = 94349566656(0x15f7ac22c0, double:4.66148795847E-313)
                java.lang.String r14 = ""
                r11 = r9
                r7.<init>(r8, r9, r10, r11, r12, r14)
                r0 = 4
                r2.<init>(r0, r7)
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
                java.lang.String r2 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
                X.19D5 r1 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse.Companion
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi r0 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi.Companion.LIZIZ
                if (r6 != 0) goto L6e
                java.lang.String r6 = "lite_game_draw"
            L6e:
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r2 = r0.getAdFeedInternal(r2, r6, r5)
                if (r2 != r4) goto L28
                return r4
            L79:
                r10 = 4
                goto L4c
            L7b:
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi$Companion$getAdFeed$1 r5 = new com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi$Companion$getAdFeed$1
                r5.<init>(r15, r3)
                goto L16
            L81:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.GameDrawAdFeedApi.Companion.LIZ(java.lang.Integer, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
