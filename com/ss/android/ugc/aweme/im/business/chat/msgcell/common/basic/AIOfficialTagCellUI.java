package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIOfficialTagCellUI extends StubCellUI<AIOfficialTagState> {
    public DmtTextView mAIOfficialTagTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_q_res_0x7f0a4cc7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1991;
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
        this.mAIOfficialTagTv = dmtTextView;
        DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
        Context context = getMMyView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync == null) {
            fontSync = Typeface.DEFAULT;
        }
        DmtTextView dmtTextView2 = this.mAIOfficialTagTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setTypeface(fontSync);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AIOfficialTagState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AIOfficialTagState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            DmtTextView dmtTextView = this.mAIOfficialTagTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.mAIOfficialTagTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(state.getText());
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.mAIOfficialTagTv;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setVisibility(8);
    }
}
