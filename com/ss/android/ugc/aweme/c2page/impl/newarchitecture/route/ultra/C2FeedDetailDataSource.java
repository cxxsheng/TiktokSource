package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra;

import X.AbstractC546470LOo;
import X.C0M1X;
import X.C1BH6;
import X.C407720Frz;
import X.C551130Lci;
import X.C552300Leb;
import X.InterfaceC551120Lch;
import X.InterfaceC551280Lcx;
import X.InterfaceC552180LeP;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.context.LoadingState;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class C2FeedDetailDataSource extends AbstractC546470LOo implements InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>, InterfaceC551280Lcx {
    public final C0M1X b;
    public boolean c;
    public final MutableSharedFlow<List<Aweme>> d;
    public final Set<String> e;
    public final Lazy f;

    @Override // X.AbstractC546470LOo
    public final boolean LJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJJ(this.b.nl1());
        if (C552300Leb.LIZJ((Aweme) LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 110)).getValue())) {
            this.c = true;
            LJIILL().kV().LJJII().showLoading();
        }
        this.b.Il1(this);
        LJIILL().Fu0().LJJI(new ALambdaS950S0100000_13(this, 13));
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC552180LeP
    public final void onRequestFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        BuildersKt__Builders_commonKt.launch$default(LJIILL().LLJIJIL(), null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2FeedDetailDataSource$afterRequest$3", f = "C2FeedDetailDataSource.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2FeedDetailDataSource$afterRequest$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FeedItemList $response;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(FeedItemList feedItemList, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$response = feedItemList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2FeedDetailDataSource.this.new AnonymousClass3(this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Aweme> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2FeedDetailDataSource c2FeedDetailDataSource = C2FeedDetailDataSource.this;
                MutableSharedFlow<List<Aweme>> mutableSharedFlow = c2FeedDetailDataSource.d;
                FeedItemList feedItemList = this.$response;
                if (feedItemList == null || (listEmptyList = feedItemList.getItems()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<Aweme> listLJJ = c2FeedDetailDataSource.LJJ(listEmptyList);
                this.label = 1;
                if (mutableSharedFlow.emit(listLJJ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2FeedDetailDataSource$onRequestFailed$1", f = "C2FeedDetailDataSource.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2FeedDetailDataSource$onRequestFailed$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2FeedDetailDataSource.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<List<Aweme>> mutableSharedFlow = C2FeedDetailDataSource.this.d;
                List<Aweme> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                this.label = 1;
                if (mutableSharedFlow.emit(listEmptyList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public C2FeedDetailDataSource(C0M1X flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.b = flow;
        this.d = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.e = new LinkedHashSet();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 109));
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        MutableStateFlow<Map<Integer, C0M1X>> mutableStateFlow;
        Map<Integer, C0M1X> value;
        Intrinsics.checkNotNullParameter(type, "type");
        C0M1X c0m1x = this.b;
        c0m1x.reset();
        c0m1x.D = 0;
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.f.getValue();
        if (c2AcViewModel != null && (mutableStateFlow = c2AcViewModel.b) != null && (value = mutableStateFlow.getValue()) != null) {
            value.remove(Integer.valueOf(this.b.U));
        }
        C2VariableStore.INSTANCE.getClass();
        C2VariableStore.LJIJJ(null, "homepage_square", "");
    }

    public final List<Aweme> LJJ(List<? extends Aweme> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Aweme aweme = (Aweme) obj;
            if (!CollectionsKt___CollectionsKt.contains(this.e, aweme.getAid())) {
                Set<String> set = this.e;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                set.add(aid);
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.AbstractC546470LOo
    public final Object LJIJJ(RequestType requestType, Continuation continuation) {
        if (requestType == RequestType.REFRESH) {
            this.b.qU(null);
        } else if (requestType == RequestType.LOAD_MORE) {
            this.b.rl1(null);
        }
        return FlowKt.first(this.d, continuation);
    }

    @Override // X.InterfaceC552180LeP
    public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRequest(InterfaceC551120Lch requestParams, C2FeedAbsFlow flow, FeedItemList feedItemList) {
        FeedItemList feedItemList2 = feedItemList;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(flow, "flow");
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), Boolean.TRUE) && this.c) {
            LJIILL().Fu0().LJJIII(new ALambdaS486S0200000_13(feedItemList2, this, 25));
        } else if (LJIILL().Fu0().LJIL() == LoadingState.IDLE) {
            LJIILL().Fu0().LJJIII(new ALambdaS486S0200000_13(this, feedItemList2, 26));
        } else {
            BuildersKt__Builders_commonKt.launch$default(LJIILL().LLJIJIL(), null, null, new AnonymousClass3(feedItemList2, null), 3, null);
        }
    }
}
