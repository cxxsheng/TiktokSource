package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed;

import X.C0M0H;
import X.C0M38;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class DPPC2FeedDetailFeedDataExtension extends CommonDataExtension<FeedParam, DetailPagePanelFlow> {
    public boolean isRefreshing;
    public JsonObject requestBodyForChunkFull;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M38 dataOperationInterceptor() {
        return new C0M38() { // from class: X.0LTE
            @Override // X.C0M38
            public final boolean LIZIZ(C0LO6 param, String sourceKey) {
                Boolean boolValueOf;
                List<Aweme> listNl1;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                boolean zE71 = this.LIZ.getDetailPageView().E71(param);
                DetailPagePanelFlow injectData = this.LIZ.getInjectData();
                if (injectData != null && (listNl1 = injectData.nl1()) != null) {
                    boolValueOf = Boolean.valueOf(((ArrayList) listNl1).isEmpty());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    this.LIZ.getDetailFeedContext().LIZIZ().LIZ(false);
                }
                return zE71;
            }

            @Override // X.C0M38
            public final boolean LIZ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return false;
            }

            @Override // X.C0M38
            public final boolean LIZJ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H detailDataConfig = super.getDetailDataConfig();
        detailDataConfig.LIZJ = true;
        return detailDataConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        BaseDataFlowViewModel<T, K>.a aVar;
        DetailPagePanelFlow injectData = getInjectData();
        if (injectData == null || (aVar = injectData.f10126t) == null || !BaseDataFlowViewModel.this.r) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        BaseDataFlowViewModel<T, K>.a aVar;
        DetailPagePanelFlow injectData = getInjectData();
        if (injectData == null || (aVar = injectData.f10126t) == null || !BaseDataFlowViewModel.this.q) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        if (DPPC2FeedChunkExp.LIZ()) {
            if (super.isLoadingMore() && !this.isRefreshing) {
                return true;
            }
            return false;
        }
        return super.isLoadingMore();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<Aweme> listNl1;
        Aweme aweme;
        FallCardStruct fallCardStruct;
        DetailPagePanelFlow injectData = getInjectData();
        if (injectData != null && (listNl1 = injectData.nl1()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listNl1)) != null && DPPC2FeedChunkExp.LIZ() && (fallCardStruct = aweme.fallCardStruct) != null && fallCardStruct.isTidy) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("is_tidy", ProfileManager.VERSION);
            jsonObject.addProperty("pre_log_id", aweme.getRequestId());
            String str = (String) aweme.getOtherParam("pre_item_from");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jsonObject.addProperty("pre_item_from", str);
            String aid = aweme.getAid();
            if (aid != null) {
                str2 = aid;
            }
            jsonObject.addProperty("only_item_id", str2);
            this.requestBodyForChunkFull = jsonObject;
            this.isRefreshing = true;
            refresh();
        }
        DetailPagePanelFlow injectData2 = getInjectData();
        if (injectData2 == null) {
            return null;
        }
        return injectData2.nl1();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new DPPC2FeedDetailFeedDataExtension$doLoadMore$2$1(this, safeContinuation, null), 2, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        JsonObject jsonObject = this.requestBodyForChunkFull;
        this.requestBodyForChunkFull = null;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new DPPC2FeedDetailFeedDataExtension$doRefresh$2$1(jsonObject, this, safeContinuation, null), 2, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
