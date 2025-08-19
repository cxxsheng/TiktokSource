package com.ss.android.ugc.aweme.detail.extensions;

import X.InterfaceC1659530tB6;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseDetailFeedExtension<PARAM extends FeedParam> {
    public IDetailFeedContext<PARAM> detailFeedContext;

    public final FragmentActivity getActivity() {
        return getDetailFeedContext().getActivity();
    }

    public final IDetailFeedContext<PARAM> getDetailFeedContext() {
        IDetailFeedContext<PARAM> iDetailFeedContext = this.detailFeedContext;
        if (iDetailFeedContext != null) {
            return iDetailFeedContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailFeedContext");
        return null;
    }

    public final InterfaceC1659530tB6 getFeedContext() {
        return getDetailFeedContext().getFeedContext();
    }

    public final PARAM getFeedParam() {
        return (PARAM) getDetailFeedContext().LJJIL();
    }

    public final /* synthetic */ <T extends ViewModel> Lazy<T> viewModel() {
        IDetailFeedContext<PARAM> detailFeedContext = getDetailFeedContext();
        Intrinsics.needClassReification();
        return LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(detailFeedContext, BalanceExecutionNormalLow.ID));
    }

    public final void setDetailFeedContext(IDetailFeedContext<PARAM> iDetailFeedContext) {
        Intrinsics.checkNotNullParameter(iDetailFeedContext, "<set-?>");
        this.detailFeedContext = iDetailFeedContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContext(IDetailFeedContext<?> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setDetailFeedContext(context);
    }
}
