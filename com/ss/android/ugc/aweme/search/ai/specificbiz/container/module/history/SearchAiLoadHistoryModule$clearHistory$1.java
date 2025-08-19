package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0Z4V;
import X.C0ZHL;
import X.C1203760hJz;
import X.C1205140hMD;
import X.C874120YAt;
import X.C888150Ym2;
import X.InterfaceC1201560hGR;
import X.InterfaceC1203780hK1;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule$clearHistory$1", f = "SearchAiLoadHistoryModule.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchAiLoadHistoryModule$clearHistory$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SearchAiLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLoadHistoryModule$clearHistory$1(SearchAiLoadHistoryModule searchAiLoadHistoryModule, Continuation<? super SearchAiLoadHistoryModule$clearHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAiLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiLoadHistoryModule$clearHistory$1(this.this$0, continuation);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule$clearHistory$1$1", f = "SearchAiLoadHistoryModule.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule$clearHistory$1$1, reason: invalid class name */
    /* loaded from: classes20.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ SearchAiLoadHistoryModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchAiLoadHistoryModule searchAiLoadHistoryModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = searchAiLoadHistoryModule;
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
            Fragment fragment;
            C874120YAt c874120YAt;
            Object obj2;
            Object next;
            C1205140hMD c1205140hMD;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ;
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
                if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && C888150Ym2.LIZIZ(fragment)) {
                    this.this$0.L0().LJFF();
                    AiContextViewModel aiContextViewModel = (AiContextViewModel) this.this$0.f12027m.getValue();
                    if (aiContextViewModel != null) {
                        aiContextViewModel.Zk1();
                    }
                    C0Z4V c0z4vI0 = this.this$0.I0();
                    if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                        interfaceC1203780hK1LJ.clear();
                    }
                    SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.this$0.j.getValue();
                    if (searchAiStreamControlManageVM != null) {
                        searchAiStreamControlManageVM.Yk1();
                    }
                    C1203760hJz.LIZIZ();
                    C0ZHL c0zhlB02 = this.this$0.B0();
                    if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            obj2 = null;
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof InterfaceC1201560hGR) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next instanceof InterfaceC1201560hGR) {
                            obj2 = next;
                        }
                        InterfaceC1201560hGR interfaceC1201560hGR = (InterfaceC1201560hGR) obj2;
                        if (interfaceC1201560hGR != null) {
                            this.label = 1;
                            if (interfaceC1201560hGR.K(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
