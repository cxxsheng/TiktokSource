package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor;

import X.C1028580clR;
import X.C1071570dsm;
import X.InterfaceC1071520dsh;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.anchor.AnchorListItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class GoodsAnchorUIModule extends QUIModule implements InterfaceC1071520dsh {
    public final C1071570dsm a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "GoodsAnchorUIModule";
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return AnchorListItem.GOODS.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new GoodsAnchorPresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsAnchorUIModule(C1071570dsm cardConfig) {
        super(R.id.ta__res_0x7f0a7f4c);
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        this.a = cardConfig;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        PhotosFlowPageOpenOpt3AB.Config config = PhotosFlowPageOpenOpt3AB.LIZ;
        if (PhotosFlowPageOpenOpt3AB.LIZ.getGoodsAnchorOpt() && !this.a.LIZ.LIZIZ.hasPromotion()) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1028580clR c1028580clR = new C1028580clR(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1028580clR, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        return c1028580clR;
    }
}
