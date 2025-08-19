package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.C1060630db8;
import X.C1066080djv;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final /* synthetic */ class AdCommentFragment$initViewModel$2 extends FunctionReferenceImpl implements Function1<FeedBackModel, Unit> {
    public AdCommentFragment$initViewModel$2(Object obj) {
        super(1, obj, C1060630db8.class, "diggFunction", "diggFunction(Lcom/ss/android/ugc/aweme/ad/comment/fragment/model/FeedBackModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(FeedBackModel feedBackModel) {
        invoke2(feedBackModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FeedBackModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1060630db8 c1060630db8 = (C1060630db8) this.receiver;
        c1060630db8.getClass();
        if (!AccountProxyService.userService().isLogin()) {
            Context context = c1060630db8.getContext();
            if (context != null) {
                String str = c1060630db8.o;
                if (str == null) {
                    str = "";
                }
                AccountProxyService.showLogin(context, str, "like");
                return;
            }
            return;
        }
        C1066080djv c1066080djv = c1060630db8.x;
        if (c1066080djv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djv = null;
        }
        c1066080djv.al1(p0);
        if (p0.getUserDigged()) {
            BaseAdCommentFragment.EV(c1060630db8, "otherclick", 0L, "useful_cancel", 2);
        } else {
            BaseAdCommentFragment.EV(c1060630db8, "otherclick", 0L, "useful_click", 2);
        }
    }
}
