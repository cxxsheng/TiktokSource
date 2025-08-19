package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch;

import X.AbstractC546470LOo;
import X.C546670LPi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DPPDataSource extends AbstractC546470LOo {
    public final DetailPagePanelFlow b;
    public JsonObject c;
    public boolean d;

    @Override // X.AbstractC546470LOo
    public final boolean LJIJJLI() {
        if (BaseDataFlowViewModel.this.r) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC546470LOo
    public final boolean LJIL() {
        if (BaseDataFlowViewModel.this.q) {
            return true;
        }
        return false;
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        FallCardStruct fallCardStruct;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) this.b.nl1());
        if (aweme != null && DPPC2FeedChunkExp.LIZ() && (fallCardStruct = aweme.fallCardStruct) != null && fallCardStruct.isTidy) {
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
            this.c = jsonObject;
            C546670LPi.LIZIZ("DPPDataSource", "精简数据  需要刷新");
            LJIILL().Fu0().LJIILIIL(RequestType.REFRESH, MapsKt__MapsKt.emptyMap());
        }
        LJIILL().Fu0().LJJI(new ALambdaS950S0100000_13(this, 19));
        LJIILL().Fu0().LJJIFFI(new ALambdaS897S0100000_13(this, 161));
    }

    public DPPDataSource(DetailPagePanelFlow flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.b = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    @Override // X.AbstractC546470LOo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJ(com.ss.android.ugc.aweme.detail.ultra.context.RequestType r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRequest$1
            if (r0 == 0) goto Lba
            r1 = r15
            com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRequest$1 r1 = (com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRequest$1) r1
            int r3 = r1.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r2
            if (r0 == 0) goto Lba
            int r3 = r3 - r2
            r1.label = r3
        L12:
            java.lang.Object r3 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L26
            if (r0 == r4) goto Lc9
            if (r0 != r5) goto Lc1
            kotlin.ResultKt.throwOnFailure(r3)
        L25:
            return r3
        L26:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doRequest  requestType "
            r3.append(r0)
            r3.append(r14)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "DPPDataSource"
            X.C546670LPi.LIZIZ(r0, r3)
            int[] r3 = X.C546510LOs.LIZ
            int r0 = r14.ordinal()
            r3 = r3[r0]
            r6 = 0
            if (r3 == r4) goto L84
            if (r3 == r5) goto L53
            r0 = 3
            if (r3 != r0) goto Lcd
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            return r3
        L53:
            r1.label = r5
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r1)
            r3.<init>(r0)
            X.0LaC r0 = r13.LJIILL()
            androidx.lifecycle.LifecycleCoroutineScope r4 = r0.LLJIJIL()
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doLoadMore$2$1 r7 = new com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doLoadMore$2$1
            r7.<init>(r13, r3, r6)
            r8 = 2
            r9 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            java.lang.Object r3 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L81
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r1)
        L81:
            if (r3 != r2) goto L25
            return r2
        L84:
            r1.label = r4
            com.google.gson.JsonObject r4 = r13.c
            r13.c = r6
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r1)
            r3.<init>(r0)
            X.0LaC r0 = r13.LJIILL()
            androidx.lifecycle.LifecycleCoroutineScope r7 = r0.LLJIJIL()
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRefresh$2$1 r10 = new com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRefresh$2$1
            r10.<init>(r13, r4, r3, r6)
            r11 = 2
            r9 = r6
            r12 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
            java.lang.Object r3 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto Lb7
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r1)
        Lb7:
            if (r3 != r2) goto L25
            return r2
        Lba:
            com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRequest$1 r1 = new com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRequest$1
            r1.<init>(r13, r15)
            goto L12
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc9:
            kotlin.ResultKt.throwOnFailure(r3)
            return r3
        Lcd:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource.LJIJJ(com.ss.android.ugc.aweme.detail.ultra.context.RequestType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
