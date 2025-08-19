package com.ss.android.ugc.aweme.fund.transfer.card;

import X.C0MRZ;
import X.C1736770vBg;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.SplitBillDetailInfo;
import com.ss.android.ugc.aweme.fund.transfer.model.SplitBillStatusEnum;
import com.ss.android.ugc.aweme.fund.transfer.model.UserRoleEnum;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.GroupSplitBillViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder$onAttachedToWindow$1$2", f = "GroupSplitBillViewHolder.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GroupSplitBillViewHolder$onAttachedToWindow$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GroupSplitBillContent $it;
    public int label;
    public final /* synthetic */ GroupSplitBillViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSplitBillViewHolder$onAttachedToWindow$1$2(GroupSplitBillViewHolder groupSplitBillViewHolder, GroupSplitBillContent groupSplitBillContent, Continuation<? super GroupSplitBillViewHolder$onAttachedToWindow$1$2> continuation) {
        super(2, continuation);
        this.this$0 = groupSplitBillViewHolder;
        this.$it = groupSplitBillContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupSplitBillViewHolder$onAttachedToWindow$1$2(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        int unPayCount;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Object value = this.this$0.S4.getValue();
            String orderNo = this.$it.getOrderNo();
            Intrinsics.checkNotNull(orderNo);
            this.label = 1;
            value.getClass();
            obj = GroupSplitBillViewModel.Yk1(orderNo, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GroupSplitBillInfoResponse groupSplitBillInfoResponse = (GroupSplitBillInfoResponse) obj;
        GroupSplitBillViewHolder groupSplitBillViewHolder = this.this$0;
        groupSplitBillViewHolder.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUIWithResponse: ");
        sb.append(groupSplitBillInfoResponse);
        C0MRZ.LIZJ("GroupSplitBillViewHolder", StringBuilderCache.release(sb));
        if (groupSplitBillInfoResponse.isSuccess()) {
            SplitBillDetailInfo splitBillDetail = groupSplitBillInfoResponse.getSplitBillDetail();
            if (splitBillDetail != null) {
                unPayCount = (int) splitBillDetail.getUnPayCount();
            } else {
                unPayCount = 0;
            }
            if (groupSplitBillInfoResponse.getUserRole() == UserRoleEnum.PAYER.getValue() && groupSplitBillInfoResponse.getUserRoleStatus() == SplitBillStatusEnum.SUCCESS.getValue()) {
                i = 1;
            } else {
                i = 0;
            }
            String strO4 = groupSplitBillViewHolder.o4(groupSplitBillInfoResponse.getSplitBillStatus(), groupSplitBillInfoResponse.getUserRoleStatus(), (int) groupSplitBillInfoResponse.getUserRoleAmount(), unPayCount);
            if (strO4 != null && strO4.length() != 0) {
                z = false;
            }
            if (!z) {
                Intrinsics.checkNotNull(strO4);
                Map<String, String> localExt = groupSplitBillViewHolder.Z2().getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("a:hint_text", strO4);
            }
            Map<String, String> localExt2 = groupSplitBillViewHolder.Z2().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            localExt2.put("a:user_status", String.valueOf(i));
            Map<String, String> localExt3 = groupSplitBillViewHolder.Z2().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt3, "getLocalExt(...)");
            localExt3.put("a:unpay_user_count", String.valueOf(unPayCount));
            C1736770vBg.LJJII(groupSplitBillViewHolder.Z2());
            groupSplitBillViewHolder.q4(strO4);
        }
        return Unit.INSTANCE;
    }
}
