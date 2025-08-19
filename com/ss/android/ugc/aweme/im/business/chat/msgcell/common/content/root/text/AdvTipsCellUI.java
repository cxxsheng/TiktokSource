package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C1748690vUu;
import X.C2065207wF;
import X.C577310Mdq;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SpamMsgTextConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AdvTipsCellUI extends AbsCellUI<AdvTipsState> {
    public C577310Mdq spamMessageViewStub;
    public ViewStub viewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k3_;
    }

    public final C577310Mdq getSpamMessageViewStub() {
        return this.spamMessageViewStub;
    }

    public final void setSpamMessageViewStub(C577310Mdq c577310Mdq) {
        this.spamMessageViewStub = c577310Mdq;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1677);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            viewStub2 = null;
        }
        viewStub2.setInflatedId(R.id.k3_);
        ViewStub viewStub3 = this.viewStub;
        if (viewStub3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AdvTipsState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AdvTipsState state, int i, List<? extends Object> payloads) {
        String strLIZ;
        TextView textView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.isSender()) {
            C577310Mdq c577310Mdq = this.spamMessageViewStub;
            if (c577310Mdq != null) {
                c577310Mdq.setVisibility(8);
                return;
            }
            return;
        }
        if (state.getCanShow()) {
            String strLIZ2 = null;
            if (this.spamMessageViewStub == null) {
                ViewStub viewStub = this.viewStub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                    viewStub = null;
                }
                this.spamMessageViewStub = new C577310Mdq(viewStub);
            }
            C577310Mdq c577310Mdq2 = this.spamMessageViewStub;
            if (c577310Mdq2 != null) {
                c577310Mdq2.setVisibility(0);
            }
            C577310Mdq c577310Mdq3 = this.spamMessageViewStub;
            if (c577310Mdq3 != null) {
                String advkey = state.getAdvkey();
                if (!SpamMsgTextConfig.LIZ().isEmpty()) {
                    C2065207wF c2065207wF = (C2065207wF) SpamMsgTextConfig.LIZ().get(advkey);
                    if (c2065207wF != null) {
                        strLIZ = c2065207wF.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    if (C1748690vUu.LIZ(strLIZ) && (textView = c577310Mdq3.b) != null) {
                        if (c2065207wF != null) {
                            strLIZ2 = c2065207wF.LIZ();
                        }
                        textView.setText(strLIZ2);
                    }
                }
            }
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(state, 2426);
            C577310Mdq c577310Mdq4 = this.spamMessageViewStub;
            if (c577310Mdq4 != null) {
                c577310Mdq4.LIZLLL(aCListenerS40S0100000_2);
                return;
            }
            return;
        }
        C577310Mdq c577310Mdq5 = this.spamMessageViewStub;
        if (c577310Mdq5 == null) {
            return;
        }
        c577310Mdq5.setVisibility(8);
    }
}
