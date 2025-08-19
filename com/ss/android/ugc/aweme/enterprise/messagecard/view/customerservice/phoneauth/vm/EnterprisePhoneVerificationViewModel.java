package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.vm;

import X.C23461091c;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class EnterprisePhoneVerificationViewModel extends ViewModel {
    public final Lazy a;
    public final Lazy b;
    public final MutableLiveData<String> c;
    public final MutableLiveData<String> d;
    public final MutableLiveData<String> e;
    public final MediatorLiveData<Boolean> f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default((CoroutineScope) this.a.getValue(), null, 1, null);
    }

    public EnterprisePhoneVerificationViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(303));
        this.a = lazy;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(112));
        this.c = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.f = mediatorLiveData;
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) lazy.getValue(), null, null, new AnonymousClass1(null), 3, null);
        mediatorLiveData.addSource(mutableLiveData, new C23461091c(new ALambdaS888S0100000_4(this, 189)));
        mediatorLiveData.addSource(mutableLiveData2, new C23461091c(new ALambdaS888S0100000_4(this, BuildConfig.VERSION_CODE)));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.vm.EnterprisePhoneVerificationViewModel$1", f = "EnterprisePhoneVerificationViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.vm.EnterprisePhoneVerificationViewModel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EnterprisePhoneVerificationViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LiveData liveData;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    liveData = (LiveData) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                EnterprisePhoneVerificationViewModel enterprisePhoneVerificationViewModel = EnterprisePhoneVerificationViewModel.this;
                liveData = enterprisePhoneVerificationViewModel.c;
                this.L$0 = liveData;
                this.label = 1;
                enterprisePhoneVerificationViewModel.getClass();
                obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new EnterprisePhoneVerificationViewModel$requestPhoneNumber$2(enterprisePhoneVerificationViewModel, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            liveData.setValue(obj);
            return Unit.INSTANCE;
        }
    }
}
