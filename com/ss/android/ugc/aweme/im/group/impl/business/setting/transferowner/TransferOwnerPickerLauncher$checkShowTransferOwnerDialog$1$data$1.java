package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C0FWC;
import X.C0FWD;
import X.C390850FEa;
import X.C562720LvP;
import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.im.group.impl.business.create.api.CreateGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$checkShowTransferOwnerDialog$1$data$1", f = "TransferOwnerPickerLauncher.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TransferOwnerPickerLauncher$checkShowTransferOwnerDialog$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C390850FEa>, Object> {
    public final /* synthetic */ IMContact $contact;
    public Object L$0;
    public int label;
    public final /* synthetic */ TransferOwnerPickerLauncher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOwnerPickerLauncher$checkShowTransferOwnerDialog$1$data$1(TransferOwnerPickerLauncher transferOwnerPickerLauncher, IMContact iMContact, Continuation<? super TransferOwnerPickerLauncher$checkShowTransferOwnerDialog$1$data$1> continuation) {
        super(2, continuation);
        this.this$0 = transferOwnerPickerLauncher;
        this.$contact = iMContact;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferOwnerPickerLauncher$checkShowTransferOwnerDialog$1$data$1(this.this$0, this.$contact, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C390850FEa> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C562720LvP c562720LvPLJJLJ;
        C0FWC c0fwcLJ;
        String strLIZLLL;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = this.this$0;
            IMContact iMContact = this.$contact;
            this.L$0 = obj2;
            this.label = 1;
            obj2.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            CreateGroupApi.LIZ.getClass();
            CreateGroupApi.Companion.LIZ().getGroupActionCheck(Boxing.boxInt(4), Boxing.boxInt(9), null, obj2.d, iMContact.getUidS(), null).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8((Continuation) safeContinuation, 202), 11), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8((Continuation) safeContinuation, 203), 11));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GroupActionCheckResponse groupActionCheckResponse = (GroupActionCheckResponse) obj;
        IMContact iMContact2 = this.$contact;
        obj2.getClass();
        String strLIZLLL2 = null;
        if (groupActionCheckResponse == null || (c562720LvPLJJLJ = groupActionCheckResponse.LJJLJ()) == null || (c0fwcLJ = c562720LvPLJJLJ.LJ()) == null) {
            return null;
        }
        String uidS = iMContact2.getUidS();
        String strLJ = c0fwcLJ.LJ();
        String strLIZLLL3 = c0fwcLJ.LIZLLL();
        C0FWD c0fwdLIZ = c0fwcLJ.LIZ(0);
        if (c0fwdLIZ != null) {
            strLIZLLL = c0fwdLIZ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C0FWD c0fwdLIZ2 = c0fwcLJ.LIZ(1);
        if (c0fwdLIZ2 != null) {
            strLIZLLL2 = c0fwdLIZ2.LIZLLL();
        }
        return new C390850FEa(uidS, strLJ, strLIZLLL3, strLIZLLL, strLIZLLL2);
    }
}
