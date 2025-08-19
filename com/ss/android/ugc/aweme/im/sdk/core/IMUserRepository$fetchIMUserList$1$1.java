package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FS6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Pair;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUserList$1$1", f = "IMUserRepository.kt", i = {}, l = {1943}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$fetchIMUserList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>>, Object> {
    public final /* synthetic */ Function1<Pair<? extends List<? extends IMUser>, String>, Unit> $oldUserCallBack;
    public final /* synthetic */ List<String> $secUidList;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserRepository$fetchIMUserList$1$1(List<String> list, String str, Function1<? super Pair<? extends List<? extends IMUser>, String>, Unit> function1, Continuation<? super IMUserRepository$fetchIMUserList$1$1> continuation) {
        super(2, continuation);
        this.$secUidList = list;
        this.$source = str;
        this.$oldUserCallBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$fetchIMUserList$1$1(this.$secUidList, this.$source, this.$oldUserCallBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<? extends IMUser>, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, String>> continuation) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$secUidList, this.$source, this.$oldUserCallBack, null);
            this.label = 1;
            obj = SupervisorKt.supervisorScope(anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUserList$1$1$1", f = "IMUserRepository.kt", i = {0}, l = {1944}, m = "invokeSuspend", n = {"$this$supervisorScope"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUserList$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>>, Object> {
        public final /* synthetic */ Function1<Pair<? extends List<? extends IMUser>, String>, Unit> $oldUserCallBack;
        public final /* synthetic */ List<String> $secUidList;
        public final /* synthetic */ String $source;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<String> list, String str, Function1<? super Pair<? extends List<? extends IMUser>, String>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$secUidList = list;
            this.$source = str;
            this.$oldUserCallBack = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$secUidList, this.$source, this.$oldUserCallBack, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<? extends IMUser>, String>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, String>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUserList$1$1$1$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUserList$1$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<Pair<? extends List<? extends IMUser>, String>, Unit> $oldUserCallBack;
            public final /* synthetic */ List<String> $secUidList;
            public final /* synthetic */ String $source;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02841(List<String> list, Function1<? super Pair<? extends List<? extends IMUser>, String>, Unit> function1, String str, Continuation<? super C02841> continuation) {
                super(2, continuation);
                this.$secUidList = list;
                this.$oldUserCallBack = function1;
                this.$source = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02841(this.$secUidList, this.$oldUserCallBack, this.$source, continuation);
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
                    IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                    List<String> list = this.$secUidList;
                    iMUserRepository.getClass();
                    Pair<? extends List<? extends IMUser>, String> pairLJIIIIZZ = IMUserRepository.LJIIIIZZ(list);
                    this.$oldUserCallBack.invoke(pairLJIIIIZZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchIMUserList, from: uc - old, uidList: ");
                    sb.append(this.$secUidList);
                    sb.append(", source = ");
                    sb.append(this.$source);
                    sb.append(", old = ");
                    sb.append(IMUserRepository.LJJJI(pairLJIIIIZZ.getFirst()));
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
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, IMUserRepository.LJJIIJ(false).plus(IMUserRepository.LJIIJJI), null, new IMUserRepository$fetchIMUserList$1$1$1$newList$1(this.$secUidList, this.$source, null), 2, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Pair pair = (Pair) obj;
            IMContactAdaptDataLayer.LIZ.getClass();
            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                IMUserRepository.LIZ.getClass();
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, IMUserRepository.LJJIIJ(false).plus(IMUserRepository.LJIIJJI), null, new C02841(this.$secUidList, this.$oldUserCallBack, this.$source, null), 2, null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchIMUserList, from: uc - new , uidList: ");
            sb.append(this.$secUidList);
            sb.append(", source = ");
            sb.append(this.$source);
            sb.append(", new = ");
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            List list = (List) pair.getFirst();
            iMUserRepository.getClass();
            sb.append(IMUserRepository.LJJJI(list));
            C0FS6.LJFF(StringBuilderCache.release(sb));
            return pair;
        }
    }
}
