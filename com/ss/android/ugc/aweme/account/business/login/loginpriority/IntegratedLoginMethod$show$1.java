package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C0VE7;
import X.C0X1W;
import X.C409001bh;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1", f = "IntegratedLoginMethod.kt", i = {1, 2, 3, 5}, l = {55, GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 64, 65, 74, 75, 87}, m = "invokeSuspend", n = {"trustedUserList", "$this$launch", "$this$launch", "trustedUserList"}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes13.dex */
public final class IntegratedLoginMethod$show$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ DowngradeType $downgradeType;
    public final /* synthetic */ BaseAccountLoginFragment $fragment;
    public final /* synthetic */ Ref.ObjectRef<Deferred<List<C0VE7>>> $getAccountShareInfoWrapperTask;
    public final /* synthetic */ Ref.ObjectRef<Deferred<List<TrustedEnvFragmentConfig>>> $getTrustUserTask;
    public final /* synthetic */ boolean $isStart;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ IntegratedLoginMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedLoginMethod$show$1(Ref.ObjectRef<Deferred<List<TrustedEnvFragmentConfig>>> objectRef, Ref.ObjectRef<Deferred<List<C0VE7>>> objectRef2, IntegratedLoginMethod integratedLoginMethod, Bundle bundle, BaseAccountLoginFragment baseAccountLoginFragment, boolean z, DowngradeType downgradeType, Continuation<? super IntegratedLoginMethod$show$1> continuation) {
        super(2, continuation);
        this.$getTrustUserTask = objectRef;
        this.$getAccountShareInfoWrapperTask = objectRef2;
        this.this$0 = integratedLoginMethod;
        this.$bundle = bundle;
        this.$fragment = baseAccountLoginFragment;
        this.$isStart = z;
        this.$downgradeType = downgradeType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IntegratedLoginMethod$show$1 integratedLoginMethod$show$1 = new IntegratedLoginMethod$show$1(this.$getTrustUserTask, this.$getAccountShareInfoWrapperTask, this.this$0, this.$bundle, this.$fragment, this.$isStart, this.$downgradeType, continuation);
        integratedLoginMethod$show$1.L$0 = obj;
        return integratedLoginMethod$show$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1$1", f = "IntegratedLoginMethod.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TrustedEnvFragmentConfig>>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Deferred<List<TrustedEnvFragmentConfig>>> $getTrustUserTask;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<Deferred<List<TrustedEnvFragmentConfig>>> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$getTrustUserTask = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$getTrustUserTask, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TrustedEnvFragmentConfig>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<TrustedEnvFragmentConfig>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TrustedEnvFragmentConfig>> continuation) {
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
                AccountLog.LIZIZ("getTrustUserTask  getTrustUsers start");
                Deferred<List<TrustedEnvFragmentConfig>> deferred = this.$getTrustUserTask.element;
                if (deferred != null) {
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (obj != null) {
                return obj;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1$2", f = "IntegratedLoginMethod.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C0VE7>>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Deferred<List<C0VE7>>> $getAccountShareInfoWrapperTask;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<Deferred<List<C0VE7>>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$getAccountShareInfoWrapperTask = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$getAccountShareInfoWrapperTask, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C0VE7>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<C0VE7>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C0VE7>> continuation) {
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
                AccountLog.LIZIZ("getAccountShareInfoWrapperTask getAccountShareInfoWrapper start");
                Deferred<List<C0VE7>> deferred = this.$getAccountShareInfoWrapperTask.element;
                if (deferred != null) {
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (obj != null) {
                return obj;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1$4", f = "IntegratedLoginMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bundle $bundle;
        public final /* synthetic */ DowngradeType $downgradeType;
        public final /* synthetic */ BaseAccountLoginFragment $fragment;
        public final /* synthetic */ boolean $isStart;
        public final /* synthetic */ List<IntegratedUser> $list;
        public int label;
        public final /* synthetic */ IntegratedLoginMethod this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(List<IntegratedUser> list, Bundle bundle, BaseAccountLoginFragment baseAccountLoginFragment, IntegratedLoginMethod integratedLoginMethod, boolean z, DowngradeType downgradeType, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$list = list;
            this.$bundle = bundle;
            this.$fragment = baseAccountLoginFragment;
            this.this$0 = integratedLoginMethod;
            this.$isStart = z;
            this.$downgradeType = downgradeType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$list, this.$bundle, this.$fragment, this.this$0, this.$isStart, this.$downgradeType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BaseAccountLoginFragment baseAccountLoginFragment;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$list.isEmpty()) {
                    Bundle bundle = this.$bundle;
                    if (bundle == null && ((baseAccountLoginFragment = this.$fragment) == null || (bundle = baseAccountLoginFragment.getArguments()) == null)) {
                        bundle = new Bundle();
                    }
                    bundle.putParcelableArrayList("integrated_user_list", C409001bh.LIZ(this.$list));
                    this.this$0.LJII(this.$fragment, this.$isStart, this.$downgradeType, bundle);
                } else {
                    this.this$0.LIZIZ(this.$fragment, this.$isStart, this.$downgradeType, this.$bundle);
                }
                C0X1W.LIZ(this.this$0.LIZ.w4());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0281 A[LOOP:4: B:99:0x0279->B:101:0x0281, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f6 A[PHI: r14
      0x02f6: PHI (r14v4 java.lang.String) = (r14v0 java.lang.String), (r14v5 java.lang.String) binds: [B:121:0x02f4, B:119:0x02f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02fa A[PHI: r14
      0x02fa: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:121:0x02f4, B:123:0x02f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fe A[PHI: r14 r15
      0x02fe: PHI (r14v1 java.lang.String) = (r14v3 java.lang.String), (r14v4 java.lang.String) binds: [B:125:0x02fc, B:123:0x02f8] A[DONT_GENERATE, DONT_INLINE]
      0x02fe: PHI (r15v0 java.lang.String) = (r15v2 java.lang.String), (r15v3 java.lang.String) binds: [B:125:0x02fc, B:123:0x02f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0321 A[LOOP:7: B:133:0x031b->B:135:0x0321, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c1 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$show$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
