package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C1754270vdu;
import X.C574160MXb;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FormatMsgSourceCellUI extends AbsCellUI<FormatMsgSourceState> {
    public C574160MXb msgSourceView;
    public ViewStub viewStub;

    private final void unbindBottomReply() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k4k;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unbindBottomReply();
    }

    private final void hideMsgSource() {
        C574160MXb c574160MXb = this.msgSourceView;
        if (c574160MXb != null) {
            c574160MXb.setVisibility(8);
        }
    }

    private final void showMsgSource(FormatMsgSourceState formatMsgSourceState) {
        C574160MXb c574160MXb;
        if (this.msgSourceView == null) {
            ViewStub viewStub = this.viewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                viewStub = null;
            }
            this.msgSourceView = new C574160MXb(viewStub, getMHolderContext().getContext());
        }
        if (formatMsgSourceState.getMsg() != null && (c574160MXb = this.msgSourceView) != null) {
            Message msg = formatMsgSourceState.getMsg();
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (c574160MXb.getParentView() != null) {
                String formatQuerySource = C1754270vdu.LJ().getFormatQuerySource(msg.getExt().get("a:format_query_from"));
                DuxTextView duxTextView = c574160MXb.a;
                if (duxTextView != null) {
                    duxTextView.setText(formatQuerySource);
                }
            }
        }
        C574160MXb c574160MXb2 = this.msgSourceView;
        if (c574160MXb2 != null) {
            c574160MXb2.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1b00);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FormatMsgSourceState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FormatMsgSourceState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            showMsgSource(state);
        } else {
            hideMsgSource();
        }
    }
}
