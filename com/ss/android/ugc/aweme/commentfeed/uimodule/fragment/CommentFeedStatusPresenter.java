package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import X.C1036530cyG;
import X.C862803Ip;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedStatusPresenter extends AbstractC1035410cwS {
    public final DmtStatusView f;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedStatusUIModule.class;
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Integer> mutableLiveData;
        super.onBind(qModel);
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(null);
        }
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.r) != null) {
            mutableLiveData.observe(this.a, new C862803Ip(new ALambdaS908S0100000_24(this, 323)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedStatusPresenter(DmtStatusView dmtStatusView, CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = dmtStatusView;
    }
}
