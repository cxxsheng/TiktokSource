package com.ss.android.ugc.aweme.detail.extensions.data;

import X.C0XH2;
import X.InterfaceC2264641Ddj;
import X.InterfaceC850150XGo;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes14.dex */
public class EzListDataExtension<PARAM extends FeedParam, VALUE, P extends InterfaceC850150XGo<?, VALUE>> extends DetailFeedDataExtension<PARAM, P> implements CoroutineScope {
    public final CoroutineContext coroutineContext = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate());
    public InterfaceC850150XGo<?, VALUE> paging;

    public void handleManualPagingEvent(EzPagingEvent<VALUE> event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final InterfaceC850150XGo<?, VALUE> getPaging() {
        InterfaceC850150XGo<?, VALUE> interfaceC850150XGo = this.paging;
        if (interfaceC850150XGo != null) {
            return interfaceC850150XGo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paging");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return getPaging().r().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return getPaging().r().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return processorList(getPaging().LIZJ().LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        getPaging().p(true, 1);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        getPaging().t(true, 1);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        getPaging().LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        C0XH2 c0xh2R = getPaging().r();
        if (c0xh2R.LJ.LIZIZ() && c0xh2R.LIZJ == EzPagingLoadType.LOAD_LATEST) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        C0XH2 c0xh2R = getPaging().r();
        if (c0xh2R.LJ.LIZIZ() && c0xh2R.LIZJ == EzPagingLoadType.LOAD_MORE) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        C0XH2 c0xh2R = getPaging().r();
        if (c0xh2R.LJ.LIZIZ() && c0xh2R.LIZJ == EzPagingLoadType.REFRESH) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        if (this.paging != null) {
            getPaging().destroy();
        }
        super.onDestroy();
    }

    public final void setPaging(InterfaceC850150XGo<?, VALUE> interfaceC850150XGo) {
        Intrinsics.checkNotNullParameter(interfaceC850150XGo, "<set-?>");
        this.paging = interfaceC850150XGo;
    }

    public List<Aweme> processorList(List<? extends VALUE> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.extensions.data.EzListDataExtension$onInit$1", f = "EzListDataExtension.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detail.extensions.data.EzListDataExtension$onInit$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ EzListDataExtension<PARAM, VALUE, P> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EzListDataExtension<PARAM, VALUE, P> ezListDataExtension, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = ezListDataExtension;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<EzPagingEvent<VALUE>> flow = this.this$0.getPaging().getFlow();
                final EzListDataExtension<PARAM, VALUE, P> ezListDataExtension = this.this$0;
                FlowCollector<? super EzPagingEvent<VALUE>> flowCollector = new FlowCollector() { // from class: X.0XGt
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        EzPagingEvent ezPagingEvent = (EzPagingEvent) obj2;
                        if (ezPagingEvent instanceof C383970Eum) {
                            int i2 = C847770X7k.LIZ[((C383970Eum) ezPagingEvent).LIZIZ.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        ezListDataExtension.getDetailPageView().showLoadLatestLoading();
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    ezListDataExtension.getDetailPageView().showLoadMoreLoading();
                                }
                            } else {
                                ezListDataExtension.getDetailPageView().showLoading();
                            }
                        } else if (ezPagingEvent instanceof EzPagingEvent.Success.Refresh) {
                            EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) ezPagingEvent;
                            if (refresh.getData().isEmpty()) {
                                ezListDataExtension.getDetailPageView().showLoadEmpty();
                            } else {
                                ezListDataExtension.getDetailPageView().onRefreshResult(ezListDataExtension.processorList(refresh.getData()), refresh.LJ);
                            }
                        } else if (ezPagingEvent instanceof C0XEX) {
                            C0XEX c0xex = (C0XEX) ezPagingEvent;
                            ezListDataExtension.getDetailPageView().onLoadMoreResult(ezListDataExtension.processorList(c0xex.getData()), c0xex.LIZLLL);
                        } else if (ezPagingEvent instanceof C0XEW) {
                            C0XEW c0xew = (C0XEW) ezPagingEvent;
                            ezListDataExtension.getDetailPageView().onLoadLatestResult(ezListDataExtension.processorList(c0xew.getData()), c0xew.LIZLLL);
                        } else if (ezPagingEvent instanceof C383960Eul) {
                            C383960Eul c383960Eul = (C383960Eul) ezPagingEvent;
                            int i3 = C847770X7k.LIZ[c383960Eul.LIZJ.ordinal()];
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 == 3) {
                                        InterfaceC2264641Ddj detailPageView = ezListDataExtension.getDetailPageView();
                                        Throwable th = c383960Eul.LIZIZ;
                                        Intrinsics.checkNotNull(th, "null cannot be cast to non-null type java.lang.Exception");
                                        detailPageView.showLoadLatestError((Exception) th);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    InterfaceC2264641Ddj detailPageView2 = ezListDataExtension.getDetailPageView();
                                    Throwable th2 = c383960Eul.LIZIZ;
                                    Intrinsics.checkNotNull(th2, "null cannot be cast to non-null type java.lang.Exception");
                                    detailPageView2.showLoadMoreError((Exception) th2);
                                }
                            } else {
                                InterfaceC2264641Ddj detailPageView3 = ezListDataExtension.getDetailPageView();
                                Throwable th3 = c383960Eul.LIZIZ;
                                Intrinsics.checkNotNull(th3, "null cannot be cast to non-null type java.lang.Exception");
                                detailPageView3.showLoadError((Exception) th3);
                            }
                        } else {
                            ezListDataExtension.handleManualPagingEvent(ezPagingEvent);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        if (getInjectData() == null) {
            return false;
        }
        P injectData = getInjectData();
        Intrinsics.checkNotNull(injectData, "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.IEzPaging<*, VALUE of com.ss.android.ugc.aweme.detail.extensions.data.EzListDataExtension>");
        setPaging(injectData);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(this, null), 3, null);
        return true;
    }
}
