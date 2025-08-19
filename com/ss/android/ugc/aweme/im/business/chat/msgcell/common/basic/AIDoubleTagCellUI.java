package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;

/* loaded from: classes6.dex */
public final class AIDoubleTagCellUI extends StubCellUI<AIDoubleTagState> {
    public DmtTextView mAIDoubleTagTv;
    public LinearLayout mTagsLl;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k4m;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d193e;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.mTagsLl = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.ac3);
        this.mAIDoubleTagTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.ac2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AIDoubleTagState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AIDoubleTagState r4, int r5, java.util.List<? extends java.lang.Object> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r4.getShow()
            if (r0 == 0) goto L79
            r3.inflate()
            X.0MlK r0 = r3.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            r2 = 0
            if (r0 == 0) goto L77
            boolean r1 = r0.LJJJJLI()
            r0 = 1
            if (r1 != r0) goto L77
        L25:
            if (r0 == 0) goto L61
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r3.mAIDoubleTagTv
            if (r0 == 0) goto L47
            android.content.Context r1 = r0.getContext()
            r0 = 2131099799(0x7f060097, float:1.7811961E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3a:
            if (r0 == 0) goto L47
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r3.mAIDoubleTagTv
            if (r1 == 0) goto L47
            int r0 = r0.intValue()
            r1.setTextColor(r0)
        L47:
            android.widget.LinearLayout r0 = r3.mTagsLl
            if (r0 == 0) goto L4e
            r0.setVisibility(r2)
        L4e:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r3.mAIDoubleTagTv
            if (r0 == 0) goto L55
            r0.setVisibility(r2)
        L55:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r3.mAIDoubleTagTv
            if (r1 == 0) goto L60
            java.lang.String r0 = r4.getText()
            r1.setText(r0)
        L60:
            return
        L61:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r3.mAIDoubleTagTv
            if (r0 == 0) goto L47
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L47
            r0 = 2131100056(0x7f060198, float:1.7812483E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L3a
        L77:
            r0 = 0
            goto L25
        L79:
            android.widget.LinearLayout r0 = r3.mTagsLl
            r1 = 8
            if (r0 == 0) goto L82
            r0.setVisibility(r1)
        L82:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r3.mAIDoubleTagTv
            if (r0 == 0) goto L60
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AIDoubleTagCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AIDoubleTagState, int, java.util.List):void");
    }
}
