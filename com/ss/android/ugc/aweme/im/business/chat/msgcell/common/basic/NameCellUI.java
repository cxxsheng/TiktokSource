package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NameCellUI extends AbsCellUI<NameState> {
    public DmtTextView mNameTextView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k___res_0x7f0a4cb4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setTextSize(12.0f);
        dmtTextView.setLineSpacing(UIUtils.dip2Px(context, 2.0f), 1.0f);
        dmtTextView.setMaxWidth((int) UIUtils.dip2Px(context, 150.0f));
        dmtTextView.setMaxLines(1);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
        this.mNameTextView = dmtTextView;
        return dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((NameState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(NameState state, int i, List<? extends Object> payloads) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DmtTextView dmtTextView = null;
        if (state.getVisible()) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.LJJJJLI()) {
                DmtTextView dmtTextView2 = this.mNameTextView;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNameTextView");
                    dmtTextView2 = null;
                }
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060097);
            } else {
                DmtTextView dmtTextView3 = this.mNameTextView;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNameTextView");
                    dmtTextView3 = null;
                }
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060198);
            }
            DmtTextView dmtTextView4 = this.mNameTextView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNameTextView");
                dmtTextView4 = null;
            }
            dmtTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            DmtTextView dmtTextView5 = this.mNameTextView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNameTextView");
                dmtTextView5 = null;
            }
            dmtTextView5.setVisibility(0);
            DmtTextView dmtTextView6 = this.mNameTextView;
            if (dmtTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNameTextView");
            } else {
                dmtTextView = dmtTextView6;
            }
            dmtTextView.setText(state.getName());
            return;
        }
        DmtTextView dmtTextView7 = this.mNameTextView;
        if (dmtTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNameTextView");
        } else {
            dmtTextView = dmtTextView7;
        }
        dmtTextView.setVisibility(8);
    }
}
