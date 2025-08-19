package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MentionCellUI extends AbsCellUI<MentionState> {
    public DuxTextView mMentionView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_w_res_0x7f0a4ca5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DuxTextView duxTextView = null;
        if (!IMExperienceOpt.LIZ(9)) {
            DuxTextView duxTextView2 = this.mMentionView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
                duxTextView2 = null;
            }
            duxTextView2.setPadding(0, 0, 0, (int) UExKt.dp(4));
        }
        DuxTextView duxTextView3 = this.mMentionView;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
            duxTextView3 = null;
        }
        duxTextView3.setEllipsize(TextUtils.TruncateAt.END);
        DuxTextView duxTextView4 = this.mMentionView;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
            duxTextView4 = null;
        }
        duxTextView4.setIncludeFontPadding(false);
        DuxTextView duxTextView5 = this.mMentionView;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
            duxTextView5 = null;
        }
        duxTextView5.setMaxLines(1);
        DuxTextView duxTextView6 = this.mMentionView;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
            duxTextView6 = null;
        }
        duxTextView6.setMaxWidth((int) UExKt.dp(150));
        DuxTextView duxTextView7 = this.mMentionView;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
        } else {
            duxTextView = duxTextView7;
        }
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getMHolderContext().getContext().getResources(), R.color.__res_0x7f060198));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        this.mMentionView = duxTextView;
        return duxTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MentionState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MentionState state, int i, List<? extends Object> payloads) {
        int currentTextColor;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DuxTextView duxTextView = null;
        if (state.getShow()) {
            DuxTextView duxTextView2 = this.mMentionView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
                duxTextView2 = null;
            }
            duxTextView2.setText(state.getText());
            DuxTextView duxTextView3 = this.mMentionView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
                duxTextView3 = null;
            }
            duxTextView3.setTextSize(state.getTextSizeSp());
            Integer textColor = state.getTextColor();
            if (textColor != null) {
                currentTextColor = textColor.intValue();
            } else {
                DuxTextView duxTextView4 = this.mMentionView;
                if (duxTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
                    duxTextView4 = null;
                }
                currentTextColor = duxTextView4.getCurrentTextColor();
            }
            DuxTextView duxTextView5 = this.mMentionView;
            if (duxTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
                duxTextView5 = null;
            }
            duxTextView5.setTextColor(currentTextColor);
            DuxTextView duxTextView6 = this.mMentionView;
            if (duxTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
            } else {
                duxTextView = duxTextView6;
            }
            duxTextView.setVisibility(0);
            return;
        }
        DuxTextView duxTextView7 = this.mMentionView;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMentionView");
        } else {
            duxTextView = duxTextView7;
        }
        duxTextView.setVisibility(8);
    }
}
