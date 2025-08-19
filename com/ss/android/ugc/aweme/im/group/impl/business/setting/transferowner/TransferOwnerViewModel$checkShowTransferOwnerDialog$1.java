package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C0FEX;
import X.C1745020vOz;
import X.C390850FEa;
import X.C817760Vvn;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerViewModel$checkShowTransferOwnerDialog$1", f = "TransferOwnerViewModel.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TransferOwnerViewModel$checkShowTransferOwnerDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMContact $contact;
    public final /* synthetic */ Function1<C390850FEa, Unit> $successBlock;
    public int label;
    public final /* synthetic */ C0FEX this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TransferOwnerViewModel$checkShowTransferOwnerDialog$1(Function1<? super C390850FEa, Unit> function1, C0FEX c0fex, IMContact iMContact, Continuation<? super TransferOwnerViewModel$checkShowTransferOwnerDialog$1> continuation) {
        super(2, continuation);
        this.$successBlock = function1;
        this.this$0 = c0fex;
        this.$contact = iMContact;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferOwnerViewModel$checkShowTransferOwnerDialog$1(this.$successBlock, this.this$0, this.$contact, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            TransferOwnerViewModel$checkShowTransferOwnerDialog$1$data$1 transferOwnerViewModel$checkShowTransferOwnerDialog$1$data$1 = new TransferOwnerViewModel$checkShowTransferOwnerDialog$1$data$1(this.this$0, this.$contact, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, transferOwnerViewModel$checkShowTransferOwnerDialog$1$data$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            this.$successBlock.invoke(obj);
        } else {
            C1745020vOz.LJIIIIZZ(ApplicationUtil.INSTANCE.getApplication(), C817760Vvn.LJFF(R.string.__res_0x7f114664), 0, 12);
        }
        return Unit.INSTANCE;
    }
}
