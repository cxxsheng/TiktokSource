package com.ss.android.ugc.aweme.poi.anchor.common;

import X.C1002310c54;
import X.C1183904dO;
import X.C16X8;
import X.C16X9;
import X.C16XC;
import X.C16XG;
import X.C16XH;
import X.C16XL;
import X.C1919200zvv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.api.PoiSearchApiManager;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.GlobalScope;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class AnchorRepository implements C16XH {
    public static final Lazy<TalentApi> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(239));
    public static final Lazy<PoiSearchApiManager.PoiSearchApi> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(575));
    public final Keva LIZ = Keva.getRepo("poi_repo");
    public Pair<Long, C16XC> LIZIZ;
    public final ReentrantLock LIZJ;
    public final Condition LIZLLL;
    public boolean LJ;

    public interface TalentApi {
        @POST("/aweme/v1/poi_api/anchor_entry_show_ack/")
        Call<TalentHasPublishEntranceResponse> ackAnchorAlertInfoShow(@Body C16X8 c16x8);

        @GET("/aweme/v1/poi_api/post/task_entrance_info/")
        Call<TalentHasPublishEntranceResponse> fetchPoiTalentEntranceInfo(@Query("is_image_album_style") int i);

        public static final class TalentHasPublishEntranceResponse extends BaseResponse {

            @SerializedName("has_entrance")
            public final boolean a;

            @SerializedName("entrance_icon_url")
            public final String b;

            @SerializedName("entrance_text")
            public final String c;

            @SerializedName("entrance_sub_title")
            public final String d;

            @SerializedName("entrance_url")
            public final String e;

            @SerializedName("life_account_id")
            public final String f;

            @SerializedName("author_type")
            public final String g;

            @SerializedName("notice_popup")
            public final List<C16X9> h;

            @SerializedName("notice_toast")
            public final C16XL i;

            @SerializedName("search_spu_tab_info")
            public final C1919200zvv j;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TalentHasPublishEntranceResponse)) {
                    return false;
                }
                TalentHasPublishEntranceResponse talentHasPublishEntranceResponse = (TalentHasPublishEntranceResponse) obj;
                return this.a == talentHasPublishEntranceResponse.a && Intrinsics.areEqual(this.b, talentHasPublishEntranceResponse.b) && Intrinsics.areEqual(this.c, talentHasPublishEntranceResponse.c) && Intrinsics.areEqual(this.d, talentHasPublishEntranceResponse.d) && Intrinsics.areEqual(this.e, talentHasPublishEntranceResponse.e) && Intrinsics.areEqual(this.f, talentHasPublishEntranceResponse.f) && Intrinsics.areEqual(this.g, talentHasPublishEntranceResponse.g) && Intrinsics.areEqual(this.h, talentHasPublishEntranceResponse.h) && Intrinsics.areEqual(this.i, talentHasPublishEntranceResponse.i) && Intrinsics.areEqual(this.j, talentHasPublishEntranceResponse.j);
            }

            public final int hashCode() {
                int i = (this.a ? 1231 : 1237) * 31;
                String str = this.b;
                int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.c;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.d;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.e;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.g;
                int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                List<C16X9> list = this.h;
                int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
                C16XL c16xl = this.i;
                int iHashCode8 = (iHashCode7 + (c16xl == null ? 0 : c16xl.hashCode())) * 31;
                C1919200zvv c1919200zvv = this.j;
                return iHashCode8 + (c1919200zvv != null ? c1919200zvv.hashCode() : 0);
            }

            @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TalentHasPublishEntranceResponse(hasEntrance=");
                sb.append(this.a);
                sb.append(", entranceIconUrl=");
                sb.append(this.b);
                sb.append(", entranceTitle=");
                sb.append(this.c);
                sb.append(", entranceSubTitle=");
                sb.append(this.d);
                sb.append(", entrancePageUrl=");
                sb.append(this.e);
                sb.append(", accountId=");
                sb.append(this.f);
                sb.append(", authorType=");
                sb.append(this.g);
                sb.append(", popipNotices=");
                sb.append(this.h);
                sb.append(", toast=");
                sb.append(this.i);
                sb.append(", spuTabInfo=");
                sb.append(this.j);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String LJJLIIIJLJLI() {
                return this.f;
            }

            public final String LJJLIIIJLLLLLLLZ() {
                return this.g;
            }

            public final String LJJLIIJ() {
                return this.b;
            }

            public final String LJJLJ() {
                return this.e;
            }

            public final String LJJLJLI() {
                return this.d;
            }

            public final String LJJLL() {
                return this.c;
            }

            public final boolean LJJZ() {
                return this.a;
            }

            public final List<C16X9> LJJZZI() {
                return this.h;
            }

            public final C1919200zvv LJJZZIII() {
                return this.j;
            }

            public final C16XL LJLI() {
                return this.i;
            }

            public TalentHasPublishEntranceResponse() {
                this(false, "", "", "", "", "", "", null, null, null);
            }

            public TalentHasPublishEntranceResponse(boolean z, String str, String str2, String str3, String str4, String str5, String str6, List<C16X9> list, C16XL c16xl, C1919200zvv c1919200zvv) {
                this.a = z;
                this.b = str;
                this.c = str2;
                this.d = str3;
                this.e = str4;
                this.f = str5;
                this.g = str6;
                this.h = list;
                this.i = c16xl;
                this.j = c1919200zvv;
            }
        }
    }

    public AnchorRepository() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZJ = reentrantLock;
        this.LIZLLL = reentrantLock.newCondition();
    }

    public final void LJFF() {
        ALog.d("AnchorRepository", "wake up another job");
        try {
            this.LIZJ.lock();
            this.LJ = false;
            this.LIZLLL.signal();
        } finally {
            this.LIZJ.unlock();
        }
    }

    public static void LJI(Map eventParams) {
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LinkedHashMap linkedHashMap = (LinkedHashMap) eventParams;
        for (String str : linkedHashMap.keySet()) {
            String str2 = (String) linkedHashMap.get(str);
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilder.appendParam(str, str2);
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("anchor_api_request", mapBuilder);
    }

    @Override // X.C16XH
    public final boolean LIZIZ(int i, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String str = String.format("key_life_anchor_alert_dialog_showed_%s_%d", Arrays.copyOf(new Object[]{id, Integer.valueOf(i)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        boolean z = this.LIZ.getBoolean(str, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasAlertDialogShowed, key:");
        sb.append(str);
        sb.append(", id:");
        sb.append(id);
        sb.append(", source:");
        sb.append(i);
        sb.append(", result:");
        sb.append(z);
        ALog.d("AnchorRepository", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.C16XH
    public final Object LIZJ(String str, Continuation<? super C16XC> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        try {
            this.LIZJ.lock();
            while (this.LJ) {
                ALog.d("AnchorRepository", "job waiting");
                this.LIZLLL.await();
            }
            this.LJ = true;
            Pair<Long, C16XC> pair = this.LIZIZ;
            if (pair != null && System.currentTimeMillis() - pair.getFirst().longValue() < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                ALog.d("AnchorRepository", "data cached!");
                C16XC second = pair.getSecond();
                Result.m1866constructorimpl(second);
                cancellableContinuationImpl.resumeWith(second);
                LJFF();
            } else {
                ALog.d("AnchorRepository", "data cached miss , start load data");
                TalentApi value = LJFF.getValue();
                if (value != null) {
                    Callback<TalentApi.TalentHasPublishEntranceResponse> callback = new Callback<TalentApi.TalentHasPublishEntranceResponse>() { // from class: X.16XA
                        @Override // com.bytedance.retrofit2.Callback
                        public final void onFailure(Call<AnchorRepository.TalentApi.TalentHasPublishEntranceResponse> p0, Throwable p1) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Intrinsics.checkNotNullParameter(p1, "p1");
                            ALog.e("AnchorRepository", "fetchUserPoiTaskStatus failed", p1);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v1/poi_api/post/task_entrance_info/");
                            linkedHashMap.put("type", "fail");
                            linkedHashMap.put("code", GeckoXAdapter.INVALID_BUCKET_ID);
                            String message = p1.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            linkedHashMap.put("msg", message);
                            this.a.getClass();
                            AnchorRepository.LJI(linkedHashMap);
                            CancellableContinuation<C16XC> cancellableContinuation = cancellableContinuationImpl;
                            Object objCreateFailure = ResultKt.createFailure(p1);
                            Result.m1866constructorimpl(objCreateFailure);
                            cancellableContinuation.resumeWith(objCreateFailure);
                            this.a.LJFF();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0093 A[PHI: r17
                          0x0093: PHI (r17v10 java.lang.String) = (r17v1 java.lang.String), (r17v11 java.lang.String) binds: [B:19:0x0091, B:17:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0099 A[PHI: r17
                          0x0099: PHI (r17v9 java.lang.String) = (r17v1 java.lang.String), (r17v10 java.lang.String) binds: [B:19:0x0091, B:21:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x009d A[PHI: r17 r18
                          0x009d: PHI (r17v2 java.lang.String) = (r17v9 java.lang.String), (r17v10 java.lang.String) binds: [B:23:0x009b, B:21:0x0097] A[DONT_GENERATE, DONT_INLINE]
                          0x009d: PHI (r18v1 java.lang.String) = (r18v8 java.lang.String), (r18v9 java.lang.String) binds: [B:23:0x009b, B:21:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:26:0x00a3 A[PHI: r17 r18
                          0x00a3: PHI (r17v8 java.lang.String) = (r17v2 java.lang.String), (r17v9 java.lang.String) binds: [B:25:0x00a1, B:23:0x009b] A[DONT_GENERATE, DONT_INLINE]
                          0x00a3: PHI (r18v7 java.lang.String) = (r18v1 java.lang.String), (r18v8 java.lang.String) binds: [B:25:0x00a1, B:23:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:28:0x00a7 A[PHI: r17 r18 r19
                          0x00a7: PHI (r17v7 java.lang.String) = (r17v2 java.lang.String), (r17v8 java.lang.String) binds: [B:25:0x00a1, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]
                          0x00a7: PHI (r18v6 java.lang.String) = (r18v1 java.lang.String), (r18v7 java.lang.String) binds: [B:25:0x00a1, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]
                          0x00a7: PHI (r19v5 java.lang.String) = (r19v0 java.lang.String), (r19v6 java.lang.String) binds: [B:25:0x00a1, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:30:0x00ad A[PHI: r17 r18 r19
                          0x00ad: PHI (r17v3 java.lang.String) = (r17v7 java.lang.String), (r17v8 java.lang.String) binds: [B:29:0x00ab, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]
                          0x00ad: PHI (r18v2 java.lang.String) = (r18v6 java.lang.String), (r18v7 java.lang.String) binds: [B:29:0x00ab, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]
                          0x00ad: PHI (r19v1 java.lang.String) = (r19v5 java.lang.String), (r19v6 java.lang.String) binds: [B:29:0x00ab, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:32:0x00b1 A[PHI: r17 r18 r19 r20
                          0x00b1: PHI (r17v6 java.lang.String) = (r17v3 java.lang.String), (r17v7 java.lang.String) binds: [B:31:0x00af, B:29:0x00ab] A[DONT_GENERATE, DONT_INLINE]
                          0x00b1: PHI (r18v5 java.lang.String) = (r18v2 java.lang.String), (r18v6 java.lang.String) binds: [B:31:0x00af, B:29:0x00ab] A[DONT_GENERATE, DONT_INLINE]
                          0x00b1: PHI (r19v4 java.lang.String) = (r19v1 java.lang.String), (r19v5 java.lang.String) binds: [B:31:0x00af, B:29:0x00ab] A[DONT_GENERATE, DONT_INLINE]
                          0x00b1: PHI (r20v3 java.lang.String) = (r20v0 java.lang.String), (r20v4 java.lang.String) binds: [B:31:0x00af, B:29:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x00b7 A[PHI: r17 r18 r19 r20
                          0x00b7: PHI (r17v5 java.lang.String) = (r17v3 java.lang.String), (r17v6 java.lang.String) binds: [B:31:0x00af, B:33:0x00b5] A[DONT_GENERATE, DONT_INLINE]
                          0x00b7: PHI (r18v4 java.lang.String) = (r18v2 java.lang.String), (r18v5 java.lang.String) binds: [B:31:0x00af, B:33:0x00b5] A[DONT_GENERATE, DONT_INLINE]
                          0x00b7: PHI (r19v3 java.lang.String) = (r19v1 java.lang.String), (r19v4 java.lang.String) binds: [B:31:0x00af, B:33:0x00b5] A[DONT_GENERATE, DONT_INLINE]
                          0x00b7: PHI (r20v2 java.lang.String) = (r20v0 java.lang.String), (r20v3 java.lang.String) binds: [B:31:0x00af, B:33:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:43:0x00cd A[PHI: r23
                          0x00cd: PHI (r23v7 java.lang.String) = (r23v0 java.lang.String), (r23v8 java.lang.String) binds: [B:42:0x00cb, B:40:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x00d3 A[PHI: r23
                          0x00d3: PHI (r23v6 java.lang.String) = (r23v0 java.lang.String), (r23v7 java.lang.String) binds: [B:42:0x00cb, B:44:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:47:0x00d7 A[PHI: r23 r24
                          0x00d7: PHI (r23v1 java.lang.String) = (r23v6 java.lang.String), (r23v7 java.lang.String) binds: [B:46:0x00d5, B:44:0x00d1] A[DONT_GENERATE, DONT_INLINE]
                          0x00d7: PHI (r24v0 java.lang.String) = (r24v5 java.lang.String), (r24v6 java.lang.String) binds: [B:46:0x00d5, B:44:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x00dd A[PHI: r23 r24
                          0x00dd: PHI (r23v5 java.lang.String) = (r23v1 java.lang.String), (r23v6 java.lang.String) binds: [B:48:0x00db, B:46:0x00d5] A[DONT_GENERATE, DONT_INLINE]
                          0x00dd: PHI (r24v4 java.lang.String) = (r24v0 java.lang.String), (r24v5 java.lang.String) binds: [B:48:0x00db, B:46:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x00e1 A[PHI: r23 r24 r25
                          0x00e1: PHI (r23v4 java.lang.String) = (r23v1 java.lang.String), (r23v5 java.lang.String) binds: [B:48:0x00db, B:50:0x00df] A[DONT_GENERATE, DONT_INLINE]
                          0x00e1: PHI (r24v3 java.lang.String) = (r24v0 java.lang.String), (r24v4 java.lang.String) binds: [B:48:0x00db, B:50:0x00df] A[DONT_GENERATE, DONT_INLINE]
                          0x00e1: PHI (r25v3 java.lang.String) = (r25v0 java.lang.String), (r25v4 java.lang.String) binds: [B:48:0x00db, B:50:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x00f3 A[PHI: r23 r24 r25
                          0x00f3: PHI (r23v2 java.lang.String) = (r23v4 java.lang.String), (r23v5 java.lang.String) binds: [B:52:0x00e5, B:50:0x00df] A[DONT_GENERATE, DONT_INLINE]
                          0x00f3: PHI (r24v1 java.lang.String) = (r24v3 java.lang.String), (r24v4 java.lang.String) binds: [B:52:0x00e5, B:50:0x00df] A[DONT_GENERATE, DONT_INLINE]
                          0x00f3: PHI (r25v1 java.lang.String) = (r25v3 java.lang.String), (r25v4 java.lang.String) binds: [B:52:0x00e5, B:50:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // com.bytedance.retrofit2.Callback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onResponse(com.bytedance.retrofit2.Call<com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository.TalentApi.TalentHasPublishEntranceResponse> r28, com.bytedance.retrofit2.SsResponse<com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository.TalentApi.TalentHasPublishEntranceResponse> r29) {
                            /*
                                Method dump skipped, instructions count: 565
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C16XA.onResponse(com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse):void");
                        }
                    };
                    int iLIZIZ = C1183904dO.LIZIZ(str);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v1/poi_api/post/task_entrance_info/");
                    linkedHashMap.put("type", "send");
                    LJI(linkedHashMap);
                    value.fetchPoiTalentEntranceInfo(iLIZIZ).enqueue(callback);
                } else {
                    "api should be create first".toString();
                    throw new IllegalStateException("api should be create first");
                }
            }
            ALog.d("AnchorRepository", "job complete");
            this.LIZJ.unlock();
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        } catch (Throwable th) {
            ALog.d("AnchorRepository", "job complete");
            this.LIZJ.unlock();
            throw th;
        }
    }

    @Override // X.C16XH
    public final Object LJ(final String str, final String str2, Continuation<? super C16XG> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.16Wn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiSearchApiManager.PoiSearchApi value = AnchorRepository.LJI.getValue();
                if (value != null) {
                    try {
                        SsResponse<C16XG> ssResponseExecute = value.speedPoiPostPermission(str, C1183904dO.LIZIZ(str2)).execute();
                        ALog.d("AnchorRepository", "fetchPostPermission, status:" + ssResponseExecute.isSuccessful() + ", code:" + ssResponseExecute.code());
                        if (ssResponseExecute.isSuccessful()) {
                            C16XG c16xgBody = ssResponseExecute.body();
                            Intrinsics.checkNotNullExpressionValue(c16xgBody, "body(...)");
                            C16XG c16xg = c16xgBody;
                            CancellableContinuation<C16XG> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(c16xg);
                            cancellableContinuation.resumeWith(c16xg);
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException("response is failed! status:" + ssResponseExecute.code() + ", message:" + ssResponseExecute.message());
                        CancellableContinuation<C16XG> cancellableContinuation2 = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(illegalStateException);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation2.resumeWith(objCreateFailure);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.AnchorRepository$fetchPostPermission$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CancellableContinuation<C16XG> cancellableContinuation3 = cancellableContinuationImpl;
                        Object objCreateFailure2 = ResultKt.createFailure(e);
                        Result.m1866constructorimpl(objCreateFailure2);
                        cancellableContinuation3.resumeWith(objCreateFailure2);
                        ALog.e("AnchorRepository", "fetchPostPermission failed!", e);
                        return;
                    }
                }
                "api create failed".toString();
                throw new IllegalStateException("api create failed");
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // X.C16XH
    public final void LIZLLL(String id, int i, EntranceNoticeInfo.Type popupType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        String str = String.format("key_life_anchor_alert_dialog_showed_%s_%d", Arrays.copyOf(new Object[]{id, Integer.valueOf(i)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.LIZ.storeBoolean(str, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markAlertDialogShowed, key:");
        sb.append(str);
        sb.append(", id:");
        sb.append(id);
        sb.append(", source:");
        sb.append(i);
        sb.append(", popType:");
        sb.append(popupType);
        ALog.d("AnchorRepository", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnchorRepository$markAlertDialogShowed$1(id, i, popupType, null), 3, null);
    }

    @Override // X.C16XH
    public final Object LIZ(final String str, final String str2, final Integer num, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final Integer num2, final String str9, final String str10, final String str11, final String str12, final String str13, final String str14, final String str15, final String str16, final String str17, Continuation<? super SearchPOI> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.16Wm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZIZ;
                String strLIZIZ2;
                String strLIZIZ3;
                int iIntValue;
                int iIntValue2;
                PoiSearchApiManager.PoiSearchApi value = AnchorRepository.LJI.getValue();
                if (value != null) {
                    PoiVideoSetting.LIZ.getClass();
                    if (PoiVideoSetting.LJII()) {
                        String strLIZIZ4 = C1504080p8N.LIZIZ(str);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ4, "getBase64EncodedStr(...)");
                        strLIZIZ = StringsKt__StringsJVMKt.replace$default(strLIZIZ4, "\n", "", false, 4, (Object) null);
                    } else {
                        strLIZIZ = C1504080p8N.LIZIZ(str);
                    }
                    if (PoiVideoSetting.LJII()) {
                        String strLIZIZ5 = C1504080p8N.LIZIZ(str2);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ5, "getBase64EncodedStr(...)");
                        strLIZIZ2 = StringsKt__StringsJVMKt.replace$default(strLIZIZ5, "\n", "", false, 4, (Object) null);
                    } else {
                        strLIZIZ2 = C1504080p8N.LIZIZ(str2);
                    }
                    if (PoiVideoSetting.LJII()) {
                        String strLIZIZ6 = C1504080p8N.LIZIZ(str4);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ6, "getBase64EncodedStr(...)");
                        strLIZIZ3 = StringsKt__StringsJVMKt.replace$default(strLIZIZ6, "\n", "", false, 4, (Object) null);
                    } else {
                        strLIZIZ3 = C1504080p8N.LIZIZ(str4);
                    }
                    int iLIZIZ = C1183904dO.LIZIZ(str11);
                    Integer num3 = num;
                    if (num3 != null) {
                        iIntValue = num3.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String str18 = str3;
                    String str19 = str5;
                    String str20 = str6;
                    String str21 = str7;
                    String str22 = str8;
                    Integer num4 = num2;
                    if (num4 != null) {
                        iIntValue2 = num4.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    try {
                        SsResponse<SearchPOI> ssResponseExecute = value.speedRecommendPoi(strLIZIZ, strLIZIZ2, iIntValue, str18, strLIZIZ3, str19, str20, str21, str22, iIntValue2, str9, str10, iLIZIZ, str12, str13, str14, str15, str16, str17).execute();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchPublishRecommendPoi, status:");
                        sb.append(ssResponseExecute.isSuccessful());
                        sb.append(", code:");
                        sb.append(ssResponseExecute.code());
                        ALog.d("AnchorRepository", StringBuilderCache.release(sb));
                        if (ssResponseExecute.isSuccessful()) {
                            SearchPOI searchPOIBody = ssResponseExecute.body();
                            Intrinsics.checkNotNullExpressionValue(searchPOIBody, "body(...)");
                            SearchPOI searchPOI = searchPOIBody;
                            CancellableContinuation<SearchPOI> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(searchPOI);
                            cancellableContinuation.resumeWith(searchPOI);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("response is failed! status:");
                        sb2.append(ssResponseExecute.code());
                        sb2.append(", message:");
                        sb2.append(ssResponseExecute.message());
                        IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb2));
                        CancellableContinuation<SearchPOI> cancellableContinuation2 = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(illegalStateException);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation2.resumeWith(objCreateFailure);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.AnchorRepository$fetchPublishRecommendPoi$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CancellableContinuation<SearchPOI> cancellableContinuation3 = cancellableContinuationImpl;
                        Object objCreateFailure2 = ResultKt.createFailure(e);
                        Result.m1866constructorimpl(objCreateFailure2);
                        cancellableContinuation3.resumeWith(objCreateFailure2);
                        ALog.e("AnchorRepository", "fetchPublishRecommendPoi failed!", e);
                        return;
                    }
                }
                "api create failed".toString();
                throw new IllegalStateException("api create failed");
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
