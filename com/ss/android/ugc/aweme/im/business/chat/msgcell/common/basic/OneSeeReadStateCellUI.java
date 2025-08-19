package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1707880uR5;
import Y.ACListenerS40S0100000_2;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OneSeeReadStateCellUI extends StubCellUI<OneSeeReadStateState> {
    public DmtTextView textEndView;
    public DmtTextView textPreView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.ppr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1afe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.textPreView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._23d_res_0x7f0abcad);
        this.textEndView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._23c_res_0x7f0abcac);
        OneSeeReadStateState oneSeeReadStateState = (OneSeeReadStateState) getMState();
        if (oneSeeReadStateState != null && Intrinsics.areEqual(oneSeeReadStateState.isGroupChat(), Boolean.TRUE)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS40S0100000_2(this, 2401));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((OneSeeReadStateState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(OneSeeReadStateState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            C1707880uR5.LJI(getMMyView());
            DmtTextView dmtTextView = this.textPreView;
            if (dmtTextView != null) {
                C1707880uR5.LJI(dmtTextView);
            }
            DmtTextView dmtTextView2 = this.textEndView;
            if (dmtTextView2 != null) {
                C1707880uR5.LJI(dmtTextView2);
            }
            DmtTextView dmtTextView3 = this.textEndView;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(state.getTextEnd());
            }
            DmtTextView dmtTextView4 = this.textPreView;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(state.getTextPre());
                return;
            }
            return;
        }
        if (!getHasInflated()) {
            return;
        }
        getMMyView().setVisibility(8);
    }
}
