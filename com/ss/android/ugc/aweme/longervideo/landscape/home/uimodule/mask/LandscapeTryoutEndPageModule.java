package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask;

import X.C1693080u3D;
import X.C1693090u3E;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OTryoutEndPagePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.ab.RelatedPaymentNewUIExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeTryoutEndPageModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeTryoutEndPageModule";
    }

    public LandscapeTryoutEndPageModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new OTryoutEndPagePresenter(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null) {
            return 8;
        }
        Lazy lazy = RelatedPaymentNewUIExp.LIZ;
        if (!RelatedPaymentNewUIExp.LIZ(landscapeFeedItem.getAweme()) || C1693090u3E.LJIIJ(landscapeFeedItem.getAweme()) || !C1693080u3D.LIZLLL(landscapeFeedItem.getAweme())) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d234c, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._08k_res_0x7f0ab0e8);
        View viewLJIILJJIL = IRelatedVideoService.Companion.get().LJIILJJIL(context, viewGroup);
        viewLJIILJJIL.setId(R.id._04__res_0x7f0ab064);
        SceneContextHookUtil.setViewInvokePoint(viewLJIILJJIL, "com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeTryoutEndPageModule.onCreateView()");
        viewLJIILJJIL.setVisibility(0);
        viewLJIILJJIL.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent));
        viewGroup2.addView(viewLJIILJJIL, 0, new ViewGroup.LayoutParams(-1, -1));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
