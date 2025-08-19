package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FS6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.SupervisorKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUser$1$1", f = "IMUserRepository.kt", i = {}, l = {1891}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$fetchIMUser$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
    public final /* synthetic */ Function1<IMUser, Unit> $oldUserCallBack;
    public final /* synthetic */ UserRequestParam $p;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserRepository$fetchIMUser$1$1(UserRequestParam userRequestParam, Function1<? super IMUser, Unit> function1, Continuation<? super IMUserRepository$fetchIMUser$1$1> continuation) {
        super(2, continuation);
        this.$p = userRequestParam;
        this.$oldUserCallBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$fetchIMUser$1$1(this.$p, this.$oldUserCallBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$p, this.$oldUserCallBack, null);
            this.label = 1;
            obj = SupervisorKt.supervisorScope(anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUser$1$1$1", f = "IMUserRepository.kt", i = {0}, l = {1892}, m = "invokeSuspend", n = {"$this$supervisorScope"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUser$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
        public final /* synthetic */ Function1<IMUser, Unit> $oldUserCallBack;
        public final /* synthetic */ UserRequestParam $p;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(UserRequestParam userRequestParam, Function1<? super IMUser, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$p = userRequestParam;
            this.$oldUserCallBack = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$p, this.$oldUserCallBack, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUser$1$1$1$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUser$1$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IMUser $new;
            public final /* synthetic */ Function1<IMUser, Unit> $oldUserCallBack;
            public final /* synthetic */ UserRequestParam $p;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02831(UserRequestParam userRequestParam, Function1<? super IMUser, Unit> function1, IMUser iMUser, Continuation<? super C02831> continuation) {
                super(2, continuation);
                this.$p = userRequestParam;
                this.$oldUserCallBack = function1;
                this.$new = iMUser;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02831(this.$p, this.$oldUserCallBack, this.$new, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String strLJJJ;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                    UserRequestParam userRequestParam = this.$p;
                    iMUserRepository.getClass();
                    IMUser iMUserLJIIIZ = IMUserRepository.LJIIIZ(userRequestParam);
                    this.$oldUserCallBack.invoke(iMUserLJIIIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchIMUser, from: uc - old, uid: ");
                    sb.append(this.$p.LIZ);
                    sb.append(", secUid: ");
                    sb.append(this.$p.LIZIZ);
                    sb.append(", source = ");
                    sb.append(this.$p.LJ);
                    sb.append(", old = ");
                    if (iMUserLJIIIZ != null) {
                        strLJJJ = IMUserRepository.LJJJ(iMUserLJIIIZ);
                    } else {
                        strLJJJ = null;
                    }
                    sb.append(strLJJJ);
                    C0FS6.LJFF(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String strLJJJ = null;
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                IMUserRepository.LIZ.getClass();
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, IMUserRepository.LJJIIJ(false).plus(IMUserRepository.LJIIJJI), null, new IMUserRepository$fetchIMUser$1$1$1$new$1(this.$p, null), 2, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IMUser iMUser = (IMUser) obj;
            IMContactAdaptDataLayer.LIZ.getClass();
            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                IMUserRepository.LIZ.getClass();
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, IMUserRepository.LJJIIJ(false).plus(IMUserRepository.LJIIJJI), null, new C02831(this.$p, this.$oldUserCallBack, iMUser, null), 2, null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchIMUser, from: uc - new, uid: ");
            sb.append(this.$p.LIZ);
            sb.append(", secUid: ");
            sb.append(this.$p.LIZIZ);
            sb.append(", source = ");
            sb.append(this.$p.LJ);
            sb.append(", new = ");
            if (iMUser != null) {
                IMUserRepository.LIZ.getClass();
                strLJJJ = IMUserRepository.LJJJ(iMUser);
            }
            sb.append(strLJJJ);
            C0FS6.LJFF(StringBuilderCache.release(sb));
            return iMUser;
        }
    }
}
