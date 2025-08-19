package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp;

import X.C05I4;
import X.C1707880uR5;
import X.C1748690vUu;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PFPMessageTipsCellUI extends AbsCellUI<PFPMessageTipsState> {
    public EllipsizeLayout messageTipsLayout2;
    public DuxTextView messageTipsPrefixTv2;
    public DuxTextView messageTipsSuffixTv2;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.qs7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.messageTipsPrefixTv2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qs8);
        this.messageTipsSuffixTv2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qs9);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        EllipsizeLayout ellipsizeLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d171f, itemView, false, -1);
        if (viewLIZIZ instanceof EllipsizeLayout) {
            ellipsizeLayout = (EllipsizeLayout) viewLIZIZ;
        } else {
            ellipsizeLayout = null;
        }
        this.messageTipsLayout2 = ellipsizeLayout;
        if (ellipsizeLayout == null) {
            return new View(context);
        }
        return ellipsizeLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((PFPMessageTipsState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(PFPMessageTipsState state, int i, List<? extends Object> payloads) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        EllipsizeLayout ellipsizeLayout = this.messageTipsLayout2;
        if (ellipsizeLayout != null) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.LIZIZ()) {
                i2 = 8388613;
            } else {
                i2 = 8388611;
            }
            ellipsizeLayout.setGravity(i2);
        }
        if (state.getShow()) {
            EllipsizeLayout ellipsizeLayout2 = this.messageTipsLayout2;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LJFF(ellipsizeLayout2);
            }
            DuxTextView duxTextView = this.messageTipsPrefixTv2;
            if (duxTextView != null) {
                duxTextView.setText("");
            }
            DuxTextView duxTextView2 = this.messageTipsSuffixTv2;
            if (duxTextView2 != null) {
                duxTextView2.setText("");
            }
            Integer textColor = state.getTextColor();
            if (textColor != null) {
                int iIntValue = textColor.intValue();
                DuxTextView duxTextView3 = this.messageTipsSuffixTv2;
                if (duxTextView3 != null) {
                    duxTextView3.setTextColor(iIntValue);
                }
                DuxTextView duxTextView4 = this.messageTipsPrefixTv2;
                if (duxTextView4 != null) {
                    duxTextView4.setTextColor(iIntValue);
                }
            }
            if (C1748690vUu.LIZ(state.getTipsPrefixText())) {
                DuxTextView duxTextView5 = this.messageTipsPrefixTv2;
                if (duxTextView5 != null) {
                    C1707880uR5.LJFF(duxTextView5);
                }
                DuxTextView duxTextView6 = this.messageTipsPrefixTv2;
                if (duxTextView6 != null) {
                    duxTextView6.setText(state.getTipsPrefixText());
                }
            } else {
                DuxTextView duxTextView7 = this.messageTipsPrefixTv2;
                if (duxTextView7 != null) {
                    C1707880uR5.LIZLLL(duxTextView7);
                }
            }
            if (C1748690vUu.LIZ(state.getTipsSuffixText())) {
                DuxTextView duxTextView8 = this.messageTipsSuffixTv2;
                if (duxTextView8 != null) {
                    C1707880uR5.LJFF(duxTextView8);
                }
                DuxTextView duxTextView9 = this.messageTipsSuffixTv2;
                if (duxTextView9 != null) {
                    duxTextView9.setText(state.getTipsSuffixText());
                    return;
                }
                return;
            }
            DuxTextView duxTextView10 = this.messageTipsSuffixTv2;
            if (duxTextView10 == null) {
                return;
            }
            C1707880uR5.LIZLLL(duxTextView10);
            return;
        }
        EllipsizeLayout ellipsizeLayout3 = this.messageTipsLayout2;
        if (ellipsizeLayout3 == null) {
            return;
        }
        C1707880uR5.LIZLLL(ellipsizeLayout3);
    }
}
