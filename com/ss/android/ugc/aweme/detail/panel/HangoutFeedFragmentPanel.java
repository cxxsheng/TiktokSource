package com.ss.android.ugc.aweme.detail.panel;

import X.C0LMC;
import X.C1024360ced;
import X.InterfaceC1667310tNe;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HangoutFeedFragmentPanel extends C0LMC {
    public final Lazy C2;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
        InterfaceC1667310tNe interfaceC1667310tNe = (InterfaceC1667310tNe) this.C2.getValue();
        if (interfaceC1667310tNe != null) {
            interfaceC1667310tNe.H4(this.mCurrentPosition, this.mSelectedAweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutFeedFragmentPanel(FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.C2 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(132));
    }
}
