package com.ss.android.ugc.aweme.sidebar.component.collect;

import com.ss.android.ugc.aweme.utils.BaseViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes42.dex */
public final class SideBarCollectViewModel extends BaseViewModel {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(499));
    public long f;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e40(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doRefresh$1
            if (r0 == 0) goto L79
            r9 = r13
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doRefresh$1 r9 = (com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doRefresh$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L79
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r5 = r9.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r1 = 1
            if (r0 == 0) goto L42
            if (r0 != r1) goto L7f
            java.lang.Object r4 = r9.L$0
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel r4 = (com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel) r4
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            com.ss.android.ugc.aweme.sidebar.component.collect.model.CollectVideoDetailDataBean r5 = (com.ss.android.ugc.aweme.sidebar.component.collect.model.CollectVideoDetailDataBean) r5
            long r2 = r5.getCursor()
            r4.f = r2
            int r0 = r5.getHasMore()
            if (r0 != 0) goto L35
            r1 = 0
        L35:
            r4.c = r1
            java.util.List r0 = r5.getItems()
            if (r0 != 0) goto L41
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L41:
            return r0
        L42:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.base.utils.NetworkStateManager r0 = com.ss.android.ugc.aweme.base.utils.NetworkStateManager.getInstance()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L51
            r0 = 0
            return r0
        L51:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r6 = r0.getCurUserId()
            kotlin.Lazy r0 = r12.e
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi r3 = (com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi) r3
            r4 = 0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r7 = 15
            r8 = 0
            r10 = 8
            r9.L$0 = r12
            r9.label = r1
            r11 = r8
            java.lang.Object r5 = com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi.CC.getCollectAwemeData$default(r3, r4, r6, r7, r8, r9, r10, r11)
            if (r5 != r2) goto L77
            return r2
        L77:
            r4 = r12
            goto L26
        L79:
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doRefresh$1 r9 = new com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doRefresh$1
            r9.<init>(r12, r13)
            goto L12
        L7f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel.e40(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g7(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doLoadMore$1
            if (r0 == 0) goto L7c
            r9 = r13
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doLoadMore$1 r9 = (com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doLoadMore$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r5 = r9.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r1 = 1
            if (r0 == 0) goto L42
            if (r0 != r1) goto L82
            java.lang.Object r4 = r9.L$0
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel r4 = (com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel) r4
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            com.ss.android.ugc.aweme.sidebar.component.collect.model.CollectVideoDetailDataBean r5 = (com.ss.android.ugc.aweme.sidebar.component.collect.model.CollectVideoDetailDataBean) r5
            long r2 = r5.getCursor()
            r4.f = r2
            int r0 = r5.getHasMore()
            if (r0 != 0) goto L35
            r1 = 0
        L35:
            r4.c = r1
            java.util.List r0 = r5.getItems()
            if (r0 != 0) goto L41
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L41:
            return r0
        L42:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.base.utils.NetworkStateManager r0 = com.ss.android.ugc.aweme.base.utils.NetworkStateManager.getInstance()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L54
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L54:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r6 = r0.getCurUserId()
            kotlin.Lazy r0 = r12.e
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi r3 = (com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi) r3
            long r4 = r12.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r7 = 12
            r8 = 0
            r10 = 8
            r9.L$0 = r12
            r9.label = r1
            r11 = r8
            java.lang.Object r5 = com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi.CC.getCollectAwemeData$default(r3, r4, r6, r7, r8, r9, r10, r11)
            if (r5 != r2) goto L7a
            return r2
        L7a:
            r4 = r12
            goto L26
        L7c:
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doLoadMore$1 r9 = new com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel$doLoadMore$1
            r9.<init>(r12, r13)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel.g7(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
