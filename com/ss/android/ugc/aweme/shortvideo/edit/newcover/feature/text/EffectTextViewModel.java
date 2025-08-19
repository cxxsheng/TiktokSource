package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text;

import X.AbstractC1371610lgi;
import X.C1360270lOQ;
import X.C1371280lgB;
import X.C1371380lgL;
import X.C1382860lyr;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes24.dex */
public final class EffectTextViewModel extends ViewModel {
    public final CoroutineScope a = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    public final MutableLiveData<Unit> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<RecCoverTitleBean> d = new MutableLiveData<>();
    public final MutableLiveData<Pair<C1371280lgB, Boolean>> e = new MutableLiveData<>();
    public final MutableLiveData<List<RecCoverTitleBean>> f = new MutableLiveData<>();
    public final MutableLiveData<String> g;
    public final MutableLiveData h;
    public final MutableLiveData<C1360270lOQ> i;
    public final MutableLiveData<AbstractC1371610lgi> j;
    public final MutableSharedFlow<Integer> k;
    public final SharedFlow<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableSharedFlow<C1371380lgL> f12445m;
    public final SharedFlow<C1371380lgL> n;
    public final MutableSharedFlow<Unit> o;
    public final SharedFlow<Unit> p;
    public final MutableStateFlow<Boolean> q;
    public boolean r;
    public final C1382860lyr s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12446t;
    public final Lazy u;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default(this.a, null, 1, null);
    }

    public final void showDialog() {
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public EffectTextViewModel() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        MutableSharedFlow<Integer> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.k = mutableSharedFlowMutableSharedFlow$default;
        this.l = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<C1371380lgL> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f12445m = mutableSharedFlowMutableSharedFlow$default2;
        this.n = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default3 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.o = mutableSharedFlowMutableSharedFlow$default3;
        this.p = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default3);
        this.q = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.s = new C1382860lyr();
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(515));
    }

    public final void Yk1(int i) {
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new EffectTextViewModel$changeColor$1(this, i, null), 3, null);
    }

    public final void Zk1(C1371380lgL fontType) {
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new EffectTextViewModel$changeFont$1(this, fontType, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel$showDialog$1", f = "EffectTextViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel$showDialog$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EffectTextViewModel.this.new AnonymousClass1(continuation);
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
                MutableSharedFlow<Unit> mutableSharedFlow = EffectTextViewModel.this.o;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void al1(ICoverEditData iCoverEditData, String currentPath, Function0<Unit> success, Function0<Unit> error) {
        Intrinsics.checkNotNullParameter(currentPath, "currentPath");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f12446t = true;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EffectTextViewModel$requestRecommendTitle$3(this, currentPath, iCoverEditData, error, success, longRef, null), 2, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:30|8|(1:10)(1:11)|12|(2:34|13)|19|(1:21)|22|32|23) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x011e, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x011f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.sho.edi.new4.fea.tex.eff9", "upcovfra", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("uploadZipFile ");
        r1.append(r2);
        com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LJII(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r3.close();
        r3.setListener(null);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cl1(java.lang.String r13, java.lang.String r14, java.lang.String r15, kotlin.coroutines.Continuation<? super java.lang.String> r16) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel.cl1(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
