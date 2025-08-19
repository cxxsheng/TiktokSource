package com.ss.android.ugc.aweme.im.sdk.group.review;

import X.C0FQE;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C557240LmZ;
import X.C561130Lsq;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final /* synthetic */ class EnterGroupReviewActivity$initView$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public EnterGroupReviewActivity$initView$2(Object obj) {
        super(0, obj, EnterGroupReviewActivity.class, "loadAllReview", "loadAllReview()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EnterGroupReviewActivity enterGroupReviewActivity = (EnterGroupReviewActivity) this.receiver;
        C561130Lsq c561130LsqX3 = enterGroupReviewActivity.X3();
        int iLLLLZIL = c561130LsqX3.LLLLZIL();
        if (iLLLLZIL >= 0) {
            Object obj = c561130LsqX3.mItems.get(iLLLLZIL);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewStatus");
            ((C557240LmZ) obj).LJIJJ = 1;
            c561130LsqX3.notifyItemChanged(iLLLLZIL);
        }
        enterGroupReviewActivity.a4().loadMore();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("user_id", C0FQE.LIZIZ().getUid());
        C1866710yZG.LJFF("group_apply_list_open_all_click", c1849320y7D.builder());
    }
}
