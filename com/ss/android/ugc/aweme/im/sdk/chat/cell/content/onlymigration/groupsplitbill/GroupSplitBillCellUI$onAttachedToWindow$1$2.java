package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.GroupSplitBillViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill.GroupSplitBillCellUI$onAttachedToWindow$1$2", f = "GroupSplitBillCellLogic.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GroupSplitBillCellUI$onAttachedToWindow$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GroupSplitBillContent $it;
    public int label;
    public final /* synthetic */ GroupSplitBillCellUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSplitBillCellUI$onAttachedToWindow$1$2(GroupSplitBillCellUI groupSplitBillCellUI, GroupSplitBillContent groupSplitBillContent, Continuation<? super GroupSplitBillCellUI$onAttachedToWindow$1$2> continuation) {
        super(2, continuation);
        this.this$0 = groupSplitBillCellUI;
        this.$it = groupSplitBillContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupSplitBillCellUI$onAttachedToWindow$1$2(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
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
            GroupSplitBillViewModel viewModel = this.this$0.getViewModel();
            String orderNo = this.$it.getOrderNo();
            Intrinsics.checkNotNull(orderNo);
            this.label = 1;
            viewModel.getClass();
            obj = GroupSplitBillViewModel.Yk1(orderNo, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.updateUIWithResponse((GroupSplitBillInfoResponse) obj);
        return Unit.INSTANCE;
    }
}
