package com.ss.android.ugc.aweme.im.search.coordinator;

import X.C546620LPd;
import X.C559670LqU;
import com.ss.android.ugc.aweme.im.search.ui.LoadMoreStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$loadMoreConversationMsg$1", f = "SearchCoordinator.kt", i = {}, l = {290, 291}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SearchCoordinator$loadMoreConversationMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $key;
    public int label;
    public final /* synthetic */ SearchCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCoordinator$loadMoreConversationMsg$1(SearchCoordinator searchCoordinator, String str, Continuation<? super SearchCoordinator$loadMoreConversationMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = searchCoordinator;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchCoordinator$loadMoreConversationMsg$1(this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$loadMoreConversationMsg$1$1", f = "SearchCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$loadMoreConversationMsg$1$1, reason: invalid class name */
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
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$event.LJIIIZ) {
                    this.this$0.LJII.setValue(LoadMoreStatus.LOAD_SUCCESS);
                } else {
                    this.this$0.LJII.setValue(LoadMoreStatus.LOAD_SUCCESS_AND_OVER);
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.coordinator.SearchCoordinator$loadMoreConversationMsg$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
