package com.ss.android.ugc.aweme.mix.flow;

import X.C554320Lhr;
import X.C554370Lhw;
import X.C554400Lhz;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationCollectionListFlow extends BaseDataFlowViewModel<MixStruct, C554370Lhw<MixStruct>> {
    public long A;
    public final Lazy B;
    public final Function1<MixStruct, String> C;
    public final AddCompilationViewModel u;
    public final int v;
    public boolean w;
    public CompositeDisposable x;
    public long y;
    public int z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<MixStruct> ql1() {
        final Function1<MixStruct, String> function1 = this.C;
        return new C554370Lhw<MixStruct>(function1) { // from class: X.02TV
            @Override // X.C554370Lhw
            public final void LIZLLL(List<MixStruct> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Iterator<MixStruct> it = list.iterator();
                while (it.hasNext()) {
                    String str = it.next().mixId;
                    if (str == null || Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
                        it.remove();
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
        this.x.dispose();
        this.x = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        this.x.dispose();
        this.x = new CompositeDisposable();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.x.dispose();
        this.x.clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel, X.C1B4T
    public final void bC0() {
        super.bC0();
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            int i = this.z + 1;
            this.z = i;
            if (i <= 3) {
                qU(null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationCollectionListFlow(AddCompilationViewModel vm) {
        super(new C554320Lhr(false, false, false, false, 27));
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.u = vm;
        this.v = 15;
        this.x = new CompositeDisposable();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(394));
        this.C = AFLambdaS367S0000000_13.get$arr$(176);
    }

    public final void Gl1(MixStruct mix) {
        Intrinsics.checkNotNullParameter(mix, "mix");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(mix);
        C554370Lhw<MixStruct> value = ol1().getValue();
        if (value != null) {
            value.LIZIZ(new C554400Lhz(0, listMutableListOf), "flow_unknown");
        }
        tl1();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r3
      0x0028: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:13:0x0026, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[PHI: r3
      0x002e: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:13:0x0026, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kl1(java.util.HashMap<java.lang.String, java.lang.Object> r14) {
        /*
            r13 = this;
            boolean r0 = r13.w
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r13.w = r0
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()
            if (r1 != 0) goto L13
            r1 = 0
        L13:
            kotlin.Lazy r0 = r13.B
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.mix.api.MixDetailApi r2 = (com.ss.android.ugc.aweme.mix.api.MixDetailApi) r2
            java.lang.String r10 = ""
            if (r1 == 0) goto L25
            java.lang.String r3 = r1.getUid()
            if (r3 != 0) goto L28
        L25:
            r3 = r10
            if (r1 == 0) goto L2e
        L28:
            java.lang.String r4 = r1.getSecUid()
            if (r4 != 0) goto L2f
        L2e:
            r4 = r10
        L2f:
            int r5 = r13.v
            long r6 = r13.y
            com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel r0 = r13.u
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.e
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.mixId
            if (r0 == 0) goto L3e
            r10 = r0
        L3e:
            r8 = 0
            r9 = 1
            java.lang.String r12 = "app"
            r11 = r9
            io.reactivex.Observable r1 = r2.getMixListCollectionInPost(r3, r4, r5, r6, r8, r9, r10, r11, r12)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            Y.AActionS577S0100000_13 r1 = new Y.AActionS577S0100000_13
            r0 = 5
            r1.<init>(r13, r0)
            io.reactivex.Observable r4 = r2.doOnTerminate(r1)
            kotlin.jvm.internal.ALambdaS935S0100000_51 r1 = new kotlin.jvm.internal.ALambdaS935S0100000_51
            r0 = 232(0xe8, float:3.25E-43)
            r1.<init>(r13, r0)
            Y.AConsumerS100S0100000_13 r3 = new Y.AConsumerS100S0100000_13
            r0 = 90
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS897S0100000_13 r2 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 566(0x236, float:7.93E-43)
            r2.<init>(r13, r0)
            Y.AConsumerS100S0100000_13 r1 = new Y.AConsumerS100S0100000_13
            r0 = 90
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r13.x
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow.kl1(java.util.HashMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r3
      0x0028: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:13:0x0026, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[PHI: r3
      0x002e: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:13:0x0026, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ml1(java.util.HashMap<java.lang.String, java.lang.Object> r14) {
        /*
            r13 = this;
            boolean r0 = r13.w
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r13.w = r0
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()
            if (r1 != 0) goto L13
            r1 = 0
        L13:
            kotlin.Lazy r0 = r13.B
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.mix.api.MixDetailApi r2 = (com.ss.android.ugc.aweme.mix.api.MixDetailApi) r2
            java.lang.String r10 = ""
            if (r1 == 0) goto L25
            java.lang.String r3 = r1.getUid()
            if (r3 != 0) goto L28
        L25:
            r3 = r10
            if (r1 == 0) goto L2e
        L28:
            java.lang.String r4 = r1.getSecUid()
            if (r4 != 0) goto L2f
        L2e:
            r4 = r10
        L2f:
            int r5 = r13.v
            r6 = 0
            com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel r0 = r13.u
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.e
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.mixId
            if (r0 == 0) goto L3e
            r10 = r0
        L3e:
            r8 = 0
            r9 = 1
            java.lang.String r12 = "app"
            r11 = r9
            io.reactivex.Observable r1 = r2.getMixListCollectionInPost(r3, r4, r5, r6, r8, r9, r10, r11, r12)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            Y.AActionS577S0100000_13 r1 = new Y.AActionS577S0100000_13
            r0 = 6
            r1.<init>(r13, r0)
            io.reactivex.Observable r4 = r2.doOnTerminate(r1)
            kotlin.jvm.internal.ALambdaS935S0100000_51 r1 = new kotlin.jvm.internal.ALambdaS935S0100000_51
            r0 = 233(0xe9, float:3.27E-43)
            r1.<init>(r13, r0)
            Y.AConsumerS100S0100000_13 r3 = new Y.AConsumerS100S0100000_13
            r0 = 90
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS897S0100000_13 r2 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 567(0x237, float:7.95E-43)
            r2.<init>(r13, r0)
            Y.AConsumerS100S0100000_13 r1 = new Y.AConsumerS100S0100000_13
            r0 = 90
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r13.x
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow.ml1(java.util.HashMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Fl1(java.lang.String r9, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.MixStruct> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$1
            if (r0 == 0) goto L26
            r7 = r10
            com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$1 r7 = (com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L26
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 2
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L3d
            if (r0 == r2) goto L38
            if (r0 != r4) goto L30
            java.lang.Object r2 = r7.L$0
            goto L2c
        L26:
            com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$1 r7 = new com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$1
            r7.<init>(r8, r10)
            goto L12
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L75
            return r2
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L38:
            java.lang.Object r3 = r7.L$0
            com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow r3 = (com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow) r3
            goto L56
        L3d:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$response$1 r0 = new com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$response$1     // Catch: java.lang.Exception -> L75
            r0.<init>(r8, r9, r5)     // Catch: java.lang.Exception -> L75
            r7.L$0 = r8     // Catch: java.lang.Exception -> L75
            r7.label = r2     // Catch: java.lang.Exception -> L75
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)     // Catch: java.lang.Exception -> L75
            if (r1 != r6) goto L54
            return r6
        L54:
            r3 = r8
            goto L59
        L56:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L75
        L59:
            com.ss.android.ugc.aweme.mix.model.MixInfo r1 = (com.ss.android.ugc.aweme.mix.model.MixInfo) r1     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.aweme.feed.model.MixStruct r2 = r1.mixInfo     // Catch: java.lang.Exception -> L75
            if (r2 == 0) goto L74
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$2$1 r0 = new com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$2$1     // Catch: java.lang.Exception -> L75
            r0.<init>(r3, r2, r5)     // Catch: java.lang.Exception -> L75
            r7.L$0 = r2     // Catch: java.lang.Exception -> L75
            r7.label = r4     // Catch: java.lang.Exception -> L75
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)     // Catch: java.lang.Exception -> L75
            if (r0 != r6) goto L73
            return r6
        L73:
            return r2
        L74:
            return r5
        L75:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.mix1.flo.com80"
            java.lang.String r0 = "inscom27"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow.Fl1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
