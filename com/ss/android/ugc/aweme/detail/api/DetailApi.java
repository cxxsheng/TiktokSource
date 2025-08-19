package com.ss.android.ugc.aweme.detail.api;

import X.C454070HkY;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.FilterList;
import com.ss.android.ugc.aweme.detail.model.VideoDiaryResponse;
import com.ss.android.ugc.aweme.detail.olympics.OlympicStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.RouteResult;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class DetailApi {
    public static final String LIZ;
    public static final IDetailApi LIZIZ;

    public interface IDetailApi {
        @GET("/aweme/v1/sticker/detail/")
        Call<NewFaceStickerListBean> getStickerDetail(@Query("sticker_ids") String str);

        @FormUrlEncoded
        @POST("/aweme/v1/multi/aweme/detail/")
        Call<OlympicStruct> initOlympicAwemes(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("push_params") String str3, @Field("card_type") String str4, @Field("request_source") int i, @Query("location_permission") int i2, @Field("meta_params") String str5);

        @GET
        Call<OlympicStruct> loadMoreOlympicAwemes(@Url String str, @Query("offset") int i, @Query("count") int i2, @Query("type") int i3);

        @GET
        Call<VideoDiaryResponse> loadMoreVideoDiaryAwemes(@Url String str, @Query("count") int i, @Query("req_source") String str2, @Query("cursor") String str3, @Query("fetch_type") String str4, @Query("need_detail") String str5);

        @GET("/aweme/v1/aweme/detail/")
        Call<String> queryAweme(@Query("aweme_id") String str, @Query("origin_type") String str2, @Query("request_source") int i, @Query("is_story") int i2, @Query("location_permission") int i3, @Query("aweme_type") String str3, @Query("recommend_collect_feedback") int i4, @Query("from_push") int i5, @Query("item_level") int i6, @Query("sub_scene") String str4, @Query("group_id") String str5, @Query("meta_params") String str6);

        @GET("/aweme/v1/aweme/detail/")
        Call<String> queryAweme(@Query("aweme_id") String str, @Query("origin_type") String str2, @Query("request_source") int i, @Query("is_story") int i2, @Query("tab_index") String str3, @Query("location_permission") int i3, @Query("aweme_type") String str4, @Query("recommend_collect_feedback") int i4, @Query("from_push") int i5, @Query("item_level") int i6, @Query("sub_scene") String str5, @Query("group_id") String str6, @Query("meta_params") String str7);

        @FormUrlEncoded
        @POST("/aweme/v1/multi/aweme/detail/")
        Call<BatchDetailList> queryBatchAweme(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("push_params") String str3, @Field("card_type") String str4, @Field("request_source") int i, @Query("location_permission") int i2, @Field("from_push") int i3, @Field("cids") String str5, @Field("selected_co_id") String str6, @Field("verification_ids") String str7, @Field("meta_params") String str8);

        @FormUrlEncoded
        @POST("/aweme/v1/multi/aweme/detail/")
        Call<BatchDetailList> queryBatchAweme(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("push_params") String str3, @Field("meta_params") String str4, @Field("card_type") String str5, @Field("request_source") int i, @Query("location_permission") int i2, @Field("from_push") int i3, @Field("item_level") int i4);

        @FormUrlEncoded
        @POST("/aweme/v1/im/aweme/detail/")
        Call<BatchDetailList> queryBatchAwemeIM(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("push_params") String str3, @Field("card_type") String str4, @Field("request_source") int i, @Query("location_permission") int i2, @Field("from_push") int i3, @Field("cids") String str5, @Field("selected_co_id") String str6, @Field("verification_ids") String str7, @Field("meta_params") String str8);

        @FormUrlEncoded
        @POST("/aweme/v1/multi/aweme/detail/")
        Call<BatchDetailList> queryBatchAwemeWithPushIds(@Field("aweme_ids") String str, @Field("push_ids") String str2, @Field("origin_type") String str3, @Field("push_params") String str4, @Field("meta_params") String str5, @Field("card_type") String str6, @Field("request_source") int i, @Query("location_permission") int i2, @Field("from_push") int i3, @Field("item_level") int i4);

        @FormUrlEncoded
        @POST("/aweme/v1/multi/aweme/detail/")
        Call<VideoDiaryResponse> queryVideoDiaryAweme(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("push_params") String str3, @Field("card_type") String str4, @Field("request_source") int i, @Query("location_permission") int i2);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        String str = CommonConstants.LIZIZ;
        sb.append(str);
        sb.append("/aweme/v1/aweme/detail/");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = (IDetailApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(str).create(IDetailApi.class);
    }

    public static NewFaceStickerListBean LJFF(String str) {
        return LIZIZ.getStickerDetail(str).execute().body();
    }

    public static void LJI(BatchDetailList batchDetailList) {
        if (batchDetailList != null && batchDetailList.getFilterList() != null) {
            List<FilterList> filterList = batchDetailList.getFilterList();
            String latestPushBody = PushService.createIPushApibyMonsterPlugin(false).getLatestPushBody();
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            FilterList filterList2 = null;
            for (FilterList filterList3 : filterList) {
                String awemeId = filterList3.getAwemeId();
                if (latestPushBody != null && awemeId != null && latestPushBody.contains(awemeId)) {
                    filterList2 = filterList3;
                }
            }
            if (filterList2 != null) {
                String strLJIIJ = iRouteMonitorApiLJJJJLL.LJIIJ(ActivityStack.getValidTopActivity().getIntent());
                if (TextUtils.isEmpty(strLJIIJ)) {
                    return;
                }
                RouteResult routeResult = RouteResult.FAIL_PUSH_LANDING_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aids is filter: ");
                sb.append(filterList2.getAwemeId());
                iRouteMonitorApiLJJJJLL.LJJIIJZLJL(strLJIIJ, routeResult, StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJII(Aweme aweme) {
        FilterDetail filterDetail;
        if (aweme != null && (filterDetail = aweme.filterDetail) != null) {
            String str = filterDetail.aid;
            String latestPushBody = PushService.createIPushApibyMonsterPlugin(false).getLatestPushBody();
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            if (latestPushBody != null && str != null && latestPushBody.contains(str)) {
                String strLJIIJ = iRouteMonitorApiLJJJJLL.LJIIJ(ActivityStack.getValidTopActivity().getIntent());
                if (TextUtils.isEmpty(strLJIIJ)) {
                    return;
                }
                RouteResult routeResult = RouteResult.FAIL_PUSH_LANDING_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aids is filter: ");
                sb.append(str);
                iRouteMonitorApiLJJJJLL.LJJIIJZLJL(strLJIIJ, routeResult, StringBuilderCache.release(sb));
            }
        }
    }

    public static Aweme LIZIZ(String str, String str2) {
        return LIZ(str, 0, -1, str2, "", "");
    }

    public static Aweme LIZ(String str, int i, int i2, String str2, String str3, String str4) {
        boolean z = C454070HkY.LIZ().getDislikeBarData().LIZ;
        C454070HkY.LIZ().removePushDislikeBarData();
        return LIZJ(str, ProfileManager.VERSION, str2, i, str3, i2, false, z ? 1 : 0, "", null, 0, str4, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068 A[Catch: Exception -> 0x0086, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0086, blocks: (B:26:0x0060, B:29:0x0068), top: B:44:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076 A[Catch: Exception -> 0x0084, TRY_LEAVE, TryCatch #2 {Exception -> 0x0084, blocks: (B:30:0x006a, B:31:0x0076), top: B:47:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.detail.model.BatchDetailList LIZLLL(int r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            r8 = r17
            java.lang.String r0 = "chat"
            r6 = r18
            boolean r0 = r0.equals(r6)
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "qbataw"
            java.lang.String r2 = "c.s.a.u.aw.de.api.det8"
            if (r0 == 0) goto L27
            r10 = 3
        L15:
            r13 = 0
        L16:
            java.lang.String r0 = "co_publish"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L60
            java.lang.String r0 = "message"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L8a
            goto L60
        L27:
            java.lang.String r0 = "anti_addiction_aweme"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L36
            boolean r13 = com.ss.android.ugc.aweme.experiment.AddictionAwemeOptimizationAB.LIZ()
            r10 = 20
            goto L16
        L36:
            java.lang.String r0 = "anti_addiction_aweme_preview"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L45
            boolean r13 = com.ss.android.ugc.aweme.experiment.AddictionAwemeOptimizationAB.LIZ()
            r10 = 21
            goto L16
        L45:
            boolean r0 = com.ss.android.ugc.aweme.creator.config.CreatorClassSettings.LIZ(r6)
            if (r0 == 0) goto L4e
            r10 = 430(0x1ae, float:6.03E-43)
            goto L15
        L4e:
            boolean r0 = android.text.TextUtils.isEmpty(r20)
            if (r0 != 0) goto L5d
            int r10 = java.lang.Integer.parseInt(r20)     // Catch: java.lang.Exception -> L59
            goto L15
        L59:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L5d:
            r10 = 0
            r13 = 0
            goto L16
        L60:
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "accept_cocreate_source"
            if (r0 != 0) goto L76
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L86
            r0.<init>(r8)     // Catch: java.lang.Exception -> L84
            org.json.JSONObject r0 = r0.put(r1, r6)     // Catch: java.lang.Exception -> L84
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L84
            goto L8a
        L76:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L84
            r0.<init>()     // Catch: java.lang.Exception -> L84
            org.json.JSONObject r0 = r0.put(r1, r6)     // Catch: java.lang.Exception -> L84
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L84
            goto L8a
        L84:
            r0 = move-exception
            goto L87
        L86:
            r0 = move-exception
        L87:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L8a:
            boolean r11 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.isLocationEnabled()
            boolean r0 = com.ss.android.ugc.awemepushapi.settings.PushLandingMonitorExperiment.LIZ()
            r9 = r19
            r7 = r16
            r5 = r15
            r12 = r14
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.detail.api.DetailApi$IDetailApi r4 = com.ss.android.ugc.aweme.detail.api.DetailApi.LIZIZ
            com.bytedance.retrofit2.Call r0 = r4.queryBatchAweme(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.bytedance.retrofit2.SsResponse r0 = r0.execute()
            java.lang.Object r0 = r0.body()
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = (com.ss.android.ugc.aweme.detail.model.BatchDetailList) r0
            LJI(r0)
            return r0
        Lae:
            com.ss.android.ugc.aweme.detail.api.DetailApi$IDetailApi r4 = com.ss.android.ugc.aweme.detail.api.DetailApi.LIZIZ
            com.bytedance.retrofit2.Call r0 = r4.queryBatchAweme(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.bytedance.retrofit2.SsResponse r0 = r0.execute()
            java.lang.Object r0 = r0.body()
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = (com.ss.android.ugc.aweme.detail.model.BatchDetailList) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.api.DetailApi.LIZLLL(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.detail.model.BatchDetailList");
    }

    public static BatchDetailList LJ(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        int i2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if ("chat".equals(str3)) {
            i2 = 3;
        } else if ("anti_addiction_aweme".equals(str3)) {
            i2 = 20;
        } else if ("interactive_AI_page".equals(str3)) {
            i2 = 5;
        } else {
            i2 = 0;
        }
        if ("co_publish".equals(str3) || "message".equals(str3)) {
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("accept_cocreate_source", str3));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.api.det8", "qbatawbim", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
        if (IMProxy.get().getExperimentService().LJJJJL()) {
            return LIZIZ.queryBatchAwemeIM(str, str3, str2, "", i2, zIsLocationEnabled ? 1 : 0, i, str4, str5, str6, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).execute().body();
        }
        return LIZIZ.queryBatchAweme(str, str3, str2, "", i2, zIsLocationEnabled ? 1 : 0, i, str4, str5, str6, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).execute().body();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3 A[Catch: Exception -> 0x0207, TryCatch #2 {Exception -> 0x0207, blocks: (B:75:0x0172, B:77:0x0184, B:79:0x018a, B:81:0x0190, B:83:0x01b3, B:85:0x01d4, B:87:0x01ec, B:90:0x01f6, B:91:0x01fb, B:92:0x01fd, B:94:0x0203), top: B:103:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d4 A[Catch: Exception -> 0x0207, TryCatch #2 {Exception -> 0x0207, blocks: (B:75:0x0172, B:77:0x0184, B:79:0x018a, B:81:0x0190, B:83:0x01b3, B:85:0x01d4, B:87:0x01ec, B:90:0x01f6, B:91:0x01fb, B:92:0x01fd, B:94:0x0203), top: B:103:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0203 A[Catch: Exception -> 0x0207, TryCatch #2 {Exception -> 0x0207, blocks: (B:75:0x0172, B:77:0x0184, B:79:0x018a, B:81:0x0190, B:83:0x01b3, B:85:0x01d4, B:87:0x01ec, B:90:0x01f6, B:91:0x01fb, B:92:0x01fd, B:94:0x0203), top: B:103:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.Aweme LIZJ(java.lang.String r28, java.lang.String r29, java.lang.String r30, int r31, java.lang.String r32, int r33, boolean r34, int r35, java.lang.String r36, java.lang.String r37, int r38, java.lang.String r39, java.lang.String r40) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.api.DetailApi.LIZJ(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, boolean, int, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
    }
}
