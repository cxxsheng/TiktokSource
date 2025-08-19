package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C0ZHL;
import X.C874120YAt;
import X.InterfaceC1203970hKK;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$enterAutoQueryMode$1", f = "SearchAiLegacyFeedViewModule.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchAiLegacyFeedViewModule$enterAutoQueryMode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SearchAiLegacyFeedViewModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLegacyFeedViewModule$enterAutoQueryMode$1(SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule, Continuation<? super SearchAiLegacyFeedViewModule$enterAutoQueryMode$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAiLegacyFeedViewModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiLegacyFeedViewModule$enterAutoQueryMode$1(this.this$0, continuation);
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
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$enterAutoQueryMode$1$1", f = "SearchAiLegacyFeedViewModule.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$enterAutoQueryMode$1$1, reason: invalid class name */
    /* loaded from: classes18.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ SearchAiLegacyFeedViewModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = searchAiLegacyFeedViewModule;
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
            C874120YAt c874120YAt;
            Object obj2;
            Object next;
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
                C0ZHL c0zhlB0 = this.this$0.B0();
                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        obj2 = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC1203970hKK) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC1203970hKK) {
                        obj2 = next;
                    }
                    InterfaceC1203970hKK interfaceC1203970hKK = (InterfaceC1203970hKK) obj2;
                    if (interfaceC1203970hKK != null) {
                        boolean zS0 = this.this$0.S0();
                        this.label = 1;
                        if (interfaceC1203970hKK.LLJLL(false, true, zS0, true, false, null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            final SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule = this.this$0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hK2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0ZHL c0zhlB02;
                    C874120YAt c874120YAt2;
                    Object next2;
                    C1197360h9f c1197360h9fLJ = C1203760hJz.LJ();
                    Object obj3 = null;
                    if (c1197360h9fLJ != null && c1197360h9fLJ.LJIIJ != null) {
                        searchAiLegacyFeedViewModule.U0();
                    }
                    FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) C899950ZCc.LIZ.LJI().getFlatList());
                    if (feedStructModel != null && (c0zhlB02 = searchAiLegacyFeedViewModule.B0()) != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
                        Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (next2 instanceof InterfaceC1203810hK4) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        if (next2 instanceof InterfaceC1203810hK4) {
                            obj3 = next2;
                        }
                        InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) obj3;
                        if (interfaceC1203810hK4 != null) {
                            interfaceC1203810hK4.Q(feedStructModel);
                        }
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }
}
