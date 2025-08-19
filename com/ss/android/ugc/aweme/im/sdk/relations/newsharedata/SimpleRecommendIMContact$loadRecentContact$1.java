package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata;

import X.C0FQF;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1", f = "SimpleRecommendIMContact.kt", i = {1, 1, 1, 1}, l = {52, 71, 89, 97}, m = "invokeSuspend", n = {"monitotrData", "parser", "list", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes54.dex */
public final class SimpleRecommendIMContact$loadRecentContact$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IImContactService.ILoadCallback $callback;
    public final /* synthetic */ int $count;
    public final /* synthetic */ boolean $isEmptyWhenOnlySelf;
    public final /* synthetic */ C0FQF $monitotr;
    public final /* synthetic */ RelationFilterParams $parameters;
    public final /* synthetic */ String $source;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleRecommendIMContact$loadRecentContact$1(RelationFilterParams relationFilterParams, String str, int i, C0FQF c0fqf, boolean z, IImContactService.ILoadCallback iLoadCallback, Continuation<? super SimpleRecommendIMContact$loadRecentContact$1> continuation) {
        super(2, continuation);
        this.$parameters = relationFilterParams;
        this.$source = str;
        this.$count = i;
        this.$monitotr = c0fqf;
        this.$isEmptyWhenOnlySelf = z;
        this.$callback = iLoadCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleRecommendIMContact$loadRecentContact$1(this.$parameters, this.$source, this.$count, this.$monitotr, this.$isEmptyWhenOnlySelf, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1$4", f = "SimpleRecommendIMContact.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IImContactService.ILoadCallback $callback;
        public final /* synthetic */ Exception $e;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(IImContactService.ILoadCallback iLoadCallback, Exception exc, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$callback = iLoadCallback;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$callback, this.$e, continuation);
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
                this.$callback.onLoadError(this.$e);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1$1", f = "SimpleRecommendIMContact.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IImContactService.ILoadCallback $callback;
        public final /* synthetic */ C0FQF $monitotr;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0FQF c0fqf, IImContactService.ILoadCallback iLoadCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$monitotr = c0fqf;
            this.$callback = iLoadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$monitotr, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IImShareService shareService;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$monitotr.LIZIZ(0);
                IIMInternalService iIMInternalService = IMInternalProxy.get();
                if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
                    shareService.LJIIJJI();
                }
                this.$callback.onLoadSuccess(new ArrayList());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1$3", f = "SimpleRecommendIMContact.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IImContactService.ILoadCallback $callback;
        public final /* synthetic */ Ref.ObjectRef<List<IMContact>> $list;
        public final /* synthetic */ C0FQF $monitotr;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C0FQF c0fqf, Ref.ObjectRef<List<IMContact>> objectRef, IImContactService.ILoadCallback iLoadCallback, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$monitotr = c0fqf;
            this.$list = objectRef;
            this.$callback = iLoadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$monitotr, this.$list, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IImShareService shareService;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$monitotr.LIZIZ(this.$list.element.size());
                IIMInternalService iIMInternalService = IMInternalProxy.get();
                if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
                    shareService.LJIIJJI();
                }
                this.$callback.onLoadSuccess(this.$list.element);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x012d A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:11:0x001c, B:28:0x00b9, B:29:0x00bc, B:31:0x00f4, B:33:0x00fe, B:35:0x010a, B:37:0x012d, B:38:0x0139, B:40:0x0145, B:41:0x014f, B:42:0x0186, B:44:0x018c, B:45:0x019a, B:21:0x005f, B:22:0x0062, B:14:0x0037, B:16:0x003d, B:18:0x0043, B:24:0x0065), top: B:62:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:11:0x001c, B:28:0x00b9, B:29:0x00bc, B:31:0x00f4, B:33:0x00fe, B:35:0x010a, B:37:0x012d, B:38:0x0139, B:40:0x0145, B:41:0x014f, B:42:0x0186, B:44:0x018c, B:45:0x019a, B:21:0x005f, B:22:0x0062, B:14:0x0037, B:16:0x003d, B:18:0x0043, B:24:0x0065), top: B:62:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018c A[Catch: Exception -> 0x01e9, LOOP:0: B:42:0x0186->B:44:0x018c, LOOP_END, TryCatch #0 {Exception -> 0x01e9, blocks: (B:11:0x001c, B:28:0x00b9, B:29:0x00bc, B:31:0x00f4, B:33:0x00fe, B:35:0x010a, B:37:0x012d, B:38:0x0139, B:40:0x0145, B:41:0x014f, B:42:0x0186, B:44:0x018c, B:45:0x019a, B:21:0x005f, B:22:0x0062, B:14:0x0037, B:16:0x003d, B:18:0x0043, B:24:0x0065), top: B:62:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e8  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v75, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$loadRecentContact$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
