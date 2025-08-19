package com.ss.android.ugc.aweme.sharer.panelmodel.model;

import X.AbstractC1066610dkm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.panelmodel.model.VerDividerModel;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DividerItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DividerItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1066610dkm() { // from class: X.0diB
            {
                DefaultChannelKey defaultChannelKey = DefaultChannelKey.f67default;
            }

            @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                int i;
                int i2;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup viewGroup;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (qModel == null) {
                    return;
                }
                QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
                C1067900dmr c1067900dmr = null;
                if (qModel2 instanceof C1065010diC) {
                    C1065010diC c1065010diC = (C1065010diC) qModel2;
                    i = c1065010diC.n;
                    i2 = c1065010diC.o;
                    c1067900dmr = c1065010diC.p;
                    if (c1065010diC.q == VisualMode.light) {
                        View view = getView();
                        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(ContextCompat.getDrawable(getQContext().context(), R.color.__res_0x7f06124b));
                        }
                    }
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (qModel2 instanceof VerDividerModel) {
                    VerDividerModel verDividerModel = (VerDividerModel) qModel2;
                    i = verDividerModel.j;
                    i2 = verDividerModel.k;
                    if (verDividerModel.h == VisualMode.light) {
                        getView().setBackground(ContextCompat.getDrawable(getQContext().context(), R.color.__res_0x7f06124b));
                    }
                }
                if (i >= 0 && i2 >= 0) {
                    ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.setMargins((int) UIUtils.dip2Px(getQContext().context(), i), 0, (int) UIUtils.dip2Px(getQContext().context(), i2), 0);
                    }
                }
                C1067890dmq.LIZ(getView(), c1067900dmr, getQContext().context());
            }
        };
    }

    public DividerItem(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d3389, new FrameLayout(context));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
