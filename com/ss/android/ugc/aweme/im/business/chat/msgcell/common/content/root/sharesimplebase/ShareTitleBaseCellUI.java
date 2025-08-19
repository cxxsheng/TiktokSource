package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase;

import X.C05I4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShareTitleBaseCellUI extends AbsCellUI<ShareTitleState> {
    public DuxTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._0q9_res_0x7f0aae19;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        DuxTextView duxTextView = this.titleView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            duxTextView = null;
        }
        duxTextView.setTextSize(1, 15.0f);
        duxTextView.setLineSpacing(duxTextView.getContext().getResources().getDimension(R.dimen.__res_0x7f070683), 1.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
        duxTextView.setMaxLines(1);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        this.titleView = duxTextView;
        return duxTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareTitleState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareTitleState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DuxTextView duxTextView = this.titleView;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            duxTextView = null;
        }
        duxTextView.setText(state.getTitle());
        Integer titleColor = state.getTitleColor();
        if (titleColor != null) {
            int iIntValue = titleColor.intValue();
            DuxTextView duxTextView3 = this.titleView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
            } else {
                duxTextView2 = duxTextView3;
            }
            duxTextView2.setTextColor(iIntValue);
        }
    }
}
