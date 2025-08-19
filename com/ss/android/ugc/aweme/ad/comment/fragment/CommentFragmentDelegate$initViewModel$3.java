package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.C1066080djv;
import X.C1066140dk1;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final /* synthetic */ class CommentFragmentDelegate$initViewModel$3 extends FunctionReferenceImpl implements Function1<FeedBackModel, Unit> {
    public CommentFragmentDelegate$initViewModel$3(Object obj) {
        super(1, obj, C1066140dk1.class, "diggFunction", "diggFunction(Lcom/ss/android/ugc/aweme/ad/comment/fragment/model/FeedBackModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(FeedBackModel feedBackModel) {
        invoke2(feedBackModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FeedBackModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1066140dk1 c1066140dk1 = (C1066140dk1) this.receiver;
        c1066140dk1.getClass();
        if (!AccountProxyService.userService().isLogin()) {
            Context context = c1066140dk1.LIZ.getContext();
            if (context != null) {
                AccountProxyService.showLogin(context, "", "like");
                return;
            }
            return;
        }
        C1066080djv c1066080djv = c1066140dk1.LJIJ;
        if (c1066080djv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djv = null;
        }
        c1066080djv.al1(p0);
        if (p0.getUserDigged()) {
            c1066140dk1.LJ("otherclick", "useful_cancel", false);
        } else {
            c1066140dk1.LJ("otherclick", "useful_click", false);
        }
    }
}
