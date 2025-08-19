package com.ss.android.ugc.aweme.im.search.coordinator;

import X.C1857460yKL;
import X.C546620LPd;
import X.C559650LqS;
import X.C559670LqU;
import com.ss.android.ugc.aweme.im.search.ui.LoadMoreStatus;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$startSearchConversationMsg$1", f = "SearchCoordinator.kt", i = {}, l = {228, 229}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SearchCoordinator$startSearchConversationMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $keys;
    public int label;
    public final /* synthetic */ SearchCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCoordinator$startSearchConversationMsg$1(SearchCoordinator searchCoordinator, String str, Continuation<? super SearchCoordinator$startSearchConversationMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = searchCoordinator;
        this.$keys = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchCoordinator$startSearchConversationMsg$1(this.this$0, this.$keys, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$startSearchConversationMsg$1$1", f = "SearchCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$startSearchConversationMsg$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C546620LPd<C559670LqU> $event;
        public int label;
        public final /* synthetic */ SearchCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C546620LPd<C559670LqU> c546620LPd, SearchCoordinator searchCoordinator, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = c546620LPd;
            this.this$0 = searchCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int size;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<? extends C559670LqU> list = this.$event.LJIIJJI;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                int i = C1857460yKL.LJFF;
                if (i > 0 && size < i) {
                    this.this$0.LJII.setValue(LoadMoreStatus.LOAD_SUCCESS_AND_OVER);
                } else {
                    this.this$0.LJII.setValue(LoadMoreStatus.LOAD_SUCCESS);
                }
                this.this$0.LIZLLL.invoke(this.$event);
                SearchCoordinator searchCoordinator = this.this$0;
                searchCoordinator.LJ.invoke(searchCoordinator.LIZIZ().LIZLLL);
                this.this$0.LIZ.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C559650LqS c559650LqSLIZIZ = this.this$0.LIZIZ();
            String str = this.$keys;
            this.label = 1;
            obj = c559650LqSLIZIZ.LIZ(str, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((C546620LPd) obj, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
