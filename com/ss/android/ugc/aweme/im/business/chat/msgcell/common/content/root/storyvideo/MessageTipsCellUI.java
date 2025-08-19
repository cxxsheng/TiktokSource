package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MessageTipsCellUI extends AbsCellUI<MessageTipsState> {
    public DuxTextView messageTipsView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.qs__res_0x7f0a6f5d;
    }

    private final void adjustLayoutParams(MessageTipsState messageTipsState) {
        DuxTextView duxTextView = this.messageTipsView;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
            duxTextView = null;
        }
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                if (messageTipsState.isSender()) {
                    ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 1.0f;
                } else {
                    ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 0.0f;
                }
            }
        } else {
            layoutParams = null;
        }
        DuxTextView duxTextView3 = this.messageTipsView;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
        } else {
            duxTextView2 = duxTextView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DuxTextView duxTextView = this.messageTipsView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
            duxTextView = null;
        }
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getMHolderContext().getContext().getResources(), R.color.__res_0x7f060198));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        this.messageTipsView = duxTextView;
        return duxTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MessageTipsState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MessageTipsState state, int i, List<? extends Object> payloads) {
        int currentTextColor;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            adjustLayoutParams(state);
        }
        DuxTextView duxTextView = null;
        if (state.getShow()) {
            DuxTextView duxTextView2 = this.messageTipsView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
                duxTextView2 = null;
            }
            duxTextView2.setText(state.getText());
            DuxTextView duxTextView3 = this.messageTipsView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
                duxTextView3 = null;
            }
            duxTextView3.setTextSize(state.getTextSizeSp());
            Integer textColor = state.getTextColor();
            if (textColor != null) {
                currentTextColor = textColor.intValue();
            } else {
                DuxTextView duxTextView4 = this.messageTipsView;
                if (duxTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
                    duxTextView4 = null;
                }
                currentTextColor = duxTextView4.getCurrentTextColor();
            }
            DuxTextView duxTextView5 = this.messageTipsView;
            if (duxTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
                duxTextView5 = null;
            }
            duxTextView5.setTextColor(currentTextColor);
            DuxTextView duxTextView6 = this.messageTipsView;
            if (duxTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
            } else {
                duxTextView = duxTextView6;
            }
            duxTextView.setVisibility(0);
            return;
        }
        DuxTextView duxTextView7 = this.messageTipsView;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTipsView");
        } else {
            duxTextView = duxTextView7;
        }
        duxTextView.setVisibility(8);
    }
}
