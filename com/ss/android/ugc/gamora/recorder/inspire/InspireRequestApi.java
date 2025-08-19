package com.ss.android.ugc.gamora.recorder.inspire;

import X.C424380Gdl;
import X.C424420Gdp;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.InspireCategoryResponse;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.inspire.model.InspireSearchSugResponse;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface InspireRequestApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/inspiration/category/list/")
    Object getInspireCategory(@Query("panel") String str, @Query("first_category_id") long j, @Query("sdk_version") String str2, Continuation<? super InspireCategoryResponse> continuation);

    @GET("/aweme/v1/inspiration/collect/detail/")
    Object getInspireCollection(@Query("cut_same_sdk_version") String str, @Query("outside_video_cut_app_version") String str2, @Query("creation_id") String str3, @Query("feature_bits") String str4, @Query("sdk_version") String str5, @Query("cursor") int i, @Query("count") int i2, @Query("micro_cursor") long j, @Query(Scene.SCENE_SERVICE) Integer num, @Query("app_access_key") String str6, @Query("material_infos") String str7, @Query("need_nle_filter") boolean z, @Query("city_code") String str8, @Query("sec_user_id") String str9, Continuation<? super InspireListResponse> continuation);

    @GET("/aweme/v1/inspiration/category/detail/")
    Object getInspireList(@Query("category_id") int i, @Query("panel") String str, @Query("creation_id") String str2, @Query("feature_bits") String str3, @Query("sdk_version") String str4, @Query("cursor") int i2, @Query("count") int i3, @Query("inspiration_detail_scene") Integer num, @Query("context_info") String str5, Continuation<? super InspireListResponse> continuation);

    @GET("/aweme/v1/inspiration/search/detail/")
    Object getInspireSearchList(@Query("search_word") String str, @Query("search_id") String str2, @Query("search_recommend_count") Integer num, @Query("category_id") int i, @Query("panel") String str3, @Query("creation_id") String str4, @Query("feature_bits") String str5, @Query("sdk_version") String str6, @Query("cursor") int i2, @Query("count") int i3, @Query("inspiration_detail_scene") Integer num2, @Query("context_info") String str7, Continuation<? super InspireListResponse> continuation);

    @GET("/aweme/v1/inspiration/search/recommend/")
    Object getInspireSearchSug(@Query("query") String str, @Query("count") int i, Continuation<? super InspireSearchSugResponse> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String LIZIZ;
        public static final long LIZJ;
        public static final int LIZLLL;
        public static final int LJ;
        public static final Lazy<String> LJFF;
        public static final Lazy<String> LJI;
        public static final Lazy<String> LJII;
        public static final Lazy<String> LJIIIIZZ;
        public static final Lazy<String> LJIIIZ;
        public static final Lazy<InspireRequestApi> LJIIJ;

        public static String LIZIZ() {
            return LJFF.getValue();
        }

        public static InspireRequestApi LJII() {
            return LJIIJ.getValue();
        }

        static {
            String strLJI;
            long jLJ;
            int iLIZLLL;
            int iLJII;
            C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
            if (c424380GdlLIZ == null || (strLJI = c424380GdlLIZ.LJI()) == null) {
                strLJI = "mix";
            }
            LIZIZ = strLJI;
            if (c424380GdlLIZ != null) {
                jLJ = c424380GdlLIZ.LJ();
            } else {
                jLJ = 43034;
            }
            LIZJ = jLJ;
            if (c424380GdlLIZ != null) {
                iLIZLLL = c424380GdlLIZ.LIZLLL();
            } else {
                iLIZLLL = 8;
            }
            LIZLLL = iLIZLLL;
            if (c424380GdlLIZ != null) {
                iLJII = c424380GdlLIZ.LJII();
            } else {
                iLJII = 12;
            }
            LJ = iLJII;
            LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(860));
            LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(861));
            LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(863));
            LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(864));
            LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(859));
            LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(862));
        }

        public static void LIZ(InspireListResponse inspireListResponse) {
            String logId;
            List<MaterialDetail> material;
            Extra extra = inspireListResponse.getExtra();
            if (extra != null && (logId = extra.getLogId()) != null && (material = inspireListResponse.getMaterial()) != null) {
                Iterator<T> it = material.iterator();
                while (it.hasNext()) {
                    ((MaterialDetail) it.next()).setLogid(logId);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(boolean r25, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.inspire.model.InspireCategoryResponse> r26) {
            /*
                Method dump skipped, instructions count: 224
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LIZJ(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJIIJ(java.lang.String r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.inspire.model.InspireSearchSugResponse> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion$getInspireSearchSug$1
                if (r0 == 0) goto L21
                r4 = r8
                com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion$getInspireSearchSug$1 r4 = (com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion$getInspireSearchSug$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L21
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r5 = 0
                r2 = 1
                if (r0 == 0) goto L2f
                if (r0 != r2) goto L27
                goto L63
            L21:
                com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion$getInspireSearchSug$1 r4 = new com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion$getInspireSearchSug$1
                r4.<init>(r6, r8)
                goto L12
            L27:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2f:
                kotlin.ResultKt.throwOnFailure(r1)
                com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L6c
                android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L6c
                boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailableFast(r0)     // Catch: java.lang.Throwable -> L6c
                if (r0 != 0) goto L3f
                return r5
            L3f:
                if (r7 == 0) goto L49
                boolean r0 = kotlin.text.StringsKt.isBlank(r7)     // Catch: java.lang.Throwable -> L6c
                if (r0 != 0) goto L49
                r0 = 0
                goto L4a
            L49:
                r0 = 1
            L4a:
                if (r0 == 0) goto L4d
                return r5
            L4d:
                int r1 = com.ss.android.ugc.aweme.setting.InspirationTabSupportSearch.sugMaxCount()     // Catch: java.lang.Throwable -> L6c
                com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion r0 = com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LIZ     // Catch: java.lang.Throwable -> L6c
                r0.getClass()     // Catch: java.lang.Throwable -> L6c
                com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi r0 = LJII()     // Catch: java.lang.Throwable -> L6c
                r4.label = r2     // Catch: java.lang.Throwable -> L6c
                java.lang.Object r1 = r0.getInspireSearchSug(r7, r1, r4)     // Catch: java.lang.Throwable -> L6c
                if (r1 != r3) goto L66
                return r3
            L63:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L6c
            L66:
                com.ss.android.ugc.aweme.inspire.model.InspireSearchSugResponse r1 = (com.ss.android.ugc.aweme.inspire.model.InspireSearchSugResponse) r1     // Catch: java.lang.Throwable -> L6c
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L6c
                goto L7f
            L6c:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.ga.rec1.ins1.ins5"
                java.lang.String r2 = "getInspireSearchSug"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r1)
            L7f:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 != 0) goto L86
                return r1
            L86:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LJIIJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJ(com.ss.android.ugc.aweme.inspire.model.InspireCategory r54, java.lang.String r55, long r56, boolean r58, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.inspire.model.InspireListResponse> r59) {
            /*
                Method dump skipped, instructions count: 471
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LJ(com.ss.android.ugc.aweme.inspire.model.InspireCategory, java.lang.String, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJFF(java.lang.String r33, com.ss.android.ugc.aweme.inspire.model.InspireCategory r34, java.lang.String r35, int r36, boolean r37, com.ss.android.ugc.aweme.inspire.model.InspirationDetailScene r38, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.inspire.model.InspireListResponse> r39) {
            /*
                Method dump skipped, instructions count: 319
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LJFF(java.lang.String, com.ss.android.ugc.aweme.inspire.model.InspireCategory, java.lang.String, int, boolean, com.ss.android.ugc.aweme.inspire.model.InspirationDetailScene, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static void LJIIJJI(final boolean z, final int i, final boolean z2, final long j, final int i2, final long j2, final String str, final Integer num) {
            CreativeMonitorExperiment.LJII("record_inspiration_net_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion$mobNetRequest$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("creation_id", C424420Gdp.LIZ.LIZIZ);
                    creativeMobEvent.appendParam("shoot_way", C424420Gdp.LIZ.LIZ);
                    creativeMobEvent.appendParam("shoot_enter_from", C424420Gdp.LIZ.LIZJ);
                    creativeMobEvent.appendParam("success", z2 ? 1 : 0);
                    creativeMobEvent.appendParam("type", i);
                    creativeMobEvent.appendParam("preload", z ? 1 : 0);
                    creativeMobEvent.appendParam("duration", j);
                    creativeMobEvent.appendParam("count", i2);
                    creativeMobEvent.appendParam("category_id", j2);
                    creativeMobEvent.appendParamIfNotNull("category_name", str);
                    Integer num2 = num;
                    if (num2 != null) {
                        num2.intValue();
                        creativeMobEvent.appendParam("err_code", num2.intValue());
                    }
                    return Unit.INSTANCE;
                }
            });
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.inspire.model.InspireCategory r44, java.lang.String r45, long r46, int r48, int r49, java.lang.String r50, java.lang.String r51, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.inspire.model.InspireListResponse> r52) {
            /*
                Method dump skipped, instructions count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LIZLLL(com.ss.android.ugc.aweme.inspire.model.InspireCategory, java.lang.String, long, int, int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJIIIIZZ(java.lang.String r36, java.lang.String r37, java.lang.Integer r38, java.lang.String r39, com.ss.android.ugc.aweme.inspire.model.InspireCategory r40, java.lang.String r41, int r42, com.ss.android.ugc.aweme.inspire.model.InspirationDetailScene r43, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.inspire.model.InspireListResponse> r44) {
            /*
                Method dump skipped, instructions count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi.Companion.LJIIIIZZ(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, com.ss.android.ugc.aweme.inspire.model.InspireCategory, java.lang.String, int, com.ss.android.ugc.aweme.inspire.model.InspirationDetailScene, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
