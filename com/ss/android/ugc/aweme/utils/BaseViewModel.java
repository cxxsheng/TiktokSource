package com.ss.android.ugc.aweme.utils;

import X.C371080EZz;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class BaseViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(404));
    public final List<Disposable> b = new ArrayList();
    public volatile boolean c;
    public volatile long d;

    public final class ExceptionCather implements CoroutineExceptionHandler {
        public final LoadType a;
        public final /* synthetic */ BaseViewModel b;

        @Override // kotlin.coroutines.CoroutineContext.Element
        public final CoroutineContext.Key<?> getKey() {
            return CoroutineExceptionHandler.Key;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
            return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
            return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext plus(CoroutineContext coroutineContext) {
            return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
        }

        public ExceptionCather(BaseViewModel baseViewModel, LoadType loadType) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            this.b = baseViewModel;
            this.a = loadType;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext context, Throwable exception) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(exception, "exception");
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.b), new ExceptionCather(this.b, LoadType.ERR), null, new BaseViewModel$ExceptionCather$handleException$1(this, this.b, exception, null), 2, null);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Zk1();
    }

    public final C371080EZz al1() {
        return (C371080EZz) this.a.getValue();
    }

    public final void Zk1() {
        Iterator it = SequencesKt___SequencesKt.filterNot(CollectionsKt___CollectionsKt.asSequence(this.b), AFLambdaS353S0000000_1.get$arr$(439)).iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        ((ArrayList) this.b).clear();
    }

    public final void loadMore() {
        if (!(!al1().LIZIZ)) {
            return;
        }
        al1().LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), new ExceptionCather(this, LoadType.LOAD_MORE), null, new AnonymousClass1(null), 2, null);
    }

    public final void refresh() {
        if (!al1().LIZ) {
            al1().LIZ = true;
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), new ExceptionCather(this, LoadType.REFRESH), null, new C2434061(null), 2, null);
        }
    }

    public final void Yk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        ((ArrayList) this.b).add(disposable);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.utils.BaseViewModel$loadMore$1", f = "MVVMExtension.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.utils.BaseViewModel$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseViewModel.this.new AnonymousClass1(continuation);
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
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                C03931 c03931 = new C03931(BaseViewModel.this, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, c03931, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.utils.BaseViewModel$loadMore$1$1", f = "MVVMExtension.kt", i = {}, l = {148, 151, 158, 163}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.utils.BaseViewModel$loadMore$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ BaseViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03931(BaseViewModel baseViewModel, Continuation<? super C03931> continuation) {
                super(2, continuation);
                this.this$0 = baseViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03931(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00b3 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r3 = 3
                    r6 = 2
                    r4 = 0
                    r2 = 1
                    if (r1 == 0) goto L2a
                    if (r1 == r2) goto L3e
                    if (r1 == r6) goto L26
                    if (r1 == r3) goto L26
                    r0 = 4
                    if (r1 == r0) goto L1d
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                L1d:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                    r0.<init>()
                    throw r0
                L26:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L74
                L2a:
                    kotlin.ResultKt.throwOnFailure(r8)
                    com.ss.android.ugc.aweme.utils.BaseViewModel r1 = r7.this$0
                    boolean r0 = r1 instanceof X.InterfaceC371800Eb9
                    if (r0 == 0) goto L74
                    X.0Eb9 r1 = (X.InterfaceC371800Eb9) r1
                    r7.label = r2
                    java.lang.Object r8 = r1.g7(r7)
                    if (r8 != r5) goto L41
                    return r5
                L3e:
                    kotlin.ResultKt.throwOnFailure(r8)
                L41:
                    X.0Eb8 r8 = (X.C371790Eb8) r8
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0EZz r0 = r0.al1()
                    r0.LIZIZ = r4
                    if (r8 == 0) goto L8c
                    boolean r0 = r8.LJ()
                    if (r0 != r2) goto L8c
                    com.ss.android.ugc.aweme.utils.BaseViewModel r1 = r7.this$0
                    boolean r0 = r8.LIZ()
                    r1.c = r0
                    com.ss.android.ugc.aweme.utils.BaseViewModel r2 = r7.this$0
                    long r0 = r8.LIZIZ()
                    r2.d = r0
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0Eb9 r0 = (X.InterfaceC371800Eb9) r0
                    boolean r0 = r0.gp(r8)
                    if (r0 == 0) goto L7f
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0Eb9 r0 = (X.InterfaceC371800Eb9) r0
                    r0.IT0()
                L74:
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0EZz r0 = r0.al1()
                    r0.LIZIZ = r4
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L7f:
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0Eb9 r0 = (X.InterfaceC371800Eb9) r0
                    r7.label = r3
                    java.lang.Object r0 = r0.Mf1(r8, r7)
                    if (r0 != r5) goto L74
                    return r5
                L8c:
                    com.ss.android.ugc.aweme.utils.BaseViewModel r3 = r7.this$0
                    X.0Eb9 r3 = (X.InterfaceC371800Eb9) r3
                    java.lang.RuntimeException r2 = new java.lang.RuntimeException
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "status_code is "
                    r1.append(r0)
                    if (r8 == 0) goto Lb4
                    java.lang.Integer r0 = r8.LIZJ()
                La1:
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.<init>(r0)
                    r7.label = r6
                    kotlin.Unit r0 = r3.a41()
                    if (r0 != r5) goto L74
                    return r5
                Lb4:
                    r0 = 0
                    goto La1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.BaseViewModel.AnonymousClass1.C03931.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.utils.BaseViewModel$refresh$1", f = "MVVMExtension.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.utils.BaseViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2434061(Continuation<? super C2434061> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseViewModel.this.new C2434061(continuation);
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
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                C03941 c03941 = new C03941(BaseViewModel.this, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, c03941, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.utils.BaseViewModel$refresh$1$1", f = "MVVMExtension.kt", i = {}, l = {104, 108, 118, 123}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.utils.BaseViewModel$refresh$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ BaseViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03941(BaseViewModel baseViewModel, Continuation<? super C03941> continuation) {
                super(2, continuation);
                this.this$0 = baseViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03941(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r5 = 3
                    r6 = 2
                    r3 = 0
                    r2 = 1
                    if (r1 == 0) goto L2a
                    if (r1 == r2) goto L3e
                    if (r1 == r6) goto L26
                    if (r1 == r5) goto L26
                    r0 = 4
                    if (r1 == r0) goto L1d
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                L1d:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                    r0.<init>()
                    throw r0
                L26:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L74
                L2a:
                    kotlin.ResultKt.throwOnFailure(r8)
                    com.ss.android.ugc.aweme.utils.BaseViewModel r1 = r7.this$0
                    boolean r0 = r1 instanceof X.InterfaceC371780Eb7
                    if (r0 == 0) goto L74
                    X.0Eb7 r1 = (X.InterfaceC371780Eb7) r1
                    r7.label = r2
                    java.lang.Object r8 = r1.e40(r7)
                    if (r8 != r4) goto L41
                    return r4
                L3e:
                    kotlin.ResultKt.throwOnFailure(r8)
                L41:
                    X.0Eb8 r8 = (X.C371790Eb8) r8
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0EZz r0 = r0.al1()
                    r0.LIZ = r3
                    if (r8 == 0) goto L74
                    boolean r0 = r8.LJ()
                    if (r0 != r2) goto L8c
                    com.ss.android.ugc.aweme.utils.BaseViewModel r1 = r7.this$0
                    boolean r0 = r8.LIZ()
                    r1.c = r0
                    com.ss.android.ugc.aweme.utils.BaseViewModel r2 = r7.this$0
                    long r0 = r8.LIZIZ()
                    r2.d = r0
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0Eb7 r0 = (X.InterfaceC371780Eb7) r0
                    boolean r0 = r0.x30(r8)
                    if (r0 == 0) goto L7f
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0Eb7 r0 = (X.InterfaceC371780Eb7) r0
                    r0.q()
                L74:
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0EZz r0 = r0.al1()
                    r0.LIZ = r3
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L7f:
                    com.ss.android.ugc.aweme.utils.BaseViewModel r0 = r7.this$0
                    X.0Eb7 r0 = (X.InterfaceC371780Eb7) r0
                    r7.label = r5
                    java.lang.Object r0 = r0.Yh1(r8, r7)
                    if (r0 != r4) goto L74
                    return r4
                L8c:
                    java.lang.Integer r0 = r8.LIZJ()
                    if (r0 == 0) goto L74
                    com.ss.android.ugc.aweme.utils.BaseViewModel r2 = r7.this$0
                    int r0 = r0.intValue()
                    X.0Eb7 r2 = (X.InterfaceC371780Eb7) r2
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = new com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    r1.<init>(r0)
                    java.lang.String r0 = r8.LIZLLL()
                    r1.setErrorMsg(r0)
                    r7.label = r6
                    java.lang.Object r0 = r2.zt(r1, r7)
                    if (r0 != r4) goto L74
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.BaseViewModel.C2434061.C03941.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public final <T> void bl1(T t2) {
        if (!al1().LIZJ) {
            al1().LIZJ = true;
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), new ExceptionCather(this, LoadType.NORMAL_REQUEST), null, new BaseViewModel$normalRequest$1(this, t2, null), 2, null);
        }
    }
}
