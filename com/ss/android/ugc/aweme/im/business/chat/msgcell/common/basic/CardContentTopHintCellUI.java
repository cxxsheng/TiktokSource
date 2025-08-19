package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CardContentTopHintCellUI extends StubCellUI<CardContentTopHintState> {
    public DmtTextView mTvTopHint;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.kn__res_0x7f0a4856;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1949;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        DmtTextView dmtTextView;
        View mMyView = getMMyView();
        if (mMyView instanceof DmtTextView) {
            dmtTextView = (DmtTextView) mMyView;
        } else {
            dmtTextView = null;
        }
        this.mTvTopHint = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CardContentTopHintState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(CardContentTopHintState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            DmtTextView dmtTextView = this.mTvTopHint;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.mTvTopHint;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(state.getText());
            }
        } else {
            DmtTextView dmtTextView3 = this.mTvTopHint;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
        }
        if (state.isSelf()) {
            DmtTextView dmtTextView4 = this.mTvTopHint;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMMyView().getContext(), R.color.__res_0x7f061124));
                return;
            }
            return;
        }
        DmtTextView dmtTextView5 = this.mTvTopHint;
        if (dmtTextView5 == null) {
            return;
        }
        dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMMyView().getContext(), R.color.__res_0x7f060198));
    }
}
