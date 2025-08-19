package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C084A;
import X.C0LRZ;
import X.C2262441DaB;
import X.C546840LPz;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabVideoManageViewModel$doDeleteRequestOpt$2", f = "CollectTabVideoManageViewModel.kt", i = {}, l = {115, 116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CollectTabVideoManageViewModel$doDeleteRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $aids;
    public final /* synthetic */ List<Aweme> $data;
    public final /* synthetic */ JsonObject $jsonObject;
    public final /* synthetic */ C2262441DaB $model;
    public int label;
    public final /* synthetic */ C546840LPz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CollectTabVideoManageViewModel$doDeleteRequestOpt$2(C2262441DaB c2262441DaB, List<String> list, JsonObject jsonObject, C546840LPz c546840LPz, List<? extends Aweme> list2, Continuation<? super CollectTabVideoManageViewModel$doDeleteRequestOpt$2> continuation) {
        super(2, continuation);
        this.$model = c2262441DaB;
        this.$aids = list;
        this.$jsonObject = jsonObject;
        this.this$0 = c546840LPz;
        this.$data = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectTabVideoManageViewModel$doDeleteRequestOpt$2(this.$model, this.$aids, this.$jsonObject, this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabVideoManageViewModel$doDeleteRequestOpt$2$1", f = "CollectTabVideoManageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabVideoManageViewModel$doDeleteRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $data;
        public final /* synthetic */ C2262441DaB $model;
        public final /* synthetic */ C084A $response;
        public int label;
        public final /* synthetic */ C546840LPz this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C084A c084a, C546840LPz c546840LPz, C2262441DaB c2262441DaB, List<? extends Aweme> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = c084a;
            this.this$0 = c546840LPz;
            this.$model = c2262441DaB;
            this.$data = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.this$0, this.$model, this.$data, continuation);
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
                if (this.$response.LIZ() == 0) {
                    this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_SUCCESS, this.$model.getItems(), "", this.$data));
                } else {
                    this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_FAILED, this.$model.getItems(), this.$response.LIZIZ(), this.$data));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLJJJJI = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLJJJJI);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLJJJJI);
        } else {
            ResultKt.throwOnFailure(objLJJJJI);
            C2262441DaB c2262441DaB = this.$model;
            List<String> list = this.$aids;
            String string = this.$jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.label = 1;
            objLJJJJI = c2262441DaB.LJJJJI(string, list, this);
            if (objLJJJJI == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((C084A) objLJJJJI, this.this$0, this.$model, this.$data, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
