package com.ss.android.ugc.aweme.familiar.tab.framework.factory;

import X.C2253121D0p;
import X.InterfaceC1103430eiA;
import X.InterfaceC1103440eiB;
import X.InterfaceC2252991D0c;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class DefaultSocialTabRepo<T> implements InterfaceC2252991D0c {
    public final InterfaceC1103430eiA<T> LIZ;
    public final MutableLiveData<List<Object>> LIZIZ;
    public final MutableLiveData<? super T> LIZJ;
    public final MutableLiveData LIZLLL;
    public final MutableLiveData<SocialTabStatus> LJ;
    public final MutableLiveData<SocialTabLoadMoreStatus> LJFF;

    @Override // X.InterfaceC2252991D0c
    public final void ai(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
    }

    @Override // X.InterfaceC2252991D0c
    public final MutableLiveData LJJJI() {
        return this.LJ;
    }

    @Override // X.InterfaceC2252991D0c
    public final MutableLiveData Zh() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2252991D0c
    public final MutableLiveData bi() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2252991D0c
    public final LiveData getDataList() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2252991D0c
    public final boolean isLoading() {
        if (this.LJ.getValue() != SocialTabStatus.LOADING && this.LJFF.getValue() != SocialTabLoadMoreStatus.LOADING_MORE) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2252991D0c
    public final void loadMore() {
        if (this.LJ.getValue() != SocialTabStatus.LOADING) {
            SocialTabLoadMoreStatus value = this.LJFF.getValue();
            SocialTabLoadMoreStatus socialTabLoadMoreStatus = SocialTabLoadMoreStatus.LOADING_MORE;
            if (value != socialTabLoadMoreStatus && this.LJFF.getValue() != SocialTabLoadMoreStatus.LOADING_FINISH) {
                this.LJFF.postValue(socialTabLoadMoreStatus);
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this, null), 2, null);
            }
        }
    }

    @Override // X.InterfaceC2252991D0c
    public final void refresh() {
        SocialTabStatus value = this.LJ.getValue();
        SocialTabStatus socialTabStatus = SocialTabStatus.LOADING;
        if (value == socialTabStatus) {
            return;
        }
        List<Object> value2 = this.LIZIZ.getValue();
        if (value2 != null && value2.isEmpty()) {
            this.LJ.postValue(socialTabStatus);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2430941(this, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo$loadMore$1", f = "SocialTabRepoFactory.kt", i = {1}, l = {74, 76, 79}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public final /* synthetic */ DefaultSocialTabRepo<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DefaultSocialTabRepo<T> defaultSocialTabRepo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = defaultSocialTabRepo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r5 = 3
                r4 = 2
                r1 = 1
                if (r0 == 0) goto L53
                if (r0 == r1) goto L4e
                if (r0 == r4) goto L43
                if (r0 != r5) goto Lcc
                java.lang.Object r2 = r7.L$1
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo r2 = (com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo) r2
                java.lang.Object r3 = r7.L$0
                kotlin.ResultKt.throwOnFailure(r8)
            L1a:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r0 = r8.booleanValue()
                if (r0 == 0) goto L3b
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus> r1 = r2.LJFF
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus.NORMAL
                r1.postValue(r0)
            L29:
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo<T> r1 = r7.this$0
                java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
                if (r0 == 0) goto L38
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus> r1 = r1.LJFF
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus.LOADING_MORE_ERROR
                r1.postValue(r0)
            L38:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L3b:
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus> r1 = r2.LJFF
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus.LOADING_FINISH
                r1.postValue(r0)
                goto L29
            L43:
                java.lang.Object r2 = r7.L$2
                androidx.lifecycle.LiveData r2 = (androidx.lifecycle.LiveData) r2
                java.lang.Object r1 = r7.L$1
                java.util.Collection r1 = (java.util.Collection) r1
                java.lang.Object r3 = r7.L$0
                goto L8f
            L4e:
                java.lang.Object r3 = r7.L$0
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo r3 = (com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo) r3
                goto L65
            L53:
                kotlin.ResultKt.throwOnFailure(r8)
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo<T> r3 = r7.this$0
                X.0eiA<T> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L9f
                r7.L$0 = r3     // Catch: java.lang.Throwable -> L9f
                r7.label = r1     // Catch: java.lang.Throwable -> L9f
                java.lang.Object r8 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L9f
                if (r8 != r6) goto L68
                goto Ld4
            L65:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L9f
            L68:
                androidx.lifecycle.MutableLiveData<? super T> r0 = r3.LIZJ     // Catch: java.lang.Throwable -> L9f
                r0.postValue(r8)     // Catch: java.lang.Throwable -> L9f
                androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Object>> r2 = r3.LIZIZ     // Catch: java.lang.Throwable -> L9f
                java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> L9f
                java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L9f
                if (r1 != 0) goto L7b
                java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L9f
            L7b:
                X.0eiA<T> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L9f
                r7.L$0 = r8     // Catch: java.lang.Throwable -> L9f
                r7.L$1 = r1     // Catch: java.lang.Throwable -> L9f
                r7.L$2 = r2     // Catch: java.lang.Throwable -> L9f
                r7.label = r4     // Catch: java.lang.Throwable -> L9f
                java.lang.Object r0 = r0.LIZ(r8)     // Catch: java.lang.Throwable -> L9f
                if (r0 != r6) goto L8c
                goto Ld5
            L8c:
                r3 = r8
                r8 = r0
                goto L92
            L8f:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L9f
            L92:
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L9f
                java.util.List r0 = kotlin.collections.CollectionsKt.plus(r1, r8)     // Catch: java.lang.Throwable -> L9f
                r2.postValue(r0)     // Catch: java.lang.Throwable -> L9f
                kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L9f
                goto Lb2
            L9f:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.fa.tab.fra1.fac.DefaultSocialTabRepo$loadMore$1"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r3)
            Lb2:
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo<T> r2 = r7.this$0
                boolean r0 = kotlin.Result.m1873isSuccessimpl(r3)
                if (r0 == 0) goto L29
                X.0eiA<T> r1 = r2.LIZ
                r7.L$0 = r3
                r7.L$1 = r2
                r0 = 0
                r7.L$2 = r0
                r7.label = r5
                java.lang.Object r8 = r1.LIZJ(r3)
                if (r8 != r6) goto L1a
                return r6
            Lcc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            Ld4:
                return r6
            Ld5:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo$refresh$1", f = "SocialTabRepoFactory.kt", i = {1}, l = {50, 52, 58}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ DefaultSocialTabRepo<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430941(DefaultSocialTabRepo<T> defaultSocialTabRepo, Continuation<? super C2430941> continuation) {
            super(2, continuation);
            this.this$0 = defaultSocialTabRepo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430941(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r4 = 3
                r6 = 2
                r2 = 1
                if (r0 == 0) goto L3e
                if (r0 == r2) goto L39
                if (r0 == r6) goto L32
                if (r0 != r4) goto Lb6
                java.lang.Object r3 = r7.L$1
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo r3 = (com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo) r3
                kotlin.ResultKt.throwOnFailure(r8)
            L18:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r0 = r8.booleanValue()
                if (r0 == 0) goto L2a
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus> r1 = r3.LJFF
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus.NORMAL
                r1.postValue(r0)
            L27:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L2a:
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus> r1 = r3.LJFF
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus.LOADING_FINISH
                r1.postValue(r0)
                goto L27
            L32:
                java.lang.Object r3 = r7.L$1
                androidx.lifecycle.LiveData r3 = (androidx.lifecycle.LiveData) r3
                java.lang.Object r2 = r7.L$0
                goto L6c
            L39:
                java.lang.Object r1 = r7.L$0
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo r1 = (com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo) r1
                goto L50
            L3e:
                kotlin.ResultKt.throwOnFailure(r8)
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo<T> r1 = r7.this$0
                X.0eiA<T> r0 = r1.LIZ     // Catch: java.lang.Throwable -> L76
                r7.L$0 = r1     // Catch: java.lang.Throwable -> L76
                r7.label = r2     // Catch: java.lang.Throwable -> L76
                java.lang.Object r8 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L76
                if (r8 != r5) goto L53
                goto Lbe
            L50:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L76
            L53:
                androidx.lifecycle.MutableLiveData<? super T> r0 = r1.LIZJ     // Catch: java.lang.Throwable -> L76
                r0.postValue(r8)     // Catch: java.lang.Throwable -> L76
                androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Object>> r3 = r1.LIZIZ     // Catch: java.lang.Throwable -> L76
                X.0eiA<T> r0 = r1.LIZ     // Catch: java.lang.Throwable -> L76
                r7.L$0 = r8     // Catch: java.lang.Throwable -> L76
                r7.L$1 = r3     // Catch: java.lang.Throwable -> L76
                r7.label = r6     // Catch: java.lang.Throwable -> L76
                java.lang.Object r0 = r0.LIZ(r8)     // Catch: java.lang.Throwable -> L76
                if (r0 != r5) goto L69
                goto Lbf
            L69:
                r2 = r8
                r8 = r0
                goto L6f
            L6c:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L76
            L6f:
                r3.postValue(r8)     // Catch: java.lang.Throwable -> L76
                kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L76
                goto L89
            L76:
                r6 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.fa.tab.fra1.fac.DefaultSocialTabRepo$refresh$1"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)
                java.lang.Object r2 = kotlin.ResultKt.createFailure(r6)
                kotlin.Result.m1866constructorimpl(r2)
            L89:
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo<T> r1 = r7.this$0
                java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
                if (r0 == 0) goto L98
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus> r1 = r1.LJ
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus.ERROR
                r1.postValue(r0)
            L98:
                com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo<T> r3 = r7.this$0
                boolean r0 = kotlin.Result.m1873isSuccessimpl(r2)
                if (r0 == 0) goto L27
                androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus> r1 = r3.LJ
                com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus r0 = com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus.NORMAL
                r1.postValue(r0)
                X.0eiA<T> r0 = r3.LIZ
                r7.L$0 = r2
                r7.L$1 = r3
                r7.label = r4
                java.lang.Object r8 = r0.LIZJ(r2)
                if (r8 != r5) goto L18
                return r5
            Lb6:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            Lbe:
                return r5
            Lbf:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo.C2430941.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public DefaultSocialTabRepo(C2253121D0p socialTabContext, InterfaceC1103440eiB<T> apiFactory) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(apiFactory, "apiFactory");
        this.LIZ = apiFactory.LIZ(socialTabContext);
        this.LIZIZ = new MutableLiveData<>();
        MutableLiveData<? super T> mutableLiveData = new MutableLiveData<>();
        this.LIZJ = mutableLiveData;
        this.LIZLLL = mutableLiveData;
        this.LJ = new MutableLiveData<>();
        this.LJFF = new MutableLiveData<>();
    }
}
