package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase;

import X.C05I4;
import X.C1501905na;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShareDescBaseCellUI extends AbsCellUI<ShareDescState> {
    public DuxTextView descView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.fw9;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        DuxTextView duxTextView = this.descView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descView");
            duxTextView = null;
        }
        duxTextView.setTextSize(1, 13.0f);
        duxTextView.setLineSpacing(duxTextView.getContext().getResources().getDimension(R.dimen.__res_0x7f070683), 1.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060198));
        duxTextView.setMaxLines(2);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        LayoutParamsExtKt.LJ(C1501905na.LIZ(4.0f), duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        this.descView = duxTextView;
        return duxTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareDescState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareDescState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DuxTextView duxTextView = null;
        if (state.getShow()) {
            DuxTextView duxTextView2 = this.descView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                duxTextView2 = null;
            }
            ViewExtensionKt.LJI(duxTextView2);
            DuxTextView duxTextView3 = this.descView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                duxTextView3 = null;
            }
            duxTextView3.setText(state.getDesc());
        } else {
            DuxTextView duxTextView4 = this.descView;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                duxTextView4 = null;
            }
            ViewExtensionKt.LJFF(duxTextView4);
        }
        Integer descColor = state.getDescColor();
        if (descColor != null) {
            int iIntValue = descColor.intValue();
            DuxTextView duxTextView5 = this.descView;
            if (duxTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
            } else {
                duxTextView = duxTextView5;
            }
            duxTextView.setTextColor(iIntValue);
        }
    }
}
