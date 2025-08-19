package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class SelfFansBatchFragment$openBatchOperationDialog$1$1 extends FunctionReferenceImpl implements Function3<List<? extends IMContact>, List<? extends IMContact>, AbsChoosableBottomSheetDialog, Unit> {
    public SelfFansBatchFragment$openBatchOperationDialog$1$1(Object obj) {
        super(3, obj, SelfFansBatchFragment.class, "startChooseSelfFansGroupActivity", "startChooseSelfFansGroupActivity(Ljava/util/List;Ljava/util/List;Lcom/ss/android/ugc/aweme/im/sdk/group/fansgroup/batchoperation/AbsChoosableBottomSheetDialog;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMContact> list, List<? extends IMContact> list2, AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog) {
        invoke2(list, list2, absChoosableBottomSheetDialog);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends IMContact> p0, List<? extends IMContact> p1, AbsChoosableBottomSheetDialog p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((SelfFansBatchFragment) this.receiver).wV(p0, p1);
    }
}
