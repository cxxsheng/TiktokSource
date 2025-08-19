package com.ss.android.ugc.aweme.sharefeed.dialog.explore;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.dialog.explore.VerDividerModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DividerItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DividerItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0dom
            public final ChannelKey d = ChannelKey.f66default;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                int i;
                int i2;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                if (qModel == null) {
                    return;
                }
                QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
                C1067900dmr c1067900dmr = null;
                if (qModel2 instanceof C1069080dol) {
                    C1069080dol c1069080dol = (C1069080dol) qModel2;
                    i = c1069080dol.r;
                    i2 = c1069080dol.s;
                    c1067900dmr = c1069080dol.f2890t;
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (qModel2 instanceof VerDividerModel) {
                    VerDividerModel verDividerModel = (VerDividerModel) qModel2;
                    i = verDividerModel.u;
                    i2 = verDividerModel.v;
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

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem, com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d3389, new FrameLayout(context));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
