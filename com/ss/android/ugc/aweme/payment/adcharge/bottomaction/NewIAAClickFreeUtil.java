package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C1691750u14;
import X.C1697090u9g;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public final class NewIAAClickFreeUtil {
    public static final NewIAAClickFreeUtil LIZ = new NewIAAClickFreeUtil();

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.Object r15, final kotlinx.coroutines.flow.Flow<kotlin.Result<com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse>> r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, final X.C1691750u14 r18, final int r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            r14 = this;
            r2 = r17
            r4 = r20
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$1
            if (r0 == 0) goto La1
            r5 = r4
            com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$1 r5 = (com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$1) r5
            int r3 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto La1
            int r3 = r3 - r1
            r5.label = r3
        L16:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            java.lang.String r3 = "NewIAAClickFreeUtil"
            r12 = 2
            r8 = 1
            if (r0 == 0) goto L2e
            if (r0 == r8) goto Lb0
            if (r0 != r12) goto La8
            kotlin.ResultKt.throwOnFailure(r1)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r15)
            r7 = 0
            if (r0 == 0) goto L6b
            r1 = r7
        L39:
            com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse r1 = (com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse) r1
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r15)
            r6 = r18
            if (r0 == 0) goto L6d
            if (r1 == 0) goto L6d
            X.0ccq r0 = r1.LJJLIIIJLJLI()
            if (r0 == 0) goto L6d
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L6d
            int r0 = r0.intValue()
            if (r0 != 0) goto L6d
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$2 r0 = new com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$2
            r0.<init>(r2, r6, r7)
            r5.L$0 = r2
            r5.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto Lb7
            return r4
        L6b:
            r1 = r15
            goto L39
        L6d:
            r7 = r19
            if (r7 > 0) goto L89
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CustomizedFreeStrategy fail 3 times:"
            r1.append(r0)
            java.lang.String r0 = r2.getAid()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r3, r0)
            goto Lce
        L89:
            r9 = 1
            r11 = 0
            r8 = r16
            r13 = r11
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.retry$default(r8, r9, r11, r12, r13)
            X.08zA r0 = new X.08zA
            r0.<init>()
            r5.label = r12
            java.lang.Object r0 = r1.collect(r0, r5)
            if (r0 != r4) goto L2b
            return r4
        La1:
            com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$1 r5 = new com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$1
            r5.<init>(r14, r4)
            goto L16
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb0:
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            kotlin.ResultKt.throwOnFailure(r1)
        Lb7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CustomizedFreeStrategy req success:"
            r1.append(r0)
            java.lang.String r0 = r2.getAid()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r3, r0)
        Lce:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil.LIZ(java.lang.Object, kotlinx.coroutines.flow.Flow, com.ss.android.ugc.aweme.feed.model.Aweme, X.0u14, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZIZ(String str, Context context, LifecycleOwner lifecycleOwner, Aweme aweme, String str2, C1691750u14 c1691750u14, ViewModel viewModel, String fromEntry, String str3) {
        String str4;
        String groupId;
        String aid;
        long j;
        String seriesId;
        String seriesId2;
        String seriesId3;
        GrantByStrategyConfig grantByStrategyConfig;
        String str5;
        String seriesId4;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Pair<String, String>> mutableLiveData;
        Intrinsics.checkNotNullParameter(fromEntry, "fromEntry");
        if (context != null && str != null && str.length() != 0) {
            String str6 = "";
            String seriesId5 = null;
            if (aweme != null && aweme.grantByStrategyConfig != null) {
                HashSet<String> hashSet = CustomizedFreeStrategyRequest.LIZ;
                String aid2 = aweme.getAid();
                if (aid2 != null && CustomizedFreeStrategyRequest.LIZ.contains(aid2)) {
                    if (c1691750u14 != null && (mutableLiveData = c1691750u14.f) != null) {
                        String aid3 = aweme.getAid();
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        mutableLiveData.postValue(new Pair<>(aid3, "feed_watch_free"));
                    }
                } else if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new NewIAAClickFreeUtil$unlockAndEnterPlaylet$1$1(aweme, fromEntry, c1691750u14, null), 3, null);
                }
            }
            IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
            if (str2 == null) {
                str4 = "";
            } else {
                str4 = str2;
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(C1697090u9g.LJIL(aweme, str, str4, "feed_freebtn", null, null)).buildUpon().appendQueryParameter("from", str2).appendQueryParameter("previous_page", str2);
            if (aweme != null) {
                groupId = aweme.getGroupId();
            } else {
                groupId = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("group_id", groupId);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("aid", aid).appendQueryParameter("hide_panel", ProfileManager.VERSION).appendQueryParameter("enter_type", "6").appendQueryParameter("enter_method", str3);
            if (str2 != null) {
                str6 = str2;
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(str6, null, null, aweme, null, Boolean.FALSE);
            if (mapLJII != null) {
                for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                    builderAppendQueryParameter3.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                j = seriesStatsStruct.currentEpisode;
            } else {
                j = 1;
            }
            builderAppendQueryParameter3.appendQueryParameter("from_order", String.valueOf(j));
            HashMap map = new HashMap();
            IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
            if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                if (aweme != null) {
                    seriesId4 = aweme.getSeriesId();
                } else {
                    seriesId4 = null;
                }
                String strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ.LJFF(seriesId4, viewModel);
                if (strLJFF != null) {
                    map.put("pre_current_episode", strLJFF);
                }
            }
            if (aweme != null && (grantByStrategyConfig = aweme.grantByStrategyConfig) != null && (str5 = grantByStrategyConfig.grantStrategyType) != null) {
                map.put("strategy_type", str5);
            }
            builderAppendQueryParameter3.appendQueryParameter("log_extra", FormatExtensionKtKt.toJSONString(map));
            IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
            if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null) {
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                } else {
                    seriesId = null;
                }
                String strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LIZ(seriesId, viewModel);
                if (strLIZ != null) {
                    builderAppendQueryParameter3.appendQueryParameter("recommend_info", strLIZ);
                }
                if (aweme != null) {
                    seriesId2 = aweme.getSeriesId();
                } else {
                    seriesId2 = null;
                }
                String strLJ = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LJ(seriesId2, viewModel);
                if (strLJ != null) {
                    builderAppendQueryParameter3.appendQueryParameter("advertise_param", strLJ);
                }
                if (Intrinsics.areEqual(str2, "homepage_hot")) {
                    if (aweme != null) {
                        seriesId3 = aweme.getSeriesId();
                    } else {
                        seriesId3 = null;
                    }
                    Integer numLIZLLL = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LIZLLL(seriesId3, viewModel);
                    if (numLIZLLL != null) {
                        builderAppendQueryParameter3.appendQueryParameter("pre_current_series_material_type", String.valueOf(numLIZLLL.intValue()));
                    }
                    if (aweme != null) {
                        seriesId5 = aweme.getSeriesId();
                    }
                    Long lLIZJ = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LIZJ(seriesId5, viewModel);
                    if (lLIZJ != null) {
                        builderAppendQueryParameter3.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(lLIZJ.longValue()));
                    }
                }
            }
            iPlayletActivityStartServiceActivity.LIZ(context, builderAppendQueryParameter3.build(), true);
        }
    }
}
