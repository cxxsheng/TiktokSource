package com.ss.android.ugc.aweme.mate.matelist.search;

import X.C0EZB;
import X.C375070EgQ;
import X.InterfaceC375080EgR;
import com.bytedance.ies.ezlist.ext.nopaging.EzNoPagingListViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes54.dex */
public final class MateSearchVM extends EzNoPagingListViewModel<C375070EgQ> {
    public static final /* synthetic */ int h = 0;
    public Job e;
    public Function0<? extends List<? extends InterfaceC375080EgR>> g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(298));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(299));

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel, com.bytedance.ies.ezviewmodel.EzViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default((CoroutineScope) this.d.getValue(), null, 1, null);
    }

    public static void el1(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "friends_list");
        eventMapBuilderNewBuilder.appendParam("search_keyword", keyword);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM", "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM", "mobSearch", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bl1(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$clearSearch$1
            if (r0 == 0) goto L59
            r7 = r9
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$clearSearch$1 r7 = (com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$clearSearch$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L59
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 0
            r3 = 2
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 == r1) goto L2a
            if (r0 != r3) goto L5f
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            java.lang.Object r1 = r7.L$0
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM r1 = (com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.Job r0 = r8.e
            if (r0 == 0) goto L3c
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r1, r2)
        L3c:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r7.L$0 = r8
            r7.label = r1
            java.lang.Object r0 = r8.cl1(r0, r4, r7)
            if (r0 != r5) goto L4b
            return r5
        L4b:
            r1 = r8
        L4c:
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchResultState r0 = com.ss.android.ugc.aweme.mate.matelist.search.MateSearchResultState.Idle
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r0 = r1.dl1(r0, r4, r7)
            if (r0 != r5) goto L27
            return r5
        L59:
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$clearSearch$1 r7 = new com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$clearSearch$1
            r7.<init>(r8, r9)
            goto L12
        L5f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM.bl1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object dl1(MateSearchResultState mateSearchResultState, boolean z, Continuation<? super Unit> continuation) {
        Object objEmit = ((MutableSharedFlow) this.f.getValue()).emit(new C0EZB(mateSearchResultState, z), continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    public final Object cl1(List<C375070EgQ> list, boolean z, Continuation<? super Unit> continuation) {
        MateSearchResultState mateSearchResultState;
        getData().LIZIZ(null, list, false, false);
        if (z) {
            if (!list.isEmpty()) {
                mateSearchResultState = MateSearchResultState.NotEmpty;
            } else {
                mateSearchResultState = MateSearchResultState.Empty;
            }
            Object objDl1 = dl1(mateSearchResultState, true, continuation);
            if (objDl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objDl1;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
