package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.AbstractC546470LOo;
import X.C083V;
import X.C0LOB;
import X.C0LPQ;
import X.C20123413hl;
import X.C21629419e5;
import X.C546490LOq;
import X.C546540LOv;
import X.C546670LPi;
import X.C549580LaD;
import X.InterfaceC1021000cZD;
import X.InterfaceC1964307fy;
import X.InterfaceC1968107ga;
import X.InterfaceC21013084y;
import X.InterfaceC383370Eto;
import X.InterfaceC549570LaC;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason;
import com.ss.android.ugc.aweme.detail.ultra.context.LoadingState;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.detail.ultra.context.TriggerMethod;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS117S0101000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class RepositoryComponent extends C0LOB implements InterfaceC383370Eto, InterfaceC1968107ga, InterfaceC1964307fy, InterfaceC21013084y<Aweme> {
    public AbstractC546470LOo b;
    public final MutableSharedFlow<Pair<List<Aweme>, DataChangeReason>> c = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final MutableStateFlow<LoadingState> d = StateFlowKt.MutableStateFlow(LoadingState.IDLE);
    public final C0LPQ e = new C0LPQ(CoroutineExceptionHandler.Key, this);
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C21629419e5 j;

    @Override // X.InterfaceC1968107ga
    public final /* synthetic */ boolean Bq(InterfaceC1021000cZD interfaceC1021000cZD) {
        return false;
    }

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC1964307fy
    public final C083V Q7(DeleteParams deleteParams) {
        return null;
    }

    public final LoadingState LJIL() {
        return this.d.getValue();
    }

    public final int LJJ() {
        return LJIJJLI().size();
    }

    public final List<Aweme> LJIJJLI() {
        List<Aweme> items;
        AbstractFeedAdapter abstractFeedAdapter = LJIILL().R90().mAdapter;
        if (abstractFeedAdapter == null || (items = abstractFeedAdapter.getItems()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return items;
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        C20123413hl.LJFF(C549580LaD.LIZ(LJIILL()));
        InterfaceC549570LaC interfaceC549570LaCLJIILL = LJIILL();
        Intrinsics.checkNotNull(interfaceC549570LaCLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
        List<Aweme> listLJIJJ = LJIJJ(((UltraDetailFeedContextImpl) interfaceC549570LaCLJIILL).c.LIZLLL);
        ArrayList arrayList = (ArrayList) listLJIJJ;
        if (!(!arrayList.isEmpty())) {
            LJIILIIL(RequestType.REFRESH, MapsKt__MapsKt.emptyMap());
            LJIILL().kV().LJJII().showLoading();
        } else {
            BuildersKt__Builders_commonKt.launch$default(LJIILL().LLJIJIL(), null, null, new RepositoryComponent$onPageInitCompleted$1(this, listLJIJJ, null), 3, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data init initData.Size ");
        sb.append(arrayList.size());
        C546670LPi.LIZ("Repository", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1968107ga
    public final boolean VE() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkLoadMore ");
        AbstractC546470LOo abstractC546470LOo = this.b;
        AbstractC546470LOo abstractC546470LOo2 = null;
        if (abstractC546470LOo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSource");
            abstractC546470LOo = null;
        }
        sb.append(abstractC546470LOo.LJIL());
        sb.append("  loadingState ");
        sb.append(LJIL());
        C546670LPi.LIZIZ("Repository", StringBuilderCache.release(sb));
        AbstractC546470LOo abstractC546470LOo3 = this.b;
        if (abstractC546470LOo3 != null) {
            abstractC546470LOo2 = abstractC546470LOo3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("dataSource");
        }
        if (abstractC546470LOo2.LJIL() && LJIL() == LoadingState.IDLE) {
            LJIILIIL(RequestType.LOAD_MORE, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trigger_method", TriggerMethod.AUTO)));
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1964307fy
    public final C083V FR(String str) {
        boolean zDeleteItem = deleteItem(str);
        C083V c083v = new C083V();
        c083v.LIZ(zDeleteItem ? 1 : 0);
        return c083v;
    }

    @Override // X.InterfaceC1964307fy
    public final boolean PU(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return deleteItem(aweme.getAid());
    }

    public final void LJJI(Function2<? super List<? extends Aweme>, ? super DataChangeReason, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(LJIILL().LLJIJIL(), null, null, new RepositoryComponent$observeDataChange$1(this, action, null), 3, null);
    }

    public final void LJJIFFI(Function1<? super LoadingState, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlowKt.launchIn(FlowKt.onEach(this.d, new RepositoryComponent$observeLoadingState$1(action, null)), LJIILL().LLJIJIL());
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        List<Aweme> list = insertParam.toInsertList;
        int i = insertParam.position;
        if (list != null && !list.isEmpty() && i >= 0 && i <= LJJ()) {
            LJJIII(new ALambdaS117S0101000_13(i, (int) list, (List<Aweme>) 3));
        }
    }

    @Override // X.InterfaceC1964307fy
    public final boolean deleteItem(final String str) {
        if (str == null) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LJJIII(new Function1<List<Aweme>, Unit>() { // from class: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent.deleteItem.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Aweme> list) {
                List<Aweme> updateData = list;
                Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
                String str2 = str;
                Iterator<T> it = updateData.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), str2)) {
                        if (next != null) {
                            booleanRef.element = true;
                            updateData.remove(next);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
        return booleanRef.element;
    }

    @Override // X.InterfaceC1964307fy
    public final C083V N6(final String str) {
        if (str != null && str.length() != 0) {
            C083V c083v = new C083V();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LJJIII(new Function1<List<Aweme>, Unit>() { // from class: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$deleteByUidP$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<Aweme> list) {
                    List<Aweme> updateData = list;
                    Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    final String str2 = str;
                    booleanRef2.element = CollectionsKt__MutableCollectionsKt.removeAll((List) updateData, (Function1) new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$deleteByUidP$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme) {
                            Aweme it = aweme;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(Intrinsics.areEqual(it.getAuthorUid(), str2));
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            c083v.LIZ(booleanRef.element ? 1 : 0);
            return c083v;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(kotlin.jvm.functions.Function1<? super java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>, kotlin.Unit> r11) {
        /*
            r10 = this;
            java.lang.String r0 = "modifyBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r1 = "Repository"
            java.lang.String r0 = "perform updateData"
            X.C546670LPi.LIZ(r1, r0)
            java.util.List r0 = r10.LJIJJLI()
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r0)
            r11.invoke(r2)
            X.0LaC r0 = r10.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            int r1 = r0.LJIJJLI()
            int r0 = r2.size()
            r3 = 1
            int r0 = r0 - r3
            r5 = 0
            if (r1 >= r0) goto La5
            X.0LaC r0 = r10.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            int r0 = r0.LJIJJLI()
            java.lang.Object r0 = r2.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            X.0LaC r0 = r10.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIJJ()
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getAid()
        L54:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La5
            X.0LaC r0 = r10.LJIILL()
            X.0LNm r0 = r0.R90()
            r0.doUnSelect()
        L65:
            X.0LaC r0 = r10.LJIILL()
            androidx.lifecycle.LifecycleCoroutineScope r4 = r0.LLJIJIL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$updateData$1 r7 = new com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$updateData$1
            r7.<init>(r10, r2, r5)
            r8 = 3
            r6 = r5
            r9 = r5
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            if (r3 == 0) goto La2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto La2
            X.0LaC r0 = r10.LJIILL()
            X.0LNm r0 = r0.R90()
            r0.onPageSelected()
            X.0LaC r0 = r10.LJIILL()
            X.0LNm r1 = r0.R90()
            X.0LaC r0 = r10.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            int r0 = r0.LJIJJLI()
            r1.invokeSelectCallback(r0)
        La2:
            return
        La3:
            r0 = r5
            goto L54
        La5:
            r3 = 0
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent.LJJIII(kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0010 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00cd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJIJJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r10) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent.LJIJJ(java.util.List):java.util.List");
    }

    @Override // X.InterfaceC383370Eto
    public final void LJIILIIL(RequestType requestType, Map<String, ? extends Object> extraParam) {
        LoadingState loadingState;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequest requestType :");
        sb.append(requestType);
        sb.append("  extraParam ");
        sb.append(extraParam);
        C546670LPi.LIZ("Repository", StringBuilderCache.release(sb));
        if (!NetworkUtils.isNetworkAvailable(LJIILL().getActivity())) {
            DmtToast.makeNegativeToast(LJIILL().getActivity(), R.string.network_unavailable).show();
            LJIILL().M70(new C546490LOq(requestType), IDispatcher.EventType.NONE);
            return;
        }
        if (LJIL() != LoadingState.IDLE) {
            C546670LPi.LIZ("Repository", "isRequesting");
            return;
        }
        MutableStateFlow<LoadingState> mutableStateFlow = this.d;
        int i = C546540LOv.LIZIZ[requestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    loadingState = LoadingState.LOADING_LATEST;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                loadingState = LoadingState.LOADING_MORE;
            }
        } else {
            loadingState = LoadingState.REFRESHING;
        }
        mutableStateFlow.setValue(loadingState);
        BuildersKt__Builders_commonKt.launch$default(LJIILL().LLJIJIL(), this.e.plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, new RepositoryComponent$doRequest$1(requestType, this, extraParam, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJII(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r9, boolean r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$processLoadMoreResult$1
            if (r0 == 0) goto L2a
            r5 = r11
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$processLoadMoreResult$1 r5 = (com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$processLoadMoreResult$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2a
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 1
            r6 = 2
            if (r0 == 0) goto L3c
            if (r0 == r7) goto L30
            if (r0 == r6) goto L30
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2a:
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$processLoadMoreResult$1 r5 = new com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$processLoadMoreResult$1
            r5.<init>(r8, r11)
            goto L12
        L30:
            java.lang.Object r9 = r5.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent r2 = (com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L97
        L3c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List r3 = r8.LJIJJ(r9)
            r0 = r3
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5c
            X.0LaC r2 = r8.LJIILL()
            X.0LOq r1 = new X.0LOq
            com.ss.android.ugc.aweme.detail.ultra.context.RequestType r0 = com.ss.android.ugc.aweme.detail.ultra.context.RequestType.LOAD_MORE
            r1.<init>(r0)
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
            r2.M70(r1, r0)
        L5c:
            java.util.List r0 = r8.LJIJJLI()
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            java.util.List r3 = kotlin.collections.CollectionsKt.plus(r0, r3)
            if (r10 == 0) goto L80
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Pair<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>, com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason>> r2 = r8.c
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason r0 = com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason.LOAD_MORE_AUTO
            r1.<init>(r3, r0)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r7
            java.lang.Object r0 = r2.emit(r1, r5)
            if (r0 != r4) goto L96
            return r4
        L80:
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Pair<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>, com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason>> r2 = r8.c
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason r0 = com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason.LOAD_MORE_MANUAL
            r1.<init>(r3, r0)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r6
            java.lang.Object r0 = r2.emit(r1, r5)
            if (r0 != r4) goto L96
            return r4
        L96:
            r2 = r8
        L97:
            X.0LaC r0 = r2.LJIILL()
            X.0LNm r0 = r0.R90()
            com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot r1 = r0.mFeedComponentsRoot
            X.0LOo r0 = r2.b
            if (r0 != 0) goto Lab
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        Lab:
            boolean r0 = r0.LJIL()
            r1.LJJLIIIJJI(r9, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent.LJJII(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
