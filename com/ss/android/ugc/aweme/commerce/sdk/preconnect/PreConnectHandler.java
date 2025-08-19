package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415800GBz;
import X.InterfaceC415660GBl;
import X.InterfaceC415770GBw;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class PreConnectHandler extends PreConnectThreadSafeStore implements InterfaceC415660GBl, ActivityStack.OnAppBackGroundListener {
    public Job c;
    public Job d;
    public long e;

    public PreConnectHandler() {
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        Lazy lazy = PreConnectServiceKt.LIZ;
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getMain().getImmediate(), new AnonymousClass1(null), 2);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        Lazy lazy = PreConnectServiceKt.LIZ;
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getMain().getImmediate(), new C2430591(null), 2);
    }

    public final void LJ() {
        try {
            Job job = this.c;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.c = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pre15.pre57", "stolasta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZLLL(IPreConnectModel iPreConnectModel) {
        Lazy lazy = PreConnectServiceKt.LIZ;
        C415800GBz.LIZ(C415800GBz.b, null, new PreConnectHandler$preConnectUrl$3(this, iPreConnectModel, null), 3);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppBackground$1", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppBackground$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreConnectHandler.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppBackground$1$2", f = "PreConnectService.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppBackground$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ PreConnectHandler this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(PreConnectHandler preConnectHandler, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = preConnectHandler;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                    this.label = 1;
                    if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                PreConnectServiceKt.LIZ("进入后台");
                this.this$0.LJ();
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PreConnectHandler.this.e = System.currentTimeMillis();
                PreConnectHandler preConnectHandler = PreConnectHandler.this;
                Job job = preConnectHandler.d;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    preConnectHandler.d = null;
                }
                PreConnectHandler preConnectHandler2 = PreConnectHandler.this;
                Lazy lazy = PreConnectServiceKt.LIZ;
                preConnectHandler2.d = C415800GBz.LIZ(C415800GBz.b, null, new AnonymousClass2(preConnectHandler2, null), 3);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppForeground$1", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppForeground$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2430591(Continuation<? super C2430591> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreConnectHandler.this.new C2430591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppForeground$1$2", f = "PreConnectService.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$onAppForeground$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ PreConnectHandler this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(PreConnectHandler preConnectHandler, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = preConnectHandler;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                    this.label = 1;
                    if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                PreConnectServiceKt.LIZ("进入前台");
                PreConnectHandler preConnectHandler = this.this$0;
                C415800GBz.LIZ(C415800GBz.b, null, new PreConnectHandler$restoreConnect$1(preConnectHandler.e, preConnectHandler, null), 3);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PreConnectHandler preConnectHandler = PreConnectHandler.this;
                Job job = preConnectHandler.d;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    preConnectHandler.d = null;
                }
                PreConnectHandler preConnectHandler2 = PreConnectHandler.this;
                Lazy lazy = PreConnectServiceKt.LIZ;
                preConnectHandler2.d = C415800GBz.LIZ(C415800GBz.b, null, new AnonymousClass2(preConnectHandler2, null), 3);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC415660GBl
    public final void LIZIZ(long j, IPreConnectModel.LaunchType launchType) {
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectHandler$preConnectUrl$1(launchType, this, j, null), 2);
    }

    @Override // X.InterfaceC415660GBl
    public final void LIZ(LifecycleOwner owner, IPreConnectModel.LaunchType launchType, InterfaceC415770GBw interfaceC415770GBw) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectHandler$preConnectUrl$2(launchType, this, owner, interfaceC415770GBw, null), 2);
    }
}
