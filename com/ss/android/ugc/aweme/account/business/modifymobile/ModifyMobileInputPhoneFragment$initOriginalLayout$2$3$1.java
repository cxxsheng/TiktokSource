package com.ss.android.ugc.aweme.account.business.modifymobile;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import io.reactivex.disposables.Disposable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1", f = "ModifyMobileInputPhoneFragment.kt", i = {}, l = {238, 239}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Disposable $disposable;
    public int label;
    public final /* synthetic */ ModifyMobileInputPhoneFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1(Disposable disposable, ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment, Continuation<? super ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1> continuation) {
        super(2, continuation);
        this.$disposable = disposable;
        this.this$0 = modifyMobileInputPhoneFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1(this.$disposable, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1$1", f = "ModifyMobileInputPhoneFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Disposable $disposable;
        public int label;
        public final /* synthetic */ ModifyMobileInputPhoneFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Disposable disposable, ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$disposable = disposable;
            this.this$0 = modifyMobileInputPhoneFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$disposable, this.this$0, continuation);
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
                if (!this.$disposable.isDisposed()) {
                    this.$disposable.dispose();
                    this.this$0.hideLoading();
                    DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.this$0._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
                    if (duxAccountActionButton != null) {
                        duxAccountActionButton.setState(AccountActionState.NORMAL);
                    }
                    ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = this.this$0;
                    String string = modifyMobileInputPhoneFragment.getString(R.string.network_unavailable);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    modifyMobileInputPhoneFragment.showErrorToast(string);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$disposable, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
